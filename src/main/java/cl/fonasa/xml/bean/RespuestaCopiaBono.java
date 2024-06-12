package cl.fonasa.xml.bean;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RespuestaCopiaBono {
	@JsonProperty("CodPrestacion")
	private int Estado;

	@JsonProperty("UrlSalida")
	private String UrlSalida;

	public int getEstado() {
		return Estado;
	}

	public void setEstado(int estado) {
		Estado = estado;
	}

	public String getUrlSalida() {
		return UrlSalida;
	}

	public void setUrlSalida(String urlSalida) {
		UrlSalida = urlSalida;
	}

}
