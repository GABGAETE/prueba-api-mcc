package cl.fonasa.jpa.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Deprecated
@Table(name = "tb_prestacion_autorizada")
@Entity
public class PrestacionesAutorizadasEntity {

	@Id
	@Column(name = "identificador")
	private String identificador;

	@Column(name = "codigo_prestacion")
	private String codigoPrestacion;

	@Column(name = "rut_prestador")
	private String rutPrestador;

	@Column(name = "canal")
	private String canal;

	@Column(name = "vigente")
	private int vigente;

	@Column(name = "fecha_insert")
	@Temporal(TemporalType.TIMESTAMP)
	private Date insert;

	@Column(name = "fecha_update")
	@Temporal(TemporalType.TIMESTAMP)
	private Date update;

	public String getIdentificador() {
		return identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

	public String getCodigoPrestacion() {
		return codigoPrestacion;
	}

	public void setCodigoPrestacion(String codigoPrestacion) {
		this.codigoPrestacion = codigoPrestacion;
	}

	public String getRutPrestador() {
		return rutPrestador;
	}

	public void setRutPrestador(String rutPrestador) {
		this.rutPrestador = rutPrestador;
	}

	public String getCanal() {
		return canal;
	}

	public void setCanal(String canal) {
		this.canal = canal;
	}

	public int getVigente() {
		return vigente;
	}

	public void setVigente(int vigente) {
		this.vigente = vigente;
	}

	public Date getInsert() {
		return insert;
	}

	public void setInsert(Date insert) {
		this.insert = insert;
	}

	public Date getUpdate() {
		return update;
	}

	public void setUpdate(Date update) {
		this.update = update;
	}

}
