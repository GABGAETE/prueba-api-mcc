package cl.fonasa.bas.logic;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.api.model.ContactoResponse;
import cl.fonasa.bas.api.model.InicioEncuentoRequest;
import cl.fonasa.bas.api.model.InicioEncuentoResponse;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoException;
import cl.fonasa.bas.security.IAuthenticationFacade;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.EncuentroRepository;
import cl.fonasa.xml.bean.GetNombreSocial;

/**
 * @author Pedro Carrasco
 * @date 17-08-2021
 */
@Service
public class IniciarEncuentroV2Service {
	private static final String MSG_SIN_DATOS_CONTACTO = "debe actualizar sus datos de contacto (telefono y correo) en www.fonasa.cl";
	private static final int SIN_VALOR_DEFINIDO = 0;
	private static final int ENCUENTRO_AMBULATORIO = 2;
	@Autowired
	EncuentroRepository encuentroRepository;
	@Autowired
	BitacoraService bitacoraService;

	@Autowired
	private IAuthenticationFacade authenticationFacade;

	@Autowired
	BuscarBeneficiarioService beneficiarioService;

	@Autowired
	private AutorizacionesService autorizacionesService;
	
	
	private static final Logger log = LoggerFactory.getLogger(IniciarEncuentroV2Service.class);


	public InicioEncuentoResponse procesarRequerimiento(InicioEncuentoRequest request)
			throws ProcesarRequerimientoExcepcion, RegistroNoEncontradoException {
		
		String credencial = "";
		

		
		InicioEncuentoResponse response = new InicioEncuentoResponse();
		
		UUID uuid = UUID.randomUUID();
		
		String uuidString = uuid.toString();
		EncuentroEntity encuentro = new EncuentroEntity();
		encuentro.setIdentificador(uuidString);
		
		try {
			credencial = authenticationFacade.getAuthentication().getName();
			log.debug("credencial:"+credencial);
			encuentro.setCredencialUtilizada(credencial);
		} catch (Exception exception) {
			encuentro.setCredencialUtilizada("E");
		}
		
		
		encuentro.setEstado("CREADO");
		encuentro.setBeneficiario(request.getRunBeneficiario());
		
		encuentro.setPrestador(request.getRutPrestador());
		encuentro.setSucursal(request.getCodigoSucursal());
		encuentro.setUsuario(request.getRutUsuarioAplicacion());
		encuentro.setTipoEncuentro(request.getTipoEncuentro());
	
		
		
		
		if (request.getTipoEncuentro() == SIN_VALOR_DEFINIDO) {
			encuentro.setTipoEncuentro(ENCUENTRO_AMBULATORIO);
		}
		
		try {
			GetNombreSocial datosBeneficiario = beneficiarioService
			.validarBeneficiarioFonasa(request.getRunBeneficiario());
			response.setIdEncuentroMedico(uuidString);
			this.bitacoraService.crearRegistro(encuentro.getIdentificador(), 1, "Beneficiario Válido");
			encuentro.setTitular(datosBeneficiario.getRutCotizante());
			encuentro.setTramoIngreso(datosBeneficiario.getGrupoIngreso());
	
			ContactoResponse contacto = beneficiarioService.buscarContacto(datosBeneficiario.getRutCotizante());
			validarDatosDeContacto(contacto, credencial);
			encuentro.setEmail(contacto.getEmail());
			encuentro.setTelefono(contacto.getTelefono());
	
			this.encuentroRepository.save(encuentro);
		} catch (ProcesarRequerimientoExcepcion | RegistroNoEncontradoException e) {
			encuentro.setEstado("NO_ADMITIDO");
			this.bitacoraService.crearRegistro(encuentro.getIdentificador(), 1, e.getLocalizedMessage());
			this.encuentroRepository.save(encuentro);
			throw e;
		}

		return response;
	}

	private void validarDatosDeContacto(ContactoResponse contacto, String operador) {

		if (autorizacionesService.operadorDebeValidarDatosContacto(operador)) {
			//entonces no hago nada
			log.debug("PRESTADOR POSEE EXCEPCION VALIDAR CONTACTO");
		}else {
			if (contacto.getEmail().equals("")) {
				throw new ProcesarRequerimientoExcepcion(MSG_SIN_DATOS_CONTACTO);
			}
			if (contacto.getTelefono().equals("")) {
				throw new ProcesarRequerimientoExcepcion(MSG_SIN_DATOS_CONTACTO);
			}
		}
	}

}
