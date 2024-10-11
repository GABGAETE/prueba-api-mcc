package cl.fonasa.jpa.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
@Table(name = "tb_codigo_smstoken")
public class CodigoSMSCedulaEntity {

	@Id
	@Column(name = "id_smstoken")
	private String idSMSToken;

	@Column(name = "codigo_sms")
	private String codigoSms;

	@Column(name = "jwt")
	private String jwt;

	@Column(name = "rut")
	private String rut;

	@Column(name = "cedula")
	private String cedula;

	@Column(name = "celular")
	private String celular;

	@Column(name = "estado_codigo")
	private Integer estado;

	@Column(name = "estado_glosa")
	private String resultado;

	@Column(name = "fecha_creacion")
	@Temporal(TemporalType.TIMESTAMP)
	private java.util.Date fechaCreacion;

	@Column(name = "fecha_uso")
	@Temporal(TemporalType.TIMESTAMP)
	private java.util.Date fechaUso;

	public String getIdSMSToken() {
		return idSMSToken;
	}

	public void setIdSMSToken(String idSMSToken) {
		this.idSMSToken = idSMSToken;
	}

	public String getCodigoSms() {
		return codigoSms;
	}

	public void setCodigoSms(String codigoSms) {
		this.codigoSms = codigoSms;
	}

	public String getJwt() {
		return jwt;
	}

	public void setJwt(String jwt) {
		this.jwt = jwt;
	}

	public String getRut() {
		return rut;
	}

	public void setRut(String rut) {
		this.rut = rut;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public Integer getEstado() {
		return estado;
	}

	public void setEstado(Integer estado) {
		this.estado = estado;
	}

	public String getResultado() {
		return resultado;
	}

	public void setResultado(String resultado) {
		this.resultado = resultado;
	}

	public java.util.Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(java.util.Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public java.util.Date getFechaUso() {
		return fechaUso;
	}

	public void setFechaUso(java.util.Date fechaUso) {
		this.fechaUso = fechaUso;
	}

}
