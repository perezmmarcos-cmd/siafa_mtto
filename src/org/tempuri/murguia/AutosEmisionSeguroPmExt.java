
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
 *         &lt;element name="cotizacionID" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="numeroMotor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroSerie" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="placas" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroSolicitud" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InfoContratante" type="{http://tempuri.org/}InfoContratantePM" minOccurs="0"/>
 *         &lt;element name="InfoAsegurado" type="{http://tempuri.org/}InfoAseguradoPM" minOccurs="0"/>
 *         &lt;element name="IdPrograma" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "cotizacionID",
    "numeroMotor",
    "numeroSerie",
    "placas",
    "numeroSolicitud",
    "infoContratante",
    "infoAsegurado",
    "idPrograma"
})
@XmlRootElement(name = "AutosEmisionSeguroPmExt")
public class AutosEmisionSeguroPmExt {

    protected String usuario;
    protected String clave;
    protected int cotizacionID;
    protected String numeroMotor;
    protected String numeroSerie;
    protected String placas;
    protected String numeroSolicitud;
    @XmlElement(name = "InfoContratante")
    protected InfoContratantePM infoContratante;
    @XmlElement(name = "InfoAsegurado")
    protected InfoAseguradoPM infoAsegurado;
    @XmlElement(name = "IdPrograma")
    protected int idPrograma;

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
     *     {@link InfoContratantePM }
     *     
     */
    public InfoContratantePM getInfoContratante() {
        return infoContratante;
    }

    /**
     * Sets the value of the infoContratante property.
     * 
     * @param value
     *     allowed object is
     *     {@link InfoContratantePM }
     *     
     */
    public void setInfoContratante(InfoContratantePM value) {
        this.infoContratante = value;
    }

    /**
     * Gets the value of the infoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link InfoAseguradoPM }
     *     
     */
    public InfoAseguradoPM getInfoAsegurado() {
        return infoAsegurado;
    }

    /**
     * Sets the value of the infoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link InfoAseguradoPM }
     *     
     */
    public void setInfoAsegurado(InfoAseguradoPM value) {
        this.infoAsegurado = value;
    }

    /**
     * Gets the value of the idPrograma property.
     * 
     */
    public int getIdPrograma() {
        return idPrograma;
    }

    /**
     * Sets the value of the idPrograma property.
     * 
     */
    public void setIdPrograma(int value) {
        this.idPrograma = value;
    }

}
