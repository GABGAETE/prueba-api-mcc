package cl.fonasa.bas.logic;

import cl.fonasa.jpa.repositories.ReportesRepository;
import cl.fonasa.jpa.dto.ReporteFiltroDTO;
import cl.fonasa.jpa.dto.ReporteDetalleFiltroDTO;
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
}
