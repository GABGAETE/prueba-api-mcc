package cl.fonasa.bas.api.model;

public class ValidarCedulaRequest extends SuperRequest{
	
	private String numeroDocumento;

	public String getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

}
