package cl.fonasa.jpa.dto;

public class EstadoFolioEncuentroDTO {
    private String estado;
    private String folio;

    public EstadoFolioEncuentroDTO() {}

    public EstadoFolioEncuentroDTO(String estado, String folio) {
        this.estado = estado;
        this.folio = folio;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }
}