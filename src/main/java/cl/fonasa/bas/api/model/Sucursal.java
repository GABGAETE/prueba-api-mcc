package cl.fonasa.bas.api.model;

public class Sucursal {

	private String codSucursal;
	private String comuna;
	private String direccion;
	private String estado;
	private String region;

	public String getCodSucursal() {
		return codSucursal;
	}

	public void setCodSucursal(String codSucursal) {
		this.codSucursal = codSucursal;
	}

	public String getComuna() {
		return comuna;
	}

	public void setComuna(String comuna) {
		this.comuna = comuna;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

//	"codSucursal": "0",
//    "comuna": "LAS CONDES",
//    "direccion": "ESTORIL  60  OFIC: 612",
//    "estado": "Vigente",
//    "region": "13"

}
