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
 * <p>Clase Java para ArrayOfClsListaEquipoVPV complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfClsListaEquipoVPV"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ClsListaEquipoVPV" type="{http://tempuri.org/}ClsListaEquipoVPV" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfClsListaEquipoVPV", propOrder = {
    "clsListaEquipoVPV"
})
public class ArrayOfClsListaEquipoVPV {

    @XmlElement(name = "ClsListaEquipoVPV", nillable = true)
    protected List<ClsListaEquipoVPV> clsListaEquipoVPV;

    /**
     * Gets the value of the clsListaEquipoVPV property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the clsListaEquipoVPV property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getClsListaEquipoVPV().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ClsListaEquipoVPV }
     * 
     * 
     */
    public List<ClsListaEquipoVPV> getClsListaEquipoVPV() {
        if (clsListaEquipoVPV == null) {
            clsListaEquipoVPV = new ArrayList<ClsListaEquipoVPV>();
        }
        return this.clsListaEquipoVPV;
    }

}
