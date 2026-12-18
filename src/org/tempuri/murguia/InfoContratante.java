
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InfoContratante complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InfoContratante">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="paterno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="materno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="primerNombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="segundoNombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RFC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Homoclave" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoDireccion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="estado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="poblacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="colonia" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="calle" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="noExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="noInt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoPoblacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoEstado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="telefono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="genero" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="celular" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="eMail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoColonia" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipoPersona" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="fechaNacimiento" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nacionalidad" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="domicilioPaisOrigen" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paisOrigen" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ocupacion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="actividadGiroNegocio" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="profesion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="curp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="segundoCorreo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paisNacimientoContratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BeneficiarioPreferente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PagoEnLinea" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="DatosPagoEnLinea" type="{http://tempuri.org/}InfoPago" minOccurs="0"/>
 *         &lt;element name="entidadFederativaNacimientoContratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="regimenFiscalEmpresarialContratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroCertificadoFielContratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoIdentificacionContratante" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="numeroIdentificacionContratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="domicilioContratante" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipoResidenciaContratante" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="celularContratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RegimenCapital" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RegimenFiscal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="UsoCFDI" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InfoContratante", propOrder = {
    "paterno",
    "materno",
    "primerNombre",
    "segundoNombre",
    "rfc",
    "homoclave",
    "tipoDireccion",
    "estado",
    "cp",
    "poblacion",
    "colonia",
    "calle",
    "noExt",
    "noInt",
    "codigoPoblacion",
    "codigoEstado",
    "telefono",
    "genero",
    "celular",
    "eMail",
    "codigoColonia",
    "tipoPersona",
    "fechaNacimiento",
    "nacionalidad",
    "domicilioPaisOrigen",
    "paisOrigen",
    "ocupacion",
    "actividadGiroNegocio",
    "profesion",
    "curp",
    "segundoCorreo",
    "paisNacimientoContratante",
    "beneficiarioPreferente",
    "pagoEnLinea",
    "datosPagoEnLinea",
    "entidadFederativaNacimientoContratante",
    "regimenFiscalEmpresarialContratante",
    "numeroCertificadoFielContratante",
    "tipoIdentificacionContratante",
    "numeroIdentificacionContratante",
    "domicilioContratante",
    "tipoResidenciaContratante",
    "celularContratante",
    "regimenCapital",
    "regimenFiscal",
    "usoCFDI"
})
public class InfoContratante {

    protected String paterno;
    protected String materno;
    protected String primerNombre;
    protected String segundoNombre;
    @XmlElement(name = "RFC")
    protected String rfc;
    @XmlElement(name = "Homoclave")
    protected String homoclave;
    protected String tipoDireccion;
    protected String estado;
    protected String cp;
    protected String poblacion;
    protected String colonia;
    protected String calle;
    protected String noExt;
    protected String noInt;
    protected String codigoPoblacion;
    protected String codigoEstado;
    protected String telefono;
    protected String genero;
    protected String celular;
    protected String eMail;
    protected int codigoColonia;
    protected int tipoPersona;
    protected String fechaNacimiento;
    protected int nacionalidad;
    protected String domicilioPaisOrigen;
    protected String paisOrigen;
    protected int ocupacion;
    protected int actividadGiroNegocio;
    protected int profesion;
    protected String curp;
    protected String segundoCorreo;
    protected String paisNacimientoContratante;
    @XmlElement(name = "BeneficiarioPreferente")
    protected String beneficiarioPreferente;
    @XmlElement(name = "PagoEnLinea")
    protected boolean pagoEnLinea;
    @XmlElement(name = "DatosPagoEnLinea")
    protected InfoPago datosPagoEnLinea;
    protected String entidadFederativaNacimientoContratante;
    protected String regimenFiscalEmpresarialContratante;
    protected String numeroCertificadoFielContratante;
    protected int tipoIdentificacionContratante;
    protected String numeroIdentificacionContratante;
    protected int domicilioContratante;
    protected int tipoResidenciaContratante;
    protected String celularContratante;
    @XmlElement(name = "RegimenCapital")
    protected String regimenCapital;
    @XmlElement(name = "RegimenFiscal")
    protected String regimenFiscal;
    @XmlElement(name = "UsoCFDI")
    protected int usoCFDI;

