package cl.fonasa.bas.api.model;

public class PrestacionValorizada {
	
	private String codigo;
	private String glosa;
	private String recargo;
	private int cantidad;
	private int montoTotal;
	private int montoBonificado;
	private int montoCopago;
	private int montoPrestamo;
	private int montoSeguro;
	private int estado;

	public String getCodigo() {
		return this.codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getGlosa() {
		return this.glosa;
	}

	public void setGlosa(String glosa) {
		this.glosa = glosa;
	}

	public String getRecargo() {
		return this.recargo;
	}

	public void setRecargo(String recargo) {
		this.recargo = recargo;
	}

	public int getMontoTotal() {
		return this.montoTotal;
	}

	public void setMontoTotal(int montoTotal) {
		this.montoTotal = montoTotal;
	}

	public int getMontoBonificado() {
		return this.montoBonificado;
	}

	public void setMontoBonificado(int montoBonificado) {
		this.montoBonificado = montoBonificado;
	}

	public int getMontoCopago() {
		return this.montoCopago;
	}

	public void setMontoCopago(int montoCopago) {
		this.montoCopago = montoCopago;
	}

	public int getMontoPrestamo() {
		return this.montoPrestamo;
	}

	public void setMontoPrestamo(int montoPrestamo) {
		this.montoPrestamo = montoPrestamo;
	}

	public int getMontoSeguro() {
		return this.montoSeguro;
	}

	public void setMontoSeguro(int montoSeguro) {
		this.montoSeguro = montoSeguro;
	}

	public int getEstado() {
		return this.estado;
	}

	public void setEstado(int estado) {
		this.estado = estado;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
}
