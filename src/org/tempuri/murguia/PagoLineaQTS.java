
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for PagoLineaQTS complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="PagoLineaQTS">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="wpuid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="wptoken" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PagoLineaQTS", propOrder = {
    "wpuid",
    "wptoken"
})
public class PagoLineaQTS {

    protected String wpuid;
    protected String wptoken;

    /**
     * Gets the value of the wpuid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWpuid() {
        return wpuid;
    }

    /**
     * Sets the value of the wpuid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWpuid(String value) {
        this.wpuid = value;
    }

    /**
     * Gets the value of the wptoken property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWptoken() {
        return wptoken;
    }

    /**
     * Sets the value of the wptoken property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWptoken(String value) {
        this.wptoken = value;
    }

}
