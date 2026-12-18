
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
 *         &lt;element name="Notarjeta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IdSubCanal" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "notarjeta",
    "idSubCanal"
})
@XmlRootElement(name = "Get_ValidacionTarjetas")
public class GetValidacionTarjetas {

    @XmlElement(name = "Notarjeta")
    protected String notarjeta;
    @XmlElement(name = "IdSubCanal")
    protected int idSubCanal;

    /**
     * Gets the value of the notarjeta property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNotarjeta() {
        return notarjeta;
    }

    /**
     * Sets the value of the notarjeta property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNotarjeta(String value) {
        this.notarjeta = value;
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

}
