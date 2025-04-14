package cl.fonasa.bas.api;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.ThrowsAdvice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.fonasa.bas.logic.ProcesoException;
//import cl.fonasa.backend.login.AutenticacionException;
//import cl.fonasa.backend.login.AutenticarService;
import cl.fonasa.bas.api.model.RegistraBonoTelemedicinaRequest;
import cl.fonasa.bas.api.model.TelemedicinaConsultaResponse;
import cl.fonasa.bas.api.model.TelemedicinaResponse;
import cl.fonasa.bas.util.RUNHelper;
import cl.fonasa.bas.util.RUNInvalidoException;
import cl.fonasa.jpa.entities.BonoTelemedicinaEntity;
import cl.fonasa.jpa.repositories.BonoTelemedicinaRepository;

import cl.fonasa.bas.logic.AutenticarService;

@RestController
@RequestMapping({ "/api/telemedicina/v1" })
public class TelemedicinaController {
	
	
	private static final Logger log = LoggerFactory.getLogger(TelemedicinaController.class);

	
	@Autowired BonoTelemedicinaRepository repo;
	@Autowired AutenticarService auth;
	
	@Autowired
	private AutenticarService autenticarService;
	

	@PostMapping(path = "/notificar-emision")
	public ResponseEntity<TelemedicinaResponse> crearProducto(@RequestBody RegistraBonoTelemedicinaRequest request) {
		UUID uuid = UUID.randomUUID();
		TelemedicinaResponse response = new TelemedicinaResponse();
		response.setOperacionID(uuid.toString());

		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String timestamp = format.format(new Date());
		response.setTimestamp(timestamp);

		try {
			//auth.validarCredencial(request.getRutEntidad(), request.getClaveAcceso());
			autenticarService.autenticarBasic(request.getRutEntidad(),request.getClaveAcceso());
			
			RUNHelper.validarRUN(request.getRutPaciente());
			RUNHelper.validarRUN(request.getRutPrestador());
			validarExistenciaPreviaFolio(request.getFolio());
			response.setCodigoRespuesta(HttpStatus.OK.value());
			response.setGlosaRespuesta("folio:"+request.getFolio()+" fue recepcionado");
			BonoTelemedicinaEntity entity = new BonoTelemedicinaEntity();
			entity.setAplicacionID(request.getAplicacionID());
			entity.setFechaRegistro(new Date());
			entity.setFolio(request.getFolio());
			entity.setRegistroID(response.getOperacionID());
			entity.setRutPaciente(request.getRutPaciente());
			entity.setRutPrestador(request.getRutPrestador());
			entity.setVersion(request.getVersion());
			repo.save(entity);
			return new ResponseEntity<>(response, HttpStatus.OK);
		//} catch (AutenticacionException e) {
		} catch(AuthenticationCredentialsNotFoundException e){	
			response.setCodigoRespuesta(HttpStatus.FORBIDDEN.value());
			response.setGlosaRespuesta(e.getLocalizedMessage());
			return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
		/*} catch (RUNInvalidoException|ProcesoException e) {
			response.setCodigoRespuesta(HttpStatus.PRECONDITION_REQUIRED.value());
			response.setGlosaRespuesta(e.getLocalizedMessage());
			return new ResponseEntity<>(response, HttpStatus.PRECONDITION_REQUIRED);*/
		} catch (Exception e) {
			response.setCodigoRespuesta(HttpStatus.CONFLICT.value());
			response.setGlosaRespuesta(e.getLocalizedMessage());
			return new ResponseEntity<>(response, HttpStatus.CONFLICT);
		}

	}
	
	
	private void validarExistenciaPreviaFolio(String folio) throws ProcesoException {
		try {
			log.debug("VALIDANDO EXISTENCIA FOLIO:"+folio);
			List<BonoTelemedicinaEntity> registro = repo.findByFolio(folio);
			log.debug("¿REGISTRO EXISTE PREVIAMENTE?:"+registro.size()+","+registro.isEmpty());
			if(!registro.isEmpty())
				throw new ProcesoException("Folio previamente ingresado, folio:"+folio);
			
			int nroFolio=Integer.parseInt(folio); 
			if(nroFolio>999_999_999)
				throw new ProcesoException("Rango no válido:"+folio);
			
			if(nroFolio<100_000_000)
				throw new ProcesoException("Rango no válido:"+folio);
		} catch (NumberFormatException exception) {
			throw new ProcesoException("Error al procesar el nro Folio:"+folio+",debe ser numerico");
		} catch (ProcesoException exception) {
			throw exception;
		}
		
	}


	@PostMapping(path = "/consultar-fecha")
	public ResponseEntity<TelemedicinaConsultaResponse> consultarFecha(@RequestBody RegistraBonoTelemedicinaRequest request) {

		TelemedicinaConsultaResponse response = new TelemedicinaConsultaResponse();
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String timestamp = format.format(new Date());
		response.setTimestamp(timestamp);

		try {
			//auth.validarCredencial(request.getRutEntidad(), request.getClaveAcceso());
			autenticarService.autenticarBasic(request.getRutEntidad(),request.getClaveAcceso());
			response.setCodigoRespuesta(HttpStatus.OK.value());
			List<BonoTelemedicinaEntity> resultados = repo.buscarFechaRegistro(request.getFechaRegistro(), request.getAplicacionID());
			response.setRegistros(resultados);
			response.setGlosaRespuesta(""+resultados.size()+" registros encontrados");
			return new ResponseEntity<>(response, HttpStatus.OK);
		//} catch (AutenticacionException e) {
		} catch(AuthenticationCredentialsNotFoundException e){	
			response.setCodigoRespuesta(HttpStatus.FORBIDDEN.value());
			response.setGlosaRespuesta(e.getLocalizedMessage());
			return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
		} catch (Exception e) {
			response.setCodigoRespuesta(HttpStatus.CONFLICT.value());
			response.setGlosaRespuesta(e.getLocalizedMessage());
			return new ResponseEntity<>(response, HttpStatus.CONFLICT);
		}

	}

}
