package cl.fonasa.xml.bean;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "WSCertifTrabResponse", namespace = "http://legados.sci.fon.cl/")
@Deprecated
public class WSCertifTrabResponse {
	private String estado;
	private String gloEstado;
	private String extApellidoPat;
	private String extApellidoMat;
	private String extNombres;
	private String extSexo;
	private String extFechaNacimi;
	private String extCodEstBen;
	private String extDescEstado;
	private String extRutCotizante;
	private String extNomCotizante;
	private String extDirPaciente;
	private String extGlosaComuna;
	private String extGlosaCiudad;
	private String extPrevision;
	private String extGrupoIng;
	private String extGlosa;
	private String extCot6Meses;
	private String extCot12Meses;
	private String extCodCertBloqueo;
	private String extFecDefuncion;

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getGloEstado() {
		return this.gloEstado;
	}

	public void setGloEstado(String gloEstado) {
		this.gloEstado = gloEstado;
	}

	public String getExtApellidoPat() {
		return this.extApellidoPat;
	}

	public void setExtApellidoPat(String extApellidoPat) {
		this.extApellidoPat = extApellidoPat;
	}

	public String getExtApellidoMat() {
		return this.extApellidoMat;
	}

	public void setExtApellidoMat(String extApellidoMat) {
		this.extApellidoMat = extApellidoMat;
	}

	public String getExtNombres() {
		return this.extNombres;
	}

	public void setExtNombres(String extNombres) {
		this.extNombres = extNombres;
	}

	public String getExtSexo() {
		return this.extSexo;
	}

	public void setExtSexo(String extSexo) {
		this.extSexo = extSexo;
	}

	public String getExtFechaNacimi() {
		return this.extFechaNacimi;
	}

	public void setExtFechaNacimi(String extFechaNacimi) {
		this.extFechaNacimi = extFechaNacimi;
	}

	public String getExtCodEstBen() {
		return this.extCodEstBen;
	}

	public void setExtCodEstBen(String extCodEstBen) {
		this.extCodEstBen = extCodEstBen;
	}

	public String getExtDescEstado() {
		return this.extDescEstado;
	}

	public void setExtDescEstado(String extDescEstado) {
		this.extDescEstado = extDescEstado;
	}

	public String getExtRutCotizante() {
		return this.extRutCotizante;
	}

	public void setExtRutCotizante(String extRutCotizante) {
		this.extRutCotizante = extRutCotizante;
	}

	public String getExtNomCotizante() {
		return this.extNomCotizante;
	}

	public void setExtNomCotizante(String extNomCotizante) {
		this.extNomCotizante = extNomCotizante;
	}

	public String getExtDirPaciente() {
		return this.extDirPaciente;
	}

	public void setExtDirPaciente(String extDirPaciente) {
		this.extDirPaciente = extDirPaciente;
	}

	public String getExtGlosaComuna() {
		return this.extGlosaComuna;
	}

	public void setExtGlosaComuna(String extGlosaComuna) {
		this.extGlosaComuna = extGlosaComuna;
	}

	public String getExtGlosaCiudad() {
		return this.extGlosaCiudad;
	}

	public void setExtGlosaCiudad(String extGlosaCiudad) {
		this.extGlosaCiudad = extGlosaCiudad;
	}

	public String getExtPrevision() {
		return this.extPrevision;
	}

	public void setExtPrevision(String extPrevision) {
		this.extPrevision = extPrevision;
	}

	public String getExtGrupoIng() {
		return this.extGrupoIng;
	}

	public void setExtGrupoIng(String extGrupoIng) {
		this.extGrupoIng = extGrupoIng;
	}

	public String getExtGlosa() {
		return this.extGlosa;
	}

	public void setExtGlosa(String extGlosa) {
		this.extGlosa = extGlosa;
	}

	public String getExtCot6Meses() {
		return this.extCot6Meses;
	}

	public void setExtCot6Meses(String extCot6Meses) {
		this.extCot6Meses = extCot6Meses;
	}

	public String getExtCot12Meses() {
		return this.extCot12Meses;
	}

	public void setExtCot12Meses(String extCot12Meses) {
		this.extCot12Meses = extCot12Meses;
	}

	public String getExtCodCertBloqueo() {
		return this.extCodCertBloqueo;
	}

	public void setExtCodCertBloqueo(String extCodCertBloqueo) {
		this.extCodCertBloqueo = extCodCertBloqueo;
	}

	public String getExtFecDefuncion() {
		return this.extFecDefuncion;
	}

	public void setExtFecDefuncion(String extFecDefuncion) {
		this.extFecDefuncion = extFecDefuncion;
	}

	public String toString() {
		return "WSCertifTrabResponse [estado=" + this.estado + ", gloEstado=" + this.gloEstado + ", extApellidoPat="
				+ this.extApellidoPat + ", extApellidoMat=" + this.extApellidoMat + ", extNombres=" + this.extNombres
				+ ", extSexo=" + this.extSexo + ", extFechaNacimi=" + this.extFechaNacimi + ", extCodEstBen="
				+ this.extCodEstBen + ", extDescEstado=" + this.extDescEstado + ", extRutCotizante="
				+ this.extRutCotizante + ", extNomCotizante=" + this.extNomCotizante + ", extDirPaciente="
				+ this.extDirPaciente + ", extGlosaComuna=" + this.extGlosaComuna + ", extGlosaCiudad="
				+ this.extGlosaCiudad + ", extPrevision=" + this.extPrevision + ", extGrupoIng=" + this.extGrupoIng
				+ ", extGlosa=" + this.extGlosa + ", extCot6Meses=" + this.extCot6Meses + ", extCot12Meses="
				+ this.extCot12Meses + ", extCodCertBloqueo=" + this.extCodCertBloqueo + ", extFecDefuncion="
				+ this.extFecDefuncion + "]";
	}
}
