package cl.fonasa.jpa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.DetalleBasEntity;


/**
 * @author Pedro Carrasco
 *
 */
@Repository
public interface DetalleBasRepository extends CrudRepository<DetalleBasEntity, String> {

	// @Query("DELETE FROM DetalleBasEntity u WHERE u.idEncuentro = ?1")
	public long deleteByIdEncuentro(String idEncuentro);

	@Query("select r FROM DetalleBasEntity r WHERE r.idEncuentro = ?1")
	public List<DetalleBasEntity> findByIdEncuentroMedico(String idEncuentro);
}
