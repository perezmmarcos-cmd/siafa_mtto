
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InfoAseguradoPM complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InfoAseguradoPM">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="codigoPostal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoDireccion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroExterior" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroInterior" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="razonSocial" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoMunicipio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoColonia" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="estado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="giroMercantil" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="rfc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="homoclave" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="actividadObjetoSocial" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="correoElectronico" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fechaConstitucion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="apoderadoLegal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nacionalidadAdministrador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ejercidoMando" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nombreCargo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="regimenFiscal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fiel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoIdentificacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroIdentificacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="fechaNacimientoApoderado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="entidadFedaNaciApo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="paisNacimientoApoderado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="segundoCorreo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="telefono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="folioMercantil" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "InfoAseguradoPM", propOrder = {
    "codigoPostal",
    "tipoDireccion",
    "numeroExterior",
    "numeroInterior",
    "razonSocial",
    "codigoMunicipio",
    "codigoColonia",
    "estado",
    "giroMercantil",
    "rfc",
    "homoclave",
    "actividadObjetoSocial",
    "correoElectronico",
    "fechaConstitucion",
    "apoderadoLegal",
    "nacionalidadAdministrador",
    "ejercidoMando",
    "nombreCargo",
    "regimenFiscal",
    "fiel",
    "tipoIdentificacion",
    "numeroIdentificacion",
    "fechaNacimientoApoderado",
    "entidadFedaNaciApo",
    "paisNacimientoApoderado",
    "segundoCorreo",
    "telefono",
    "folioMercantil",
    "celularAsegurado"
})
public class InfoAseguradoPM {

    protected String codigoPostal;
    protected String tipoDireccion;
    protected String numeroExterior;
    protected String numeroInterior;
    protected String razonSocial;
    protected String codigoMunicipio;
    protected String codigoColonia;
    protected String estado;
    protected int giroMercantil;
    protected String rfc;
    protected String homoclave;
    protected String actividadObjetoSocial;
    protected String correoElectronico;
    protected String fechaConstitucion;
    protected String apoderadoLegal;
    protected String nacionalidadAdministrador;
    protected String ejercidoMando;
    protected String nombreCargo;
    protected String regimenFiscal;
    protected String fiel;
    protected String tipoIdentificacion;
    protected String numeroIdentificacion;
    protected String fechaNacimientoApoderado;
    protected String entidadFedaNaciApo;
    protected String paisNacimientoApoderado;
    protected String segundoCorreo;
    protected String telefono;
    protected String folioMercantil;
    protected String celularAsegurado;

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
     * Gets the value of the codigoMunicipio property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoMunicipio() {
        return codigoMunicipio;
    }

    /**
     * Sets the value of the codigoMunicipio property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoMunicipio(String value) {
        this.codigoMunicipio = value;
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
     * Gets the value of the giroMercantil property.
     * 
     */
    public int getGiroMercantil() {
        return giroMercantil;
    }

    /**
     * Sets the value of the giroMercantil property.
     * 
     */
    public void setGiroMercantil(int value) {
        this.giroMercantil = value;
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
     * Gets the value of the actividadObjetoSocial property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActividadObjetoSocial() {
        return actividadObjetoSocial;
    }

    /**
     * Sets the value of the actividadObjetoSocial property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActividadObjetoSocial(String value) {
        this.actividadObjetoSocial = value;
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
     * Gets the value of the ejercidoMando property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEjercidoMando() {
        return ejercidoMando;
    }

    /**
     * Sets the value of the ejercidoMando property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEjercidoMando(String value) {
        this.ejercidoMando = value;
    }

    /**
     * Gets the value of the nombreCargo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreCargo() {
        return nombreCargo;
    }

    /**
     * Sets the value of the nombreCargo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreCargo(String value) {
        this.nombreCargo = value;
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
     * Gets the value of the fiel property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFiel() {
        return fiel;
    }

    /**
     * Sets the value of the fiel property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFiel(String value) {
        this.fiel = value;
    }

    /**
     * Gets the value of the tipoIdentificacion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    /**
     * Sets the value of the tipoIdentificacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoIdentificacion(String value) {
        this.tipoIdentificacion = value;
    }

    /**
     * Gets the value of the numeroIdentificacion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    /**
     * Sets the value of the numeroIdentificacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroIdentificacion(String value) {
        this.numeroIdentificacion = value;
    }

    /**
     * Gets the value of the fechaNacimientoApoderado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaNacimientoApoderado() {
        return fechaNacimientoApoderado;
    }

    /**
     * Sets the value of the fechaNacimientoApoderado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaNacimientoApoderado(String value) {
        this.fechaNacimientoApoderado = value;
    }

    /**
     * Gets the value of the entidadFedaNaciApo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEntidadFedaNaciApo() {
        return entidadFedaNaciApo;
    }

    /**
     * Sets the value of the entidadFedaNaciApo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEntidadFedaNaciApo(String value) {
        this.entidadFedaNaciApo = value;
    }

    /**
     * Gets the value of the paisNacimientoApoderado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaisNacimientoApoderado() {
        return paisNacimientoApoderado;
    }

    /**
     * Sets the value of the paisNacimientoApoderado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaisNacimientoApoderado(String value) {
        this.paisNacimientoApoderado = value;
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
     * Gets the value of the folioMercantil property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFolioMercantil() {
        return folioMercantil;
    }

    /**
     * Sets the value of the folioMercantil property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFolioMercantil(String value) {
        this.folioMercantil = value;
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
