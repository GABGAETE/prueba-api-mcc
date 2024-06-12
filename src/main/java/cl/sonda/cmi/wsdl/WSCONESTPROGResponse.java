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
 *         &lt;element name="WSCONESTPROGResult" type="{http://tempuri.org/}CONESTPROG_OUT" minOccurs="0"/&gt;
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
    "wsconestprogResult"
})
@XmlRootElement(name = "WSCONESTPROGResponse")
public class WSCONESTPROGResponse {

    @XmlElement(name = "WSCONESTPROGResult")
    protected CONESTPROGOUT wsconestprogResult;

    /**
     * Obtiene el valor de la propiedad wsconestprogResult.
     * 
     * @return
     *     possible object is
     *     {@link CONESTPROGOUT }
     *     
     */
    public CONESTPROGOUT getWSCONESTPROGResult() {
        return wsconestprogResult;
    }

    /**
     * Define el valor de la propiedad wsconestprogResult.
     * 
     * @param value
     *     allowed object is
     *     {@link CONESTPROGOUT }
     *     
     */
    public void setWSCONESTPROGResult(CONESTPROGOUT value) {
        this.wsconestprogResult = value;
    }

}
