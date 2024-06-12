package cl.fonasa.jpa.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.CopagoEntity;

import java.util.Optional;

@Repository
public interface CopagoRepository extends CrudRepository<CopagoEntity, String> {
	
	//@Query("SELECT u FROM CopagoEntity u WHERE u.encuentro = 1")
	Optional<CopagoEntity> findByEncuentro(String encuentro);
	
	void deleteByEncuentro(String encuentro);
	
}

