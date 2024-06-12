package cl.fonasa.bas.api.model;


import cl.fonasa.xml.bean.WSCertifTrabResponse;

public class BuscarBeneficiarioFullResponse extends SuperResponse {


	private WSCertifTrabResponse persona;

	public WSCertifTrabResponse getPersona() {
		return persona;
	}

	public void setPersona(WSCertifTrabResponse persona) {
		this.persona = persona;
	}


}
