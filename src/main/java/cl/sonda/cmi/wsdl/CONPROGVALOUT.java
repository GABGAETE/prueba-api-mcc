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
 * <p>Clase Java para CONPROGVAL_OUT complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="CONPROGVAL_OUT"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="GloEstado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ListaPresta" type="{http://tempuri.org/}ArrayOfClsListaPrestaCPV" minOccurs="0"/&gt;
 *         &lt;element name="ListaEquipo" type="{http://tempuri.org/}ArrayOfClsListaEquipoCPV" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CONPROGVAL_OUT", propOrder = {
    "estado",
    "gloEstado",
    "listaPresta",
    "listaEquipo"
})
public class CONPROGVALOUT {

    @XmlElement(name = "Estado")
    protected short estado;
    @XmlElement(name = "GloEstado")
    protected String gloEstado;
    @XmlElement(name = "ListaPresta")
    protected ArrayOfClsListaPrestaCPV listaPresta;
    @XmlElement(name = "ListaEquipo")
    protected ArrayOfClsListaEquipoCPV listaEquipo;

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
     * Obtiene el valor de la propiedad listaPresta.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsListaPrestaCPV }
     *     
     */
    public ArrayOfClsListaPrestaCPV getListaPresta() {
        return listaPresta;
    }

    /**
     * Define el valor de la propiedad listaPresta.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsListaPrestaCPV }
     *     
     */
    public void setListaPresta(ArrayOfClsListaPrestaCPV value) {
        this.listaPresta = value;
    }

    /**
     * Obtiene el valor de la propiedad listaEquipo.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsListaEquipoCPV }
     *     
     */
    public ArrayOfClsListaEquipoCPV getListaEquipo() {
        return listaEquipo;
    }

    /**
     * Define el valor de la propiedad listaEquipo.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsListaEquipoCPV }
     *     
     */
    public void setListaEquipo(ArrayOfClsListaEquipoCPV value) {
        this.listaEquipo = value;
    }

}
