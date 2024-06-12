package cl.fonasa.bas.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BodyResquestValidarCedula {

	@JsonProperty("RUN")
	private String run;

	@JsonProperty("DV")
	private String dv;

	@JsonProperty("nroSerieCedula")
	private String nroSerieCedula;

	public String getRun() {
		return run;
	}

	public void setRun(String run) {
		this.run = run;
	}

	public String getDv() {
		return dv;
	}

	public void setDv(String dv) {
		this.dv = dv;
	}

	public String getNroSerieCedula() {
		return nroSerieCedula;
	}

	public void setNroSerieCedula(String nroSerieCedula) {
		this.nroSerieCedula = nroSerieCedula;
	}

}
