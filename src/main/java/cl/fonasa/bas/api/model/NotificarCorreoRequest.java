package cl.fonasa.bas.api.model;

import java.util.Arrays;

public class NotificarCorreoRequest {

//    "asunto": "Arregla el war de PRD",
//    "remitente": "NotificacionFonasa@fonasa.cl",
//    "destinatarios": [
//        "pedrodonte@gmail.com"
//    ],
//    "destinatariosConCopia": [],
//    "destinatariosConCopiaOculta": [],
//    "mensaje": "<br><h3>Estimado(a) Pedro</h3><br><p>Mensaje en HTML</p>",
//    "adjuntos": []

	private String asunto;
	private String remitente;
	private String[] destinatarios = {};
	private String[] destinatariosConCopia = {};
	private String[] destinatariosConCopiaOculta = {};
	private String mensaje;
	private String[] adjuntos = {};

	public String getAsunto() {
		return asunto;
	}

	public void setAsunto(String asunto) {
		this.asunto = asunto;
	}

	public String getRemitente() {
		return remitente;
	}

	public void setRemitente(String remitente) {
		this.remitente = remitente;
	}

	public String[] getDestinatariosConCopiaOculta() {
		return destinatariosConCopiaOculta;
	}

	public void setDestinatariosConCopiaOculta(String[] destinatariosConCopiaOculta) {
		this.destinatariosConCopiaOculta = destinatariosConCopiaOculta;
	}

	public String[] getDestinatarios() {
		return destinatarios;
	}

	public void setDestinatarios(String[] destinatarios) {
		this.destinatarios = destinatarios;
	}

	public String[] getDestinatariosConCopia() {
		return destinatariosConCopia;
	}

	public void setDestinatariosConCopia(String[] destinatariosConCopia) {
		this.destinatariosConCopia = destinatariosConCopia;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String[] getAdjuntos() {
		return adjuntos;
	}

	public void setAdjuntos(String[] adjuntos) {
		this.adjuntos = adjuntos;
	}

}
