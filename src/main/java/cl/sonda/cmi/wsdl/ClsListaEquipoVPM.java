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
 * <p>Clase Java para ClsListaEquipoVPM complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsListaEquipoVPM"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CodIntervencion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Recargo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IndBilVid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Labor" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="RutPrestador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IndParti" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsListaEquipoVPM", propOrder = {
    "codIntervencion",
    "recargo",
    "indBilVid",
    "labor",
    "rutPrestador",
    "indParti"
})
public class ClsListaEquipoVPM {

    @XmlElement(name = "CodIntervencion")
    protected String codIntervencion;
    @XmlElement(name = "Recargo")
    protected String recargo;
    @XmlElement(name = "IndBilVid")
    protected String indBilVid;
    @XmlElement(name = "Labor")
    protected short labor;
    @XmlElement(name = "RutPrestador")
    protected String rutPrestador;
    @XmlElement(name = "IndParti")
    protected String indParti;

    /**
     * Obtiene el valor de la propiedad codIntervencion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodIntervencion() {
        return codIntervencion;
    }

    /**
     * Define el valor de la propiedad codIntervencion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodIntervencion(String value) {
        this.codIntervencion = value;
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
     * Obtiene el valor de la propiedad indBilVid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIndBilVid() {
        return indBilVid;
    }

    /**
     * Define el valor de la propiedad indBilVid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIndBilVid(String value) {
        this.indBilVid = value;
    }

    /**
     * Obtiene el valor de la propiedad labor.
     * 
     */
    public short getLabor() {
        return labor;
    }

    /**
     * Define el valor de la propiedad labor.
     * 
     */
    public void setLabor(short value) {
        this.labor = value;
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
     * Obtiene el valor de la propiedad indParti.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIndParti() {
        return indParti;
    }

    /**
     * Define el valor de la propiedad indParti.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIndParti(String value) {
        this.indParti = value;
    }

}
