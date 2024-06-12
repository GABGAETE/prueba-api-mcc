package cl.fonasa.jpa.entities;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity(name = "tb_encuentro_medico")
public class EncuentroEntity {
	@Id
	@Column(name = "identificador")
	private String identificador;
	private String beneficiario;
	private String titular;
	private String prestador;
	private String usuario;
	private String sucursal;

	@Column(name = "nivel_atencion")
	private int nivelAtencion;

	@Column(name = "folio_bono")
	private int folioBono;

	@Column(name = "credencial_utilizada")
	private String credencialUtilizada;

	@Column(name = "tipo_encuentro")
	private int tipoEncuentro;
	// 1 hospitalario, 2 ambulatorio

	@Column(name = "tramo_ingreso")
	private String tramoIngreso;
	private String estado;

	// NUevo Pedro: 0ctubre 2022
	@Column(name = "codigo_valorizacion")
	private long codigoValorizacion;

	@Column(name = "mto_total")
	private int mtoTotal;

	@Column(name = "mto_bonificado")
	private int mtoBonificado;

	@Column(name = "mto_copago")
	private int mtoCopago;

	@Column(name = "mto_prestamo")
	private int mtoPrestamo;

	@Column(name = "creacion")
	@Temporal(TemporalType.TIMESTAMP)
	private Date creacion;
	@Column(name = "cierre")
	@Temporal(TemporalType.TIMESTAMP)
	private Date cierre;

	private String email;
	private String telefono;

	public String getTitular() {
		return this.titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public int getNivelAtencion() {
		return this.nivelAtencion;
	}

	public void setNivelAtencion(int nivelAtencion) {
		this.nivelAtencion = nivelAtencion;
	}

	public int getMtoTotal() {
		return this.mtoTotal;
	}

	public void setMtoTotal(int mtoTotal) {
		this.mtoTotal = mtoTotal;
	}

	public int getMtoBonificado() {
		return this.mtoBonificado;
	}

	public void setMtoBonificado(int mtoBonificado) {
		this.mtoBonificado = mtoBonificado;
	}

	public int getMtoCopago() {
		return this.mtoCopago;
	}

	public void setMtoCopago(int mtoCopago) {
		this.mtoCopago = mtoCopago;
	}

	public int getMtoPrestamo() {
		return this.mtoPrestamo;
	}

	public void setMtoPrestamo(int mtoPrestamo) {
		this.mtoPrestamo = mtoPrestamo;
	}

	public String getTramoIngreso() {
		return this.tramoIngreso;
	}

	public void setTramoIngreso(String tramoIngreso) {
		this.tramoIngreso = tramoIngreso;
	}

	public Date getCierre() {
		return this.cierre;
	}

	public void setCierre(Date cierre) {
		this.cierre = cierre;
	}

	public EncuentroEntity() {
		this.creacion = new Date();
		this.estado = "SIN_CREAR";
	}

	public Date getCreacion() {
		return this.creacion;
	}

	public void setCreacion(Date creacion) {
		this.creacion = creacion;
	}

	public String getIdentificador() {
		return this.identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

	public String getBeneficiario() {
		return this.beneficiario;
	}

	public void setBeneficiario(String beneficiario) {
		this.beneficiario = beneficiario;
	}

	public String getPrestador() {
		return this.prestador;
	}

	public void setPrestador(String prestador) {
		this.prestador = prestador;
	}

	public String getUsuario() {
		return this.usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getSucursal() {
		return this.sucursal;
	}

	public void setSucursal(String sucursal) {
		this.sucursal = sucursal;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public int getFolioBono() {
		return this.folioBono;
	}

	public void setFolioBono(int folioBono) {
		this.folioBono = folioBono;
	}

	public int getTipoEncuentro() {
		return tipoEncuentro;
	}

	public void setTipoEncuentro(int tipoEncuentro) {
		this.tipoEncuentro = tipoEncuentro;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCredencialUtilizada() {
		return credencialUtilizada;
	}

	public void setCredencialUtilizada(String credencialUtilizada) {
		this.credencialUtilizada = credencialUtilizada;
	}

	public long getCodigoValorizacion() {
		return codigoValorizacion;
	}

	public void setCodigoValorizacion(long codigoValorizacion) {
		this.codigoValorizacion = codigoValorizacion;
	}


}
