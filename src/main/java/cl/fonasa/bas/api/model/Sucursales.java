package cl.fonasa.bas.api.model;

import java.util.ArrayList;
import java.util.List;

public class Sucursales {
	
	private List<Sucursal> sucursal = new ArrayList<Sucursal>();

	public List<Sucursal> getSucursal() {
		return sucursal;
	}

	public void setSucursal(List<Sucursal> sucursal) {
		this.sucursal = sucursal;
	}

}
