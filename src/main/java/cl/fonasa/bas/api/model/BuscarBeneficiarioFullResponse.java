package cl.fonasa.bas.api.model;


import cl.fonasa.xml.bean.GetNombreSocial;

public class BuscarBeneficiarioFullResponse extends SuperResponse {


	// private WSCertifTrabResponse persona;

	// public WSCertifTrabResponse getPersona() {
	// 	return persona;
	// }

	// public void setPersona(WSCertifTrabResponse persona) {
	// 	this.persona = persona;
	// }

	private GetNombreSocial persona;

	public GetNombreSocial getPersona() {
		return persona;
	}

	public void setPersona(GetNombreSocial persona) {
		this.persona = persona;
	}


}
