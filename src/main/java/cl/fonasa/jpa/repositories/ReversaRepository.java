package cl.fonasa.jpa.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.ReversaEntity;

@Repository
public interface ReversaRepository extends CrudRepository<ReversaEntity, String> {}

