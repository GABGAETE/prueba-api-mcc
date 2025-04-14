package cl.fonasa.jpa.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Table(name = "tb_teleme_bono")
@Entity
public class BonoTelemedicinaEntity {
	
	@Id
	@Column(name = "registro_id")
	private String registroID;
	
	@Column(name = "aplicacion_id")
	private String aplicacionID;
	
	@Column(name = "version")
	private String version;
	
	@Column(name = "folio")
	private String folio;
	
	@Column(name = "rut_prestador")
	private String rutPrestador;
	
	@Column(name = "rut_paciente")
	private String rutPaciente;
	
	@Column(name = "fecha_registro")
	@Temporal(TemporalType.TIMESTAMP)
	private Date fechaRegistro;
	
	public String getAplicacionID() {
		return aplicacionID;
	}
	public void setAplicacionID(String aplicacionID) {
		this.aplicacionID = aplicacionID;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	public String getFolio() {
		return folio;
	}
	public void setFolio(String folio) {
		this.folio = folio;
	}
	public String getRutPrestador() {
		return rutPrestador;
	}
	public void setRutPrestador(String rutPrestador) {
		this.rutPrestador = rutPrestador;
	}
	public String getRutPaciente() {
		return rutPaciente;
	}
	public void setRutPaciente(String rutPaciente) {
		this.rutPaciente = rutPaciente;
	}
	public String getRegistroID() {
		return registroID;
	}
	public void setRegistroID(String registroID) {
		this.registroID = registroID;
	}
	public Date getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

}