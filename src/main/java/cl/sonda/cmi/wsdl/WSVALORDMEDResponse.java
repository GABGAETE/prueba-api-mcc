//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.11 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2021.03.23 a las 01:21:27 AM CLST 
//


package cl.sonda.cmi.wsdl;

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
 *         &lt;element name="WSVALORDMEDResult" type="{http://tempuri.org/}VALORDMED_OUT" minOccurs="0"/&gt;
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
    "wsvalordmedResult"
})
@XmlRootElement(name = "WSVALORDMEDResponse")
public class WSVALORDMEDResponse {

    @XmlElement(name = "WSVALORDMEDResult")
    protected VALORDMEDOUT wsvalordmedResult;

    /**
     * Obtiene el valor de la propiedad wsvalordmedResult.
     * 
     * @return
     *     possible object is
     *     {@link VALORDMEDOUT }
     *     
     */
    public VALORDMEDOUT getWSVALORDMEDResult() {
        return wsvalordmedResult;
    }

    /**
     * Define el valor de la propiedad wsvalordmedResult.
     * 
     * @param value
     *     allowed object is
     *     {@link VALORDMEDOUT }
     *     
     */
    public void setWSVALORDMEDResult(VALORDMEDOUT value) {
        this.wsvalordmedResult = value;
    }

}
