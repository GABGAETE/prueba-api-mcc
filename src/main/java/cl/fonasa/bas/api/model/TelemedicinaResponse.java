package cl.fonasa.bas.api.model;

import java.util.List;

import cl.fonasa.jpa.entities.BonoTelemedicinaEntity;

public class TelemedicinaResponse {
	private String operacionID;
	private Integer codigoRespuesta;
	private String glosaRespuesta;
	private String timestamp;
	
	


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

	

	public String getOperacionID() {
		return operacionID;
	}

	public void setOperacionID(String operacionID) {
		this.operacionID = operacionID;
	}

}
