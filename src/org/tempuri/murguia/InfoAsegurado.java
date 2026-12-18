
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InfoAsegurado complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InfoAsegurado">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="paternoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="maternoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="primerNombreAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="segundoNombreAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fechaNacimientoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="generoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RFCAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="HomoclaveAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="curpAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nacionalidadAsegurado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="paisNacimientoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="entidadFederativaNacimientoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="domicilioPaisOrigenAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoDireccionAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cpAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="estadoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="calleAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="noExtAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="noIntAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="telefonoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="otrosTelefonosAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="eMailAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="segundoCorreoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoMunicipioAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoColoniaDomicilioLegalAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoPersonaAsegurado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ocupacionAsegurado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="actividadGiroNegocioAsegurado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="profesionAsegurado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="trabajoGobiernoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="descripcionCargoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="regimenFiscalEmpresarialAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fielAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoIdentificacionAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroIdentificacionAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="domicilioAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoResidenciaAsegurado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="celularAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InfoAsegurado", propOrder = {
    "paternoAsegurado",
    "maternoAsegurado",
    "primerNombreAsegurado",
    "segundoNombreAsegurado",
    "fechaNacimientoAsegurado",
    "generoAsegurado",
    "rfcAsegurado",
    "homoclaveAsegurado",
    "curpAsegurado",
    "nacionalidadAsegurado",
    "paisNacimientoAsegurado",
    "entidadFederativaNacimientoAsegurado",
    "domicilioPaisOrigenAsegurado",
    "tipoDireccionAsegurado",
    "cpAsegurado",
    "estadoAsegurado",
    "calleAsegurado",
    "noExtAsegurado",
    "noIntAsegurado",
    "telefonoAsegurado",
    "otrosTelefonosAsegurado",
    "eMailAsegurado",
    "segundoCorreoAsegurado",
    "codigoMunicipioAsegurado",
    "codigoColoniaDomicilioLegalAsegurado",
    "tipoPersonaAsegurado",
    "ocupacionAsegurado",
    "actividadGiroNegocioAsegurado",
    "profesionAsegurado",
    "trabajoGobiernoAsegurado",
    "descripcionCargoAsegurado",
    "regimenFiscalEmpresarialAsegurado",
    "fielAsegurado",
    "tipoIdentificacionAsegurado",
    "numeroIdentificacionAsegurado",
    "domicilioAsegurado",
    "tipoResidenciaAsegurado",
    "celularAsegurado"
})
public class InfoAsegurado {

    protected String paternoAsegurado;
    protected String maternoAsegurado;
    protected String primerNombreAsegurado;
    protected String segundoNombreAsegurado;
    protected String fechaNacimientoAsegurado;
    protected String generoAsegurado;
    @XmlElement(name = "RFCAsegurado")
    protected String rfcAsegurado;
    @XmlElement(name = "HomoclaveAsegurado")
    protected String homoclaveAsegurado;
    protected String curpAsegurado;
    protected int nacionalidadAsegurado;
    protected String paisNacimientoAsegurado;
    protected String entidadFederativaNacimientoAsegurado;
    protected String domicilioPaisOrigenAsegurado;
    protected String tipoDireccionAsegurado;
    protected String cpAsegurado;
    protected String estadoAsegurado;
    protected String calleAsegurado;
    protected String noExtAsegurado;
    protected String noIntAsegurado;
    protected String telefonoAsegurado;
    protected String otrosTelefonosAsegurado;
    protected String eMailAsegurado;
    protected String segundoCorreoAsegurado;
    protected String codigoMunicipioAsegurado;
    protected String codigoColoniaDomicilioLegalAsegurado;
    protected int tipoPersonaAsegurado;
    protected int ocupacionAsegurado;
    protected int actividadGiroNegocioAsegurado;
    protected int profesionAsegurado;
    protected String trabajoGobiernoAsegurado;
    protected String descripcionCargoAsegurado;
    protected String regimenFiscalEmpresarialAsegurado;
    protected String fielAsegurado;
    protected String tipoIdentificacionAsegurado;
    protected String numeroIdentificacionAsegurado;
    protected String domicilioAsegurado;
    protected int tipoResidenciaAsegurado;
    protected String celularAsegurado;

