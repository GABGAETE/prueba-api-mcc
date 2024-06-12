package cl.fonasa.bas.api.model;

public class ContactoResponse {
	
	private int estado;
	private String glosaEstado="";
	private String rut="";
	private String telefono="";
	private String email="";
	public int getEstado() {
		return estado;
	}
	public void setEstado(int estado) {
		this.estado = estado;
	}
	public String getGlosaEstado() {
		return glosaEstado;
	}
	public void setGlosaEstado(String glosaEstado) {
		this.glosaEstado = glosaEstado;
	}
	public String getRut() {
		return rut;
	}
	public void setRut(String rut) {
		this.rut = rut;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "ContactoResponse [estado=" + estado + ", glosaEstado=" + glosaEstado + ", rut=" + rut + ", telefono="
				+ telefono + ", email=" + email + "]";
	}

}
