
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
 *         &lt;element name="IdUsuario" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CadenaCotizaciones" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "idUsuario",
    "cadenaCotizaciones"
})
@XmlRootElement(name = "InfDoc_Set_UsuarioCotizacion")
public class InfDocSetUsuarioCotizacion {

    @XmlElement(name = "IdUsuario")
    protected int idUsuario;
    @XmlElement(name = "CadenaCotizaciones")
    protected String cadenaCotizaciones;

    /**
     * Gets the value of the idUsuario property.
     * 
     */
    public int getIdUsuario() {
        return idUsuario;
    }

    /**
     * Sets the value of the idUsuario property.
     * 
     */
    public void setIdUsuario(int value) {
        this.idUsuario = value;
    }

    /**
     * Gets the value of the cadenaCotizaciones property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCadenaCotizaciones() {
        return cadenaCotizaciones;
    }

    /**
     * Sets the value of the cadenaCotizaciones property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCadenaCotizaciones(String value) {
        this.cadenaCotizaciones = value;
    }

}
