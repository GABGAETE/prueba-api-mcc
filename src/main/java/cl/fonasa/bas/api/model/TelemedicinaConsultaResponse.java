package cl.fonasa.bas.api.model;

import java.util.List;

import cl.fonasa.jpa.entities.BonoTelemedicinaEntity;

public class TelemedicinaConsultaResponse {
	private Integer codigoRespuesta;
	private String glosaRespuesta;
	private String timestamp;

	private List<BonoTelemedicinaEntity> registros;

	public Integer getCodigoRespuesta() {
		return codigoRespuesta;
	}

	public void setCodigoRespuesta(Integer codigoRespuesta) {
		this.codigoRespuesta = codigoRespuesta;
	}

	public String getGlosaRespuesta() {
		return glosaRespuesta;
	}

	public void setGlosaRespuesta(String glosaRespuesta) {
		this.glosaRespuesta = glosaRespuesta;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	public List<BonoTelemedicinaEntity> getRegistros() {
		return registros;
	}

	public void setRegistros(List<BonoTelemedicinaEntity> registros) {
		this.registros = registros;
	}

}
