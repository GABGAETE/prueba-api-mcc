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
 * <p>Clase Java para ConfPagoBonos_OUT complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ConfPagoBonos_OUT"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="EstadoGlosa" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ListaBonos" type="{http://tempuri.org/}ArrayOfConfResultadoBono" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConfPagoBonos_OUT", propOrder = {
    "estado",
    "estadoGlosa",
    "listaBonos"
})
public class ConfPagoBonosOUT {

    @XmlElement(name = "Estado")
    protected short estado;
    @XmlElement(name = "EstadoGlosa")
    protected String estadoGlosa;
    @XmlElement(name = "ListaBonos")
    protected ArrayOfConfResultadoBono listaBonos;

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
     * Obtiene el valor de la propiedad estadoGlosa.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstadoGlosa() {
        return estadoGlosa;
    }

    /**
     * Define el valor de la propiedad estadoGlosa.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstadoGlosa(String value) {
        this.estadoGlosa = value;
    }

    /**
     * Obtiene el valor de la propiedad listaBonos.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfConfResultadoBono }
     *     
     */
    public ArrayOfConfResultadoBono getListaBonos() {
        return listaBonos;
    }

    /**
     * Define el valor de la propiedad listaBonos.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfConfResultadoBono }
     *     
     */
    public void setListaBonos(ArrayOfConfResultadoBono value) {
        this.listaBonos = value;
    }

}
