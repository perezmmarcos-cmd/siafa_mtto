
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
 *         &lt;element name="user" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="password" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Id_SubCanal" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="cotizacionID" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="numeroMotor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroSerie" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="placas" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroSolicitud" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InfoContratante" type="{http://tempuri.org/}InfoContratante" minOccurs="0"/>
 *         &lt;element name="InfoAsegurado" type="{http://tempuri.org/}InfoAsegurado" minOccurs="0"/>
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
    "user",
    "password",
    "idSubCanal",
    "cotizacionID",
    "numeroMotor",
    "numeroSerie",
    "placas",
    "numeroSolicitud",
    "infoContratante",
    "infoAsegurado"
})
@XmlRootElement(name = "Get_Emision")
public class GetEmision {

    protected String user;
    protected String password;
    @XmlElement(name = "Id_SubCanal")
    protected int idSubCanal;
    protected int cotizacionID;
    protected String numeroMotor;
    protected String numeroSerie;
    protected String placas;
    protected String numeroSolicitud;
    @XmlElement(name = "InfoContratante")
    protected InfoContratante infoContratante;
    @XmlElement(name = "InfoAsegurado")
    protected InfoAsegurado infoAsegurado;

    /**
     * Gets the value of the user property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUser() {
        return user;
    }

    /**
     * Sets the value of the user property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUser(String value) {
        this.user = value;
    }

    /**
     * Gets the value of the password property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the value of the password property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPassword(String value) {
        this.password = value;
    }

    /**
     * Gets the value of the idSubCanal property.
     * 
     */
    public int getIdSubCanal() {
        return idSubCanal;
    }

    /**
     * Sets the value of the idSubCanal property.
     * 
     */
    public void setIdSubCanal(int value) {
        this.idSubCanal = value;
    }

    /**
     * Gets the value of the cotizacionID property.
     * 
     */
    public int getCotizacionID() {
        return cotizacionID;
    }

    /**
     * Sets the value of the cotizacionID property.
     * 
     */
    public void setCotizacionID(int value) {
        this.cotizacionID = value;
    }

    /**
     * Gets the value of the numeroMotor property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroMotor() {
        return numeroMotor;
    }

    /**
     * Sets the value of the numeroMotor property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroMotor(String value) {
        this.numeroMotor = value;
    }

    /**
     * Gets the value of the numeroSerie property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroSerie() {
        return numeroSerie;
    }

    /**
     * Sets the value of the numeroSerie property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroSerie(String value) {
        this.numeroSerie = value;
    }

    /**
     * Gets the value of the placas property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlacas() {
        return placas;
    }

    /**
     * Sets the value of the placas property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlacas(String value) {
        this.placas = value;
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
     * Gets the value of the infoContratante property.
     * 
     * @return
     *     possible object is
     *     {@link InfoContratante }
     *     
     */
    public InfoContratante getInfoContratante() {
        return infoContratante;
    }

    /**
     * Sets the value of the infoContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link InfoContratante }
     *     
     */
    public void setInfoContratante(InfoContratante value) {
        this.infoContratante = value;
    }

    /**
     * Gets the value of the infoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link InfoAsegurado }
     *     
     */
    public InfoAsegurado getInfoAsegurado() {
        return infoAsegurado;
    }

    /**
     * Sets the value of the infoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link InfoAsegurado }
     *     
     */
    public void setInfoAsegurado(InfoAsegurado value) {
        this.infoAsegurado = value;
    }

}
