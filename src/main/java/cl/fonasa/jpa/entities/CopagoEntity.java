package cl.fonasa.jpa.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * @author Pedro Carrasco
 * @date 17-08-2021
 */
@Table(name = "tb_copagos")
@Entity()
public class CopagoEntity {

	@Id
	@Column(name = "identificador")
	private String identificador;
	private String correo;
	private String encuentro;
	@Column(name = "creacion")
	@Temporal(TemporalType.TIMESTAMP)
	private Date creacion;
	
	@Column(name = "monto_copago")
	private int montoCopago;

	public String getIdentificador() {
		return identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getEncuentro() {
		return encuentro;
	}

	public void setEncuentro(String encuentro) {
		this.encuentro = encuentro;
	}

	public Date getCreacion() {
		return creacion;
	}

	public void setCreacion(Date creacion) {
		this.creacion = creacion;
	}

	public int getMontoCopago() {
		return montoCopago;
	}

	public void setMontoCopago(int montoCopago) {
		this.montoCopago = montoCopago;
	}

}