    /**
     * Gets the value of the paterno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaterno() {
        return paterno;
    }

    /**
     * Sets the value of the paterno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaterno(String value) {
        this.paterno = value;
    }

    /**
     * Gets the value of the materno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMaterno() {
        return materno;
    }

    /**
     * Sets the value of the materno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMaterno(String value) {
        this.materno = value;
    }

    /**
     * Gets the value of the primerNombre property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimerNombre() {
        return primerNombre;
    }

    /**
     * Sets the value of the primerNombre property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimerNombre(String value) {
        this.primerNombre = value;
    }

    /**
     * Gets the value of the segundoNombre property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSegundoNombre() {
        return segundoNombre;
    }

    /**
     * Sets the value of the segundoNombre property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSegundoNombre(String value) {
        this.segundoNombre = value;
    }

    /**
     * Gets the value of the rfc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRFC() {
        return rfc;
    }

    /**
     * Sets the value of the rfc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRFC(String value) {
        this.rfc = value;
    }

    /**
     * Gets the value of the homoclave property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHomoclave() {
        return homoclave;
    }

    /**
     * Sets the value of the homoclave property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHomoclave(String value) {
        this.homoclave = value;
    }

    /**
     * Gets the value of the tipoDireccion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoDireccion() {
        return tipoDireccion;
    }

    /**
     * Sets the value of the tipoDireccion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoDireccion(String value) {
        this.tipoDireccion = value;
    }

    /**
     * Gets the value of the estado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Sets the value of the estado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstado(String value) {
        this.estado = value;
    }

    /**
     * Gets the value of the cp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCp() {
        return cp;
    }

    /**
     * Sets the value of the cp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCp(String value) {
        this.cp = value;
    }

    /**
     * Gets the value of the poblacion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPoblacion() {
        return poblacion;
    }

    /**
     * Sets the value of the poblacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPoblacion(String value) {
        this.poblacion = value;
    }

    /**
     * Gets the value of the colonia property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getColonia() {
        return colonia;
    }

    /**
     * Sets the value of the colonia property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setColonia(String value) {
        this.colonia = value;
    }

    /**
     * Gets the value of the calle property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCalle() {
        return calle;
    }

    /**
     * Sets the value of the calle property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCalle(String value) {
        this.calle = value;
    }

    /**
     * Gets the value of the noExt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNoExt() {
        return noExt;
    }

    /**
     * Sets the value of the noExt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNoExt(String value) {
        this.noExt = value;
    }

    /**
     * Gets the value of the noInt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNoInt() {
        return noInt;
    }

    /**
     * Sets the value of the noInt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNoInt(String value) {
        this.noInt = value;
    }

    /**
     * Gets the value of the codigoPoblacion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoPoblacion() {
        return codigoPoblacion;
    }

    /**
     * Sets the value of the codigoPoblacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoPoblacion(String value) {
        this.codigoPoblacion = value;
    }

    /**
     * Gets the value of the codigoEstado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoEstado() {
        return codigoEstado;
    }

    /**
     * Sets the value of the codigoEstado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoEstado(String value) {
        this.codigoEstado = value;
    }

    /**
     * Gets the value of the telefono property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Sets the value of the telefono property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTelefono(String value) {
        this.telefono = value;
    }

    /**
     * Gets the value of the genero property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGenero() {
        return genero;
    }

    /**
     * Sets the value of the genero property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGenero(String value) {
        this.genero = value;
    }

    /**
     * Gets the value of the celular property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCelular() {
        return celular;
    }

    /**
     * Sets the value of the celular property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCelular(String value) {
        this.celular = value;
    }

    /**
     * Gets the value of the eMail property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEMail() {
        return eMail;
    }

    /**
     * Sets the value of the eMail property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEMail(String value) {
        this.eMail = value;
    }

    /**
     * Gets the value of the codigoColonia property.
     * 
     */
    public int getCodigoColonia() {
        return codigoColonia;
    }

