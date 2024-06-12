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
 * <p>Clase Java para ActivaEnc_IN complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ActivaEnc_IN"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="TipoEncuentro" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="CodUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ClaveUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutPrestador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ListaBonos" type="{http://tempuri.org/}ArrayOfClsListaBonosAc" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ActivaEnc_IN", propOrder = {
    "tipoEncuentro",
    "codUsuario",
    "claveUsuario",
    "rutPrestador",
    "listaBonos"
})
public class ActivaEncIN {

    @XmlElement(name = "TipoEncuentro")
    protected short tipoEncuentro;
    @XmlElement(name = "CodUsuario")
    protected String codUsuario;
    @XmlElement(name = "ClaveUsuario")
    protected String claveUsuario;
    @XmlElement(name = "RutPrestador")
    protected String rutPrestador;
    @XmlElement(name = "ListaBonos")
    protected ArrayOfClsListaBonosAc listaBonos;

    /**
     * Obtiene el valor de la propiedad tipoEncuentro.
     * 
     */
    public short getTipoEncuentro() {
        return tipoEncuentro;
    }

    /**
     * Define el valor de la propiedad tipoEncuentro.
     * 
     */
    public void setTipoEncuentro(short value) {
        this.tipoEncuentro = value;
    }

    /**
     * Obtiene el valor de la propiedad codUsuario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodUsuario() {
        return codUsuario;
    }

    /**
     * Define el valor de la propiedad codUsuario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodUsuario(String value) {
        this.codUsuario = value;
    }

    /**
     * Obtiene el valor de la propiedad claveUsuario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClaveUsuario() {
        return claveUsuario;
    }

    /**
     * Define el valor de la propiedad claveUsuario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClaveUsuario(String value) {
        this.claveUsuario = value;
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
     * Obtiene el valor de la propiedad listaBonos.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsListaBonosAc }
     *     
     */
    public ArrayOfClsListaBonosAc getListaBonos() {
        return listaBonos;
    }

    /**
     * Define el valor de la propiedad listaBonos.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsListaBonosAc }
     *     
     */
    public void setListaBonos(ArrayOfClsListaBonosAc value) {
        this.listaBonos = value;
    }

}
