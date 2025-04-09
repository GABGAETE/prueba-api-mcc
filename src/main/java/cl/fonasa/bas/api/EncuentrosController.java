package cl.fonasa.bas.api;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cl.fonasa.bas.api.model.DetalleEncuentroResponse;
import cl.fonasa.jpa.entities.BitacoraEncuentroEntity;
import cl.fonasa.jpa.entities.CopagoEntity;
import cl.fonasa.jpa.entities.DetalleBasEntity;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.BitacoraEncuentroRepository;
import cl.fonasa.jpa.repositories.CopagoRepository;
import cl.fonasa.jpa.repositories.DetalleBasRepository;
import cl.fonasa.jpa.repositories.EncuentroRepository;

import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;
import java.util.Calendar;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;


/**
 * Metodos publicos para consulta de encuentros, uso interno y/o monitoreo
 * 
 * @author pedrodonte
 *
 */
@RestController
@RequestMapping(value = { "/public/encuentro" }, produces = { "application/json" })
public class EncuentrosController {

	@Autowired
	BitacoraEncuentroRepository bitacoraRepository;

	@Autowired
	CopagoRepository copagoRepository;

	@Autowired
	EncuentroRepository encuentroRepository;
	@Autowired
	DetalleBasRepository detalleBasRepository;

	@GetMapping({ "/detalle/{id}" })
	public ResponseEntity<DetalleEncuentroResponse> buscaerPorCodigo(@PathVariable String id) {
		DetalleEncuentroResponse response = new DetalleEncuentroResponse();
		Optional<EncuentroEntity> registroEncontrado = encuentroRepository.findById(id);

		if (registroEncontrado.isPresent()) {
			List<DetalleBasEntity> prestaciones = detalleBasRepository.findByIdEncuentroMedico(id);
			List<BitacoraEncuentroEntity> bitacora = bitacoraRepository.findByEncuentro(id);
			Optional<CopagoEntity> copago = copagoRepository.findByEncuentro(id);
			response.setEncuentro(registroEncontrado.get());
			response.setPrestaciones(prestaciones);
			response.setBitacora(bitacora);
			if (copago.isPresent()) {
				response.setCopago(copago.get());
			}

			return new ResponseEntity<>(response, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	/*
	@GetMapping("/buscar/{prestador}/{fecha}")
	public ResponseEntity<List<EncuentroEntity>> buscarPorPrestadorYFecha(
	        @PathVariable String prestador,
	        @PathVariable String fecha) {
	    
	    System.out.println("fechaYo->");
	    System.out.println(fecha);

	    List<EncuentroEntity> resultados = encuentroRepository.buscarPorPrestadorYFecha(prestador, fecha);

	    if (resultados.isEmpty()) {
	        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }

	    return new ResponseEntity<>(resultados, HttpStatus.OK);	
	}*/
	
	@GetMapping("/buscar/{rutPrestador}/{fechaCreacion}")
	public ResponseEntity<?> buscarPorPrestadorYFechaPaginado(
	        @PathVariable String rutPrestador,
	        @PathVariable String fechaCreacion,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size) {

	    try {
	        Pageable pageable = PageRequest.of(page, size);
	        Page<EncuentroEntity> resultados = encuentroRepository.buscarPorPrestadorYFecha(rutPrestador, fechaCreacion, pageable);

	        if (resultados.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        }

	        return ResponseEntity.ok(resultados);

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
	    }
	}	

}
