package cl.fonasa.bas;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import cl.fonasa.bas.api.model.SuperResponse;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;

@ControllerAdvice
public class FonasaExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(ProcesarRequerimientoExcepcion.class)
	public final ResponseEntity<SuperResponse> handleAllExceptions(Exception ex, WebRequest request) {
		SuperResponse exceptionResponse = new SuperResponse();		
		exceptionResponse.setEstadoGlosa(ex.getLocalizedMessage());
		return new ResponseEntity<>(exceptionResponse, HttpStatus.CONFLICT);
	}

}