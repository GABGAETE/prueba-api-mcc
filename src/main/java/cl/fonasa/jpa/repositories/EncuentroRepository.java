/*package cl.fonasa.jpa.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.EncuentroEntity;

@Repository
public interface EncuentroRepository extends CrudRepository<EncuentroEntity, String> {}

*/

package cl.fonasa.jpa.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.EncuentroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
//public interface EncuentroRepository extends CrudRepository<EncuentroEntity, String> {
public interface EncuentroRepository extends JpaRepository<EncuentroEntity, String> {
	
	@Query(
		    value = "SELECT * FROM tb_encuentro_medico WHERE prestador = :prestador AND TRUNC(creacion) = TO_DATE(:fecha, 'DD-MM-YYYY')",
		    countQuery = "SELECT COUNT(*) FROM tb_encuentro_medico WHERE prestador = :prestador AND TRUNC(creacion) = TO_DATE(:fecha, 'DD-MM-YYYY')",
		    nativeQuery = true
		)
		Page<EncuentroEntity> buscarPorPrestadorYFecha(
		    @Param("prestador") String prestador,
		    @Param("fecha") String fecha,
		    Pageable pageable
		);	
	

}