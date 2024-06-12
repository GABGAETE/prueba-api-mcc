package cl.fonasa.bas.api.model;

public class BuscarBeneficiarioResponse extends SuperResponse {
	public BeneficiarioEncontrado getBeneficiario() {
		return this.beneficiario;
	}

	private BeneficiarioEncontrado beneficiario;

	public void setBeneficiario(BeneficiarioEncontrado beneficiario) {
		this.beneficiario = beneficiario;
	}
}
