//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.11 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2022.10.03 a las 02:51:29 PM CLST 
//


package cl.sonda.multiprestador.wsdl;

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
 *         &lt;element name="WsGenerarBonosResult" type="{http://tempuri.org/}GenerarBonos_OUT" minOccurs="0"/&gt;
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
    "wsGenerarBonosResult"
})
@XmlRootElement(name = "WsGenerarBonosResponse")
public class WsGenerarBonosResponse {

    @XmlElement(name = "WsGenerarBonosResult")
    protected GenerarBonosOUT wsGenerarBonosResult;

    /**
     * Obtiene el valor de la propiedad wsGenerarBonosResult.
     * 
     * @return
     *     possible object is
     *     {@link GenerarBonosOUT }
     *     
     */
    public GenerarBonosOUT getWsGenerarBonosResult() {
        return wsGenerarBonosResult;
    }

    /**
     * Define el valor de la propiedad wsGenerarBonosResult.
     * 
     * @param value
     *     allowed object is
     *     {@link GenerarBonosOUT }
     *     
     */
    public void setWsGenerarBonosResult(GenerarBonosOUT value) {
        this.wsGenerarBonosResult = value;
    }

}
