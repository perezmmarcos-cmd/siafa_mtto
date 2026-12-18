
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
 *         &lt;element name="reversaCadenaResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "reversaCadenaResult"
})
@XmlRootElement(name = "reversaCadenaResponse")
public class ReversaCadenaResponse {

    protected String reversaCadenaResult;

    /**
     * Gets the value of the reversaCadenaResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReversaCadenaResult() {
        return reversaCadenaResult;
    }

    /**
     * Sets the value of the reversaCadenaResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReversaCadenaResult(String value) {
        this.reversaCadenaResult = value;
    }

}
