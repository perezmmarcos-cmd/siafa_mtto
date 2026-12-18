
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
 *         &lt;element name="Get_ConfigRenovacionAnticipadaResult" type="{http://tempuri.org/}RenovacionAnticipada" minOccurs="0"/>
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
    "getConfigRenovacionAnticipadaResult"
})
@XmlRootElement(name = "Get_ConfigRenovacionAnticipadaResponse")
public class GetConfigRenovacionAnticipadaResponse {

    @XmlElement(name = "Get_ConfigRenovacionAnticipadaResult")
    protected RenovacionAnticipada getConfigRenovacionAnticipadaResult;

    /**
     * Gets the value of the getConfigRenovacionAnticipadaResult property.
     * 
     * @return
     *     possible object is
     *     {@link RenovacionAnticipada }
     *     
     */
    public RenovacionAnticipada getGetConfigRenovacionAnticipadaResult() {
        return getConfigRenovacionAnticipadaResult;
    }

    /**
     * Sets the value of the getConfigRenovacionAnticipadaResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link RenovacionAnticipada }
     *     
     */
    public void setGetConfigRenovacionAnticipadaResult(RenovacionAnticipada value) {
        this.getConfigRenovacionAnticipadaResult = value;
    }

}
