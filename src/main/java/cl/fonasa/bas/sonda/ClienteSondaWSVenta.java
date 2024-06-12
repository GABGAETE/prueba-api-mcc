package cl.fonasa.bas.sonda;

import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

import cl.fonasa.bas.excepciones.InvocarServicioExternoException;
import cl.sonda.multiprestador.wsdl.AccionBonosIN;
import cl.sonda.multiprestador.wsdl.AccionBonosOUT;
import cl.sonda.multiprestador.wsdl.ConfPagoBonosIN;
import cl.sonda.multiprestador.wsdl.ConfPagoBonosOUT;
import cl.sonda.multiprestador.wsdl.GenBonosIN;
import cl.sonda.multiprestador.wsdl.GenerarBonosIN;
import cl.sonda.multiprestador.wsdl.GenerarBonosOUT;
import cl.sonda.multiprestador.wsdl.VALENCINTOUT;
import cl.sonda.multiprestador.wsdl.WsAccionBonos;
import cl.sonda.multiprestador.wsdl.WsAccionBonosResponse;
import cl.sonda.multiprestador.wsdl.WsConfPagoBonos;
import cl.sonda.multiprestador.wsdl.WsConfPagoBonosResponse;
import cl.sonda.multiprestador.wsdl.WsGenerarBonos;
import cl.sonda.multiprestador.wsdl.WsGenerarBonosResponse;
import cl.sonda.multiprestador.wsdl.WsValorizar;
import cl.sonda.multiprestador.wsdl.WsValorizarResponse;

/**
 * Nueva clase para la valorizacion de bonos
 * 
 * @author pacarrasco
 *
 */
public class ClienteSondaWSVenta extends WebServiceGatewaySupport {

	private static final Logger log = LoggerFactory.getLogger(ClienteSondaWSVenta.class);
	static final String SOAP_ACTION_VALORIZAR = "http://tempuri.org/WsValorizar";
	static final String SOAP_ACTION_GENERAR = "http://tempuri.org/WsGenerarBonos";
	static final String SOAP_ACTION_COPAGO = "http://tempuri.org/WsConfPagoBonos";
	static final String SOAP_ACTION_ANULA = "http://tempuri.org/WsAccionBonos";
	static final String ERROR_INVOCACION = "Error al invocar servicio Sonda: {}";

	private String sondaUsuario;
	private String sondaClave;

	public ClienteSondaWSVenta(String sondaUsuario, String sondaClave) {
		super();
		this.setSondaUsuario(sondaUsuario);
		this.setSondaClave(sondaClave);
	}

	public GenerarBonosOUT wsGenerarBonos(GenerarBonosIN entrada) throws InvocarServicioExternoException {
		entrada.setClave(sondaClave);
		entrada.setUsuario(sondaUsuario);
		WsGenerarBonos request = new WsGenerarBonos();
		request.setEntrada(entrada);
		try {
			WsGenerarBonosResponse response = (WsGenerarBonosResponse) getWebServiceTemplate()
					.marshalSendAndReceive(request, new SoapActionCallback(SOAP_ACTION_GENERAR));
			return response.getWsGenerarBonosResult();
		} catch (Exception e) {
			log.error(ERROR_INVOCACION, e.getMessage());
			imprimirObjeto(request);
			throw new InvocarServicioExternoException(e.getLocalizedMessage());
		}

	}

	public ConfPagoBonosOUT wsConfPagoBonos(ConfPagoBonosIN entrada) throws InvocarServicioExternoException {
		entrada.setClave(sondaClave);
		entrada.setUsuario(sondaUsuario);
		WsConfPagoBonos request = new WsConfPagoBonos();
		request.setEntrada(entrada);

		try {
			WsConfPagoBonosResponse response = (WsConfPagoBonosResponse) getWebServiceTemplate()
					.marshalSendAndReceive(request, new SoapActionCallback(SOAP_ACTION_COPAGO));

			return response.getWsConfPagoBonosResult();
		} catch (Exception e) {
			log.error(ERROR_INVOCACION, e.getMessage());
			imprimirObjeto(request);
			throw new InvocarServicioExternoException(e.getLocalizedMessage());
		}

	}

	public AccionBonosOUT wsAccionBonos(AccionBonosIN entrada) throws InvocarServicioExternoException {
		entrada.setClave(sondaClave);
		entrada.setUsuario(sondaUsuario);
		WsAccionBonos request = new WsAccionBonos();
		request.setEntrada(entrada);

		try {
			WsAccionBonosResponse response = (WsAccionBonosResponse) getWebServiceTemplate()
					.marshalSendAndReceive(request, new SoapActionCallback(SOAP_ACTION_ANULA));
			return response.getWsAccionBonosResult();
		} catch (Exception e) {
			log.error(ERROR_INVOCACION, e.getMessage());
			imprimirObjeto(request);
			throw new InvocarServicioExternoException(e.getLocalizedMessage());
		}

	}

	public VALENCINTOUT wsValorizar(GenBonosIN entrada) throws InvocarServicioExternoException {
		entrada.setClave(sondaClave);
		entrada.setUsuario(sondaUsuario);
		WsValorizarResponse response;
		WsValorizar request = new WsValorizar();
		request.setEntrada(entrada);

		try {
			response = (WsValorizarResponse) getWebServiceTemplate().marshalSendAndReceive(request,
					new SoapActionCallback(SOAP_ACTION_VALORIZAR));
			return response.getWsValorizarResult();
		} catch (Exception e) {
			log.error(ERROR_INVOCACION, e.getMessage());
			imprimirObjeto(request);
			throw new InvocarServicioExternoException(e.getLocalizedMessage());
		}

	}

	public <T> void imprimirObjeto(T element) {
		try {
			JAXBContext jaxbContext = JAXBContext.newInstance(element.getClass());
			Marshaller marshaller = jaxbContext.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			StringWriter sw = new StringWriter();
			marshaller.marshal(element, sw);
			log.debug("{}", sw);
		} catch (Exception e) {
			log.error("Error al imprimir el request", e);
		}
	}

	public String getSondaUsuario() {
		return sondaUsuario;
	}

	public void setSondaUsuario(String sondaUsuario) {
		this.sondaUsuario = sondaUsuario;
	}

	public String getSondaClave() {
		return sondaClave;
	}

	public void setSondaClave(String sondaClave) {
		this.sondaClave = sondaClave;
	}

}
