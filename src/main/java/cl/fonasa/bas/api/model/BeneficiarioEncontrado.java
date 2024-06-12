package cl.fonasa.bas.api.model;

public class BeneficiarioEncontrado {
	private String run;
	private String nombres;
	private String apellidos;
	private String tramo;
	private String telefono;
	private String email;
	private String nombreSocial="-";
	private String generoNoRegistral="-";
	
	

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

	public String getNombreSocial() {
		return nombreSocial;
	}

	public void setNombreSocial(String nombreSocial) {
		this.nombreSocial = nombreSocial;
	}

	public String getGeneroNoRegistral() {
		return generoNoRegistral;
	}

	public void setGeneroNoRegistral(String generoNoRegistral) {
		this.generoNoRegistral = generoNoRegistral;
	}

	public String getRun() {
		return this.run;
	}

	public void setRun(String run) {
		this.run = run;
	}

	public String getNombres() {
		return this.nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return this.apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getTramo() {
		return this.tramo;
	}

	public void setTramo(String tramo) {
		this.tramo = tramo;
	}
}
