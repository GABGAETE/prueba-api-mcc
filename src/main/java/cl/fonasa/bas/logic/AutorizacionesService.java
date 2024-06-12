package cl.fonasa.bas.logic;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.api.model.Prestacion;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.jpa.entities.AutorizacionEntity;
import cl.fonasa.jpa.repositories.AutorizacionRepository;

@Service
public class AutorizacionesService {
	private static final String EXCEPCION_VALIDAR_CONTACTO_BENEFICIARIO = "EXCEPCION_VALIDAR_CONTACTO_BENEFICIARIO";


	@Autowired
	AutorizacionRepository repository;
	
	
	private static final Logger log = LoggerFactory.getLogger(AutorizacionesService.class);


	public void validarAutorizacionPrestador(String rutPrestador, String encuentroID, String metodo)
			throws ProcesarRequerimientoExcepcion {
		Optional<AutorizacionEntity> autorizacion = repository.findByIdentificador(rutPrestador, "PRESTADOR");
		if (!autorizacion.isPresent())
			throw new ProcesarRequerimientoExcepcion("No autorizado, prestador:" + rutPrestador);
	}

	public void validarAutorizacionPrestacion(List<Prestacion> prestaciones, String encuentroID, String metodo)
			throws ProcesarRequerimientoExcepcion {
		for (Prestacion prestacion : prestaciones) {
			Optional<AutorizacionEntity> autorizacion = repository.findByIdentificador(prestacion.getCodigo(),
					"PRESTACION");
			if (!autorizacion.isPresent())
				throw new ProcesarRequerimientoExcepcion("No autorizado, prestacion:" + prestacion.getCodigo());
		}

	}

	public boolean tieneExcepcionValidarDatosContacto(String rutPrestador) {
		Optional<AutorizacionEntity> autorizacion = repository.findByIdentificador(rutPrestador,
				EXCEPCION_VALIDAR_CONTACTO_BENEFICIARIO);
		if (autorizacion.isPresent()) {
			log.debug(rutPrestador+"@@"+EXCEPCION_VALIDAR_CONTACTO_BENEFICIARIO);
			return true;
		}else {
			return false;
		}
	}
	
	public boolean operadorDebeValidarDatosContacto(String rutOperador) {
		Optional<AutorizacionEntity> autorizacion = repository.findByIdentificador(rutOperador,
				EXCEPCION_VALIDAR_CONTACTO_BENEFICIARIO);
		if (autorizacion.isPresent()) {
			log.debug(rutOperador+"@@"+EXCEPCION_VALIDAR_CONTACTO_BENEFICIARIO);
			return true;
		}else {
			return false;
		}
	}

}
