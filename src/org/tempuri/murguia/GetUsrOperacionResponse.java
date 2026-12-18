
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
 *         &lt;element name="Get_UsrOperacionResult" type="{http://tempuri.org/}UsrOperacion" minOccurs="0"/>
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
    "getUsrOperacionResult"
})
@XmlRootElement(name = "Get_UsrOperacionResponse")
public class GetUsrOperacionResponse {

    @XmlElement(name = "Get_UsrOperacionResult")
    protected UsrOperacion getUsrOperacionResult;

    /**
     * Gets the value of the getUsrOperacionResult property.
     * 
     * @return
     *     possible object is
     *     {@link UsrOperacion }
     *     
     */
    public UsrOperacion getGetUsrOperacionResult() {
        return getUsrOperacionResult;
    }

    /**
     * Sets the value of the getUsrOperacionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link UsrOperacion }
     *     
     */
    public void setGetUsrOperacionResult(UsrOperacion value) {
        this.getUsrOperacionResult = value;
    }

}