    /**
     * Gets the value of the paternoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaternoAsegurado() {
        return paternoAsegurado;
    }

    /**
     * Sets the value of the paternoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaternoAsegurado(String value) {
        this.paternoAsegurado = value;
    }

    /**
     * Gets the value of the maternoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMaternoAsegurado() {
        return maternoAsegurado;
    }

    /**
     * Sets the value of the maternoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMaternoAsegurado(String value) {
        this.maternoAsegurado = value;
    }

    /**
     * Gets the value of the primerNombreAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimerNombreAsegurado() {
        return primerNombreAsegurado;
    }

    /**
     * Sets the value of the primerNombreAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimerNombreAsegurado(String value) {
        this.primerNombreAsegurado = value;
    }

    /**
     * Gets the value of the segundoNombreAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSegundoNombreAsegurado() {
        return segundoNombreAsegurado;
    }

    /**
     * Sets the value of the segundoNombreAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSegundoNombreAsegurado(String value) {
        this.segundoNombreAsegurado = value;
    }

    /**
     * Gets the value of the fechaNacimientoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaNacimientoAsegurado() {
        return fechaNacimientoAsegurado;
    }

    /**
     * Sets the value of the fechaNacimientoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaNacimientoAsegurado(String value) {
        this.fechaNacimientoAsegurado = value;
    }

    /**
     * Gets the value of the generoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGeneroAsegurado() {
        return generoAsegurado;
    }

    /**
     * Sets the value of the generoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGeneroAsegurado(String value) {
        this.generoAsegurado = value;
    }

    /**
     * Gets the value of the rfcAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRFCAsegurado() {
        return rfcAsegurado;
    }

    /**
     * Sets the value of the rfcAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRFCAsegurado(String value) {
        this.rfcAsegurado = value;
    }

    /**
     * Gets the value of the homoclaveAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHomoclaveAsegurado() {
        return homoclaveAsegurado;
    }

    /**
     * Sets the value of the homoclaveAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHomoclaveAsegurado(String value) {
        this.homoclaveAsegurado = value;
    }

    /**
     * Gets the value of the curpAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurpAsegurado() {
        return curpAsegurado;
    }

    /**
     * Sets the value of the curpAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurpAsegurado(String value) {
        this.curpAsegurado = value;
    }

    /**
     * Gets the value of the nacionalidadAsegurado property.
     * 
     */
    public int getNacionalidadAsegurado() {
        return nacionalidadAsegurado;
    }

    /**
     * Sets the value of the nacionalidadAsegurado property.
     * 
     */
    public void setNacionalidadAsegurado(int value) {
        this.nacionalidadAsegurado = value;
    }

    /**
     * Gets the value of the paisNacimientoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaisNacimientoAsegurado() {
        return paisNacimientoAsegurado;
    }

    /**
     * Sets the value of the paisNacimientoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaisNacimientoAsegurado(String value) {
        this.paisNacimientoAsegurado = value;
    }

    /**
     * Gets the value of the entidadFederativaNacimientoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntidadFederativaNacimientoAsegurado() {
        return entidadFederativaNacimientoAsegurado;
    }

    /**
     * Sets the value of the entidadFederativaNacimientoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntidadFederativaNacimientoAsegurado(String value) {
        this.entidadFederativaNacimientoAsegurado = value;
    }

    /**
     * Gets the value of the domicilioPaisOrigenAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDomicilioPaisOrigenAsegurado() {
        return domicilioPaisOrigenAsegurado;
    }

    /**
     * Sets the value of the domicilioPaisOrigenAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDomicilioPaisOrigenAsegurado(String value) {
        this.domicilioPaisOrigenAsegurado = value;
    }

    /**
     * Gets the value of the tipoDireccionAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoDireccionAsegurado() {
        return tipoDireccionAsegurado;
    }

    /**
     * Sets the value of the tipoDireccionAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoDireccionAsegurado(String value) {
        this.tipoDireccionAsegurado = value;
    }

    /**
     * Gets the value of the cpAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCpAsegurado() {
        return cpAsegurado;
    }

    /**
     * Sets the value of the cpAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCpAsegurado(String value) {
        this.cpAsegurado = value;
    }

    /**
     * Gets the value of the estadoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstadoAsegurado() {
        return estadoAsegurado;
    }

    /**
     * Sets the value of the estadoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstadoAsegurado(String value) {
        this.estadoAsegurado = value;
    }

    /**
     * Gets the value of the calleAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCalleAsegurado() {
        return calleAsegurado;
    }

    /**
     * Sets the value of the calleAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCalleAsegurado(String value) {
        this.calleAsegurado = value;
    }

    /**
     * Gets the value of the noExtAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNoExtAsegurado() {
        return noExtAsegurado;
    }

    /**
     * Sets the value of the noExtAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNoExtAsegurado(String value) {
        this.noExtAsegurado = value;
    }

    /**
     * Gets the value of the noIntAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNoIntAsegurado() {
        return noIntAsegurado;
    }

    /**
     * Sets the value of the noIntAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNoIntAsegurado(String value) {
        this.noIntAsegurado = value;
    }

    /**
     * Gets the value of the telefonoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTelefonoAsegurado() {
        return telefonoAsegurado;
    }

    /**
     * Sets the value of the telefonoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTelefonoAsegurado(String value) {
        this.telefonoAsegurado = value;
    }

    /**
     * Gets the value of the otrosTelefonosAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOtrosTelefonosAsegurado() {
        return otrosTelefonosAsegurado;
    }

    /**
     * Sets the value of the otrosTelefonosAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOtrosTelefonosAsegurado(String value) {
        this.otrosTelefonosAsegurado = value;
    }

    /**
     * Gets the value of the eMailAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEMailAsegurado() {
        return eMailAsegurado;
    }

    /**
     * Sets the value of the eMailAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEMailAsegurado(String value) {
        this.eMailAsegurado = value;
    }

    /**
     * Gets the value of the segundoCorreoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSegundoCorreoAsegurado() {
        return segundoCorreoAsegurado;
    }

    /**
     * Sets the value of the segundoCorreoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSegundoCorreoAsegurado(String value) {
        this.segundoCorreoAsegurado = value;
    }

    /**
     * Gets the value of the codigoMunicipioAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoMunicipioAsegurado() {
        return codigoMunicipioAsegurado;
    }

    /**
     * Sets the value of the codigoMunicipioAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoMunicipioAsegurado(String value) {
        this.codigoMunicipioAsegurado = value;
    }

    /**
     * Gets the value of the codigoColoniaDomicilioLegalAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoColoniaDomicilioLegalAsegurado() {
        return codigoColoniaDomicilioLegalAsegurado;
    }

    /**
     * Sets the value of the codigoColoniaDomicilioLegalAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoColoniaDomicilioLegalAsegurado(String value) {
        this.codigoColoniaDomicilioLegalAsegurado = value;
    }

    /**
     * Gets the value of the tipoPersonaAsegurado property.
     * 
     */
    public int getTipoPersonaAsegurado() {
        return tipoPersonaAsegurado;
    }

