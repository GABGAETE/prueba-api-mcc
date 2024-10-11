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
import cl.fonasa.xml.bean.GetNombreSocial;


@Service
public class BuscarBeneficiarioService {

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
		GetNombreSocial beneficiario = invokeMetodNombreSocial(request.getRunBeneficiario());
		log.info("BENFICIARIO ENCONTRADO::::	");
		log.info(beneficiario.toString());

		BuscarBeneficiarioResponse respuesta = new BuscarBeneficiarioResponse();
				System.out.println("beneficiario.getEstado():"+beneficiario.getEstado());
		if (beneficiario.getEstado()==0) {
			ContactoResponse datosContacto = buscarContacto(request.getRunBeneficiario());
			
			BeneficiarioEncontrado data = new BeneficiarioEncontrado();
			data.setNombres(beneficiario.getNombres());
			data.setApellidos(beneficiario.getApellidoPaterno() + " " + beneficiario.getApellidoMaterno());
			data.setTramo(beneficiario.getGrupoIngreso());
			data.setRun(request.getRunBeneficiario());
			data.setEmail(datosContacto.getEmail());
			data.setTelefono(datosContacto.getTelefono());
			respuesta.setBeneficiario(data);
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 2,
					"tramo:" + beneficiario.getGrupoIngreso());
		} else {
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 2,
					"Persona NO Encontrada:" + request.getRunBeneficiario());
			throw new RegistroNoEncontradoException("Persona NO Encontrada:" + request.getRunBeneficiario());

		}
		return respuesta;
	}

	public GetNombreSocial validarBeneficiarioFonasa(String runBeneficiario)
			throws ProcesarRequerimientoExcepcion, RegistroNoEncontradoException {
		
	
		GetNombreSocial beneficiario = invokeMetodNombreSocial(runBeneficiario);

		

		if (beneficiario.getEstado()==0) {

			switch (beneficiario.getGrupoIngreso().toUpperCase()) {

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
						"Persona no esta afiliada a Fonasa :" + runBeneficiario + ", " + beneficiario.getGrupoIngreso());
			}

		} else {
			throw new RegistroNoEncontradoException("Persona NO Encontrada:" + runBeneficiario);
		}
		
		return beneficiario;

	}

	public BuscarBeneficiarioFullResponse buscarRegistroFull(BuscarBeneficiarioRequest request)
			throws RegistroNoEncontradoException {

		GetNombreSocial beneficiario = invokeMetodNombreSocial(request.getRunBeneficiario());
		

		BuscarBeneficiarioFullResponse respuesta = new BuscarBeneficiarioFullResponse();

		if (beneficiario.getEstado()==0) {
			respuesta.setPersona(beneficiario);
		} else {
			throw new RegistroNoEncontradoException("Persona NO Encontrada:" + request.getRunBeneficiario());
		}

		// this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 2, null);

		return respuesta;
	}

	public GetNombreSocial buscarRegistroFull(String rutBeneficiario) throws RegistroNoEncontradoException {

		GetNombreSocial beneficiario = invokeMetodNombreSocial(rutBeneficiario);

		return beneficiario;
	}
	
	public ContactoResponse buscarContacto(String rutBeneficiario) throws RegistroNoEncontradoException {

		System.out.println("buscarContacto: " + rutBeneficiario);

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
			System.out.println("Error al buscar contacto: "+rutBeneficiario);

			this.bitacoraService.crearRegistro(rutBeneficiario, 2, "buscarContacto:" + urlDatosContacto);

			e.printStackTrace();
		}
		return new ContactoResponse();
	}

	public GetNombreSocial invokeMetodNombreSocial(String rutBeneficiario) {
		GetNombreSocial beneficiario = (GetNombreSocial) this.restTemplate.getForObject(
				urlCertificacionBeneficiario + rutBeneficiario, GetNombreSocial.class, new Object[0]);
		System.out.println("#############\n##############");
		System.out.println("invokeMetodNombreSocial:" + urlCertificacionBeneficiario + rutBeneficiario);
		System.err.println("beneficiario:" + beneficiario);
		System.out.println("#############\n##############");
		return beneficiario;
	}
	
}
