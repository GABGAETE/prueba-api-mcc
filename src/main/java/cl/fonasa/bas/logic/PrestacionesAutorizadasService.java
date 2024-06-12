package cl.fonasa.bas.logic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.jpa.entities.PrestacionesAutorizadasEntity;
import cl.fonasa.jpa.repositories.PrestacionesAutorizadasRepository;

@Deprecated
@Service
public class PrestacionesAutorizadasService {

	private static final Logger log = LoggerFactory.getLogger(PrestacionesAutorizadasService.class);

	@Deprecated
	public boolean validarPrestacion(String prestador, String prestacion, String canal) {

		return true;
	}

}
