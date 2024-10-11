package cl.fonasa.jpa.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity(name = "tb_credencial_cliente")
public class CredencialClienteEntity {

	@Id
	@Column(name = "client_id")
	private String clientId;

	@Column(name = "client_secret")
	private String clientSecret;

	@Column(name = "scope")
	private String scope;

	@Column(name = "rut_entidad")
	private String rutEntidad;

	@Column(name = "nombre")
	private String nombre;

	@Column(name = "tipo")
	private String tipo;

	@Column(name = "estado")
	private String estado;

	@Column(name = "clave")
	private String clave;

	@Column(name = "created")
	@Temporal(TemporalType.TIMESTAMP)
	private java.util.Date fechaInsert;

	@Column(name = "updated")
	@Temporal(TemporalType.TIMESTAMP)
	private java.util.Date fechaUpdate;

	public CredencialClienteEntity() {
		super();
		fechaInsert = new Date();
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getClientSecret() {
		return clientSecret;
	}

	public void setClientSecret(String clientSecret) {
		this.clientSecret = clientSecret;
	}

	public String getScope() {
		return scope;
	}

	public void setScope(String scope) {
		this.scope = scope;
	}

	public java.util.Date getFechaInsert() {
		return fechaInsert;
	}

	public void setFechaInsert(java.util.Date fechaInsert) {
		this.fechaInsert = fechaInsert;
	}

	public java.util.Date getFechaUpdate() {
		return fechaUpdate;
	}

	public void setFechaUpdate(java.util.Date fechaUpdate) {
		this.fechaUpdate = fechaUpdate;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public String getRutEntidad() {
		return rutEntidad;
	}

	public void setRutEntidad(String rutEntidad) {
		this.rutEntidad = rutEntidad;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

}
