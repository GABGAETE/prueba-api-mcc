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
 * <p>Clase Java para ClsListaEquipo complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsListaEquipo"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CodInterv" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PrimCirujano" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AnestPrimCirujano" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Anestesista" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SegCirujano" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TerCirujano" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CuaCirujano" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="QuiCirujano" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PabellonCir" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsListaEquipo", propOrder = {
    "codInterv",
    "primCirujano",
    "anestPrimCirujano",
    "anestesista",
    "segCirujano",
    "terCirujano",
    "cuaCirujano",
    "quiCirujano",
    "pabellonCir"
})
public class ClsListaEquipo {

    @XmlElement(name = "CodInterv")
    protected String codInterv;
    @XmlElement(name = "PrimCirujano")
    protected String primCirujano;
    @XmlElement(name = "AnestPrimCirujano")
    protected String anestPrimCirujano;
    @XmlElement(name = "Anestesista")
    protected String anestesista;
    @XmlElement(name = "SegCirujano")
    protected String segCirujano;
    @XmlElement(name = "TerCirujano")
    protected String terCirujano;
    @XmlElement(name = "CuaCirujano")
    protected String cuaCirujano;
    @XmlElement(name = "QuiCirujano")
    protected String quiCirujano;
    @XmlElement(name = "PabellonCir")
    protected String pabellonCir;

    /**
     * Obtiene el valor de la propiedad codInterv.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodInterv() {
        return codInterv;
    }

    /**
     * Define el valor de la propiedad codInterv.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodInterv(String value) {
        this.codInterv = value;
    }

    /**
     * Obtiene el valor de la propiedad primCirujano.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimCirujano() {
        return primCirujano;
    }

    /**
     * Define el valor de la propiedad primCirujano.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimCirujano(String value) {
        this.primCirujano = value;
    }

    /**
     * Obtiene el valor de la propiedad anestPrimCirujano.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAnestPrimCirujano() {
        return anestPrimCirujano;
    }

    /**
     * Define el valor de la propiedad anestPrimCirujano.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAnestPrimCirujano(String value) {
        this.anestPrimCirujano = value;
    }

    /**
     * Obtiene el valor de la propiedad anestesista.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAnestesista() {
        return anestesista;
    }

    /**
     * Define el valor de la propiedad anestesista.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAnestesista(String value) {
        this.anestesista = value;
    }

    /**
     * Obtiene el valor de la propiedad segCirujano.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSegCirujano() {
        return segCirujano;
    }

    /**
     * Define el valor de la propiedad segCirujano.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSegCirujano(String value) {
        this.segCirujano = value;
    }

    /**
     * Obtiene el valor de la propiedad terCirujano.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTerCirujano() {
        return terCirujano;
    }

    /**
     * Define el valor de la propiedad terCirujano.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTerCirujano(String value) {
        this.terCirujano = value;
    }

    /**
     * Obtiene el valor de la propiedad cuaCirujano.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCuaCirujano() {
        return cuaCirujano;
    }

    /**
     * Define el valor de la propiedad cuaCirujano.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCuaCirujano(String value) {
        this.cuaCirujano = value;
    }

    /**
     * Obtiene el valor de la propiedad quiCirujano.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQuiCirujano() {
        return quiCirujano;
    }

    /**
     * Define el valor de la propiedad quiCirujano.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQuiCirujano(String value) {
        this.quiCirujano = value;
    }

    /**
     * Obtiene el valor de la propiedad pabellonCir.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPabellonCir() {
        return pabellonCir;
    }

    /**
     * Define el valor de la propiedad pabellonCir.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPabellonCir(String value) {
        this.pabellonCir = value;
    }

}
