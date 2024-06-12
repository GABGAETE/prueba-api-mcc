//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.11 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2021.03.23 a las 01:21:27 AM CLST 
//


package cl.sonda.cmi.wsdl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfClsListaPrestaVPM complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfClsListaPrestaVPM"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ClsListaPrestaVPM" type="{http://tempuri.org/}ClsListaPrestaVPM" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfClsListaPrestaVPM", propOrder = {
    "clsListaPrestaVPM"
})
public class ArrayOfClsListaPrestaVPM {

    @XmlElement(name = "ClsListaPrestaVPM", nillable = true)
    protected List<ClsListaPrestaVPM> clsListaPrestaVPM;

    /**
     * Gets the value of the clsListaPrestaVPM property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the clsListaPrestaVPM property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClsListaPrestaVPM().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ClsListaPrestaVPM }
     * 
     * 
     */
    public List<ClsListaPrestaVPM> getClsListaPrestaVPM() {
        if (clsListaPrestaVPM == null) {
            clsListaPrestaVPM = new ArrayList<ClsListaPrestaVPM>();
        }
        return this.clsListaPrestaVPM;
    }

}
