package cl.fonasa.jpa.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.ArancelVigenteEntity;

@Deprecated
@Repository
public interface ArancelVigenteRepository extends CrudRepository<ArancelVigenteEntity, String> {

	@Query("SELECT u FROM ArancelVigenteEntity u " + "WHERE u.codigo_prestacion = ?1 and u.correlativo='0000'")
	Optional<ArancelVigenteEntity> findByCodigoPrestacion(String codPrestacion);

	@Query("SELECT u FROM ArancelVigenteEntity u " + "WHERE u.grupo = ?1 and u.prestacion!='000'")
	List<ArancelVigenteEntity> findByGrupo(String grupo);

}
