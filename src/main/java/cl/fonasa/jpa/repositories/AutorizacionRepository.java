package cl.fonasa.jpa.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.AutorizacionEntity;

@Repository
public interface AutorizacionRepository extends CrudRepository<AutorizacionEntity, String> {

	@Query("SELECT u FROM AutorizacionEntity u WHERE u.identificador = ?1 and u.tipo=?2")
	Optional<AutorizacionEntity> findByIdentificador(String identificador, String tipo);

	@Query("SELECT u FROM AutorizacionEntity u WHERE u.tipo=?1")
	List<AutorizacionEntity> findByTipo(String tipo);


}
