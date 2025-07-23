package cl.fonasa.bas.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import cl.fonasa.bas.logic.BuscarSucursalesPrestadorService;
import cl.fonasa.bas.logic.GestionarCopagoServiceV3;
import cl.fonasa.bas.logic.IniciarEncuentroV2Service;
import cl.fonasa.bas.logic.ValorizaServiceV3;
import cl.fonasa.bas.logic.ReportesService;
import cl.fonasa.jpa.dto.ReporteFiltroDTO;
import cl.fonasa.jpa.dto.ReporteDetalleFiltroDTO;
import cl.fonasa.jpa.dto.OperadoresPorEstadoFiltroDTO;
import cl.fonasa.jpa.dto.PrestadoresPorEstadoFiltroDTO;
import cl.fonasa.jpa.dto.OperadoresPrestadoresPorEstadoFiltroDTO;
import cl.fonasa.jpa.dto.OperadoresPorEstadoCountFiltroDTO;
import java.util.List;


@RestController
@RequestMapping(value = { "/api/bas" }, produces = { "application/json" })
public class ReportesApiController {

	@Value("${url.copia.bas}")
	private String urlCopiaBono;

	@Autowired
	IniciarEncuentroV2Service iniciarV2EncuentroService;

	@Autowired
	GestionarCopagoServiceV3 copagoService;

	@Autowired
	BuscarSucursalesPrestadorService buscarSucursalesPrestadorService;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	ValorizaServiceV3 valorizaServiceV3;

	@Autowired
	private ReportesService reportesService;

    @PostMapping("/bonosOperador/resumen")
    public ResponseEntity<List<Object[]>> obtenerReporte(@RequestBody ReporteFiltroDTO filtro) {
        List<Object[]> resultado = reportesService.obtenerReporte(filtro);
        return ResponseEntity.ok(resultado);
    }
	@PostMapping("/bonosOperador/resumenExcel")
	public ResponseEntity<byte[]> generarReporteExcel(@RequestBody ReporteFiltroDTO filtro) throws Exception {
	    byte[] excel = reportesService.generarReporteExcel(filtro);
	    return ResponseEntity.ok()
	        .header("Content-Disposition", "attachment; filename=reporte.xlsx")
	        .header("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
	        .body(excel);
	}


    @PostMapping("/bonosOperador/detalle")
    public ResponseEntity<List<Object[]>> obtenerDetalleEncuentro(@RequestBody ReporteDetalleFiltroDTO filtro) {
        List<Object[]> resultado = reportesService.obtenerDetalleEncuentro(filtro);
        return ResponseEntity.ok(resultado);
    }
    @PostMapping("/bonosOperador/detalleExcel")
    public ResponseEntity<byte[]> generarDetalleEncuentroExcel(@RequestBody ReporteDetalleFiltroDTO filtro) throws Exception {
        byte[] excel = reportesService.generarDetalleEncuentroExcel(filtro);
        return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=detalle_encuentro.xlsx")
            .header("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
            .body(excel);
    }
    
    @PostMapping("/operadoresPorEstado")
    public ResponseEntity<List<Object[]>> obtenerOperadoresPorEstado(@RequestBody OperadoresPorEstadoFiltroDTO filtro) {
        List<Object[]> resultado = reportesService.obtenerOperadoresPorEstado(filtro);
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/operadoresPorEstadoExcel")
    public ResponseEntity<byte[]> generarOperadoresPorEstadoExcel(@RequestBody OperadoresPorEstadoFiltroDTO filtro) throws Exception {
        byte[] excel = reportesService.generarOperadoresPorEstadoExcel(filtro);
        return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=operadores_estado.xlsx")
            .header("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
            .body(excel);
    }

    @PostMapping("/prestadoresPorEstado")
    public ResponseEntity<List<Object[]>> obtenerPrestadoresPorEstado(@RequestBody PrestadoresPorEstadoFiltroDTO filtro) {
        List<Object[]> resultado = reportesService.obtenerPrestadoresPorEstado(filtro);
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/prestadoresPorEstadoExcel")
    public ResponseEntity<byte[]> generarPrestadoresPorEstadoExcel(@RequestBody PrestadoresPorEstadoFiltroDTO filtro) throws Exception {
        byte[] excel = reportesService.generarPrestadoresPorEstadoExcel(filtro);
        return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=prestadores_estado.xlsx")
            .header("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
            .body(excel);
    }

    @PostMapping("/operadoresPrestadoresPorEstado")
    public ResponseEntity<List<Object[]>> obtenerOperadoresPrestadoresPorEstado(@RequestBody OperadoresPrestadoresPorEstadoFiltroDTO filtro) {
        List<Object[]> resultado = reportesService.obtenerOperadoresPrestadoresPorEstado(filtro);
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/operadoresPrestadoresPorEstadoExcel")
    public ResponseEntity<byte[]> generarOperadoresPrestadoresPorEstadoExcel(@RequestBody OperadoresPrestadoresPorEstadoFiltroDTO filtro) throws Exception {
        byte[] excel = reportesService.generarOperadoresPrestadoresPorEstadoExcel(filtro);
        return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=operadores_prestadores_estado.xlsx")
            .header("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
            .body(excel);
    }

    @PostMapping("/operadoresPorEstadoCount")
    public ResponseEntity<List<Object[]>> obtenerOperadoresPorEstadoCount(@RequestBody OperadoresPorEstadoCountFiltroDTO filtro) {
        List<Object[]> resultado = reportesService.obtenerOperadoresPorEstadoCount(filtro);
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/operadoresPorEstadoCountExcel")
    public ResponseEntity<byte[]> generarOperadoresPorEstadoCountExcel(@RequestBody OperadoresPorEstadoCountFiltroDTO filtro) throws Exception {
        byte[] excel = reportesService.generarOperadoresPorEstadoCountExcel(filtro);
        return ResponseEntity.ok()
            .header("Content-Disposition", "attachment; filename=operadores_estado_count.xlsx")
            .header("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
            .body(excel);
    }

}

// Listado de todos los paths de la clase MetodosApiController.java
// Path: /api/bas/buscar-beneficiario
// Path: /api/bas/buscar-beneficiario-full
// Path: /api/bas/iniciar
// Path: /api/bas/valorizar
// Path: /api/bas/confirmar-pago
// Path: /api/bas/buscar-prestacion
// Path: /api/bas/anular-pago
// Path: /api/bas/devolver-bono
// Path: /api/bas/copia-bono
// Path: /api/bas/registro-atencion
// Path: /api/bas/validar-cedula
// Path: /api/bas/v2/iniciar
// Path: /api/bas/v2/valorizar
// Path: /api/bas/v2/confirmar-pago
// Path: /api/bas/prestador/sucursales
