package cl.fonasa.bas.logic;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import cl.fonasa.bas.api.model.NotificarCorreoRequest;
import cl.fonasa.bas.api.model.NotificarCorreoResponse;
import cl.fonasa.jpa.entities.CopagoEntity;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.CopagoRepository;
import cl.fonasa.jpa.repositories.EncuentroRepository;
import cl.fonasa.xml.bean.GetNombreSocial;
import cl.fonasa.xml.bean.RespuestaCopiaBono;
import cl.fonasa.xml.bean.WSCertifTrabResponse;

@Service
public class EnviarCorreoService {

	@Value("${url.copia.bas}")
	private String urlCopiaBono;

	@Value("${url.enviar.correo}")
	private String urlEnviarCorreo;

	@Autowired
	BuscarBeneficiarioService beneficiarioService;
	@Autowired
	CopagoRepository copagoRepository;

	@Autowired
	EncuentroRepository encuentroRepo;
	
	@Autowired
	BitacoraService bitacoraService;

	@Autowired
	RestTemplate restTemplate;

	public void notificarEmisionYcopago(CopagoEntity nuevoRegistroCopago, String runBeneficiario) {
		try {

			Optional<EncuentroEntity> encuentro = encuentroRepo.findById(nuevoRegistroCopago.getEncuentro());

			String nombre = "beneficiario";
			String urlPdfBAS = "";
			GetNombreSocial beneficiario = beneficiarioService.buscarRegistroFull(runBeneficiario);
			nombre = beneficiario.getNombres().split(" ")[0];

			RespuestaCopiaBono copia = (RespuestaCopiaBono) this.restTemplate.getForObject(
					urlCopiaBono + encuentro.get().getFolioBono(), RespuestaCopiaBono.class, new Object[0]);
			if (copia.getEstado() == 0) {
				urlPdfBAS = copia.getUrlSalida();
			}

			NotificarCorreoRequest notificar = new NotificarCorreoRequest();
			String[] destinatarios = { nuevoRegistroCopago.getCorreo() };
			notificar.setDestinatarios(destinatarios);
			notificar.setMensaje("<br><h3>Estimado(a) " + nombre + "</h3>"
					+ "<br><p>se ha emitido un bono de atención de salud a su nombre y hemos recepcionado el copago.</p>"
					+ "<p>Folio del Bono: " + encuentro.get().getFolioBono() + "</p>"
					+ "<br><p>podrá ver la copia del bono en " + urlPdfBAS + "</p>");
			notificar.setRemitente("NotificacionFonasa@fonasa.cl");
			notificar.setAsunto("FONASA - Bono Atención de Salud Emitido :" + encuentro.get().getFolioBono());

			enviarCorreo(notificar);
			bitacoraService.crearRegistroLibre(nuevoRegistroCopago.getIdentificador(), "CORREO_OK_EMISION", notificar.getMensaje());
		} catch (Exception e) {
			bitacoraService.crearRegistroLibre(nuevoRegistroCopago.getIdentificador(), "CORREO_ERROR_EMISION", e.getLocalizedMessage());
			e.printStackTrace();
		}
	}

	public void notificarRegistroAtencion(String idEncuentro, String runBeneficiario) {
		try {
			String nombre = "beneficiario";
			Optional<EncuentroEntity> encuentro = encuentroRepo.findById(idEncuentro);

			GetNombreSocial beneficiario = beneficiarioService.buscarRegistroFull(runBeneficiario);
			nombre = beneficiario.getNombres().split(" ")[0];

			NotificarCorreoRequest notificar = new NotificarCorreoRequest();

			Optional<CopagoEntity> copago = copagoRepository.findByEncuentro(idEncuentro);
			String[] destinatarios = { copago.get().getCorreo() };
			notificar.setDestinatarios(destinatarios);
			notificar.setMensaje("<br><h3>Estimado(a) " + nombre + "</h3>"
					+ "<br><p>Se registrado una atención médica a su nombre en el prestador "
					+ encuentro.get().getPrestador() + "</p>" + "<p>Folio del Bono: " + encuentro.get().getFolioBono()
					+ "</p>");
			notificar.setRemitente("NotificacionFonasa@fonasa.cl");
			notificar.setAsunto("FONASA - Registro de Atención en Prestador Médico");

			enviarCorreo(notificar);
			bitacoraService.crearRegistroLibre(idEncuentro, "CORREO_OK_REGISTRO", notificar.getMensaje());
		} catch (Exception e) {
			bitacoraService.crearRegistroLibre(idEncuentro, "CORREO_ERROR_REGISTRO", e.getLocalizedMessage());
			e.printStackTrace();
		}

	}

	private void enviarCorreo(NotificarCorreoRequest notificar) {
		this.restTemplate.postForEntity(urlEnviarCorreo, notificar, NotificarCorreoResponse.class, new Object[0]);
	}

}
