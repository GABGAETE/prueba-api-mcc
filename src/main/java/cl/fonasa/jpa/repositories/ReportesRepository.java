package cl.fonasa.jpa.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import cl.fonasa.jpa.entities.EncuentroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
//public interface EncuentroRepository extends CrudRepository<EncuentroEntity, String> {
public interface ReportesRepository extends JpaRepository<EncuentroEntity, String> {
	
    @Query(
        value = "SELECT " +
                "cr.rut_prestador AS rut_operador, " +
                "cr.nombre AS nombre_operador, " +
                "em.prestador, " +
                "pr.nombre, " +
                "to_char(co.creacion,'mm/yyyy') AS mes_emision, " +
                "count(*) AS cantidad, " +
                "sum(mto_total) AS monto_total, " +
                "sum(mto_bonificado) AS monto_bonificado, " +
                "sum(mto_copago) AS monto_copago " +
            "FROM tb_encuentro_medico em, tb_credencial_cliente cr, tb_prestador pr, tb_copagos co " +
            "WHERE credencial_utilizada IS NOT NULL " +
            "AND em.credencial_utilizada = cr.rut_entidad " +
            "AND trim(em.prestador) = trim(pr.rut || '-' || pr.dv) " +
            "AND co.encuentro = em.identificador " +
            "AND em.estado = :estado " +
            "AND cr.rut_prestador = :rutOperador " +
            "AND em.prestador = :rutPrestador " +
            "AND co.creacion >= to_date(:fechaInicio, 'dd/mm/yyyy') " +
            "AND co.creacion < add_months(to_date(:fechaFin, 'dd/mm/yyyy'), 1) " +
            "GROUP BY cr.rut_prestador, cr.nombre, em.prestador, pr.nombre, to_char(co.creacion, 'mm/yyyy')",
        nativeQuery = true
    )
    List<Object[]> reporteOperadorPrestador(
        @Param("rutOperador") String rutOperador,
        @Param("rutPrestador") String rutPrestador,
        @Param("fechaInicio") String fechaInicio,
        @Param("fechaFin") String fechaFin,
        @Param("estado") String estado
    );
	
	@Query(
        value = "SELECT " +
                "em.prestador AS rut_prestador, " +
                "pr.nombre AS nombre_prestador, " +
                "em.estado, " +
                "em.identificador AS id_encuentro, " +
                "(SELECT to_char(r.creacion,'dd-mm-yyyy') FROM tb_bitacora_encuentro r WHERE r.encuentro= em.identificador AND r.glosa='INICIO_ENCUENTRO' AND rownum=1) AS Fecha_Inicio_Encuentro, " +
                "em.folio_bono AS folio, " +
                "dt.codigo_prestacion AS cod_prestacion, " +
                "dt.glosa AS nombre_prestacion, " +
                "(SELECT to_char(r.creacion,'dd-mm-yyyy') FROM tb_bitacora_encuentro r WHERE r.encuentro= em.identificador AND r.glosa='COPAGO_RECEPCIONADO' AND rownum=1) AS Fecha_emision, " +
                "(SELECT to_char(r.creacion,'dd-mm-yyyy') FROM tb_bitacora_encuentro r WHERE r.encuentro= em.identificador AND r.glosa='COPAGO_RECEPCIONADO' AND rownum=1) AS Fecha_pago, " +
                "(SELECT to_char(r.creacion,'dd-mm-yyyy') FROM tb_bitacora_encuentro r WHERE r.encuentro= em.identificador AND r.glosa='CONFIRMA_ATENCION' AND rownum=1) AS fecha_atencion, " +
                "(SELECT to_char(r.creacion,'dd-mm-yyyy') FROM tb_bitacora_encuentro r WHERE r.encuentro= em.identificador AND r.glosa='ANULADO' AND rownum=1) AS fecha_anulacion, " +
                "(SELECT to_char(r.creacion,'dd-mm-yyyy') FROM tb_bitacora_encuentro r WHERE r.encuentro= em.identificador AND r.glosa='DEVUELTO' AND rownum=1) AS fecha_devolucion, " +
                "em.mto_total, " +
                "em.mto_bonificado, " +
                "em.mto_copago, " +
                "em.beneficiario, " +
                "cr.rut_prestador AS rut_operador, " +
                "cr.nombre AS nombre_operador " +
            "FROM tb_encuentro_medico em, tb_bas_detalle dt, tb_credencial_cliente cr, tb_prestador pr, tb_copagos co " +
            "WHERE credencial_utilizada IS NOT NULL " +
            "AND em.credencial_utilizada = cr.rut_entidad " +
            "AND trim(em.prestador) = trim(pr.rut || '-' || pr.dv) " +
            "AND co.encuentro = em.identificador " +
            "AND dt.id_encuentro = em.identificador " +
            "AND em.estado = :estado " +
            "AND cr.rut_prestador = :rutOperador " +
            "AND em.prestador = :rutPrestador " +
            "AND co.creacion >= to_date(:fechaInicio, 'dd/mm/yyyy') " +
            "AND co.creacion < add_months(to_date(:fechaFin, 'dd/mm/yyyy'), 1)",
        nativeQuery = true
    )
    List<Object[]> reporteDetalleEncuentro(
        @Param("estado") String estado,
        @Param("rutOperador") String rutOperador,
        @Param("rutPrestador") String rutPrestador,
        @Param("fechaInicio") String fechaInicio,
        @Param("fechaFin") String fechaFin
    );
	
