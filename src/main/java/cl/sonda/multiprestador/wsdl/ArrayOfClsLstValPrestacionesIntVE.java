//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.11 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2022.10.03 a las 02:51:29 PM CLST 
//


package cl.sonda.multiprestador.wsdl;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ArrayOfClsLstValPrestacionesIntVE complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfClsLstValPrestacionesIntVE"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ClsLstValPrestacionesIntVE" type="{http://tempuri.org/}ClsLstValPrestacionesIntVE" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfClsLstValPrestacionesIntVE", propOrder = {
    "clsLstValPrestacionesIntVE"
})
public class ArrayOfClsLstValPrestacionesIntVE {

    @XmlElement(name = "ClsLstValPrestacionesIntVE", nillable = true)
    protected List<ClsLstValPrestacionesIntVE> clsLstValPrestacionesIntVE;

    /**
     * Gets the value of the clsLstValPrestacionesIntVE property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the clsLstValPrestacionesIntVE property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClsLstValPrestacionesIntVE().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ClsLstValPrestacionesIntVE }
     * 
     * 
     */
    public List<ClsLstValPrestacionesIntVE> getClsLstValPrestacionesIntVE() {
        if (clsLstValPrestacionesIntVE == null) {
            clsLstValPrestacionesIntVE = new ArrayList<ClsLstValPrestacionesIntVE>();
        }
        return this.clsLstValPrestacionesIntVE;
    }

}
