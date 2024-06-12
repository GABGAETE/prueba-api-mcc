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
 * <p>Clase Java para ClsListaPrestaCPV complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsListaPrestaCPV"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CodPrestacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GloPrestacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Cantidad" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="Recargo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutPrestador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Nivel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MtoArancel" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoTotal" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoBonif" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoCopago" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoPrestamo" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsListaPrestaCPV", propOrder = {
    "codPrestacion",
    "gloPrestacion",
    "cantidad",
    "recargo",
    "rutPrestador",
    "nivel",
    "mtoArancel",
    "mtoTotal",
    "mtoBonif",
    "mtoCopago",
    "mtoPrestamo"
})
public class ClsListaPrestaCPV {

    @XmlElement(name = "CodPrestacion")
    protected String codPrestacion;
    @XmlElement(name = "GloPrestacion")
    protected String gloPrestacion;
    @XmlElement(name = "Cantidad")
    protected short cantidad;
    @XmlElement(name = "Recargo")
    protected String recargo;
    @XmlElement(name = "RutPrestador")
    protected String rutPrestador;
    @XmlElement(name = "Nivel")
    protected String nivel;
    @XmlElement(name = "MtoArancel")
    protected long mtoArancel;
    @XmlElement(name = "MtoTotal")
    protected long mtoTotal;
    @XmlElement(name = "MtoBonif")
    protected long mtoBonif;
    @XmlElement(name = "MtoCopago")
    protected long mtoCopago;
    @XmlElement(name = "MtoPrestamo")
    protected long mtoPrestamo;

    /**
     * Obtiene el valor de la propiedad codPrestacion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodPrestacion() {
        return codPrestacion;
    }

    /**
     * Define el valor de la propiedad codPrestacion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodPrestacion(String value) {
        this.codPrestacion = value;
    }

    /**
     * Obtiene el valor de la propiedad gloPrestacion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGloPrestacion() {
        return gloPrestacion;
    }

    /**
     * Define el valor de la propiedad gloPrestacion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGloPrestacion(String value) {
        this.gloPrestacion = value;
    }

    /**
     * Obtiene el valor de la propiedad cantidad.
     * 
     */
    public short getCantidad() {
        return cantidad;
    }

    /**
     * Define el valor de la propiedad cantidad.
     * 
     */
    public void setCantidad(short value) {
        this.cantidad = value;
    }

    /**
     * Obtiene el valor de la propiedad recargo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRecargo() {
        return recargo;
    }

    /**
     * Define el valor de la propiedad recargo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRecargo(String value) {
        this.recargo = value;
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
     * Obtiene el valor de la propiedad nivel.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNivel() {
        return nivel;
    }

    /**
     * Define el valor de la propiedad nivel.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNivel(String value) {
        this.nivel = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoArancel.
     * 
     */
    public long getMtoArancel() {
        return mtoArancel;
    }

    /**
     * Define el valor de la propiedad mtoArancel.
     * 
     */
    public void setMtoArancel(long value) {
        this.mtoArancel = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoTotal.
     * 
     */
    public long getMtoTotal() {
        return mtoTotal;
    }

    /**
     * Define el valor de la propiedad mtoTotal.
     * 
     */
    public void setMtoTotal(long value) {
        this.mtoTotal = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoBonif.
     * 
     */
    public long getMtoBonif() {
        return mtoBonif;
    }

    /**
     * Define el valor de la propiedad mtoBonif.
     * 
     */
    public void setMtoBonif(long value) {
        this.mtoBonif = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoCopago.
     * 
     */
    public long getMtoCopago() {
        return mtoCopago;
    }

    /**
     * Define el valor de la propiedad mtoCopago.
     * 
     */
    public void setMtoCopago(long value) {
        this.mtoCopago = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoPrestamo.
     * 
     */
    public long getMtoPrestamo() {
        return mtoPrestamo;
    }

    /**
     * Define el valor de la propiedad mtoPrestamo.
     * 
     */
    public void setMtoPrestamo(long value) {
        this.mtoPrestamo = value;
    }

}