    /**
     * Sets the value of the codigoColonia property.
     * 
     */
    public void setCodigoColonia(int value) {
        this.codigoColonia = value;
    }

    /**
     * Gets the value of the tipoPersona property.
     * 
     */
    public int getTipoPersona() {
        return tipoPersona;
    }

    /**
     * Sets the value of the tipoPersona property.
     * 
     */
    public void setTipoPersona(int value) {
        this.tipoPersona = value;
    }

    /**
     * Gets the value of the fechaNacimiento property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Sets the value of the fechaNacimiento property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaNacimiento(String value) {
        this.fechaNacimiento = value;
    }

    /**
     * Gets the value of the nacionalidad property.
     * 
     */
    public int getNacionalidad() {
        return nacionalidad;
    }

    /**
     * Sets the value of the nacionalidad property.
     * 
     */
    public void setNacionalidad(int value) {
        this.nacionalidad = value;
    }

    /**
     * Gets the value of the domicilioPaisOrigen property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDomicilioPaisOrigen() {
        return domicilioPaisOrigen;
    }

    /**
     * Sets the value of the domicilioPaisOrigen property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDomicilioPaisOrigen(String value) {
        this.domicilioPaisOrigen = value;
    }

    /**
     * Gets the value of the paisOrigen property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaisOrigen() {
        return paisOrigen;
    }

    /**
     * Sets the value of the paisOrigen property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaisOrigen(String value) {
        this.paisOrigen = value;
    }

    /**
     * Gets the value of the ocupacion property.
     * 
     */
    public int getOcupacion() {
        return ocupacion;
    }

    /**
     * Sets the value of the ocupacion property.
     * 
     */
    public void setOcupacion(int value) {
        this.ocupacion = value;
    }

    /**
     * Gets the value of the actividadGiroNegocio property.
     * 
     */
    public int getActividadGiroNegocio() {
        return actividadGiroNegocio;
    }

    /**
     * Sets the value of the actividadGiroNegocio property.
     * 
     */
    public void setActividadGiroNegocio(int value) {
        this.actividadGiroNegocio = value;
    }

    /**
     * Gets the value of the profesion property.
     * 
     */
    public int getProfesion() {
        return profesion;
    }

    /**
     * Sets the value of the profesion property.
     * 
     */
    public void setProfesion(int value) {
        this.profesion = value;
    }

    /**
     * Gets the value of the curp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurp() {
        return curp;
    }

    /**
     * Sets the value of the curp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurp(String value) {
        this.curp = value;
    }

    /**
     * Gets the value of the segundoCorreo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSegundoCorreo() {
        return segundoCorreo;
    }

    /**
     * Sets the value of the segundoCorreo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSegundoCorreo(String value) {
        this.segundoCorreo = value;
    }

    /**
     * Gets the value of the paisNacimientoContratante property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaisNacimientoContratante() {
        return paisNacimientoContratante;
    }

    /**
     * Sets the value of the paisNacimientoContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaisNacimientoContratante(String value) {
        this.paisNacimientoContratante = value;
    }

    /**
     * Gets the value of the beneficiarioPreferente property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeneficiarioPreferente() {
        return beneficiarioPreferente;
    }

    /**
     * Sets the value of the beneficiarioPreferente property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeneficiarioPreferente(String value) {
        this.beneficiarioPreferente = value;
    }

    /**
     * Gets the value of the pagoEnLinea property.
     * 
     */
    public boolean isPagoEnLinea() {
        return pagoEnLinea;
    }

    /**
     * Sets the value of the pagoEnLinea property.
     * 
     */
    public void setPagoEnLinea(boolean value) {
        this.pagoEnLinea = value;
    }

