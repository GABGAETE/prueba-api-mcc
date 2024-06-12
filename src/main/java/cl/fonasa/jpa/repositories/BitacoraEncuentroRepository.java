package cl.fonasa.jpa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.BitacoraEncuentroEntity;

@Repository
public interface BitacoraEncuentroRepository extends CrudRepository<BitacoraEncuentroEntity, String> {
	@Query("select r FROM BitacoraEncuentroEntity r WHERE r.encuentro = ?1 order by r.creacion DESC")
	public List<BitacoraEncuentroEntity> findByEncuentro(String encuentro);
}
