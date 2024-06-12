package cl.fonasa.bas.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import cl.fonasa.bas.api.model.BeneficiarioEncontrado;
import cl.fonasa.bas.api.model.BuscarBeneficiarioFullResponse;
import cl.fonasa.bas.api.model.BuscarBeneficiarioRequest;
import cl.fonasa.bas.api.model.BuscarBeneficiarioResponse;
import cl.fonasa.bas.api.model.CertificadorRequest;
import cl.fonasa.bas.api.model.ContactoResponse;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoException;
import cl.fonasa.xml.bean.WSCertifTrabResponse;

@Service
public class BuscarBeneficiarioService {
	private static final String CODIGO_EXITO = "0";

	@Value("${url.cert.beneficiario}")
	private String urlCertificacionBeneficiario;
	
	@Value("${url.datos.contacto}")
	private String urlDatosContacto;
	
	@Autowired
	RestTemplate restTemplate;
	@Autowired
	BitacoraService bitacoraService;
	private static final Logger log = LoggerFactory.getLogger(cl.fonasa.bas.logic.BuscarBeneficiarioService.class);

	public BuscarBeneficiarioResponse buscarRegistro(BuscarBeneficiarioRequest request)
			throws RegistroNoEncontradoException {
		WSCertifTrabResponse beneficiario = (WSCertifTrabResponse) this.restTemplate.getForObject(
				urlCertificacionBeneficiario + request.getRunBeneficiario(), WSCertifTrabResponse.class, new Object[0]);
		log.info(beneficiario.toString());

		BuscarBeneficiarioResponse respuesta = new BuscarBeneficiarioResponse();

		if (CODIGO_EXITO.equals(beneficiario.getEstado())) {
			ContactoResponse datosContacto = buscarContacto(request.getRunBeneficiario());
			
			BeneficiarioEncontrado data = new BeneficiarioEncontrado();
			data.setNombres(beneficiario.getExtNombres());
			data.setApellidos(beneficiario.getExtApellidoPat() + " " + beneficiario.getExtApellidoMat());
			data.setTramo(beneficiario.getExtGrupoIng());
			data.setRun(request.getRunBeneficiario());
			data.setEmail(datosContacto.getEmail());
			data.setTelefono(datosContacto.getTelefono());
			respuesta.setBeneficiario(data);
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 2,
					"tramo:" + beneficiario.getExtGrupoIng());
		} else {
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 2,
					"Persona NO Encontrada:" + request.getRunBeneficiario());
			throw new RegistroNoEncontradoException("Persona NO Encontrada:" + request.getRunBeneficiario());

		}
		return respuesta;
	}

	public WSCertifTrabResponse validarBeneficiarioFonasa(String runBeneficiario)
			throws ProcesarRequerimientoExcepcion, RegistroNoEncontradoException {
		
		WSCertifTrabResponse beneficiario = new WSCertifTrabResponse();

		beneficiario = (WSCertifTrabResponse) this.restTemplate.getForObject(
				urlCertificacionBeneficiario + runBeneficiario, WSCertifTrabResponse.class, new Object[0]);

		if (CODIGO_EXITO.equals(beneficiario.getEstado())) {

			switch (beneficiario.getExtGrupoIng().toUpperCase()) {

			case "A":
				throw new ProcesarRequerimientoExcepcion("Tramo A :" + runBeneficiario);
			// break;
			case "B":
				break;

			case "C":
				break;

			case "D":
				break;

			default:
				// break;
				throw new ProcesarRequerimientoExcepcion(
						"Persona no esta afiliada a Fonasa :" + runBeneficiario + ", " + beneficiario.getExtGrupoIng());
			}

		} else {
			throw new RegistroNoEncontradoException("Persona NO Encontrada:" + runBeneficiario);
		}
		
		return beneficiario;

	}

	public BuscarBeneficiarioFullResponse buscarRegistroFull(BuscarBeneficiarioRequest request)
			throws RegistroNoEncontradoException {

		WSCertifTrabResponse beneficiario = (WSCertifTrabResponse) this.restTemplate.getForObject(
				urlCertificacionBeneficiario + request.getRunBeneficiario(), WSCertifTrabResponse.class, new Object[0]);
		log.info(beneficiario.toString());

		BuscarBeneficiarioFullResponse respuesta = new BuscarBeneficiarioFullResponse();

		if (CODIGO_EXITO.equals(beneficiario.getEstado())) {
			respuesta.setPersona(beneficiario);
		} else {
			throw new RegistroNoEncontradoException("Persona NO Encontrada:" + request.getRunBeneficiario());
		}

		// this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 2, null);

		return respuesta;
	}

	public WSCertifTrabResponse buscarRegistroFull(String rutBeneficiario) throws RegistroNoEncontradoException {

		WSCertifTrabResponse beneficiario = (WSCertifTrabResponse) this.restTemplate.getForObject(
				urlCertificacionBeneficiario + rutBeneficiario, WSCertifTrabResponse.class, new Object[0]);

		return beneficiario;
	}
	
	public ContactoResponse buscarContacto(String rutBeneficiario) throws RegistroNoEncontradoException {

		try {
			CertificadorRequest certificadorRequest = new CertificadorRequest();
			certificadorRequest.setAplicacion("61603000-0");
			certificadorRequest.setClave("f3w3VJg");
			certificadorRequest.setRutBeneficiario(rutBeneficiario);

			log.debug("buscarContacto {} ", urlDatosContacto);
			log.debug("buscarContacto {} ", certificadorRequest.toString());
			
			ContactoResponse datosContacto = (ContactoResponse) this.restTemplate.postForObject(
					urlDatosContacto,certificadorRequest, ContactoResponse.class, new Object[0]);
			log.info(datosContacto.toString());
			return datosContacto;
		} catch (Exception e) {

			this.bitacoraService.crearRegistro(rutBeneficiario, 2, "buscarContacto:" + urlDatosContacto);

			e.printStackTrace();
		}
		return new ContactoResponse();
	}
	
}
