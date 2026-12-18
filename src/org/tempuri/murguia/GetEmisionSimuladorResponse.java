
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
 *         &lt;element name="Get_Emision_simuladorResult" type="{http://tempuri.org/}poliza" minOccurs="0"/>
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
    "getEmisionSimuladorResult"
})
@XmlRootElement(name = "Get_Emision_simuladorResponse")
public class GetEmisionSimuladorResponse {

    @XmlElement(name = "Get_Emision_simuladorResult")
    protected Poliza getEmisionSimuladorResult;

    /**
     * Gets the value of the getEmisionSimuladorResult property.
     * 
     * @return
     *     possible object is
     *     {@link Poliza }
     *     
     */
    public Poliza getGetEmisionSimuladorResult() {
        return getEmisionSimuladorResult;
    }

    /**
     * Sets the value of the getEmisionSimuladorResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link Poliza }
     *     
     */
    public void setGetEmisionSimuladorResult(Poliza value) {
        this.getEmisionSimuladorResult = value;
    }

}
