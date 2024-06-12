package cl.fonasa.jpa.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.PrestacionesAutorizadasEntity;

@Deprecated
@Repository
public interface PrestacionesAutorizadasRepository extends CrudRepository<PrestacionesAutorizadasEntity, String> {

	@Query("SELECT u FROM PrestacionesAutorizadasEntity u WHERE u.rutPrestador = ?1 and u.codigoPrestacion = ?2 and u.canal = ?3")
	PrestacionesAutorizadasEntity buscarTupla(String prestador, String prestacion, String canal);

}
