
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="usuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="clave" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="claveVehiculo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoPostal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="danoMaterial" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="roboTotal" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="formaPago" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="plazoPago" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipoSumaAsegurada" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="valorFactura" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="ramo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipoVehiculo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="uso" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="estatusVehiculo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="numeroSolicitud" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="_Adaptaciones" type="{http://tempuri.org/}ArrayOfCoberturasAdicionales" minOccurs="0"/>
 *         &lt;element name="_EquipoEspecial" type="{http://tempuri.org/}ArrayOfCoberturasAdicionales" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "usuario",
    "clave",
    "claveVehiculo",
    "codigoPostal",
    "danoMaterial",
    "roboTotal",
    "formaPago",
    "plazoPago",
    "tipoSumaAsegurada",
    "valorFactura",
    "ramo",
    "tipoVehiculo",
    "uso",
    "estatusVehiculo",
    "numeroSolicitud",
    "adaptaciones",
    "equipoEspecial"
})
@XmlRootElement(name = "AutosCotizaSeguro_CoberturasAdicionales")
public class AutosCotizaSeguroCoberturasAdicionales {

    protected String usuario;
    protected String clave;
    protected String claveVehiculo;
    protected String codigoPostal;
    protected int danoMaterial;
    protected int roboTotal;
    protected String formaPago;
    protected int plazoPago;
    protected String tipoSumaAsegurada;
    protected double valorFactura;
    protected int ramo;
    protected int tipoVehiculo;
    protected int uso;
    protected int estatusVehiculo;
    protected String numeroSolicitud;
    @XmlElement(name = "_Adaptaciones")
    protected ArrayOfCoberturasAdicionales adaptaciones;
    @XmlElement(name = "_EquipoEspecial")
    protected ArrayOfCoberturasAdicionales equipoEspecial;

    /**
     * Gets the value of the usuario property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Sets the value of the usuario property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsuario(String value) {
        this.usuario = value;
    }

    /**
     * Gets the value of the clave property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClave() {
        return clave;
    }

    /**
     * Sets the value of the clave property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClave(String value) {
        this.clave = value;
    }

    /**
     * Gets the value of the claveVehiculo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClaveVehiculo() {
        return claveVehiculo;
    }

    /**
     * Sets the value of the claveVehiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClaveVehiculo(String value) {
        this.claveVehiculo = value;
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
     * Gets the value of the danoMaterial property.
     * 
     */
    public int getDanoMaterial() {
        return danoMaterial;
    }

    /**
     * Sets the value of the danoMaterial property.
     * 
     */
    public void setDanoMaterial(int value) {
        this.danoMaterial = value;
    }

    /**
     * Gets the value of the roboTotal property.
     * 
     */
    public int getRoboTotal() {
        return roboTotal;
    }

    /**
     * Sets the value of the roboTotal property.
     * 
     */
    public void setRoboTotal(int value) {
        this.roboTotal = value;
    }

    /**
     * Gets the value of the formaPago property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFormaPago() {
        return formaPago;
    }

    /**
     * Sets the value of the formaPago property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFormaPago(String value) {
        this.formaPago = value;
    }

    /**
     * Gets the value of the plazoPago property.
     * 
     */
    public int getPlazoPago() {
        return plazoPago;
    }

    /**
     * Sets the value of the plazoPago property.
     * 
     */
    public void setPlazoPago(int value) {
        this.plazoPago = value;
    }

    /**
     * Gets the value of the tipoSumaAsegurada property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoSumaAsegurada() {
        return tipoSumaAsegurada;
    }

    /**
     * Sets the value of the tipoSumaAsegurada property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoSumaAsegurada(String value) {
        this.tipoSumaAsegurada = value;
    }

    /**
     * Gets the value of the valorFactura property.
     * 
     */
    public double getValorFactura() {
        return valorFactura;
    }

    /**
     * Sets the value of the valorFactura property.
     * 
     */
    public void setValorFactura(double value) {
        this.valorFactura = value;
    }

    /**
     * Gets the value of the ramo property.
     * 
     */
    public int getRamo() {
        return ramo;
    }

    /**
     * Sets the value of the ramo property.
     * 
     */
    public void setRamo(int value) {
        this.ramo = value;
    }

    /**
     * Gets the value of the tipoVehiculo property.
     * 
     */
    public int getTipoVehiculo() {
        return tipoVehiculo;
    }

    /**
     * Sets the value of the tipoVehiculo property.
     * 
     */
    public void setTipoVehiculo(int value) {
        this.tipoVehiculo = value;
    }

    /**
     * Gets the value of the uso property.
     * 
     */
    public int getUso() {
        return uso;
    }

    /**
     * Sets the value of the uso property.
     * 
     */
    public void setUso(int value) {
        this.uso = value;
    }

    /**
     * Gets the value of the estatusVehiculo property.
     * 
     */
    public int getEstatusVehiculo() {
        return estatusVehiculo;
    }

    /**
     * Sets the value of the estatusVehiculo property.
     * 
     */
    public void setEstatusVehiculo(int value) {
        this.estatusVehiculo = value;
    }

    /**
     * Gets the value of the numeroSolicitud property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroSolicitud() {
        return numeroSolicitud;
    }

    /**
     * Sets the value of the numeroSolicitud property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroSolicitud(String value) {
        this.numeroSolicitud = value;
    }

    /**
     * Gets the value of the adaptaciones property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCoberturasAdicionales }
     *     
     */
    public ArrayOfCoberturasAdicionales getAdaptaciones() {
        return adaptaciones;
    }

    /**
     * Sets the value of the adaptaciones property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCoberturasAdicionales }
     *     
     */
    public void setAdaptaciones(ArrayOfCoberturasAdicionales value) {
        this.adaptaciones = value;
    }

    /**
     * Gets the value of the equipoEspecial property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCoberturasAdicionales }
     *     
     */
    public ArrayOfCoberturasAdicionales getEquipoEspecial() {
        return equipoEspecial;
    }

    /**
     * Sets the value of the equipoEspecial property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCoberturasAdicionales }
     *     
     */
    public void setEquipoEspecial(ArrayOfCoberturasAdicionales value) {
        this.equipoEspecial = value;
    }

}
