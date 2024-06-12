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
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para EMIBONPROG_IN complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="EMIBONPROG_IN"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CodUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ClaveUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FolioPrograma" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="RutBeneficiario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutComprador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CodAuditoria" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EMIBONPROG_IN", propOrder = {
    "codUsuario",
    "claveUsuario",
    "folioPrograma",
    "rutBeneficiario",
    "rutComprador",
    "codAuditoria"
})
public class EMIBONPROGIN {

    @XmlElement(name = "CodUsuario")
    protected String codUsuario;
    @XmlElement(name = "ClaveUsuario")
    protected String claveUsuario;
    @XmlElement(name = "FolioPrograma")
    protected long folioPrograma;
    @XmlElement(name = "RutBeneficiario")
    protected String rutBeneficiario;
    @XmlElement(name = "RutComprador")
    protected String rutComprador;
    @XmlElement(name = "CodAuditoria")
    protected String codAuditoria;

    /**
     * Obtiene el valor de la propiedad codUsuario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodUsuario() {
        return codUsuario;
    }

    /**
     * Define el valor de la propiedad codUsuario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodUsuario(String value) {
        this.codUsuario = value;
    }

    /**
     * Obtiene el valor de la propiedad claveUsuario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClaveUsuario() {
        return claveUsuario;
    }

    /**
     * Define el valor de la propiedad claveUsuario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClaveUsuario(String value) {
        this.claveUsuario = value;
    }

    /**
     * Obtiene el valor de la propiedad folioPrograma.
     * 
     */
    public long getFolioPrograma() {
        return folioPrograma;
    }

    /**
     * Define el valor de la propiedad folioPrograma.
     * 
     */
    public void setFolioPrograma(long value) {
        this.folioPrograma = value;
    }

    /**
     * Obtiene el valor de la propiedad rutBeneficiario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRutBeneficiario() {
        return rutBeneficiario;
    }

    /**
     * Define el valor de la propiedad rutBeneficiario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRutBeneficiario(String value) {
        this.rutBeneficiario = value;
    }

    /**
     * Obtiene el valor de la propiedad rutComprador.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRutComprador() {
        return rutComprador;
    }

    /**
     * Define el valor de la propiedad rutComprador.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRutComprador(String value) {
        this.rutComprador = value;
    }

    /**
     * Obtiene el valor de la propiedad codAuditoria.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodAuditoria() {
        return codAuditoria;
    }

    /**
     * Define el valor de la propiedad codAuditoria.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodAuditoria(String value) {
        this.codAuditoria = value;
    }

}
