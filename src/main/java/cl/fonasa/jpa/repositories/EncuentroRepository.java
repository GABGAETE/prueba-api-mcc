package cl.fonasa.jpa.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.EncuentroEntity;

@Repository
public interface EncuentroRepository extends CrudRepository<EncuentroEntity, String> {}

