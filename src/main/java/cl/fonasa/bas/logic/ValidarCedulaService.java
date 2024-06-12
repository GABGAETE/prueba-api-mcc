package cl.fonasa.bas.logic;

import java.util.Date;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import cl.fonasa.bas.api.model.BodyResquestValidarCedula;
import cl.fonasa.bas.api.model.RequestBKValidarCedula;
import cl.fonasa.bas.api.model.ResponseValidarCedula;
import cl.fonasa.bas.api.model.SuperResponse;
import cl.fonasa.bas.api.model.ValidarCedulaRequest;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoExcepcion;
import cl.fonasa.bas.util.Constantes;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.EncuentroRepository;

@Service
public class ValidarCedulaService {

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	BitacoraService bitacoraService;

	@Value("${url.valida.cedula}")
	private String urlValidarCedula;

	@Autowired
	EncuentroRepository encuentroRepository;

	private static final Logger log = LoggerFactory.getLogger(cl.fonasa.bas.logic.ValidarCedulaService.class);

	public SuperResponse procesarRequerimiento(ValidarCedulaRequest request) {
		SuperResponse response = new SuperResponse();

		validarRequest(request);

		try {

			RequestBKValidarCedula requestValidarCedula = new RequestBKValidarCedula();
			BodyResquestValidarCedula bodyResquest = new BodyResquestValidarCedula();
			bodyResquest.setNroSerieCedula(request.getNumeroDocumento());
			String dv = request.getRunBeneficiario().split("-")[1];
			bodyResquest.setDv(dv);
			String run = request.getRunBeneficiario().split("-")[0];
			bodyResquest.setRun(run);
			requestValidarCedula.setBodyResquest(bodyResquest);

			ResponseEntity<ResponseValidarCedula> respuestaServicio = this.restTemplate.postForEntity(urlValidarCedula,
					requestValidarCedula, ResponseValidarCedula.class, new Object[0]);

			response.setEstadoGlosa(respuestaServicio.getBody().getHeaderResponse().getEstadoMSG());

			if (!respuestaServicio.getBody().getHeaderResponse().getEstadoID().equals("0")) {
				response.setEstadoCodigo(206);
				this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 9,
						respuestaServicio.getBody().getHeaderResponse().getEstadoMSG());
			} else {
				this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 9, "CEDULA_OK");
			}

			response.setEstadoTimestamp(new Date());

		} catch (RestClientException | NumberFormatException e) {
			e.printStackTrace();
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 9, e.getLocalizedMessage());
		}

		return response;
	}

	private void validarRequest(ValidarCedulaRequest request) {
		if (request.getIdEncuentroMedico() == null)
			throw new ProcesarRequerimientoExcepcion("Se debe indicar ID de Encuentro Médico");

		Optional<EncuentroEntity> encuentro = this.encuentroRepository.findById(request.getIdEncuentroMedico());

		if (!encuentro.isPresent()) {
			throw new ProcesarRequerimientoExcepcion(
					"No existe el encuentro médico asociado a la petición :" + request.getIdEncuentroMedico());
		}
	}
}
