package cl.fonasa.bas.api.model;

public class SuperRequest {
	private String idEncuentroMedico;
	private String runBeneficiario;
	private String rutPrestador;
	private String rutUsuarioAplicacion;
	private String codigoSucursal;
	private int tipoEncuentro;

	public String getIdEncuentroMedico() {
		/* 12 */ return this.idEncuentroMedico;
	}

	public void setIdEncuentroMedico(String idEncuentroMedico) {
		/* 16 */ this.idEncuentroMedico = idEncuentroMedico;
	}

	public String getRunBeneficiario() {
		/* 20 */ return this.runBeneficiario;
	}

	public void setRunBeneficiario(String runBeneficiario) {
		/* 24 */ this.runBeneficiario = runBeneficiario;
	}

	public String getRutPrestador() {
		/* 28 */ return this.rutPrestador;
	}

	public void setRutPrestador(String rutPrestador) {
		/* 32 */ this.rutPrestador = rutPrestador;
	}

	public String getRutUsuarioAplicacion() {
		/* 36 */ return this.rutUsuarioAplicacion;
	}

	public void setRutUsuarioAplicacion(String rutUsuarioAplicacion) {
		/* 40 */ this.rutUsuarioAplicacion = rutUsuarioAplicacion;
	}

	public String getCodigoSucursal() {
		/* 44 */ return this.codigoSucursal;
	}

	public void setCodigoSucursal(String codigoSucursal) {
		/* 48 */ this.codigoSucursal = codigoSucursal;
	}

	public int getTipoEncuentro() {
		return tipoEncuentro;
	}

	public void setTipoEncuentro(int tipoEncuentro) {
		this.tipoEncuentro = tipoEncuentro;
	}
}
