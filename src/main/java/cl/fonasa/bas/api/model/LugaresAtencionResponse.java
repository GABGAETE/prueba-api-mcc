package cl.fonasa.bas.api.model;

public class LugaresAtencionResponse extends SuperResponse {
	
	
	private int cantSucursales;
	private int codResultado;
	private String glosaResultado;

	private Sucursales sucursales = new Sucursales();

	public int getCantSucursales() {
		return cantSucursales;
	}

	public void setCantSucursales(int cantSucursales) {
		this.cantSucursales = cantSucursales;
	}

	public int getCodResultado() {
		return codResultado;
	}

	public void setCodResultado(int codResultado) {
		this.codResultado = codResultado;
	}

	public String getGlosaResultado() {
		return glosaResultado;
	}

	public void setGlosaResultado(String glosaResultado) {
		this.glosaResultado = glosaResultado;
	}

	public Sucursales getSucursales() {
		return sucursales;
	}

	public void setSucursales(Sucursales sucursales) {
		this.sucursales = sucursales;
	}

	@Override
	public String toString() {
		return "LugaresAtencionResponse [cantSucursales=" + cantSucursales + ", codResultado=" + codResultado
				+ ", glosaResultado=" + glosaResultado + "]";
	}

}
