package cl.fonasa.jpa.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity(name = "tb_reversa_bas")
public class ReversaEntity {

	@Id
	@Column(name = "identificador")
	private String idReversa;
	
	@Column(name = "id_encuentro_medico")
	private String idEncuentroMedico;
	
	
	private String tipo;
	
	@Column(name = "monto_copago")
	private int montoCopago;
	
	@Column(name = "monto_bonificado")
	private int montoBonificado;
	
	@Column(name = "folio_bono")
	private int folioBono;
	
	@Column(name = "rut_prestador")
	private String rutPrestador;
	
	@Column(name = "rut_beneficiario")
	private String rutBeneficiario;

	@Column(name = "creacion")
	@Temporal(TemporalType.TIMESTAMP)
	private Date creacion;

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getMontoCopago() {
		return montoCopago;
	}

	public void setMontoCopago(int montoCopago) {
		this.montoCopago = montoCopago;
	}

	public int getMontoBonificado() {
		return montoBonificado;
	}

	public void setMontoBonificado(int montoBonificado) {
		this.montoBonificado = montoBonificado;
	}

	public int getFolioBono() {
		return folioBono;
	}

	public void setFolioBono(int folioBono) {
		this.folioBono = folioBono;
	}

	public String getRutPrestador() {
		return rutPrestador;
	}

	public void setRutPrestador(String rutPrestador) {
		this.rutPrestador = rutPrestador;
	}

	public String getRutBeneficiario() {
		return rutBeneficiario;
	}

	public void setRutBeneficiario(String rutBeneficiario) {
		this.rutBeneficiario = rutBeneficiario;
	}

	public Date getCreacion() {
		return creacion;
	}

	public void setCreacion(Date creacion) {
		this.creacion = creacion;
	}

	public String getIdReversa() {
		return idReversa;
	}

	public void setIdReversa(String idReversa) {
		this.idReversa = idReversa;
	}

	public String getIdEncuentroMedico() {
		return idEncuentroMedico;
	}

	public void setIdEncuentroMedico(String idEncuentroMedico) {
		this.idEncuentroMedico = idEncuentroMedico;
	}

}
