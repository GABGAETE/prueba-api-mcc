package cl.fonasa.bas.api;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.fonasa.bas.logic.AutenticarService;
import cl.fonasa.bas.auth.LoginCredencialRequest;
import cl.fonasa.bas.auth.ResponseGenerico;
import cl.fonasa.jpa.entities.CredencialClienteEntity;
import cl.fonasa.jpa.repositories.CredencialClienteRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping({ "/recurso/credencial" })
public class CredencialesController {

	@Autowired
	private CredencialClienteRepository repositorio;

	@Autowired
	private AutenticarService autenticarService;
	
	/**
	 * Metodo GET que retorna todos los registros de credencial encontrados en la
	 * tabla
	 * 
	 * @return
	 */
	/*
	@GetMapping
	public List<CredencialClienteEntity> buscarTodosLoscredencials() {
		return (List<CredencialClienteEntity>) repositorio.findAll();
	}*/
	
	@GetMapping
	public Page<CredencialClienteEntity> buscarTodosLosCredenciales(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size) {
	    Pageable pageable = PageRequest.of(page, size);
	    return repositorio.findAll(pageable);
	}

	/**
	 * Metodo GET que retorna el registro segun el identificador de credencial
	 * 
	 * @param id
	 * @return
	 */
	@GetMapping(path = { "/{id}" })
	public ResponseEntity<CredencialClienteEntity> buscarPorCodigo(@PathVariable String id) {
		return repositorio.findById(id).map(registro -> ResponseEntity.ok().body(registro))
				.orElse(ResponseEntity.notFound().build());
	}

	/**
	 * Metodo POST que permite crear un credencial
	 * 
	 * @param credencial
	 * @return
	 */
	@PostMapping
	public CredencialClienteEntity crearCredencial(@RequestBody CredencialClienteEntity credencial) {
		credencial.setFechaInsert(new Date());
		return repositorio.save(credencial);
	}

	@PostMapping(value = "/crear-oauth")
	public ResponseEntity<CredencialClienteEntity> crearCredencialOAuth(@RequestBody CredencialClienteEntity credencial) {
		if (credencial.getRutEntidad() == null || credencial.getRutEntidad().isEmpty()) {
			// raise http bad request
			return ResponseEntity.badRequest().build();
		}

		if (repositorio.findByRutEntidad(credencial.getRutEntidad()) != null) {
			// raise http conflict
			return ResponseEntity.status(409).build();
		}
		String rutOperador = credencial.getRutEntidad().toUpperCase();
		String clientID = rutOperador + "_" + generateHashToken(10);
		clientID = clientID.replace("-", "");
		credencial.setRutEntidad(rutOperador);
		credencial.setFechaInsert(new Date());
		credencial.setClientId(clientID);
		credencial.setClientSecret(generateHashToken(10));
		credencial.setClave(generateHashToken(10));
		credencial.setTipo("OAUTH2");
		credencial.setEstado("ACTIVO");
		credencial.setScope("VALIDAR EMITIR PAGAR");
		
		CredencialClienteEntity nuevo_registro = repositorio.save(credencial);
		return ResponseEntity.ok().body(nuevo_registro);
	}

	@PostMapping(value = "/login")
	public ResponseGenerico validarUsuarioPassword(@RequestBody LoginCredencialRequest credencial) {
		ResponseGenerico response = new ResponseGenerico();
		try {
			autenticarService.autenticarBasic(credencial.getUsername(),credencial.getPassword());
			response.setCodigo(0);
			response.setGlosa("OK");			
		} catch(AuthenticationCredentialsNotFoundException e){
			response.setCodigo(1);
			response.setGlosa("Credenciales Incorrectas");
		} catch (Exception e) {
			response.setCodigo(2);
			response.setGlosa(e.getLocalizedMessage());
		}
		return response;
	}

	/**
	 * Metodo PUT que permite actualizar un credencial
	 * 
	 * @param id
	 * @param credencial
	 * @return
	 */
	@PutMapping(value = "/{id}")
	public ResponseEntity<CredencialClienteEntity> actualizarcredencial(@RequestBody CredencialClienteEntity newData) {
		return repositorio.findById(newData.getClientId()).map(registro -> {
			registro.setClientSecret(newData.getClientSecret());
			registro.setClave(newData.getClave());
			registro.setNombre(newData.getNombre());
			registro.setRutEntidad(newData.getRutEntidad());
			registro.setEstado(newData.getEstado());
			registro.setTipo(newData.getTipo());
			registro.setScope(newData.getScope());
			registro.setFechaUpdate(new Date());
			CredencialClienteEntity registroActualizado = repositorio.save(registro);
			return ResponseEntity.ok().body(registroActualizado);
		}).orElse(ResponseEntity.notFound().build());
	}

	/**
	 * Metodo DELETE que permite eliminar un credencial
	 * 
	 * @param id
	 * @return
	 */
	@DeleteMapping(path = { "/{id}" })
	public ResponseEntity<?> eliminarCredencial(@PathVariable("id") String id) {
		return repositorio.findById(id).map(registro -> {
			repositorio.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}

	private String generateHashToken(int largo){
		String token = "";
		for(int i = 0; i < largo; i++){
			token += (char) (Math.random() * 26 + 65);
		}
		return token;
	}

	@GetMapping("/rutoperador/{rut}")
    public CredencialClienteEntity getByRut(@PathVariable String rut) {
        return repositorio.findByRutEntidad(rut);
    }

}
