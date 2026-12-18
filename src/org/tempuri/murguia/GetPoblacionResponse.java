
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
 *         &lt;element name="Get_PoblacionResult" type="{http://tempuri.org/}Poblacion" minOccurs="0"/>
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
    "getPoblacionResult"
})
@XmlRootElement(name = "Get_PoblacionResponse")
public class GetPoblacionResponse {

    @XmlElement(name = "Get_PoblacionResult")
    protected Poblacion getPoblacionResult;

    /**
     * Gets the value of the getPoblacionResult property.
     * 
     * @return
     *     possible object is
     *     {@link Poblacion }
     *     
     */
    public Poblacion getGetPoblacionResult() {
        return getPoblacionResult;
    }

    /**
     * Sets the value of the getPoblacionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link Poblacion }
     *     
     */
    public void setGetPoblacionResult(Poblacion value) {
        this.getPoblacionResult = value;
    }

}
