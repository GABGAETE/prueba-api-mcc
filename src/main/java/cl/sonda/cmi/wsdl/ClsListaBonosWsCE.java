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
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Clase Java para ClsListaBonosWsCE complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsListaBonosWsCE"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="FolioBono" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="FecEmision" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="Recargo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutCotizante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutBeneficiario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutPrestador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Nivel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MtoTotal" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoBonif" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoCopago" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoPrestamo" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="ListaPresta" type="{http://tempuri.org/}ArrayOfClsListaPrestaWsCE" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsListaBonosWsCE", propOrder = {
    "folioBono",
    "fecEmision",
    "recargo",
    "rutCotizante",
    "rutBeneficiario",
    "rutPrestador",
    "nivel",
    "mtoTotal",
    "mtoBonif",
    "mtoCopago",
    "mtoPrestamo",
    "listaPresta"
})
public class ClsListaBonosWsCE {

    @XmlElement(name = "FolioBono")
    protected long folioBono;
    @XmlElement(name = "FecEmision", required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fecEmision;
    @XmlElement(name = "Recargo")
    protected String recargo;
    @XmlElement(name = "RutCotizante")
    protected String rutCotizante;
    @XmlElement(name = "RutBeneficiario")
    protected String rutBeneficiario;
    @XmlElement(name = "RutPrestador")
    protected String rutPrestador;
    @XmlElement(name = "Nivel")
    protected String nivel;
    @XmlElement(name = "MtoTotal")
    protected long mtoTotal;
    @XmlElement(name = "MtoBonif")
    protected long mtoBonif;
    @XmlElement(name = "MtoCopago")
    protected long mtoCopago;
    @XmlElement(name = "MtoPrestamo")
    protected long mtoPrestamo;
    @XmlElement(name = "ListaPresta")
    protected ArrayOfClsListaPrestaWsCE listaPresta;

    /**
     * Obtiene el valor de la propiedad folioBono.
     * 
     */
    public long getFolioBono() {
        return folioBono;
    }

    /**
     * Define el valor de la propiedad folioBono.
     * 
     */
    public void setFolioBono(long value) {
        this.folioBono = value;
    }

    /**
     * Obtiene el valor de la propiedad fecEmision.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFecEmision() {
        return fecEmision;
    }

    /**
     * Define el valor de la propiedad fecEmision.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFecEmision(XMLGregorianCalendar value) {
        this.fecEmision = value;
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
     * Obtiene el valor de la propiedad rutCotizante.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRutCotizante() {
        return rutCotizante;
    }

    /**
     * Define el valor de la propiedad rutCotizante.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRutCotizante(String value) {
        this.rutCotizante = value;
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
     * Obtiene el valor de la propiedad listaPresta.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsListaPrestaWsCE }
     *     
     */
    public ArrayOfClsListaPrestaWsCE getListaPresta() {
        return listaPresta;
    }

    /**
     * Define el valor de la propiedad listaPresta.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsListaPrestaWsCE }
     *     
     */
    public void setListaPresta(ArrayOfClsListaPrestaWsCE value) {
        this.listaPresta = value;
    }

}
