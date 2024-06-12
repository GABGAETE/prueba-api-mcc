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
 * <p>Clase Java para ClsListaPrestaWsCE complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsListaPrestaWsCE"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CodPrestacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GloPrestacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Cantidad" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="Recargo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MtoTotal" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoBonif" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoCopago" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoPrestamo" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="CodCiaSeg" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="MtoApoSeg" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsListaPrestaWsCE", propOrder = {
    "codPrestacion",
    "gloPrestacion",
    "cantidad",
    "recargo",
    "mtoTotal",
    "mtoBonif",
    "mtoCopago",
    "mtoPrestamo",
    "codCiaSeg",
    "mtoApoSeg"
})
public class ClsListaPrestaWsCE {

    @XmlElement(name = "CodPrestacion")
    protected String codPrestacion;
    @XmlElement(name = "GloPrestacion")
    protected String gloPrestacion;
    @XmlElement(name = "Cantidad")
    protected short cantidad;
    @XmlElement(name = "Recargo")
    protected String recargo;
    @XmlElement(name = "MtoTotal")
    protected long mtoTotal;
    @XmlElement(name = "MtoBonif")
    protected long mtoBonif;
    @XmlElement(name = "MtoCopago")
    protected long mtoCopago;
    @XmlElement(name = "MtoPrestamo")
    protected long mtoPrestamo;
    @XmlElement(name = "CodCiaSeg")
    protected int codCiaSeg;
    @XmlElement(name = "MtoApoSeg")
    protected long mtoApoSeg;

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

    /**
     * Obtiene el valor de la propiedad codCiaSeg.
     * 
     */
    public int getCodCiaSeg() {
        return codCiaSeg;
    }

    /**
     * Define el valor de la propiedad codCiaSeg.
     * 
     */
    public void setCodCiaSeg(int value) {
        this.codCiaSeg = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoApoSeg.
     * 
     */
    public long getMtoApoSeg() {
        return mtoApoSeg;
    }

    /**
     * Define el valor de la propiedad mtoApoSeg.
     * 
     */
    public void setMtoApoSeg(long value) {
        this.mtoApoSeg = value;
    }

}
