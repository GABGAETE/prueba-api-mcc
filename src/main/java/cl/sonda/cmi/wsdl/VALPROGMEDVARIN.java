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
 * <p>Clase Java para VALPROGMEDVAR_IN complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="VALPROGMEDVAR_IN"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="OrigProg" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="CodUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ClaveUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FolioPrograma" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="FolioPasComple" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="ExtHomLugarConvenio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ExtSucVenta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutPrestador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutBeneficiario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RutTratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NomTratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="MailNotif" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FechaIngreso" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FechaAlta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NroDias" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="CodDiagno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="GlosaDiagnostico" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CopMaiPost" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="PorcPrimInter" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="PorcSegInter" type="{http://www.w3.org/2001/XMLSchema}short"/&gt;
 *         &lt;element name="RutCajero" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ListaPresta" type="{http://tempuri.org/}ArrayOfClsListaPrestaVPV" minOccurs="0"/&gt;
 *         &lt;element name="ListaEquipo" type="{http://tempuri.org/}ArrayOfClsListaEquipoVPV" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VALPROGMEDVAR_IN", propOrder = {
    "origProg",
    "codUsuario",
    "claveUsuario",
    "folioPrograma",
    "folioPasComple",
    "extHomLugarConvenio",
    "extSucVenta",
    "rutPrestador",
    "rutBeneficiario",
    "rutTratante",
    "nomTratante",
    "mailNotif",
    "fechaIngreso",
    "fechaAlta",
    "nroDias",
    "codDiagno",
    "glosaDiagnostico",
    "copMaiPost",
    "porcPrimInter",
    "porcSegInter",
    "rutCajero",
    "listaPresta",
    "listaEquipo"
})
public class VALPROGMEDVARIN {

    @XmlElement(name = "OrigProg")
    protected short origProg;
    @XmlElement(name = "CodUsuario")
    protected String codUsuario;
    @XmlElement(name = "ClaveUsuario")
    protected String claveUsuario;
    @XmlElement(name = "FolioPrograma")
    protected long folioPrograma;
    @XmlElement(name = "FolioPasComple")
    protected long folioPasComple;
    @XmlElement(name = "ExtHomLugarConvenio")
    protected String extHomLugarConvenio;
    @XmlElement(name = "ExtSucVenta")
    protected String extSucVenta;
    @XmlElement(name = "RutPrestador")
    protected String rutPrestador;
    @XmlElement(name = "RutBeneficiario")
    protected String rutBeneficiario;
    @XmlElement(name = "RutTratante")
    protected String rutTratante;
    @XmlElement(name = "NomTratante")
    protected String nomTratante;
    @XmlElement(name = "MailNotif")
    protected String mailNotif;
    @XmlElement(name = "FechaIngreso")
    protected String fechaIngreso;
    @XmlElement(name = "FechaAlta")
    protected String fechaAlta;
    @XmlElement(name = "NroDias")
    protected short nroDias;
    @XmlElement(name = "CodDiagno")
    protected String codDiagno;
    @XmlElement(name = "GlosaDiagnostico")
    protected String glosaDiagnostico;
    @XmlElement(name = "CopMaiPost")
    protected long copMaiPost;
    @XmlElement(name = "PorcPrimInter")
    protected short porcPrimInter;
    @XmlElement(name = "PorcSegInter")
    protected short porcSegInter;
    @XmlElement(name = "RutCajero")
    protected String rutCajero;
    @XmlElement(name = "ListaPresta")
    protected ArrayOfClsListaPrestaVPV listaPresta;
    @XmlElement(name = "ListaEquipo")
    protected ArrayOfClsListaEquipoVPV listaEquipo;

    /**
     * Obtiene el valor de la propiedad origProg.
     * 
     */
    public short getOrigProg() {
        return origProg;
    }

