package cl.fonasa.bas.api.model;

public class ProinfoResponseValidaLugarPrestacion {

	private int codResultado;
	private String glosaResultado;
	private String inscrita;
	
	

	public int getCodResultado() {
		return codResultado;
	}

	public void setCodResultado(int codResultado) {
		this.codResultado = codResultado;
	}

	public String getGlosaResultado() {
		return glosaResultado;
	}

	public void setGlosaResultado(String glosaResultado) {
		this.glosaResultado = glosaResultado;
	}

	public String getInscrita() {
		return inscrita;
	}

	public void setInscrita(String inscrita) {
		this.inscrita = inscrita;
	}

	@Override
	public String toString() {
		return "ProinfoValidaLugarPrestacion [codResultado=" + codResultado + ", glosaResultado="
				+ glosaResultado + ", inscrita=" + inscrita + "]";
	}

}
