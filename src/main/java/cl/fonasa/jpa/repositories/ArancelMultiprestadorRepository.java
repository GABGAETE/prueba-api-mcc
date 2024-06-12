package cl.fonasa.jpa.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.ArancelMultiprestadorEntity;


@Repository
public interface ArancelMultiprestadorRepository extends CrudRepository<ArancelMultiprestadorEntity, String> {

	

}
