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
 * <p>Clase Java para CierreEnc_IN complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="CierreEnc_IN"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="TipoEncuentro" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="CodUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ClaveUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IdEncuentro" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutPrestador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutBeneficiario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CodigoValor" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="IndPrestamo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CierreEnc_IN", propOrder = {
    "tipoEncuentro",
    "codUsuario",
    "claveUsuario",
    "idEncuentro",
    "rutPrestador",
    "rutBeneficiario",
    "codigoValor",
    "indPrestamo"
})
public class CierreEncIN {

    @XmlElement(name = "TipoEncuentro")
    protected short tipoEncuentro;
    @XmlElement(name = "CodUsuario")
    protected String codUsuario;
    @XmlElement(name = "ClaveUsuario")
    protected String claveUsuario;
    @XmlElement(name = "IdEncuentro")
    protected String idEncuentro;
    @XmlElement(name = "RutPrestador")
    protected String rutPrestador;
    @XmlElement(name = "RutBeneficiario")
    protected String rutBeneficiario;
    @XmlElement(name = "CodigoValor")
    protected long codigoValor;
    @XmlElement(name = "IndPrestamo")
    protected String indPrestamo;

    /**
     * Obtiene el valor de la propiedad tipoEncuentro.
     * 
     */
    public short getTipoEncuentro() {
        return tipoEncuentro;
    }

    /**
     * Define el valor de la propiedad tipoEncuentro.
     * 
     */
    public void setTipoEncuentro(short value) {
        this.tipoEncuentro = value;
    }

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
     * Obtiene el valor de la propiedad idEncuentro.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdEncuentro() {
        return idEncuentro;
    }

    /**
     * Define el valor de la propiedad idEncuentro.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdEncuentro(String value) {
        this.idEncuentro = value;
    }

    /**
     * Obtiene el valor de la propiedad rutPrestador.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRutPrestador() {
        return rutPrestador;
    }

    /**
     * Define el valor de la propiedad rutPrestador.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRutPrestador(String value) {
        this.rutPrestador = value;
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
     * Obtiene el valor de la propiedad codigoValor.
     * 
     */
    public long getCodigoValor() {
        return codigoValor;
    }

    /**
     * Define el valor de la propiedad codigoValor.
     * 
     */
    public void setCodigoValor(long value) {
        this.codigoValor = value;
    }

    /**
     * Obtiene el valor de la propiedad indPrestamo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIndPrestamo() {
        return indPrestamo;
    }

    /**
     * Define el valor de la propiedad indPrestamo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIndPrestamo(String value) {
        this.indPrestamo = value;
    }

}
