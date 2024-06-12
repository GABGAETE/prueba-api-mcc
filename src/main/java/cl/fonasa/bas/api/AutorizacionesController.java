package cl.fonasa.bas.api;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import cl.fonasa.jpa.entities.ArancelVigenteEntity;
import cl.fonasa.jpa.entities.AutorizacionEntity;
import cl.fonasa.jpa.repositories.ArancelVigenteRepository;
import cl.fonasa.jpa.repositories.AutorizacionRepository;

@RestController
@RequestMapping(value = { "/public/autorizaciones" }, produces = { "application/json" })
public class AutorizacionesController {

	@Autowired
	AutorizacionRepository autorizacionRepository;

	// @Autowired
	// ArancelVigenteRepository arancelRepo;

	// @RequestMapping(value = "/buscar/codigo/{prestacion}", method = RequestMethod.GET)
	// public ResponseEntity<ArancelVigenteEntity> buscaerPorCodigo(@PathVariable String prestacion) {
	// 	Optional<ArancelVigenteEntity> registroEncontrado = arancelRepo.findByCodigoPrestacion(prestacion);

	// 	if (registroEncontrado.isPresent()) {
	// 		return new ResponseEntity<>(registroEncontrado.get(), HttpStatus.OK);
	// 	} else {
	// 		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	// 	}
	// }

	// @GetMapping({ "/buscar/grupo/{grupo}" })
	// public ResponseEntity<List<ArancelVigenteEntity>> buscarPorGrupo(@PathVariable String grupo) {
	// 	List<ArancelVigenteEntity> registroEncontrado = arancelRepo.findByGrupo(grupo);

	// 	if (!registroEncontrado.isEmpty()) {
	// 		return new ResponseEntity<>(registroEncontrado, HttpStatus.OK);
	// 	} else {
	// 		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	// 	}
	// }

	@DeleteMapping("/autorizaciones/{id}")
	void deleteEmployee(@PathVariable String id) {
		autorizacionRepository.deleteById(id);
	}

	@GetMapping({ "/autorizaciones" })
	public Iterable<AutorizacionEntity> getAutorizadas() {
		return autorizacionRepository.findAll();
	}

	@PostMapping({ "/autorizaciones" })
	public AutorizacionEntity buscarBeneficiarioFull(@RequestBody AutorizacionEntity request) {
		return autorizacionRepository.save(request);
	}

}
