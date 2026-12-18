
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
 *         &lt;element name="pNumeroPoliza" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pRecuperaTarjeta" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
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
    "pNumeroPoliza",
    "pRecuperaTarjeta"
})
@XmlRootElement(name = "ConsultaPoliza_v2")
public class ConsultaPolizaV2 {

    protected String pNumeroPoliza;
    protected boolean pRecuperaTarjeta;

    /**
     * Gets the value of the pNumeroPoliza property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPNumeroPoliza() {
        return pNumeroPoliza;
    }

    /**
     * Sets the value of the pNumeroPoliza property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPNumeroPoliza(String value) {
        this.pNumeroPoliza = value;
    }

    /**
     * Gets the value of the pRecuperaTarjeta property.
     * 
     */
    public boolean isPRecuperaTarjeta() {
        return pRecuperaTarjeta;
    }

    /**
     * Sets the value of the pRecuperaTarjeta property.
     * 
     */
    public void setPRecuperaTarjeta(boolean value) {
        this.pRecuperaTarjeta = value;
    }

}
