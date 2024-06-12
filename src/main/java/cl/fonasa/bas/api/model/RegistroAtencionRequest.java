package cl.fonasa.bas.api.model;

public class RegistroAtencionRequest  extends SuperRequest{
	
	private String fechaHoraAtencion;//2020-09-25T01:30:23 

	public String getFechaHoraAtencion() {
		return fechaHoraAtencion;
	}

	public void setFechaHoraAtencion(String fechaHoraAtencion) {
		this.fechaHoraAtencion = fechaHoraAtencion;
	}



}
