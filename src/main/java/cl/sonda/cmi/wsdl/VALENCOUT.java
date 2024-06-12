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
 * <p>Clase Java para VALENC_OUT complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="VALENC_OUT"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="GloEstado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CodigoValor" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="LstValPresta" type="{http://tempuri.org/}ArrayOfClsLstValPrestacionesVE" minOccurs="0"/&gt;
 *         &lt;element name="LstValEquipo" type="{http://tempuri.org/}ArrayOfClsLstValEquipoVE" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VALENC_OUT", propOrder = {
    "estado",
    "gloEstado",
    "codigoValor",
    "lstValPresta",
    "lstValEquipo"
})
public class VALENCOUT {

    @XmlElement(name = "Estado")
    protected short estado;
    @XmlElement(name = "GloEstado")
    protected String gloEstado;
    @XmlElement(name = "CodigoValor")
    protected long codigoValor;
    @XmlElement(name = "LstValPresta")
    protected ArrayOfClsLstValPrestacionesVE lstValPresta;
    @XmlElement(name = "LstValEquipo")
    protected ArrayOfClsLstValEquipoVE lstValEquipo;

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
     * Obtiene el valor de la propiedad codigoValor.
     * 
     */
    public long getCodigoValor() {
        return codigoValor;
    }

    /**
     * Define el valor de la propiedad codigoValor.
     * 
     */
    public void setCodigoValor(long value) {
        this.codigoValor = value;
    }

    /**
     * Obtiene el valor de la propiedad lstValPresta.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsLstValPrestacionesVE }
     *     
     */
    public ArrayOfClsLstValPrestacionesVE getLstValPresta() {
        return lstValPresta;
    }

    /**
     * Define el valor de la propiedad lstValPresta.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsLstValPrestacionesVE }
     *     
     */
    public void setLstValPresta(ArrayOfClsLstValPrestacionesVE value) {
        this.lstValPresta = value;
    }

    /**
     * Obtiene el valor de la propiedad lstValEquipo.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsLstValEquipoVE }
     *     
     */
    public ArrayOfClsLstValEquipoVE getLstValEquipo() {
        return lstValEquipo;
    }

    /**
     * Define el valor de la propiedad lstValEquipo.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsLstValEquipoVE }
     *     
     */
    public void setLstValEquipo(ArrayOfClsLstValEquipoVE value) {
        this.lstValEquipo = value;
    }

}
