package cl.fonasa.bas.logic;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import cl.fonasa.bas.api.model.ProinfoResponseValidaLugarPrestacion;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;

@Service
public class ValidarLugarAtencion {

	private static final String ERROR_VALIDAR_MENSAJE = "No se pudo validar código de sucursal y código de prestación";

	private static final int PROINFO_CODIGO_OK = 0;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	BitacoraService bitacoraService;

	@Value("${url.valida.lugaratencion}")
	private String urlValidaLugarAtencion;
	private String mensaje = "";
	
	private static final Logger log = LoggerFactory.getLogger(cl.fonasa.bas.logic.ValidarLugarAtencion.class);

	public void validar(String rutPrestador, String codSucursal, String codPrestacion, String idEncuentro)
			throws ProcesarRequerimientoExcepcion {
		
		try {
			log.debug("INI:ValidarPrestacionProinfo");

			HttpHeaders headers = new HttpHeaders();
			headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
			HttpEntity httpEntity = new HttpEntity(headers);

			Map<String, String> uriVariables = new HashMap<>();

			uriVariables.put("user", "fonaws01");
			uriVariables.put("pswd", "XQ9255xa");
			uriVariables.put("rut", rutPrestador);
			uriVariables.put("codSucursal", codSucursal);
			uriVariables.put("codPrestacion", codPrestacion);

			log.debug("INI:" + urlValidaLugarAtencion);
			ResponseEntity<ProinfoResponseValidaLugarPrestacion> respuestaServicio = this.restTemplate.exchange(
					urlValidaLugarAtencion, HttpMethod.GET, httpEntity, ProinfoResponseValidaLugarPrestacion.class,
					uriVariables);
			log.debug("FIN:" + urlValidaLugarAtencion);

			ProinfoResponseValidaLugarPrestacion proinfo = respuestaServicio.getBody();

			validarNoNulo(proinfo);

			log.debug(proinfo.toString());

			validarConsistencia(proinfo);

			boolean cumpleCondicion = true;
			if (!respuestaServicio.getBody().getInscrita().equals("S")) {
				mensaje = "prestacion:" + codPrestacion + ", lugar:" + codSucursal + ", NO autorizada";
				cumpleCondicion = false;
			} else {
				mensaje = "prestacion:" + codPrestacion + ", lugar:" + codSucursal + ", OK";

			}

			if (!cumpleCondicion) {
				log.debug("FIN:ValidarPrestacionProinfo-NoCumple");
				throw new ProcesarRequerimientoExcepcion(mensaje);

			}

		} catch (RestClientException | NumberFormatException e) {
			e.printStackTrace();
			this.bitacoraService.crearRegistroLibre(idEncuentro, "VALIDA_PRESTACION", e.getLocalizedMessage());
		} catch (ProcesarRequerimientoExcepcion e) {
			this.bitacoraService.crearRegistroLibre(idEncuentro, "VALIDA_PRESTACION", e.getLocalizedMessage());
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			this.bitacoraService.crearRegistroLibre(idEncuentro, "VALIDA_PRESTACION", e.getLocalizedMessage());
		}
		log.debug("FIN:ValidarPrestacionProinfo");
	}

	private void validarConsistencia(ProinfoResponseValidaLugarPrestacion proinfo) {
		if (proinfo.getCodResultado() != PROINFO_CODIGO_OK) {
			
			try {
				this.mensaje = proinfo.getGlosaResultado();	
			} catch (Exception e) {
				this.mensaje = ERROR_VALIDAR_MENSAJE;
			}
			throw new ProcesarRequerimientoExcepcion(this.mensaje);
		}

	}

	private void validarNoNulo(ProinfoResponseValidaLugarPrestacion proinfo) {
		if (proinfo == null) {
			throw new ProcesarRequerimientoExcepcion(ERROR_VALIDAR_MENSAJE);
		}
	}
}