    /**
     * Define el valor de la propiedad origProg.
     * 
     */
    public void setOrigProg(short value) {
        this.origProg = value;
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
     * Obtiene el valor de la propiedad folioPrograma.
     * 
     */
    public long getFolioPrograma() {
        return folioPrograma;
    }

    /**
     * Define el valor de la propiedad folioPrograma.
     * 
     */
    public void setFolioPrograma(long value) {
        this.folioPrograma = value;
    }

    /**
     * Obtiene el valor de la propiedad folioPasComple.
     * 
     */
    public long getFolioPasComple() {
        return folioPasComple;
    }

    /**
     * Define el valor de la propiedad folioPasComple.
     * 
     */
    public void setFolioPasComple(long value) {
        this.folioPasComple = value;
    }

    /**
     * Obtiene el valor de la propiedad extHomLugarConvenio.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtHomLugarConvenio() {
        return extHomLugarConvenio;
    }

    /**
     * Define el valor de la propiedad extHomLugarConvenio.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtHomLugarConvenio(String value) {
        this.extHomLugarConvenio = value;
    }

    /**
     * Obtiene el valor de la propiedad extSucVenta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExtSucVenta() {
        return extSucVenta;
    }

    /**
     * Define el valor de la propiedad extSucVenta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExtSucVenta(String value) {
        this.extSucVenta = value;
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
     * Obtiene el valor de la propiedad rutBeneficiario.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRutBeneficiario() {
        return rutBeneficiario;
    }

    /**
     * Define el valor de la propiedad rutBeneficiario.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRutBeneficiario(String value) {
        this.rutBeneficiario = value;
    }

    /**
     * Obtiene el valor de la propiedad rutTratante.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRutTratante() {
        return rutTratante;
    }

    /**
     * Define el valor de la propiedad rutTratante.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRutTratante(String value) {
        this.rutTratante = value;
    }

    /**
     * Obtiene el valor de la propiedad nomTratante.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNomTratante() {
        return nomTratante;
    }

    /**
     * Define el valor de la propiedad nomTratante.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNomTratante(String value) {
        this.nomTratante = value;
    }

    /**
     * Obtiene el valor de la propiedad mailNotif.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMailNotif() {
        return mailNotif;
    }

    /**
     * Define el valor de la propiedad mailNotif.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMailNotif(String value) {
        this.mailNotif = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaIngreso.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * Define el valor de la propiedad fechaIngreso.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaIngreso(String value) {
        this.fechaIngreso = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaAlta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaAlta() {
        return fechaAlta;
    }

    /**
     * Define el valor de la propiedad fechaAlta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaAlta(String value) {
        this.fechaAlta = value;
    }

    /**
     * Obtiene el valor de la propiedad nroDias.
     * 
     */
    public short getNroDias() {
        return nroDias;
    }

    /**
     * Define el valor de la propiedad nroDias.
     * 
     */
    public void setNroDias(short value) {
        this.nroDias = value;
    }

    /**
     * Obtiene el valor de la propiedad codDiagno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodDiagno() {
        return codDiagno;
    }

    /**
     * Define el valor de la propiedad codDiagno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodDiagno(String value) {
        this.codDiagno = value;
    }

    /**
     * Obtiene el valor de la propiedad glosaDiagnostico.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGlosaDiagnostico() {
        return glosaDiagnostico;
    }

    /**
     * Define el valor de la propiedad glosaDiagnostico.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGlosaDiagnostico(String value) {
        this.glosaDiagnostico = value;
    }

    /**
     * Obtiene el valor de la propiedad copMaiPost.
     * 
     */
    public long getCopMaiPost() {
        return copMaiPost;
    }

    /**
     * Define el valor de la propiedad copMaiPost.
     * 
     */
    public void setCopMaiPost(long value) {
        this.copMaiPost = value;
    }

    /**
     * Obtiene el valor de la propiedad porcPrimInter.
     * 
     */
    public short getPorcPrimInter() {
        return porcPrimInter;
    }

    /**
     * Define el valor de la propiedad porcPrimInter.
     * 
     */
    public void setPorcPrimInter(short value) {
        this.porcPrimInter = value;
    }

    /**
     * Obtiene el valor de la propiedad porcSegInter.
     * 
     */
    public short getPorcSegInter() {
        return porcSegInter;
    }

    /**
     * Define el valor de la propiedad porcSegInter.
     * 
     */
    public void setPorcSegInter(short value) {
        this.porcSegInter = value;
    }

    /**
     * Obtiene el valor de la propiedad rutCajero.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRutCajero() {
        return rutCajero;
    }

    /**
     * Define el valor de la propiedad rutCajero.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRutCajero(String value) {
        this.rutCajero = value;
    }

    /**
     * Obtiene el valor de la propiedad listaPresta.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsListaPrestaVPV }
     *     
     */
    public ArrayOfClsListaPrestaVPV getListaPresta() {
        return listaPresta;
    }

    /**
     * Define el valor de la propiedad listaPresta.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsListaPrestaVPV }
     *     
     */
    public void setListaPresta(ArrayOfClsListaPrestaVPV value) {
        this.listaPresta = value;
    }

    /**
     * Obtiene el valor de la propiedad listaEquipo.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfClsListaEquipoVPV }
     *     
     */
    public ArrayOfClsListaEquipoVPV getListaEquipo() {
        return listaEquipo;
    }

    /**
     * Define el valor de la propiedad listaEquipo.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfClsListaEquipoVPV }
     *     
     */
    public void setListaEquipo(ArrayOfClsListaEquipoVPV value) {
        this.listaEquipo = value;
    }

}