    /**
     * Sets the value of the tipoPersonaAsegurado property.
     * 
     */
    public void setTipoPersonaAsegurado(int value) {
        this.tipoPersonaAsegurado = value;
    }

    /**
     * Gets the value of the ocupacionAsegurado property.
     * 
     */
    public int getOcupacionAsegurado() {
        return ocupacionAsegurado;
    }

    /**
     * Sets the value of the ocupacionAsegurado property.
     * 
     */
    public void setOcupacionAsegurado(int value) {
        this.ocupacionAsegurado = value;
    }

    /**
     * Gets the value of the actividadGiroNegocioAsegurado property.
     * 
     */
    public int getActividadGiroNegocioAsegurado() {
        return actividadGiroNegocioAsegurado;
    }

    /**
     * Sets the value of the actividadGiroNegocioAsegurado property.
     * 
     */
    public void setActividadGiroNegocioAsegurado(int value) {
        this.actividadGiroNegocioAsegurado = value;
    }

    /**
     * Gets the value of the profesionAsegurado property.
     * 
     */
    public int getProfesionAsegurado() {
        return profesionAsegurado;
    }

    /**
     * Sets the value of the profesionAsegurado property.
     * 
     */
    public void setProfesionAsegurado(int value) {
        this.profesionAsegurado = value;
    }

    /**
     * Gets the value of the trabajoGobiernoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrabajoGobiernoAsegurado() {
        return trabajoGobiernoAsegurado;
    }

    /**
     * Sets the value of the trabajoGobiernoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrabajoGobiernoAsegurado(String value) {
        this.trabajoGobiernoAsegurado = value;
    }

    /**
     * Gets the value of the descripcionCargoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionCargoAsegurado() {
        return descripcionCargoAsegurado;
    }

    /**
     * Sets the value of the descripcionCargoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcionCargoAsegurado(String value) {
        this.descripcionCargoAsegurado = value;
    }

    /**
     * Gets the value of the regimenFiscalEmpresarialAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRegimenFiscalEmpresarialAsegurado() {
        return regimenFiscalEmpresarialAsegurado;
    }

    /**
     * Sets the value of the regimenFiscalEmpresarialAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRegimenFiscalEmpresarialAsegurado(String value) {
        this.regimenFiscalEmpresarialAsegurado = value;
    }

    /**
     * Gets the value of the fielAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFielAsegurado() {
        return fielAsegurado;
    }

    /**
     * Sets the value of the fielAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFielAsegurado(String value) {
        this.fielAsegurado = value;
    }

    /**
     * Gets the value of the tipoIdentificacionAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoIdentificacionAsegurado() {
        return tipoIdentificacionAsegurado;
    }

    /**
     * Sets the value of the tipoIdentificacionAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoIdentificacionAsegurado(String value) {
        this.tipoIdentificacionAsegurado = value;
    }

    /**
     * Gets the value of the numeroIdentificacionAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroIdentificacionAsegurado() {
        return numeroIdentificacionAsegurado;
    }

    /**
     * Sets the value of the numeroIdentificacionAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroIdentificacionAsegurado(String value) {
        this.numeroIdentificacionAsegurado = value;
    }

    /**
     * Gets the value of the domicilioAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDomicilioAsegurado() {
        return domicilioAsegurado;
    }

    /**
     * Sets the value of the domicilioAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDomicilioAsegurado(String value) {
        this.domicilioAsegurado = value;
    }

    /**
     * Gets the value of the tipoResidenciaAsegurado property.
     * 
     */
    public int getTipoResidenciaAsegurado() {
        return tipoResidenciaAsegurado;
    }

    /**
     * Sets the value of the tipoResidenciaAsegurado property.
     * 
     */
    public void setTipoResidenciaAsegurado(int value) {
        this.tipoResidenciaAsegurado = value;
    }

    /**
     * Gets the value of the celularAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCelularAsegurado() {
        return celularAsegurado;
    }

    /**
     * Sets the value of the celularAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCelularAsegurado(String value) {
        this.celularAsegurado = value;
    }

}
