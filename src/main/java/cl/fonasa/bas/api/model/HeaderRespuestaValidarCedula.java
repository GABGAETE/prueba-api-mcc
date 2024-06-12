package cl.fonasa.bas.api.model;

public class HeaderRespuestaValidarCedula {

	private String transaccionID;
	private String estadoID;
	private String estadoMSG;
	private String fechaHora;

	public String getTransaccionID() {
		return transaccionID;
	}

	public void setTransaccionID(String transaccionID) {
		this.transaccionID = transaccionID;
	}

	public String getEstadoID() {
		return estadoID;
	}

	public void setEstadoID(String estadoID) {
		this.estadoID = estadoID;
	}

	public String getEstadoMSG() {
		return estadoMSG;
	}

	public void setEstadoMSG(String estadoMSG) {
		this.estadoMSG = estadoMSG;
	}

	public String getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(String fechaHora) {
		this.fechaHora = fechaHora;
	}

}
