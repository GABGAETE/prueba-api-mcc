package cl.fonasa.jpa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.BonoTelemedicinaEntity;

@Repository
public interface BonoTelemedicinaRepository extends CrudRepository<BonoTelemedicinaEntity, String> {

	@Query(value = "SELECT REGISTRO_ID,APLICACION_ID,FECHA_REGISTRO,FOLIO,RUT_PACIENTE,RUT_PRESTADOR,VERSION  "
			+ "FROM tb_teleme_bono  "
			+ "WHERE to_char(fecha_Registro,'yyyy-mm-dd') = ?1 and APLICACION_ID = ?2", nativeQuery = true)
	public List<BonoTelemedicinaEntity> buscarFechaRegistro(String fechaRegistro, String appID);

	@Query(value = "SELECT REGISTRO_ID,APLICACION_ID,FECHA_REGISTRO,FOLIO,RUT_PACIENTE,RUT_PRESTADOR,VERSION  "
			+ "FROM tb_teleme_bono  WHERE FOLIO = ?1", nativeQuery = true)
	public List<BonoTelemedicinaEntity> findByFolio(String folio);

}
