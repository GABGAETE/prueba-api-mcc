package cl.fonasa.bas;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class IndexController {
	


	@GetMapping("/")
	public ResponseEntity<String> hello() {

		return ResponseEntity.status(HttpStatus.OK).body("{\"message\":\"Hello\"}");
	}

}
