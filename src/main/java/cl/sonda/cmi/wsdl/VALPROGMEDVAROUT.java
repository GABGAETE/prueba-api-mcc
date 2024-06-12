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
 * <p>Clase Java para VALPROGMEDVAR_OUT complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="VALPROGMEDVAR_OUT"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="GloEstado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ListaErrores" type="{http://tempuri.org/}ArrayOfClsListaErroresVPV" minOccurs="0"/&gt;
 *         &lt;element name="NumProgMed" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VALPROGMEDVAR_OUT", propOrder = {
    "estado",
    "gloEstado",
    "listaErrores",
    "numProgMed"
})
public class VALPROGMEDVAROUT {

    @XmlElement(name = "Estado")
    protected short estado;
    @XmlElement(name = "GloEstado")
    protected String gloEstado;
    @XmlElement(name = "ListaErrores")
    protected ArrayOfClsListaErroresVPV listaErrores;
    @XmlElement(name = "NumProgMed")
    protected long numProgMed;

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
     * Obtiene el valor de la propiedad gloEstado.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGloEstado() {
        return gloEstado;
    }

    /**
     * Define el valor de la propiedad gloEstado.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGloEstado(String value) {
        this.gloEstado = value;
    }

    /**
     * Obtiene el valor de la propiedad listaErrores.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsListaErroresVPV }
     *     
     */
    public ArrayOfClsListaErroresVPV getListaErrores() {
        return listaErrores;
    }

    /**
     * Define el valor de la propiedad listaErrores.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsListaErroresVPV }
     *     
     */
    public void setListaErrores(ArrayOfClsListaErroresVPV value) {
        this.listaErrores = value;
    }

    /**
     * Obtiene el valor de la propiedad numProgMed.
     * 
     */
    public long getNumProgMed() {
        return numProgMed;
    }

    /**
     * Define el valor de la propiedad numProgMed.
     * 
     */
    public void setNumProgMed(long value) {
        this.numProgMed = value;
    }

}
