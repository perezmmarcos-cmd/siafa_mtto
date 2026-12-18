
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for InfoPago complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="InfoPago">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CvBanco" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CvTipoTarjeta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NumeroTarjeta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NombreTitular" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MesVencimiento" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AnioVencimiento" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CodigoSeguridad" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Direcciontarjetahabiente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InfoPago", propOrder = {
    "cvBanco",
    "cvTipoTarjeta",
    "numeroTarjeta",
    "nombreTitular",
    "mesVencimiento",
    "anioVencimiento",
    "codigoSeguridad",
    "direcciontarjetahabiente"
})
public class InfoPago {

    @XmlElement(name = "CvBanco")
    protected String cvBanco;
    @XmlElement(name = "CvTipoTarjeta")
    protected String cvTipoTarjeta;
    @XmlElement(name = "NumeroTarjeta")
    protected String numeroTarjeta;
    @XmlElement(name = "NombreTitular")
    protected String nombreTitular;
    @XmlElement(name = "MesVencimiento")
    protected String mesVencimiento;
    @XmlElement(name = "AnioVencimiento")
    protected String anioVencimiento;
    @XmlElement(name = "CodigoSeguridad")
    protected String codigoSeguridad;
    @XmlElement(name = "Direcciontarjetahabiente")
    protected String direcciontarjetahabiente;

    /**
     * Gets the value of the cvBanco property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCvBanco() {
        return cvBanco;
    }

    /**
     * Sets the value of the cvBanco property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCvBanco(String value) {
        this.cvBanco = value;
    }

    /**
     * Gets the value of the cvTipoTarjeta property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCvTipoTarjeta() {
        return cvTipoTarjeta;
    }

    /**
     * Sets the value of the cvTipoTarjeta property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCvTipoTarjeta(String value) {
        this.cvTipoTarjeta = value;
    }

    /**
     * Gets the value of the numeroTarjeta property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    /**
     * Sets the value of the numeroTarjeta property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroTarjeta(String value) {
        this.numeroTarjeta = value;
    }

    /**
     * Gets the value of the nombreTitular property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreTitular() {
        return nombreTitular;
    }

    /**
     * Sets the value of the nombreTitular property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreTitular(String value) {
        this.nombreTitular = value;
    }

    /**
     * Gets the value of the mesVencimiento property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMesVencimiento() {
        return mesVencimiento;
    }

    /**
     * Sets the value of the mesVencimiento property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMesVencimiento(String value) {
        this.mesVencimiento = value;
    }

    /**
     * Gets the value of the anioVencimiento property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAnioVencimiento() {
        return anioVencimiento;
    }

    /**
     * Sets the value of the anioVencimiento property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAnioVencimiento(String value) {
        this.anioVencimiento = value;
    }

    /**
     * Gets the value of the codigoSeguridad property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoSeguridad() {
        return codigoSeguridad;
    }

    /**
     * Sets the value of the codigoSeguridad property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoSeguridad(String value) {
        this.codigoSeguridad = value;
    }

    /**
     * Gets the value of the direcciontarjetahabiente property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirecciontarjetahabiente() {
        return direcciontarjetahabiente;
    }

    /**
     * Sets the value of the direcciontarjetahabiente property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirecciontarjetahabiente(String value) {
        this.direcciontarjetahabiente = value;
    }

}
