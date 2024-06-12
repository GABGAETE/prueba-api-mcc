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
 * <p>Clase Java para ArrayOfClsLstValEquipoCV complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfClsLstValEquipoCV"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ClsLstValEquipoCV" type="{http://tempuri.org/}ClsLstValEquipoCV" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfClsLstValEquipoCV", propOrder = {
    "clsLstValEquipoCV"
})
public class ArrayOfClsLstValEquipoCV {

    @XmlElement(name = "ClsLstValEquipoCV", nillable = true)
    protected List<ClsLstValEquipoCV> clsLstValEquipoCV;

    /**
     * Gets the value of the clsLstValEquipoCV property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the clsLstValEquipoCV property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClsLstValEquipoCV().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ClsLstValEquipoCV }
     * 
     * 
     */
    public List<ClsLstValEquipoCV> getClsLstValEquipoCV() {
        if (clsLstValEquipoCV == null) {
            clsLstValEquipoCV = new ArrayList<ClsLstValEquipoCV>();
        }
        return this.clsLstValEquipoCV;
    }

}
