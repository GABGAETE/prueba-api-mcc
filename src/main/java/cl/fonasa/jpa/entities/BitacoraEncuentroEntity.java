package cl.fonasa.jpa.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Table(name = "tb_bitacora_encuentro")
@Entity()
public class BitacoraEncuentroEntity {
	@Id
	@Column(name = "identificador")
	private String identificador;
	private int codigo;
	private String glosa;
	private String metadata;
	private String encuentro;
	@Column(name = "creacion")
	@Temporal(TemporalType.TIMESTAMP)
	private Date creacion;

	public String getEncuentro() {
		return this.encuentro;
	}

	public String getMetadata() {
		return this.metadata;
	}

	public void setMetadata(String metadata) {
		this.metadata = metadata;
	}

	public void setEncuentro(String encuentro) {
		this.encuentro = encuentro;
	}

	public BitacoraEncuentroEntity() {
		this.creacion = new Date();
	}

	public String getIdentificador() {
		return this.identificador;
	}

	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}

	public int getCodigo() {
		return this.codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getGlosa() {
		return this.glosa;
	}

	public void setGlosa(String glosa) {
		this.glosa = glosa;
	}

	public Date getCreacion() {
		return this.creacion;
	}

	public void setCreacion(Date creacion) {
		this.creacion = creacion;
	}
}
