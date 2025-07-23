package cl.fonasa.jpa.dto;

public class OperadoresPorEstadoCountFiltroDTO {
    private String rutOperador;
    private String estado;
    private String fechaInicio;
    private String fechaFin;

    public OperadoresPorEstadoCountFiltroDTO() {
        // Constructor vacío requerido por algunos frameworks
    }

    public String getRutOperador() { return rutOperador; }
    public void setRutOperador(String rutOperador) { this.rutOperador = rutOperador; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }

    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }
}