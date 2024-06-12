package cl.fonasa.bas.sonda;

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import cl.fonasa.xml.bean.RespuestaBuscarPrestador;
import cl.sonda.datosprestador.wsdl.WmImedSrvCERDatosPrest;
import cl.sonda.datosprestador.wsdl.WmImedSrvCERDatosPrestResponse;

public class ClienteDatosPrestadorSOAP extends WebServiceGatewaySupport {

	public RespuestaBuscarPrestador datosPrestador(String rutPrestador) {

		WmImedSrvCERDatosPrest request = new WmImedSrvCERDatosPrest();
		request.setJSONINPUT("{\"extCodFinanciador\":\"1\",\n" + "\"extCodigoSucur\":\"0\",\n" + "\"extRutConvenio\":\""
				+ rutPrestador + "\"\n" + "}");
		WmImedSrvCERDatosPrestResponse response = new WmImedSrvCERDatosPrestResponse();
		RespuestaBuscarPrestador dpResponse = new RespuestaBuscarPrestador();
		try {
			response = (WmImedSrvCERDatosPrestResponse) getWebServiceTemplate().marshalSendAndReceive(request,
					new SoapActionCallback("http://tempuri.org/wmImed_SrvCERDatosPrest"));
			String json = response.getWmImedSrvCERDatosPrestResult();
			ObjectMapper mapper = new ObjectMapper();
			dpResponse = mapper.readValue(json, RespuestaBuscarPrestador.class);
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			dpResponse.setExtNivel("0");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			dpResponse.setExtNivel("0");
		}

		return dpResponse;
	}

}
