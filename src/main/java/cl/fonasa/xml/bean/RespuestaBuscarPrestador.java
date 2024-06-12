package cl.fonasa.xml.bean;

public class RespuestaBuscarPrestador {
	private String extEstConvenio;
	private String extNivel;
	private String extTipoPrestador;
	private String extCodEspecialidades;
	private String extCodProfesiones;
	private String extAnosAntiguedad;

	public String getExtEstConvenio() {
		return this.extEstConvenio;
	}

	public void setExtEstConvenio(String extEstConvenio) {
		this.extEstConvenio = extEstConvenio;
	}

	public String getExtNivel() {
		return this.extNivel;
	}

	public void setExtNivel(String extNivel) {
		this.extNivel = extNivel;
	}

	public String getExtTipoPrestador() {
		return this.extTipoPrestador;
	}

	public void setExtTipoPrestador(String extTipoPrestador) {
		this.extTipoPrestador = extTipoPrestador;
	}

	public String getExtCodEspecialidades() {
		return this.extCodEspecialidades;
	}

	public void setExtCodEspecialidades(String extCodEspecialidades) {
		this.extCodEspecialidades = extCodEspecialidades;
	}

	public String getExtCodProfesiones() {
		return this.extCodProfesiones;
	}

	public void setExtCodProfesiones(String extCodProfesiones) {
		this.extCodProfesiones = extCodProfesiones;
	}

	public String getExtAnosAntiguedad() {
		return this.extAnosAntiguedad;
	}

	public void setExtAnosAntiguedad(String extAnosAntiguedad) {
		this.extAnosAntiguedad = extAnosAntiguedad;
	}

	@Override
	public String toString() {
		return "RespuestaBuscarPrestador [extEstConvenio=" + extEstConvenio + ", extNivel=" + extNivel
				+ ", extTipoPrestador=" + extTipoPrestador + ", extCodEspecialidades=" + extCodEspecialidades
				+ ", extCodProfesiones=" + extCodProfesiones + ", extAnosAntiguedad=" + extAnosAntiguedad + "]";
	}
}
