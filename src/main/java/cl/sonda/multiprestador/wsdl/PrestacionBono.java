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
 * <p>Clase Java para PrestacionBono complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="PrestacionBono"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="PrestacionCod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PrestacionGlosa" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Cantidad" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="Recargo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MtoTotal" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoBonificado" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoCopago" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoPrestamo" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="CiaSeguroCod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MtoSeguro" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="EstadoPrestCod" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PrestacionBono", propOrder = {
    "prestacionCod",
    "prestacionGlosa",
    "cantidad",
    "recargo",
    "mtoTotal",
    "mtoBonificado",
    "mtoCopago",
    "mtoPrestamo",
    "ciaSeguroCod",
    "mtoSeguro",
    "estadoPrestCod"
})
public class PrestacionBono {

    @XmlElement(name = "PrestacionCod")
    protected String prestacionCod;
    @XmlElement(name = "PrestacionGlosa")
    protected String prestacionGlosa;
    @XmlElement(name = "Cantidad")
    protected short cantidad;
    @XmlElement(name = "Recargo")
    protected String recargo;
    @XmlElement(name = "MtoTotal")
    protected long mtoTotal;
    @XmlElement(name = "MtoBonificado")
    protected long mtoBonificado;
    @XmlElement(name = "MtoCopago")
    protected long mtoCopago;
    @XmlElement(name = "MtoPrestamo")
    protected long mtoPrestamo;
    @XmlElement(name = "CiaSeguroCod")
    protected String ciaSeguroCod;
    @XmlElement(name = "MtoSeguro")
    protected long mtoSeguro;
    @XmlElement(name = "EstadoPrestCod")
    protected short estadoPrestCod;

    /**
     * Obtiene el valor de la propiedad prestacionCod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrestacionCod() {
        return prestacionCod;
    }

    /**
     * Define el valor de la propiedad prestacionCod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrestacionCod(String value) {
        this.prestacionCod = value;
    }

    /**
     * Obtiene el valor de la propiedad prestacionGlosa.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrestacionGlosa() {
        return prestacionGlosa;
    }

    /**
     * Define el valor de la propiedad prestacionGlosa.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrestacionGlosa(String value) {
        this.prestacionGlosa = value;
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
     * Obtiene el valor de la propiedad mtoBonificado.
     * 
     */
    public long getMtoBonificado() {
        return mtoBonificado;
    }

    /**
     * Define el valor de la propiedad mtoBonificado.
     * 
     */
    public void setMtoBonificado(long value) {
        this.mtoBonificado = value;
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
     * Obtiene el valor de la propiedad ciaSeguroCod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCiaSeguroCod() {
        return ciaSeguroCod;
    }

    /**
     * Define el valor de la propiedad ciaSeguroCod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCiaSeguroCod(String value) {
        this.ciaSeguroCod = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoSeguro.
     * 
     */
    public long getMtoSeguro() {
        return mtoSeguro;
    }

    /**
     * Define el valor de la propiedad mtoSeguro.
     * 
     */
    public void setMtoSeguro(long value) {
        this.mtoSeguro = value;
    }

    /**
     * Obtiene el valor de la propiedad estadoPrestCod.
     * 
     */
    public short getEstadoPrestCod() {
        return estadoPrestCod;
    }

    /**
     * Define el valor de la propiedad estadoPrestCod.
     * 
     */
    public void setEstadoPrestCod(short value) {
        this.estadoPrestCod = value;
    }

}
