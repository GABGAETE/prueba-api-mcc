package cl.fonasa.bas.api.model;

import java.util.List;

public class RegistraBonoTelemedicinaRequest {
	
	private String claveAcceso;
	private String aplicacionID;
	private String version;
	private String folio;
	private String rutEntidad;
	private String rutPrestador;
	private String rutPaciente;
	private List<PrestacionTelemedicina> prestaciones;
	
	//
	private String fechaRegistro;
	
	public String getAplicacionID() {
		return aplicacionID;
	}
	public void setAplicacionID(String aplicacionID) {
		this.aplicacionID = aplicacionID;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	public String getFolio() {
		return folio;
	}
	public void setFolio(String folio) {
		this.folio = folio;
	}
	public String getRutPrestador() {
		return rutPrestador;
	}
	public void setRutPrestador(String rutPrestador) {
		this.rutPrestador = rutPrestador;
	}
	
	public List<PrestacionTelemedicina> getPrestaciones() {
		return prestaciones;
	}
	public void setPrestaciones(List<PrestacionTelemedicina> prestaciones) {
		this.prestaciones = prestaciones;
	}
	public String getRutPaciente() {
		return rutPaciente;
	}
	public void setRutPaciente(String rutPaciente) {
		this.rutPaciente = rutPaciente;
	}
	public String getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(String fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public String getClaveAcceso() {
		return claveAcceso;
	}
	public void setClaveAcceso(String claveAcceso) {
		this.claveAcceso = claveAcceso;
	}
	public String getRutEntidad() {
		return rutEntidad;
	}
	public void setRutEntidad(String rutEntidad) {
		this.rutEntidad = rutEntidad;
	}

	

}
