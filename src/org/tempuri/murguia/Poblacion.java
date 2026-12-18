
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Poblacion complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Poblacion">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CodigoPostal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EstadoCodigo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Municipio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MunicipioCodigo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Colonia" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ColoniaCodigo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TipoAsentamiento" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TipoAsentamientoCodigo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CiudadDescripcion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Zona" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ClaveCiudad" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Poblacion", propOrder = {
    "codigoPostal",
    "estado",
    "estadoCodigo",
    "municipio",
    "municipioCodigo",
    "colonia",
    "coloniaCodigo",
    "tipoAsentamiento",
    "tipoAsentamientoCodigo",
    "ciudadDescripcion",
    "zona",
    "claveCiudad"
})
public class Poblacion {

    @XmlElement(name = "CodigoPostal")
    protected String codigoPostal;
    @XmlElement(name = "Estado")
    protected String estado;
    @XmlElement(name = "EstadoCodigo")
    protected String estadoCodigo;
    @XmlElement(name = "Municipio")
    protected String municipio;
    @XmlElement(name = "MunicipioCodigo")
    protected String municipioCodigo;
    @XmlElement(name = "Colonia")
    protected String colonia;
    @XmlElement(name = "ColoniaCodigo")
    protected String coloniaCodigo;
    @XmlElement(name = "TipoAsentamiento")
    protected String tipoAsentamiento;
    @XmlElement(name = "TipoAsentamientoCodigo")
    protected String tipoAsentamientoCodigo;
    @XmlElement(name = "CiudadDescripcion")
    protected String ciudadDescripcion;
    @XmlElement(name = "Zona")
    protected String zona;
    @XmlElement(name = "ClaveCiudad")
    protected String claveCiudad;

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
     * Gets the value of the estadoCodigo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstadoCodigo() {
        return estadoCodigo;
    }

    /**
     * Sets the value of the estadoCodigo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstadoCodigo(String value) {
        this.estadoCodigo = value;
    }

    /**
     * Gets the value of the municipio property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMunicipio() {
        return municipio;
    }

    /**
     * Sets the value of the municipio property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMunicipio(String value) {
        this.municipio = value;
    }

    /**
     * Gets the value of the municipioCodigo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMunicipioCodigo() {
        return municipioCodigo;
    }

    /**
     * Sets the value of the municipioCodigo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMunicipioCodigo(String value) {
        this.municipioCodigo = value;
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
     * Gets the value of the coloniaCodigo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getColoniaCodigo() {
        return coloniaCodigo;
    }

    /**
     * Sets the value of the coloniaCodigo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setColoniaCodigo(String value) {
        this.coloniaCodigo = value;
    }

    /**
     * Gets the value of the tipoAsentamiento property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoAsentamiento() {
        return tipoAsentamiento;
    }

    /**
     * Sets the value of the tipoAsentamiento property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoAsentamiento(String value) {
        this.tipoAsentamiento = value;
    }

    /**
     * Gets the value of the tipoAsentamientoCodigo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoAsentamientoCodigo() {
        return tipoAsentamientoCodigo;
    }

    /**
     * Sets the value of the tipoAsentamientoCodigo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoAsentamientoCodigo(String value) {
        this.tipoAsentamientoCodigo = value;
    }

    /**
     * Gets the value of the ciudadDescripcion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCiudadDescripcion() {
        return ciudadDescripcion;
    }

    /**
     * Sets the value of the ciudadDescripcion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCiudadDescripcion(String value) {
        this.ciudadDescripcion = value;
    }

    /**
     * Gets the value of the zona property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZona() {
        return zona;
    }

    /**
     * Sets the value of the zona property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZona(String value) {
        this.zona = value;
    }

    /**
     * Gets the value of the claveCiudad property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClaveCiudad() {
        return claveCiudad;
    }

    /**
     * Sets the value of the claveCiudad property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClaveCiudad(String value) {
        this.claveCiudad = value;
    }

}
