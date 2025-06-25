package cl.fonasa.jpa.dto;

public class ReporteFiltroDTO {
    private String rutOperador;
    private String rutPrestador;
    private String fechaInicio;
    private String fechaFin;
    private String estado;

    // Getters y setters
    public String getRutOperador() { return rutOperador; }
    public void setRutOperador(String rutOperador) { this.rutOperador = rutOperador; }
    public String getRutPrestador() { return rutPrestador; }
    public void setRutPrestador(String rutPrestador) { this.rutPrestador = rutPrestador; }
    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public String getFechaFin() { return fechaFin; }
    public void setFechaFin(String fechaFin) { this.fechaFin = fechaFin; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}