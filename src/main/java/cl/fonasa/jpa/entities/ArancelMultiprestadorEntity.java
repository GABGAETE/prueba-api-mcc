package cl.fonasa.jpa.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name = "TB_ARANCEL_MULTIPRESTADOR")
@Entity
public class ArancelMultiprestadorEntity {

	@Id
	@Column(name = "VC_CODIGO_PRESTACION")
	private String codigoPrestacion;
	@Column(name = "VC_DESCRIPCION")
	private String descripcion;

	public String getCodigoPrestacion() {
		return codigoPrestacion;
	}

	public void setCodigoPrestacion(String codigoPrestacion) {
		this.codigoPrestacion = codigoPrestacion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	// toString
	@Override
	public String toString() {
		return "ArancelMultiprestadorEntity [codigoPrestacion=" + codigoPrestacion + ", descripcion=" + descripcion
				+ "]";
	}
	
}
