package cl.fonasa.jpa.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.AutorizacionEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;


@Repository
public interface AutorizacionRepository extends CrudRepository<AutorizacionEntity, String> {

	@Query("SELECT u FROM AutorizacionEntity u WHERE u.identificador = ?1 and u.tipo=?2")
	Optional<AutorizacionEntity> findByIdentificador(String identificador, String tipo);

	@Query("SELECT u FROM AutorizacionEntity u WHERE u.tipo=?1")
	List<AutorizacionEntity> findByTipo(String tipo);


}

/*
public interface AutorizacionRepository extends JpaRepository<AutorizacionEntity, String> {
    
    @Query("SELECT u FROM AutorizacionEntity u WHERE u.identificador = ?1 and u.tipo=?2")
    Optional<AutorizacionEntity> findByIdentificador(String identificador, String tipo);

    Page<AutorizacionEntity> findByTipo(String tipo, Pageable pageable);
}*/