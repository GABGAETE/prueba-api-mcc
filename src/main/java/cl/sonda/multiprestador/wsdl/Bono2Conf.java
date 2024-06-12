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
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Bono2Conf complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="Bono2Conf"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Folio" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="RutCajero" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EmailBeneficiario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Bono2Conf", propOrder = {
    "folio",
    "rutCajero",
    "emailBeneficiario"
})
public class Bono2Conf {

    @XmlElement(name = "Folio")
    protected long folio;
    @XmlElement(name = "RutCajero")
    protected String rutCajero;
    @XmlElement(name = "EmailBeneficiario")
    protected String emailBeneficiario;

    /**
     * Obtiene el valor de la propiedad folio.
     * 
     */
    public long getFolio() {
        return folio;
    }

    /**
     * Define el valor de la propiedad folio.
     * 
     */
    public void setFolio(long value) {
        this.folio = value;
    }

    /**
     * Obtiene el valor de la propiedad rutCajero.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRutCajero() {
        return rutCajero;
    }

    /**
     * Define el valor de la propiedad rutCajero.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRutCajero(String value) {
        this.rutCajero = value;
    }

    /**
     * Obtiene el valor de la propiedad emailBeneficiario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmailBeneficiario() {
        return emailBeneficiario;
    }

    /**
     * Define el valor de la propiedad emailBeneficiario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmailBeneficiario(String value) {
        this.emailBeneficiario = value;
    }

}
