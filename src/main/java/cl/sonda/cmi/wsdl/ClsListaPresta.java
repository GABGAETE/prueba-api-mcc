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
 * <p>Clase Java para ClsListaPresta complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsListaPresta"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CorrPrestacion" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="CodPrestacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Cantidad" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="Recargo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutPrestador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsListaPresta", propOrder = {
    "corrPrestacion",
    "codPrestacion",
    "cantidad",
    "recargo",
    "rutPrestador"
})
public class ClsListaPresta {

    @XmlElement(name = "CorrPrestacion")
    protected short corrPrestacion;
    @XmlElement(name = "CodPrestacion")
    protected String codPrestacion;
    @XmlElement(name = "Cantidad")
    protected short cantidad;
    @XmlElement(name = "Recargo")
    protected String recargo;
    @XmlElement(name = "RutPrestador")
    protected String rutPrestador;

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

}
