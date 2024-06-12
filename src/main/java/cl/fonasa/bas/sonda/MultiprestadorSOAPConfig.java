package cl.fonasa.bas.sonda;

import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.transport.WebServiceMessageSender;
import org.springframework.ws.transport.http.HttpComponentsMessageSender;

@Configuration
public class MultiprestadorSOAPConfig {
	
	private static final String PAQUETE_OUTPUT_MP_WSDL = "cl.sonda.multiprestador.wsdl";

	
	private static final Logger log = LoggerFactory.getLogger(MultiprestadorSOAPConfig.class);

	@Value("${cl.fonasa.deploy.env}")
    private String deployEnv;

    @Value("${cl.fonasa.deploy.version}")
    private String deployVersion;

	@Bean(name = "deployProperties")
	public HashMap<String, String> getProperties() {
		HashMap<String, String> properties = new HashMap<>();
		properties.put("deployEnv", deployEnv);
		properties.put("deployVersion", deployVersion);
		return properties;
	}


	@Value("${cl.fonasa.wssonda.usuario}")
	private String wssondaUsuario;
	@Value("${cl.fonasa.wssonda.clave}")
	private String wssondaClave;
	@Value("${url.multiprestador}")
	private String urlMultiprestador;

	@Value("${cl.fonasa.ws.connectionTimeout}")
	private int connectionTimeout;
	@Value("${cl.fonasa.ws.readTimeout}")
	private int readTimeout;


	@Value("${url.ebono.prestador}")
	private String urlEbonoPrestador;

	@Bean(name = "multiprestadorMarshaller")
	public Jaxb2Marshaller multiprestadorMarshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath(PAQUETE_OUTPUT_MP_WSDL);
        return marshaller;
    }

	@Bean(name = "multiprestadorCliente")
	public ClienteSondaWSVenta multiprestadorCliente(
			@Qualifier("multiprestadorMarshaller") Jaxb2Marshaller marshaller) {
		
		ClienteSondaWSVenta client = new ClienteSondaWSVenta(wssondaUsuario, wssondaClave);
        log.debug("Proxiando SOAP {} ", this.urlMultiprestador);
        client.setDefaultUri(this.urlMultiprestador);
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        client.setMessageSender(webServiceMessageSender());
        return client;
	}

	@Bean(name = "datosPrestadorMarshaller")
	public Jaxb2Marshaller datosPrestadorMarshaller() {
		Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
		marshaller.setContextPath("cl.sonda.datosprestador.wsdl");
		return marshaller;
	}

	@Bean(name = "datosPrestadorClient")
	public ClienteDatosPrestadorSOAP datosPrestadorClient(
			@Qualifier("datosPrestadorMarshaller") Jaxb2Marshaller marshaller) {
		ClienteDatosPrestadorSOAP client = new ClienteDatosPrestadorSOAP();
		client.setDefaultUri(urlEbonoPrestador);
		client.setMarshaller(marshaller);
		client.setUnmarshaller(marshaller);
		client.setMessageSender(webServiceMessageSender());
		return client;
	}

	@Bean
	public WebServiceMessageSender webServiceMessageSender() {
		HttpComponentsMessageSender httpComponentsMessageSender = new HttpComponentsMessageSender();
		httpComponentsMessageSender.setConnectionTimeout(this.connectionTimeout);
		httpComponentsMessageSender.setReadTimeout(this.readTimeout);
		return (WebServiceMessageSender) httpComponentsMessageSender;
	}

}
