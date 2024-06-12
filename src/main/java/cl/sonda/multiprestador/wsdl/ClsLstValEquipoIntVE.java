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
 * <p>Clase Java para ClsLstValEquipoIntVE complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ClsLstValEquipoIntVE"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ResultVal" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="GloValoriz" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CodPrestacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Recargo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Labor" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="RutPrestador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IndParti" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="Nivel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MtoArancel" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoTotal" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoBonif" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoCopago" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="MtoPrestamo" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="CodCiaSeg" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="GloCiaSeg" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MtoApoSeg" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClsLstValEquipoIntVE", propOrder = {
    "resultVal",
    "gloValoriz",
    "codPrestacion",
    "recargo",
    "labor",
    "rutPrestador",
    "indParti",
    "nivel",
    "mtoArancel",
    "mtoTotal",
    "mtoBonif",
    "mtoCopago",
    "mtoPrestamo",
    "codCiaSeg",
    "gloCiaSeg",
    "mtoApoSeg"
})
public class ClsLstValEquipoIntVE {

    @XmlElement(name = "ResultVal")
    protected short resultVal;
    @XmlElement(name = "GloValoriz")
    protected String gloValoriz;
    @XmlElement(name = "CodPrestacion")
    protected String codPrestacion;
    @XmlElement(name = "Recargo")
    protected String recargo;
    @XmlElement(name = "Labor")
    protected short labor;
    @XmlElement(name = "RutPrestador")
    protected String rutPrestador;
    @XmlElement(name = "IndParti")
    protected short indParti;
    @XmlElement(name = "Nivel")
    protected String nivel;
    @XmlElement(name = "MtoArancel")
    protected long mtoArancel;
    @XmlElement(name = "MtoTotal")
    protected long mtoTotal;
    @XmlElement(name = "MtoBonif")
    protected long mtoBonif;
    @XmlElement(name = "MtoCopago")
    protected long mtoCopago;
    @XmlElement(name = "MtoPrestamo")
    protected long mtoPrestamo;
    @XmlElement(name = "CodCiaSeg")
    protected int codCiaSeg;
    @XmlElement(name = "GloCiaSeg")
    protected String gloCiaSeg;
    @XmlElement(name = "MtoApoSeg")
    protected long mtoApoSeg;

    /**
     * Obtiene el valor de la propiedad resultVal.
     * 
     */
    public short getResultVal() {
        return resultVal;
    }

    /**
     * Define el valor de la propiedad resultVal.
     * 
     */
    public void setResultVal(short value) {
        this.resultVal = value;
    }

    /**
     * Obtiene el valor de la propiedad gloValoriz.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGloValoriz() {
        return gloValoriz;
    }

    /**
     * Define el valor de la propiedad gloValoriz.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGloValoriz(String value) {
        this.gloValoriz = value;
    }

    /**
     * Obtiene el valor de la propiedad codPrestacion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodPrestacion() {
        return codPrestacion;
    }

    /**
     * Define el valor de la propiedad codPrestacion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodPrestacion(String value) {
        this.codPrestacion = value;
    }

    /**
     * Obtiene el valor de la propiedad recargo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRecargo() {
        return recargo;
    }

    /**
     * Define el valor de la propiedad recargo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRecargo(String value) {
        this.recargo = value;
    }

    /**
     * Obtiene el valor de la propiedad labor.
     * 
     */
    public short getLabor() {
        return labor;
    }

    /**
     * Define el valor de la propiedad labor.
     * 
     */
    public void setLabor(short value) {
        this.labor = value;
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
     * Obtiene el valor de la propiedad indParti.
     * 
     */
    public short getIndParti() {
        return indParti;
    }

    /**
     * Define el valor de la propiedad indParti.
     * 
     */
    public void setIndParti(short value) {
        this.indParti = value;
    }

    /**
     * Obtiene el valor de la propiedad nivel.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNivel() {
        return nivel;
    }

    /**
     * Define el valor de la propiedad nivel.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNivel(String value) {
        this.nivel = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoArancel.
     * 
     */
    public long getMtoArancel() {
        return mtoArancel;
    }

    /**
     * Define el valor de la propiedad mtoArancel.
     * 
     */
    public void setMtoArancel(long value) {
        this.mtoArancel = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoTotal.
     * 
     */
    public long getMtoTotal() {
        return mtoTotal;
    }

    /**
     * Define el valor de la propiedad mtoTotal.
     * 
     */
    public void setMtoTotal(long value) {
        this.mtoTotal = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoBonif.
     * 
     */
    public long getMtoBonif() {
        return mtoBonif;
    }

    /**
     * Define el valor de la propiedad mtoBonif.
     * 
     */
    public void setMtoBonif(long value) {
        this.mtoBonif = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoCopago.
     * 
     */
    public long getMtoCopago() {
        return mtoCopago;
    }

    /**
     * Define el valor de la propiedad mtoCopago.
     * 
     */
    public void setMtoCopago(long value) {
        this.mtoCopago = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoPrestamo.
     * 
     */
    public long getMtoPrestamo() {
        return mtoPrestamo;
    }

    /**
     * Define el valor de la propiedad mtoPrestamo.
     * 
     */
    public void setMtoPrestamo(long value) {
        this.mtoPrestamo = value;
    }

    /**
     * Obtiene el valor de la propiedad codCiaSeg.
     * 
     */
    public int getCodCiaSeg() {
        return codCiaSeg;
    }

    /**
     * Define el valor de la propiedad codCiaSeg.
     * 
     */
    public void setCodCiaSeg(int value) {
        this.codCiaSeg = value;
    }

    /**
     * Obtiene el valor de la propiedad gloCiaSeg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGloCiaSeg() {
        return gloCiaSeg;
    }

    /**
     * Define el valor de la propiedad gloCiaSeg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGloCiaSeg(String value) {
        this.gloCiaSeg = value;
    }

    /**
     * Obtiene el valor de la propiedad mtoApoSeg.
     * 
     */
    public long getMtoApoSeg() {
        return mtoApoSeg;
    }

    /**
     * Define el valor de la propiedad mtoApoSeg.
     * 
     */
    public void setMtoApoSeg(long value) {
        this.mtoApoSeg = value;
    }

}
