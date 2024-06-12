package cl.fonasa.bas.logic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.sonda.ClienteDatosPrestadorSOAP;
import cl.fonasa.xml.bean.RespuestaBuscarPrestador;

@Service
public class BuscarPrestadorService {
	@Autowired
	BitacoraService bitacoraService;
	

	@Autowired
	ClienteDatosPrestadorSOAP clienteDatosPrestadorSOAP;

	public void validarPrestador(String rutPrestador) throws ProcesarRequerimientoExcepcion {

		try {
			RespuestaBuscarPrestador prestador = clienteDatosPrestadorSOAP.datosPrestador(rutPrestador);

			if (prestador.getExtEstConvenio().equals("V")) {
				bitacoraService.crearRegistroLibre(rutPrestador, rutPrestador, rutPrestador);
				throw new ProcesarRequerimientoExcepcion("prestador sin convenio, RUT:" + rutPrestador);
			}
		} catch (Exception e) {
			throw new ProcesarRequerimientoExcepcion("prestador sin convenio (E), RUT:" + rutPrestador);
		}

	}

}
