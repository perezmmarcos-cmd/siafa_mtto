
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
 *         &lt;element name="Get_BalitasResult" type="{http://tempuri.org/}ArrayOfBalita" minOccurs="0"/>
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
    "getBalitasResult"
})
@XmlRootElement(name = "Get_BalitasResponse")
public class GetBalitasResponse {

    @XmlElement(name = "Get_BalitasResult")
    protected ArrayOfBalita getBalitasResult;

    /**
     * Gets the value of the getBalitasResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfBalita }
     *     
     */
    public ArrayOfBalita getGetBalitasResult() {
        return getBalitasResult;
    }

    /**
     * Sets the value of the getBalitasResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfBalita }
     *     
     */
    public void setGetBalitasResult(ArrayOfBalita value) {
        this.getBalitasResult = value;
    }

}
