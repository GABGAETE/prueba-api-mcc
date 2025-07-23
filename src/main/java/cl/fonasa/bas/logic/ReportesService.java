package cl.fonasa.bas.logic;

import cl.fonasa.jpa.repositories.ReportesRepository;
import cl.fonasa.jpa.dto.ReporteFiltroDTO;
import cl.fonasa.jpa.dto.ReporteDetalleFiltroDTO;
import cl.fonasa.jpa.dto.OperadoresPorEstadoFiltroDTO;
import cl.fonasa.jpa.dto.PrestadoresPorEstadoFiltroDTO;
import cl.fonasa.jpa.dto.OperadoresPrestadoresPorEstadoFiltroDTO;
import cl.fonasa.jpa.dto.OperadoresPorEstadoCountFiltroDTO;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ReportesService {

    @Autowired
    private ReportesRepository reportesRepository;

    public byte[] generarReporteExcel(ReporteFiltroDTO filtro) throws Exception {
        List<Object[]> resultados = reportesRepository.reporteOperadorPrestador(
                filtro.getRutOperador(),
                filtro.getRutPrestador(),
                filtro.getFechaInicio(),
                filtro.getFechaFin(),
                filtro.getEstado()
        );

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Reporte");
            int rowIdx = 0;

            // Encabezados
            Row header = sheet.createRow(rowIdx++);
            String[] headers = {"rut_operador", "nombre_operador", "prestador", "nombre", "mes_emision", "cantidad", "monto_total", "monto_bonificado", "monto_copago"};
            for (int i = 0; i < headers.length; i++) {
                header.createCell(i).setCellValue(headers[i]);
            }

            // Datos
            for (Object[] fila : resultados) {
                Row row = sheet.createRow(rowIdx++);
                for (int i = 0; i < fila.length; i++) {
                    if (fila[i] != null) {
                        row.createCell(i).setCellValue(fila[i].toString());
                    }
                }
            }

            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            workbook.write(bos);
            return bos.toByteArray();
        }
    }

    public List<Object[]> obtenerReporte(ReporteFiltroDTO filtro) {
        List<Object[]> resultados = reportesRepository.reporteOperadorPrestador(
            filtro.getRutOperador(),
            filtro.getRutPrestador(),
            filtro.getFechaInicio(),
            filtro.getFechaFin(),
            filtro.getEstado()
        );

        // Imprimir cada registro en consola
        System.out.println("Resultados de la query:");
        for (Object[] fila : resultados) {
            System.out.println("Fila: ");
            System.out.println(java.util.Arrays.toString(fila));
        }

        return resultados;
    }    

    public byte[] generarDetalleEncuentroExcel(ReporteDetalleFiltroDTO filtro) throws Exception {
        List<Object[]> resultados = reportesRepository.reporteDetalleEncuentro(
            filtro.getEstado(),
            filtro.getRutOperador(),
            filtro.getRutPrestador(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("DetalleEncuentro");
            int rowIdx = 0;

            // Encabezados (ajusta según los campos de tu query)
            String[] headers = {
                "rut_prestador", "nombre_prestador", "estado", "id_encuentro", "Fecha_Inicio_Encuentro",
                "folio", "cod_prestacion", "nombre_prestacion", "Fecha_emision", "Fecha_pago",
                "fecha_atencion", "fecha_anulacion", "fecha_devolucion", "mto_total", "mto_bonificado",
                "mto_copago", "beneficiario", "rut_operador", "nombre_operador"
            };
            Row header = sheet.createRow(rowIdx++);
            for (int i = 0; i < headers.length; i++) {
                header.createCell(i).setCellValue(headers[i]);
            }

            // Datos
            for (Object[] fila : resultados) {
                Row row = sheet.createRow(rowIdx++);
                for (int i = 0; i < fila.length; i++) {
                    if (fila[i] != null) {
                        row.createCell(i).setCellValue(fila[i].toString());
                    }
                }
            }

            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            workbook.write(bos);
            return bos.toByteArray();
        }
    }

    public List<Object[]> obtenerDetalleEncuentro(ReporteDetalleFiltroDTO filtro) {
        List<Object[]> resultados = reportesRepository.reporteDetalleEncuentro(
            filtro.getEstado(),
            filtro.getRutOperador(),
            filtro.getRutPrestador(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );

        // Imprimir cada registro en consola
        System.out.println("Resultados de la query detalle encuentro:");
        for (Object[] fila : resultados) {
            System.out.println(java.util.Arrays.toString(fila));
        }

        return resultados;
    }

    public List<Object[]> obtenerOperadoresPorEstado(OperadoresPorEstadoFiltroDTO filtro) {
        List<Object[]> resultados = reportesRepository.reporteNominaOperadoresPorEstado(
            filtro.getRutOperador(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );
        System.out.println("Resultados de la query Operadores Por Estado:");
        for (Object[] fila : resultados) {
            System.out.println(java.util.Arrays.toString(fila));
        }
        return resultados;
    }

    public byte[] generarOperadoresPorEstadoExcel(OperadoresPorEstadoFiltroDTO filtro) throws Exception {
        List<Object[]> resultados = reportesRepository.reporteNominaOperadoresPorEstado(
            filtro.getRutOperador(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("OperadoresPorEstado");
            int rowIdx = 0;
            String[] headers = {"rut_operador", "nombre_operador", "estado_operador", "fecha_bloqueo", "fecha_autorizado"};
            Row header = sheet.createRow(rowIdx++);
            for (int i = 0; i < headers.length; i++) {
                header.createCell(i).setCellValue(headers[i]);
            }
            for (Object[] fila : resultados) {
                Row row = sheet.createRow(rowIdx++);
                for (int i = 0; i < fila.length; i++) {
                    if (fila[i] != null) {
                        row.createCell(i).setCellValue(fila[i].toString());
                    }
                }
            }
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            workbook.write(bos);
            return bos.toByteArray();
        }
    }

    public List<Object[]> obtenerPrestadoresPorEstado(PrestadoresPorEstadoFiltroDTO filtro) {
        System.out.println("rutOperador: " + filtro.getRutOperador());
        System.out.println("rutPrestador: " + filtro.getRutPrestador());
        System.out.println("estado: " + filtro.getEstado());
        System.out.println("fechaInicio: " + filtro.getFechaInicio());
        System.out.println("fechaFin: " + filtro.getFechaFin()); 
        List<Object[]> resultados = reportesRepository.reporteNominaPrestadoresPorEstado(
            filtro.getRutOperador(),
            filtro.getRutPrestador(),
            filtro.getEstado(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );
        System.out.println("Resultados de la query Prestadores Por Estado:");
        for (Object[] fila : resultados) {
            System.out.println("entrando al for");
            System.out.println(java.util.Arrays.toString(fila));
        }
        return resultados;
    }

    public byte[] generarPrestadoresPorEstadoExcel(PrestadoresPorEstadoFiltroDTO filtro) throws Exception { 
        List<Object[]> resultados = reportesRepository.reporteNominaPrestadoresPorEstado(
            filtro.getRutOperador(),
            filtro.getRutPrestador(),
            filtro.getEstado(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("PrestadoresPorEstado");
            int rowIdx = 0;
            String[] headers = {"rut_prestador", "nombre_prestador", "estado_operador", "fecha_bloqueo", "fecha_autorizado"};
            Row header = sheet.createRow(rowIdx++);
            for (int i = 0; i < headers.length; i++) {
                header.createCell(i).setCellValue(headers[i]);
            }
            for (Object[] fila : resultados) {
                Row row = sheet.createRow(rowIdx++);
                for (int i = 0; i < fila.length; i++) {
                    if (fila[i] != null) {
                        row.createCell(i).setCellValue(fila[i].toString());
                    }
                }
            }
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            workbook.write(bos);
            return bos.toByteArray();
        }
    }

    public List<Object[]> obtenerOperadoresPrestadoresPorEstado(OperadoresPrestadoresPorEstadoFiltroDTO filtro) {
  
        List<Object[]> resultados = reportesRepository.reporteNominaOperadoresPrestadoresPorEstado(
            filtro.getRutOperador(),
            filtro.getRutPrestador(),
            filtro.getEstado(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );
        System.out.println("Resultados de la query Operadores/Prestadores Por Estado:");
        for (Object[] fila : resultados) {            
            System.out.println(java.util.Arrays.toString(fila));
        }
        return resultados;
    }

    public byte[] generarOperadoresPrestadoresPorEstadoExcel(OperadoresPrestadoresPorEstadoFiltroDTO filtro) throws Exception {
        List<Object[]> resultados = reportesRepository.reporteNominaOperadoresPrestadoresPorEstado(
            filtro.getRutOperador(),
            filtro.getRutPrestador(),
            filtro.getEstado(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("OperadoresPrestadoresPorEstado");
            int rowIdx = 0;
            String[] headers = {"rut_operador", "nombre_operador", "estado_operador", "fecha_bloqueo", "fecha_autorizado", "rut_prestador", "nombre_prestador"};
            Row header = sheet.createRow(rowIdx++);
            for (int i = 0; i < headers.length; i++) {
                header.createCell(i).setCellValue(headers[i]);
            }
            for (Object[] fila : resultados) {
                Row row = sheet.createRow(rowIdx++);
                for (int i = 0; i < fila.length; i++) {
                    if (fila[i] != null) {
                        row.createCell(i).setCellValue(fila[i].toString());
                    }
                }
            }
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            workbook.write(bos);
            return bos.toByteArray();
        }
    }

    public List<Object[]> obtenerOperadoresPorEstadoCount(OperadoresPorEstadoCountFiltroDTO filtro) {
        List<Object[]> resultados = reportesRepository.reporteNominaOperadoresPorEstadoCount(
            filtro.getRutOperador(),
            filtro.getEstado(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );
        System.out.println("Resultados de la query Operadores Por Estado (Count):");
        for (Object[] fila : resultados) {
            System.out.println(java.util.Arrays.toString(fila));
        }
        return resultados;
    }

    public byte[] generarOperadoresPorEstadoCountExcel(OperadoresPorEstadoCountFiltroDTO filtro) throws Exception {
        List<Object[]> resultados = reportesRepository.reporteNominaOperadoresPorEstadoCount(
            filtro.getRutOperador(),
            filtro.getEstado(),
            filtro.getFechaInicio(),
            filtro.getFechaFin()
        );
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("OperadoresPorEstadoCount");
            int rowIdx = 0;
            String[] headers = {"rut_operador", "nombre_operador", "estado_operador", "cantidad_prestadores"};
            Row header = sheet.createRow(rowIdx++);
            for (int i = 0; i < headers.length; i++) {
                header.createCell(i).setCellValue(headers[i]);
            }
            for (Object[] fila : resultados) {
                Row row = sheet.createRow(rowIdx++);
                for (int i = 0; i < fila.length; i++) {
                    if (fila[i] != null) {
                        row.createCell(i).setCellValue(fila[i].toString());
                    }
                }
            }
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            workbook.write(bos);
            return bos.toByteArray();
        }
    }
}
