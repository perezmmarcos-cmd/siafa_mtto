
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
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
 *         &lt;element name="pTipo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pMarca" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pModelo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pIdTipoUso" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pIdTipoVehiculo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "pTipo",
    "pMarca",
    "pModelo",
    "pIdTipoUso",
    "pIdTipoVehiculo"
})
@XmlRootElement(name = "Get_Descripciones")
public class GetDescripciones {

    protected String pTipo;
    protected String pMarca;
    protected String pModelo;
    protected String pIdTipoUso;
    protected String pIdTipoVehiculo;

    /**
     * Gets the value of the pTipo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPTipo() {
        return pTipo;
    }

    /**
     * Sets the value of the pTipo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPTipo(String value) {
        this.pTipo = value;
    }

    /**
     * Gets the value of the pMarca property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPMarca() {
        return pMarca;
    }

    /**
     * Sets the value of the pMarca property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPMarca(String value) {
        this.pMarca = value;
    }

    /**
     * Gets the value of the pModelo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPModelo() {
        return pModelo;
    }

    /**
     * Sets the value of the pModelo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPModelo(String value) {
        this.pModelo = value;
    }

    /**
     * Gets the value of the pIdTipoUso property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPIdTipoUso() {
        return pIdTipoUso;
    }

    /**
     * Sets the value of the pIdTipoUso property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPIdTipoUso(String value) {
        this.pIdTipoUso = value;
    }

    /**
     * Gets the value of the pIdTipoVehiculo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPIdTipoVehiculo() {
        return pIdTipoVehiculo;
    }

    /**
     * Sets the value of the pIdTipoVehiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPIdTipoVehiculo(String value) {
        this.pIdTipoVehiculo = value;
    }

}
