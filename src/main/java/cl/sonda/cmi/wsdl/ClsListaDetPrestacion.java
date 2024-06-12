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
 * <p>Clase Java para ClsListaDetPrestacion complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsListaDetPrestacion"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CorrPrestacion" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="CodPrestacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MtoValTot" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoCopago" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="GloError" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsListaDetPrestacion", propOrder = {
    "corrPrestacion",
    "codPrestacion",
    "mtoValTot",
    "mtoCopago",
    "estado",
    "gloError"
})
public class ClsListaDetPrestacion {

    @XmlElement(name = "CorrPrestacion")
    protected short corrPrestacion;
    @XmlElement(name = "CodPrestacion")
    protected String codPrestacion;
    @XmlElement(name = "MtoValTot")
    protected long mtoValTot;
    @XmlElement(name = "MtoCopago")
    protected long mtoCopago;
    @XmlElement(name = "Estado")
    protected short estado;
    @XmlElement(name = "GloError")
    protected String gloError;

    /**
     * Obtiene el valor de la propiedad corrPrestacion.
     * 
     */
    public short getCorrPrestacion() {
        return corrPrestacion;
    }

    /**
     * Define el valor de la propiedad corrPrestacion.
     * 
     */
    public void setCorrPrestacion(short value) {
        this.corrPrestacion = value;
    }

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
     * Obtiene el valor de la propiedad mtoValTot.
     * 
     */
    public long getMtoValTot() {
        return mtoValTot;
    }

    /**
     * Define el valor de la propiedad mtoValTot.
     * 
     */
    public void setMtoValTot(long value) {
        this.mtoValTot = value;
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
     * Obtiene el valor de la propiedad estado.
     * 
     */
    public short getEstado() {
        return estado;
    }

    /**
     * Define el valor de la propiedad estado.
     * 
     */
    public void setEstado(short value) {
        this.estado = value;
    }

    /**
     * Obtiene el valor de la propiedad gloError.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGloError() {
        return gloError;
    }

    /**
     * Define el valor de la propiedad gloError.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGloError(String value) {
        this.gloError = value;
    }

}
