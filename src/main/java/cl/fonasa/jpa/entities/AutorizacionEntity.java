package cl.fonasa.jpa.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "tb_autorizacion")
public class AutorizacionEntity {

	@Id
	@Column(name = "autorizacion_id")
	private String autorizacionId;

	@Column(name = "identificador")
	private String identificador;

	@Column(name = "tipo")
	private String tipo;

	@Column(name = "fecha_creacion")
	@Temporal(TemporalType.TIMESTAMP)
	private Date creacion;

	@Column(name = "glosa")
	private String glosa;

	public String getAutorizacionId() {
		return autorizacionId;
	}

	public void setAutorizacionId(String autorizacionId) {
		this.autorizacionId = autorizacionId;
	}

	public String getIdentificador() {
		return identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Date getCreacion() {
		return creacion;
	}

	public void setCreacion(Date creacion) {
		this.creacion = creacion;
	}
	
	public String getGlosa() {
		return glosa;
	}

	public void setGlosa(String glosa) {
		this.glosa = glosa;
	}

}