	// QUERY 3: Reporte Nómina Operadores Por Estado
	@Query(
        value = "SELECT " +
                "cr.rut_prestador AS rut_operador, " +
                "cr.nombre AS nombre_operador, " +
                "cr.estado AS estado_operador, " +
                "decode(cr.estado,'BLOQUEADO',cr.updated,'') AS fecha_bloqueo, " +
                "decode(cr.estado,'ACTIVO',cr.updated,'') AS fecha_autorizado " +
            "FROM tb_encuentro_medico em, tb_credencial_cliente cr " +
            "WHERE credencial_utilizada IS NOT NULL " +
            "AND em.credencial_utilizada = cr.rut_entidad " +
            "AND cr.rut_prestador = :rutOperador " +
            "AND to_char(decode(cr.estado,'ACTIVO',cr.updated,''), 'dd/mm/yyyy') >= to_date(:fechaInicio, 'dd/mm/yyyy') " +
            "AND to_char(decode(cr.estado,'ACTIVO',cr.updated,''), 'dd/mm/yyyy') < add_months(to_date(:fechaFin, 'dd/mm/yyyy'), 1)",
        nativeQuery = true
    )
    List<Object[]> reporteNominaOperadoresPorEstado(
        @Param("rutOperador") String rutOperador,
        @Param("fechaInicio") String fechaInicio,
        @Param("fechaFin") String fechaFin
    );

    // QUERY 4: Reporte Nómina Prestadores Por Estado
    @Query(
        value = "SELECT DISTINCT " +
                "em.prestador AS rut_prestador, " +
                "pr.nombre AS nombre_prestador, " +
                "cr.estado AS estado_operador, " +
                "decode(cr.estado,'BLOQUEADO',cr.updated,'') AS fecha_bloqueo, " +
                "decode(cr.estado,'ACTIVO',cr.updated,'') AS fecha_autorizado " +
            "FROM tb_encuentro_medico em, tb_credencial_cliente cr, tb_prestador pr " +
            "WHERE credencial_utilizada IS NOT NULL " +
            "AND em.credencial_utilizada = cr.rut_entidad " +
            "AND trim(em.prestador) = trim(pr.rut || '-' || pr.dv) " +
            "AND cr.rut_prestador = :rutOperador " +
            //"AND em.prestador = :rutPrestador " +
            "AND (:rutPrestador IS NULL OR em.prestador = :rutPrestador) " +
            "AND cr.estado = :estado " +
            "AND to_char(decode(cr.estado,'ACTIVO',cr.updated,''), 'dd/mm/yyyy') >= to_date(:fechaInicio, 'dd/mm/yyyy') " +
            "AND to_char(decode(cr.estado,'ACTIVO',cr.updated,''), 'dd/mm/yyyy') < add_months(to_date(:fechaFin, 'dd/mm/yyyy'), 1)",
        nativeQuery = true
    )
    List<Object[]> reporteNominaPrestadoresPorEstado(
        @Param("rutOperador") String rutOperador,
        @Param("rutPrestador") String rutPrestador,
        @Param("estado") String estado,
        @Param("fechaInicio") String fechaInicio,
        @Param("fechaFin") String fechaFin
    );

