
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
 *         &lt;element name="Get_ConfigurationIdResult" type="{http://tempuri.org/}Mc_config" minOccurs="0"/>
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
    "getConfigurationIdResult"
})
@XmlRootElement(name = "Get_ConfigurationIdResponse")
public class GetConfigurationIdResponse {

    @XmlElement(name = "Get_ConfigurationIdResult")
    protected McConfig getConfigurationIdResult;

    /**
     * Gets the value of the getConfigurationIdResult property.
     * 
     * @return
     *     possible object is
     *     {@link McConfig }
     *     
     */
    public McConfig getGetConfigurationIdResult() {
        return getConfigurationIdResult;
    }

    /**
     * Sets the value of the getConfigurationIdResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link McConfig }
     *     
     */
    public void setGetConfigurationIdResult(McConfig value) {
        this.getConfigurationIdResult = value;
    }

}
