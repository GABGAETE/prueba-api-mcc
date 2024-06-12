package cl.fonasa.bas.api.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import cl.fonasa.jpa.entities.BitacoraEncuentroEntity;
import cl.fonasa.jpa.entities.CopagoEntity;
import cl.fonasa.jpa.entities.DetalleBasEntity;
import cl.fonasa.jpa.entities.EncuentroEntity;

public class DetalleEncuentroResponse {
	
	private EncuentroEntity encuentro;
	
	private List<DetalleBasEntity> prestaciones = new ArrayList<>();
	
	private List<BitacoraEncuentroEntity> bitacora = new ArrayList<>();
	
	private CopagoEntity copago;

	public EncuentroEntity getEncuentro() {
		return encuentro;
	}

	public void setEncuentro(EncuentroEntity encuentro) {
		this.encuentro = encuentro;
	}

	public List<DetalleBasEntity> getPrestaciones() {
		return prestaciones;
	}

	public void setPrestaciones(List<DetalleBasEntity> prestaciones) {
		this.prestaciones = prestaciones;
	}

	public List<BitacoraEncuentroEntity> getBitacora() {
		return bitacora;
	}

	public void setBitacora(List<BitacoraEncuentroEntity> bitacora) {
		this.bitacora = bitacora;
	}

	public CopagoEntity getCopago() {
		return copago;
	}

	public void setCopago(CopagoEntity copago) {
		this.copago = copago;
	}

	

}