    // QUERY 5: Reporte Nómina Operadores/Prestadores Por Estado
    @Query(
        value = "SELECT DISTINCT " +
                "cr.rut_prestador AS rut_operador, " +
                "cr.nombre AS nombre_operador, " +
                "cr.estado AS estado_operador, " +
                "decode(cr.estado,'BLOQUEADO',cr.updated,'') AS fecha_bloqueo, " +
                "decode(cr.estado,'ACTIVO',cr.updated,'') AS fecha_autorizado, " +
                "em.prestador AS rut_prestador, " +
                "pr.nombre AS nombre_prestador " +
            "FROM tb_encuentro_medico em, tb_credencial_cliente cr, tb_prestador pr " +
            "WHERE credencial_utilizada IS NOT NULL " +
            "AND em.credencial_utilizada = cr.rut_entidad " +
            "AND trim(em.prestador) = trim(pr.rut || '-' || pr.dv) " +
            "AND cr.rut_prestador = :rutOperador " +
            //"AND em.prestador = :rutPrestador " +
            "AND (:rutPrestador IS NULL OR em.prestador = :rutPrestador) " +
            "AND cr.estado = :estado " +
            "AND to_char(decode(cr.estado,'ACTIVO',cr.updated,''), 'dd/mm/yyyy') >= to_date(:fechaInicio, 'dd/mm/yyyy') " +
            "AND to_char(decode(cr.estado,'ACTIVO',cr.updated,''), 'dd/mm/yyyy') < add_months(to_date(:fechaFin, 'dd/mm/yyyy'), 1)",
        nativeQuery = true
    )
    List<Object[]> reporteNominaOperadoresPrestadoresPorEstado(
        @Param("rutOperador") String rutOperador,
        @Param("rutPrestador") String rutPrestador,
        @Param("estado") String estado,
        @Param("fechaInicio") String fechaInicio,
        @Param("fechaFin") String fechaFin
    );

    // QUERY 6: Reporte Nómina Operadores Por Estado (con count)
    @Query(
        value = "SELECT " +
                "cr.rut_prestador AS rut_operador, " +
                "cr.nombre AS nombre_operador, " +
                "cr.estado AS estado_operador, " +
                "count(distinct em.prestador) AS cantidad_prestadores " +
            "FROM tb_encuentro_medico em, tb_credencial_cliente cr " +
            "WHERE credencial_utilizada IS NOT NULL " +
            "AND em.credencial_utilizada = cr.rut_entidad " +
            "AND cr.rut_prestador IS NOT NULL " +
            "AND cr.estado = :estado " +
            //"AND cr.rut_prestador = :rutOperador " +

            "AND (:rutOperador IS NULL OR cr.rut_prestador = :rutOperador) " +

            "AND to_char(decode(cr.estado,'ACTIVO',cr.updated,''), 'dd/mm/yyyy') >= to_date(:fechaInicio, 'dd/mm/yyyy') " +
            "AND to_char(decode(cr.estado,'ACTIVO',cr.updated,''), 'dd/mm/yyyy') < add_months(to_date(:fechaFin, 'dd/mm/yyyy'), 1) " +
            "GROUP BY cr.rut_prestador, cr.nombre, cr.estado",
        nativeQuery = true
    )
    List<Object[]> reporteNominaOperadoresPorEstadoCount(
        @Param("rutOperador") String rutOperador,
        @Param("estado") String estado,
        @Param("fechaInicio") String fechaInicio,
        @Param("fechaFin") String fechaFin
    );
}
