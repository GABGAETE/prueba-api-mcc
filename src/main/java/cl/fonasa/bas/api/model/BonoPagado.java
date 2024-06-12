package cl.fonasa.bas.api.model;

public class BonoPagado {
	private int folio;
	private String runCajero;
	private String emailBeneficiario;

	public int getFolio() {
		return this.folio;
	}

	public void setFolio(int folio) {
		this.folio = folio;
	}

	public String getRunCajero() {
		return this.runCajero;
	}

	public void setRunCajero(String runCajero) {
		this.runCajero = runCajero;
	}

	public String getEmailBeneficiario() {
		return this.emailBeneficiario;
	}

	public void setEmailBeneficiario(String emailBeneficiario) {
		this.emailBeneficiario = emailBeneficiario;
	}
}
