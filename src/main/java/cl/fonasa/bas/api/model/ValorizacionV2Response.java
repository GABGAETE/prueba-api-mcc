package cl.fonasa.bas.api.model;

/**
 * @author Pedro Carrasco
 * @date 17-08-2021
 */
public class ValorizacionV2Response extends SuperResponse {
	private BonoValorizado bonoValorizado = new BonoValorizado();

	public BonoValorizado getBonoValorizado() {
		return bonoValorizado;
	}

	public void setBonoValorizado(BonoValorizado bonoValorizado) {
		this.bonoValorizado = bonoValorizado;
	}

}
