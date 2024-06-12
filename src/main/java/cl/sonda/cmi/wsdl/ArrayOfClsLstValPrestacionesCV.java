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
 * <p>Clase Java para ArrayOfClsLstValPrestacionesCV complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfClsLstValPrestacionesCV"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ClsLstValPrestacionesCV" type="{http://tempuri.org/}ClsLstValPrestacionesCV" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfClsLstValPrestacionesCV", propOrder = {
    "clsLstValPrestacionesCV"
})
public class ArrayOfClsLstValPrestacionesCV {

    @XmlElement(name = "ClsLstValPrestacionesCV", nillable = true)
    protected List<ClsLstValPrestacionesCV> clsLstValPrestacionesCV;

    /**
     * Gets the value of the clsLstValPrestacionesCV property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the clsLstValPrestacionesCV property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClsLstValPrestacionesCV().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ClsLstValPrestacionesCV }
     * 
     * 
     */
    public List<ClsLstValPrestacionesCV> getClsLstValPrestacionesCV() {
        if (clsLstValPrestacionesCV == null) {
            clsLstValPrestacionesCV = new ArrayList<ClsLstValPrestacionesCV>();
        }
        return this.clsLstValPrestacionesCV;
    }

}
