package cl.fonasa.bas.logic;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import cl.fonasa.bas.api.model.BuscarPrestacionRequest;
import cl.fonasa.bas.api.model.BuscarPrestacionResponse;
import cl.fonasa.bas.api.model.PrestacionEncontrada;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.sonda.ClienteDatosPrestadorSOAP;
import cl.fonasa.xml.bean.Arancel;
import cl.fonasa.xml.bean.PreguntaBuscarPrestacion;
import cl.fonasa.xml.bean.RespuestaBuscarPrestaciones;
import cl.fonasa.xml.bean.RespuestaBuscarPrestador;

@Service
public class BuscarPrestacionService {
	private static final int ESTADO_3_BUSCAR_PRESTACION = 3;
	private static final String NIVEL_1 = "1";
	private static final String NIVEL_2 = "2";
	private static final String NIVEL_3 = "3";
	@Autowired
	RestTemplate restTemplate;
	@Autowired
	BitacoraService bitacoraService;

	@Value("${url.cosulta.arancel}")
	private String urlConsultaArancel;

	@Autowired
	ValidarLugarAtencion validarLugarAtencion;

	@Autowired
	ClienteDatosPrestadorSOAP clienteDatosPrestadorSOAP;

	private static final Logger log = LoggerFactory.getLogger(cl.fonasa.bas.logic.BuscarPrestacionService.class);

	public BuscarPrestacionResponse procesarRequerimiento(BuscarPrestacionRequest request) {
		BuscarPrestacionResponse response = new BuscarPrestacionResponse();

		try {

			validarLugarAtencion.validar(request.getRutPrestador(), request.getCodigoSucursal(),
					request.getCodigoPrestacion(), request.getIdEncuentroMedico());

			RespuestaBuscarPrestador prestador = clienteDatosPrestadorSOAP.datosPrestador(request.getRutPrestador());

			log.info(prestador.toString());

			PreguntaBuscarPrestacion preguntaBuscarPrestacion = new PreguntaBuscarPrestacion();
			preguntaBuscarPrestacion.setTipo("codigo");
			preguntaBuscarPrestacion.setValor(request.getCodigoPrestacion());

			ResponseEntity<RespuestaBuscarPrestaciones> respuestaArancel = this.restTemplate.postForEntity(
					urlConsultaArancel, preguntaBuscarPrestacion, RespuestaBuscarPrestaciones.class, new Object[0]);

			response.setEstadoGlosa("valorizado segun nivel: " + prestador.getExtNivel());

			response.setEstadoTimestamp(new Date());

			PrestacionEncontrada prestacionEncontrada = new PrestacionEncontrada();

			log.info(respuestaArancel.toString());

			if (NIVEL_1.equals(prestador.getExtNivel())) {
				String srtMonto = ((Arancel) ((RespuestaBuscarPrestaciones) respuestaArancel.getBody()).getDatos()
						.get(0)).getMonNivel1();
				String srtCopago = ((Arancel) ((RespuestaBuscarPrestaciones) respuestaArancel.getBody()).getDatos()
						.get(0)).getCopago1();
				prestacionEncontrada.setCopago((int) Double.parseDouble(srtCopago));
				prestacionEncontrada.setValor((int) Double.parseDouble(srtMonto));
			} else if (NIVEL_2.equals(prestador.getExtNivel())) {
				String srtMonto = ((Arancel) ((RespuestaBuscarPrestaciones) respuestaArancel.getBody()).getDatos()
						.get(0)).getMonNivel2();
				String srtCopago = ((Arancel) ((RespuestaBuscarPrestaciones) respuestaArancel.getBody()).getDatos()
						.get(0)).getCopago2();
				prestacionEncontrada.setCopago((int) Double.parseDouble(srtCopago));
				prestacionEncontrada.setValor((int) Double.parseDouble(srtMonto));
			} else if (NIVEL_3.equals(prestador.getExtNivel())) {
				String srtMonto = ((Arancel) ((RespuestaBuscarPrestaciones) respuestaArancel.getBody()).getDatos()
						.get(0)).getMonNivel3();
				String srtCopago = ((Arancel) ((RespuestaBuscarPrestaciones) respuestaArancel.getBody()).getDatos()
						.get(0)).getCopago3();
				prestacionEncontrada.setCopago((int) Double.parseDouble(srtCopago));
				prestacionEncontrada.setValor((int) Double.parseDouble(srtMonto));
			}

			prestacionEncontrada
					.setGlosa(((Arancel) ((RespuestaBuscarPrestaciones) respuestaArancel.getBody()).getDatos().get(0))
							.getGloPrestacion());
			prestacionEncontrada.setCodigo(request.getCodigoPrestacion());

			response.setPrestacion(prestacionEncontrada);

			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), ESTADO_3_BUSCAR_PRESTACION,
					request.getCodigoPrestacion());

		} catch (RestClientException | NumberFormatException e) {
			e.printStackTrace();
			this.bitacoraService.crearRegistroLibre(request.getIdEncuentroMedico(), "BUSCA_PRESTACION_ERROR",
					e.getLocalizedMessage());
			response.setEstadoGlosa(e.getLocalizedMessage());
		} catch (ProcesarRequerimientoExcepcion e) {
			this.bitacoraService.crearRegistroLibre(request.getIdEncuentroMedico(), "BUSCA_PRESTACION_ERROR",
					e.getLocalizedMessage());
			throw e;
		}
		return response;
	}
}
