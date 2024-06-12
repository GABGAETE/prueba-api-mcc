//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.11 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2020.06.10 a las 07:47:53 PM CLT 
//


package cl.sonda.datosprestador.wsdl;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="wmImed_SrvCERDatosPrestResult" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "wmImedSrvCERDatosPrestResult"
})
@XmlRootElement(name = "wmImed_SrvCERDatosPrestResponse")
public class WmImedSrvCERDatosPrestResponse {

    @XmlElement(name = "wmImed_SrvCERDatosPrestResult", required = true)
    protected String wmImedSrvCERDatosPrestResult;

    /**
     * Obtiene el valor de la propiedad wmImedSrvCERDatosPrestResult.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWmImedSrvCERDatosPrestResult() {
        return wmImedSrvCERDatosPrestResult;
    }

    /**
     * Define el valor de la propiedad wmImedSrvCERDatosPrestResult.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWmImedSrvCERDatosPrestResult(String value) {
        this.wmImedSrvCERDatosPrestResult = value;
    }

}