    /**
     * Gets the value of the datosPagoEnLinea property.
     * 
     * @return
     *     possible object is
     *     {@link InfoPago }
     *     
     */
    public InfoPago getDatosPagoEnLinea() {
        return datosPagoEnLinea;
    }

    /**
     * Sets the value of the datosPagoEnLinea property.
     * 
     * @param value
     *     allowed object is
     *     {@link InfoPago }
     *     
     */
    public void setDatosPagoEnLinea(InfoPago value) {
        this.datosPagoEnLinea = value;
    }

    /**
     * Gets the value of the entidadFederativaNacimientoContratante property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntidadFederativaNacimientoContratante() {
        return entidadFederativaNacimientoContratante;
    }

    /**
     * Sets the value of the entidadFederativaNacimientoContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntidadFederativaNacimientoContratante(String value) {
        this.entidadFederativaNacimientoContratante = value;
    }

    /**
     * Gets the value of the regimenFiscalEmpresarialContratante property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRegimenFiscalEmpresarialContratante() {
        return regimenFiscalEmpresarialContratante;
    }

    /**
     * Sets the value of the regimenFiscalEmpresarialContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRegimenFiscalEmpresarialContratante(String value) {
        this.regimenFiscalEmpresarialContratante = value;
    }

    /**
     * Gets the value of the numeroCertificadoFielContratante property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroCertificadoFielContratante() {
        return numeroCertificadoFielContratante;
    }

    /**
     * Sets the value of the numeroCertificadoFielContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroCertificadoFielContratante(String value) {
        this.numeroCertificadoFielContratante = value;
    }

    /**
     * Gets the value of the tipoIdentificacionContratante property.
     * 
     */
    public int getTipoIdentificacionContratante() {
        return tipoIdentificacionContratante;
    }

    /**
     * Sets the value of the tipoIdentificacionContratante property.
     * 
     */
    public void setTipoIdentificacionContratante(int value) {
        this.tipoIdentificacionContratante = value;
    }

    /**
     * Gets the value of the numeroIdentificacionContratante property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroIdentificacionContratante() {
        return numeroIdentificacionContratante;
    }

    /**
     * Sets the value of the numeroIdentificacionContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroIdentificacionContratante(String value) {
        this.numeroIdentificacionContratante = value;
    }

    /**
     * Gets the value of the domicilioContratante property.
     * 
     */
    public int getDomicilioContratante() {
        return domicilioContratante;
    }

    /**
     * Sets the value of the domicilioContratante property.
     * 
     */
    public void setDomicilioContratante(int value) {
        this.domicilioContratante = value;
    }

    /**
     * Gets the value of the tipoResidenciaContratante property.
     * 
     */
    public int getTipoResidenciaContratante() {
        return tipoResidenciaContratante;
    }

    /**
     * Sets the value of the tipoResidenciaContratante property.
     * 
     */
    public void setTipoResidenciaContratante(int value) {
        this.tipoResidenciaContratante = value;
    }

    /**
     * Gets the value of the celularContratante property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCelularContratante() {
        return celularContratante;
    }

    /**
     * Sets the value of the celularContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCelularContratante(String value) {
        this.celularContratante = value;
    }

    /**
     * Gets the value of the regimenCapital property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRegimenCapital() {
        return regimenCapital;
    }

    /**
     * Sets the value of the regimenCapital property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRegimenCapital(String value) {
        this.regimenCapital = value;
    }

    /**
     * Gets the value of the regimenFiscal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRegimenFiscal() {
        return regimenFiscal;
    }

    /**
     * Sets the value of the regimenFiscal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRegimenFiscal(String value) {
        this.regimenFiscal = value;
    }

    /**
     * Gets the value of the usoCFDI property.
     * 
     */
    public int getUsoCFDI() {
        return usoCFDI;
    }

    /**
     * Sets the value of the usoCFDI property.
     * 
     */
    public void setUsoCFDI(int value) {
        this.usoCFDI = value;
    }

}
