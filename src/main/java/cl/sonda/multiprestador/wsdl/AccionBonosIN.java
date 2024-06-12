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
 * <p>Clase Java para AccionBonos_IN complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="AccionBonos_IN"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Usuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Clave" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Accion" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="ListaBonos" type="{http://tempuri.org/}ArrayOfDatoBono" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AccionBonos_IN", propOrder = {
    "usuario",
    "clave",
    "accion",
    "listaBonos"
})
public class AccionBonosIN {

    @XmlElement(name = "Usuario")
    protected String usuario;
    @XmlElement(name = "Clave")
    protected String clave;
    @XmlElement(name = "Accion")
    protected short accion;
    @XmlElement(name = "ListaBonos")
    protected ArrayOfDatoBono listaBonos;

    /**
     * Obtiene el valor de la propiedad usuario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Define el valor de la propiedad usuario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsuario(String value) {
        this.usuario = value;
    }

    /**
     * Obtiene el valor de la propiedad clave.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClave() {
        return clave;
    }

    /**
     * Define el valor de la propiedad clave.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClave(String value) {
        this.clave = value;
    }

    /**
     * Obtiene el valor de la propiedad accion.
     * 
     */
    public short getAccion() {
        return accion;
    }

    /**
     * Define el valor de la propiedad accion.
     * 
     */
    public void setAccion(short value) {
        this.accion = value;
    }

    /**
     * Obtiene el valor de la propiedad listaBonos.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfDatoBono }
     *     
     */
    public ArrayOfDatoBono getListaBonos() {
        return listaBonos;
    }

    /**
     * Define el valor de la propiedad listaBonos.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfDatoBono }
     *     
     */
    public void setListaBonos(ArrayOfDatoBono value) {
        this.listaBonos = value;
    }

}
