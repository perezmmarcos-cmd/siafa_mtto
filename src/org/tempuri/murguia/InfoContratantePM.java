
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InfoContratantePM complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InfoContratantePM">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="tipoDireccion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoPostal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoEstado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoPoblacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="poblacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoColonia" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="colonia" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="estado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="telefono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="calle" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroExterior" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroInterior" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="razonSocial" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="rfc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="homoclave" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="actoObjetoSocial" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="otroTelefono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="correoElectronico" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fechaConstitucion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="apoderadoLegal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="apoderadoLegalRFC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nacionalidadAdministrador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="segundoCorreo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="actividadGiroNegocio" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="celularContratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nacionalidadContratante" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "InfoContratantePM", propOrder = {
    "tipoDireccion",
    "codigoPostal",
    "codigoEstado",
    "codigoPoblacion",
    "poblacion",
    "codigoColonia",
    "colonia",
    "estado",
    "telefono",
    "calle",
    "numeroExterior",
    "numeroInterior",
    "razonSocial",
    "rfc",
    "homoclave",
    "actoObjetoSocial",
    "otroTelefono",
    "correoElectronico",
    "fechaConstitucion",
    "apoderadoLegal",
    "apoderadoLegalRFC",
    "nacionalidadAdministrador",
    "segundoCorreo",
    "actividadGiroNegocio",
    "celularContratante",
    "nacionalidadContratante",
    "regimenCapital",
    "regimenFiscal",
    "usoCFDI"
})
public class InfoContratantePM {

    protected String tipoDireccion;
    protected String codigoPostal;
    protected String codigoEstado;
    protected String codigoPoblacion;
    protected String poblacion;
    protected String codigoColonia;
    protected String colonia;
    protected String estado;
    protected String telefono;
    protected String calle;
    protected String numeroExterior;
    protected String numeroInterior;
    protected String razonSocial;
    protected String rfc;
    protected String homoclave;
    protected String actoObjetoSocial;
    protected String otroTelefono;
    protected String correoElectronico;
    protected String fechaConstitucion;
    protected String apoderadoLegal;
    protected String apoderadoLegalRFC;
    protected String nacionalidadAdministrador;
    protected String segundoCorreo;
    protected int actividadGiroNegocio;
    protected String celularContratante;
    protected String nacionalidadContratante;
    @XmlElement(name = "RegimenCapital")
    protected String regimenCapital;
    @XmlElement(name = "RegimenFiscal")
    protected String regimenFiscal;
    @XmlElement(name = "UsoCFDI")
    protected int usoCFDI;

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
     * Gets the value of the codigoPostal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoPostal() {
        return codigoPostal;
    }

    /**
     * Sets the value of the codigoPostal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoPostal(String value) {
        this.codigoPostal = value;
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
     * Gets the value of the codigoColonia property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoColonia() {
        return codigoColonia;
    }

    /**
     * Sets the value of the codigoColonia property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoColonia(String value) {
        this.codigoColonia = value;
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
     * Gets the value of the numeroExterior property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroExterior() {
        return numeroExterior;
    }

    /**
     * Sets the value of the numeroExterior property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroExterior(String value) {
        this.numeroExterior = value;
    }

    /**
     * Gets the value of the numeroInterior property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroInterior() {
        return numeroInterior;
    }

    /**
     * Sets the value of the numeroInterior property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroInterior(String value) {
        this.numeroInterior = value;
    }

    /**
     * Gets the value of the razonSocial property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRazonSocial() {
        return razonSocial;
    }

    /**
     * Sets the value of the razonSocial property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRazonSocial(String value) {
        this.razonSocial = value;
    }

    /**
     * Gets the value of the rfc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRfc() {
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
    public void setRfc(String value) {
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
     * Gets the value of the actoObjetoSocial property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActoObjetoSocial() {
        return actoObjetoSocial;
    }

    /**
     * Sets the value of the actoObjetoSocial property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActoObjetoSocial(String value) {
        this.actoObjetoSocial = value;
    }

    /**
     * Gets the value of the otroTelefono property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOtroTelefono() {
        return otroTelefono;
    }

    /**
     * Sets the value of the otroTelefono property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOtroTelefono(String value) {
        this.otroTelefono = value;
    }

    /**
     * Gets the value of the correoElectronico property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCorreoElectronico() {
        return correoElectronico;
    }

    /**
     * Sets the value of the correoElectronico property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCorreoElectronico(String value) {
        this.correoElectronico = value;
    }

    /**
     * Gets the value of the fechaConstitucion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaConstitucion() {
        return fechaConstitucion;
    }

    /**
     * Sets the value of the fechaConstitucion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaConstitucion(String value) {
        this.fechaConstitucion = value;
    }

    /**
     * Gets the value of the apoderadoLegal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getApoderadoLegal() {
        return apoderadoLegal;
    }

    /**
     * Sets the value of the apoderadoLegal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setApoderadoLegal(String value) {
        this.apoderadoLegal = value;
    }

    /**
     * Gets the value of the apoderadoLegalRFC property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getApoderadoLegalRFC() {
        return apoderadoLegalRFC;
    }

    /**
     * Sets the value of the apoderadoLegalRFC property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setApoderadoLegalRFC(String value) {
        this.apoderadoLegalRFC = value;
    }

    /**
     * Gets the value of the nacionalidadAdministrador property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNacionalidadAdministrador() {
        return nacionalidadAdministrador;
    }

    /**
     * Sets the value of the nacionalidadAdministrador property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNacionalidadAdministrador(String value) {
        this.nacionalidadAdministrador = value;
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
     * Gets the value of the nacionalidadContratante property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNacionalidadContratante() {
        return nacionalidadContratante;
    }

    /**
     * Sets the value of the nacionalidadContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNacionalidadContratante(String value) {
        this.nacionalidadContratante = value;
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
