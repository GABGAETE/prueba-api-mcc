package cl.fonasa.bas.api.model;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Pedro Carrasco
 * @date 17-08-2021
 */
public class ConfirmarPagoRequest extends SuperRequest {
	
	private int montoCopago = 0;
	private String emailBeneficiario;
	
	private List<BonoPagado> bonosPagados = new ArrayList<>();

	public List<BonoPagado> getBonosPagados() {
		return this.bonosPagados;
	}

	public void setBonosPagados(List<BonoPagado> bonosPagados) {
		this.bonosPagados = bonosPagados;
	}

	public int getMontoCopago() {
		return montoCopago;
	}

	public void setMontoCopago(int montoCopago) {
		this.montoCopago = montoCopago;
	}

	public String getEmailBeneficiario() {
		return emailBeneficiario;
	}

	public void setEmailBeneficiario(String emailBeneficiario) {
		this.emailBeneficiario = emailBeneficiario;
	}

}
