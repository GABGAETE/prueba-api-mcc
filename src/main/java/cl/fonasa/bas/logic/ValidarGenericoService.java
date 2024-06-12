package cl.fonasa.bas.logic;

import cl.fonasa.bas.api.model.SuperRequest;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.excepciones.RUNInvalidoException;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoExcepcion;

public interface ValidarGenericoService {
	void validarRequest(SuperRequest paramSuperRequest)
			throws ProcesarRequerimientoExcepcion, RegistroNoEncontradoExcepcion, RUNInvalidoException;
}
