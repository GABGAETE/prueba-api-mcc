package cl.fonasa.bas.api.model;

import cl.fonasa.jpa.entities.ReversaEntity;

public class AccionBonoResponse extends SuperResponse {
	
	private ReversaEntity reversa;

	public ReversaEntity getReversa() {
		return reversa;
	}

	public void setReversa(ReversaEntity reversa) {
		this.reversa = reversa;
	}
	
}
