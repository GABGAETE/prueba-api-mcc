package cl.fonasa.bas.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = { "/api/xkey" }, produces = { "application/json" })
public class MetodosApiKeyController {

	@GetMapping({ "/test/{id}" })
	public ResponseEntity<String> buscaerPorCodigo(@PathVariable String id) {
			return new ResponseEntity<>("Hello", HttpStatus.OK);
	}

}
