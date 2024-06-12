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

import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;

import cl.fonasa.bas.api.model.LugaresAtencionResponse;
import cl.fonasa.bas.api.model.ProinfoResponseValidaLugarPrestacion;
import cl.fonasa.bas.api.model.SuperRequest;
import cl.fonasa.bas.api.model.ValorizacionRequest;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.util.Constantes;

@Service
public class BuscarSucursalesPrestadorService {

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	BitacoraService bitacoraService;

	@Value("${url.buscar.lugaratencion}")
	private String urlBuscarLugarAtencion;

	private static final Logger log = LoggerFactory.getLogger(cl.fonasa.bas.logic.BuscarSucursalesPrestadorService.class);


	public LugaresAtencionResponse buscar(String idEncuentro, String rutPrestador) 
		throws ProcesarRequerimientoExcepcion {
		LugaresAtencionResponse response = new LugaresAtencionResponse();
			try {

				HttpHeaders headers = new HttpHeaders();
				headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
				HttpEntity httpEntity = new HttpEntity(headers);

				Map<String, String> uriVariables = new HashMap<>();

				uriVariables.put("user", "fonaws01");
				uriVariables.put("pswd", "XQ9255xa");
				uriVariables.put("rut", rutPrestador);

				ResponseEntity<LugaresAtencionResponse> respuestaServicio = this.restTemplate.exchange(
						urlBuscarLugarAtencion, HttpMethod.GET, httpEntity, LugaresAtencionResponse.class,
						uriVariables);

				
				if (respuestaServicio.getBody().getCodResultado()!=0) {
					this.bitacoraService.crearRegistro(idEncuentro, 0, "Sucursales encontradas:"+ response.getGlosaResultado());
					throw new ProcesarRequerimientoExcepcion(response.toString());
				}
				response = respuestaServicio.getBody();

				this.bitacoraService.crearRegistro(idEncuentro, 0, "Sucursales encontradas:"+ response.getCantSucursales());


			} catch (ProcesarRequerimientoExcepcion e) {
				throw e;
			} catch (Exception e) {
				e.printStackTrace();
				this.bitacoraService.crearRegistro(idEncuentro,0, e.getLocalizedMessage());
				throw e;
			}
			return response;
	}
}
