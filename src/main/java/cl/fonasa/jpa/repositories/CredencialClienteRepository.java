package cl.fonasa.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.CredencialClienteEntity;

@Repository
//public interface CredencialClienteRepository extends CrudRepository<CredencialClienteEntity, String> {
public interface CredencialClienteRepository extends JpaRepository<CredencialClienteEntity, String> {
	@Query(value="SELECT * FROM tb_credencial_cliente WHERE rut_entidad = ?1 and clave = ?2", nativeQuery = true)
	CredencialClienteEntity findByUsuarioPassword(String username, String password);

	@Query(value="SELECT * FROM tb_credencial_cliente WHERE rut_entidad = ?1", nativeQuery = true)
	CredencialClienteEntity findByRutEntidad(String rut);

}
