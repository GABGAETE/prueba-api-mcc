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
 * <p>Clase Java para ClsListaBonosAc complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsListaBonosAc"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="FolioBono" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="CodCIE10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsListaBonosAc", propOrder = {
    "folioBono",
    "codCIE10"
})
public class ClsListaBonosAc {

    @XmlElement(name = "FolioBono")
    protected long folioBono;
    @XmlElement(name = "CodCIE10")
    protected String codCIE10;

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
     * Obtiene el valor de la propiedad codCIE10.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodCIE10() {
        return codCIE10;
    }

    /**
     * Define el valor de la propiedad codCIE10.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodCIE10(String value) {
        this.codCIE10 = value;
    }

}
