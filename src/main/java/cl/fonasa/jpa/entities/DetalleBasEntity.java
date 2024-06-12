
package cl.fonasa.jpa.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Table(name = "tb_bas_detalle")
@Entity
public class DetalleBasEntity {

	@Id
	@Column(name = "id_tb_bas_detalle")
	private String idBasDetalle;

	@Column(name = "codigo_prestacion")
	private String codigoPrestacion;

	@Column(name = "item_prestacion")
	private String itemPrestacion;

	@Column(name = "glosa")
	private String glosa;

	@Column(name = "recargo_horario")
	private String recargoHorario;

	@Column(name = "cantidad")
	private int cantidad;

	@Column(name = "folio_bas")
	private int folioBas;

	@Column(name = "id_encuentro")
	private String idEncuentro;

	@Column(name = "monto_prestamo")
	private int montoPrestamo;
	
	@Column(name = "monto_seguro")
	private int montoSeguro;

	@Column(name = "monto_prestacion")
	private int montoPrestacion;

	@Column(name = "monto_bonificado")
	private int montoBonificado;

	@Column(name = "monto_copago")
	private int montoCopago;
	
	@Column(name = "estado")
	private int estado;
	
	@Column(name = "rut_tratante")
	private String rutTratante;

	@Column(name = "creacion")
	@Temporal(TemporalType.TIMESTAMP)
	private Date creacion;
	

	public String getRutTratante() {
		return rutTratante;
	}

	public void setRutTratante(String rutTratante) {
		this.rutTratante = rutTratante;
	}

	public String getCodigoPrestacion() {
		return codigoPrestacion;
	}

	public void setCodigoPrestacion(String codigoPrestacion) {
		this.codigoPrestacion = codigoPrestacion;
	}

	public String getItemPrestacion() {
		return itemPrestacion;
	}

	public void setItemPrestacion(String itemPrestacion) {
		this.itemPrestacion = itemPrestacion;
	}

	public String getGlosa() {
		return glosa;
	}

	public void setGlosa(String glosa) {
		this.glosa = glosa;
	}

	public String getRecargoHorario() {
		return recargoHorario;
	}

	public void setRecargoHorario(String recargoHorario) {
		this.recargoHorario = recargoHorario;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public int getMontoPrestamo() {
		return montoPrestamo;
	}

	public void setMontoPrestamo(int montoPrestamo) {
		this.montoPrestamo = montoPrestamo;
	}

	public int getMontoBonificado() {
		return montoBonificado;
	}

	public void setMontoBonificado(int montoBonificado) {
		this.montoBonificado = montoBonificado;
	}

	public int getMontoCopago() {
		return montoCopago;
	}

	public void setMontoCopago(int montoCopago) {
		this.montoCopago = montoCopago;
	}

	public int getMontoPrestacion() {
		return montoPrestacion;
	}

	public void setMontoPrestacion(int montoPrestacion) {
		this.montoPrestacion = montoPrestacion;
	}

	public String getIdBasDetalle() {
		return idBasDetalle;
	}

	public void setIdBasDetalle(String idBasDetalle) {
		this.idBasDetalle = idBasDetalle;
	}

	public int getFolioBas() {
		return folioBas;
	}

	public void setFolioBas(int folioBas) {
		this.folioBas = folioBas;
	}

	public String getIdEncuentro() {
		return idEncuentro;
	}

	public void setIdEncuentro(String idEncuentro) {
		this.idEncuentro = idEncuentro;
	}

	public int getEstado() {
		return estado;
	}

	public void setEstado(int estado) {
		this.estado = estado;
	}

	public Date getCreacion() {
		return creacion;
	}

	public void setCreacion(Date creacion) {
		this.creacion = creacion;
	}

	public int getMontoSeguro() {
		return montoSeguro;
	}

	public void setMontoSeguro(int montoSeguro) {
		this.montoSeguro = montoSeguro;
	}

}
