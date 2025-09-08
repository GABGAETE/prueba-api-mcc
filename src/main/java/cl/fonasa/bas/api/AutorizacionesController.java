package cl.fonasa.bas.api;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cl.fonasa.jpa.entities.ArancelVigenteEntity;
import cl.fonasa.jpa.entities.AutorizacionEntity;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.ArancelVigenteRepository;
import cl.fonasa.jpa.repositories.AutorizacionRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;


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

	@GetMapping("/autorizaciones/{id}/{tipo}")
    public ResponseEntity<AutorizacionEntity> getByIdAndTipo(
            @PathVariable("id") String id,
            @PathVariable("tipo") String tipo) {

        return autorizacionRepository.findByIdentificador(id, tipo)
                .map(autorizacion -> new ResponseEntity<>(autorizacion, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

	@PostMapping({ "/autorizaciones" })
	public AutorizacionEntity buscarBeneficiarioFull(@RequestBody AutorizacionEntity request) {
		return autorizacionRepository.save(request);
	}

	@PutMapping("/autorizaciones/{id}")
	public ResponseEntity<AutorizacionEntity> updateAutorizacion(
			@PathVariable String id,
			@RequestBody AutorizacionEntity datosActualizados) {

		Optional<AutorizacionEntity> autorizacionOpt = autorizacionRepository.findById(id);

		if (!autorizacionOpt.isPresent()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		AutorizacionEntity autorizacion = autorizacionOpt.get();

		//autorizacion.setIdentificador(datosActualizados.getIdentificador());
		//autorizacion.setTipo(datosActualizados.getTipo());
		//autorizacion.setCreacion(datosActualizados.getCreacion());
		autorizacion.setGlosa(datosActualizados.getGlosa());


		autorizacionRepository.save(autorizacion);
		return new ResponseEntity<>(autorizacion, HttpStatus.OK);
	}
		
	@GetMapping("/autorizaciones/tipo/{tipo}")
	public ResponseEntity<List<AutorizacionEntity>> findByTipo(
	        @PathVariable String tipo) {

	    List<AutorizacionEntity> resultados = autorizacionRepository.findByTipo(tipo);

	    if (resultados.isEmpty()) {
	        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }

	    return new ResponseEntity<>(resultados, HttpStatus.OK);
	}
	
	/*
	@GetMapping("/autorizaciones/tipo/{tipo}")
	public ResponseEntity<Page<AutorizacionEntity>> findByTipo(
	        @PathVariable String tipo,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size) {

	    Pageable paging = PageRequest.of(page, size);
	    Page<AutorizacionEntity> resultados = autorizacionRepository.findByTipo(tipo, paging);

	    if (resultados.isEmpty()) {
	        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }

	    return new ResponseEntity<>(resultados, HttpStatus.OK);
	}*/

}
