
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
 *         &lt;element name="Get_EmisionResult" type="{http://tempuri.org/}poliza" minOccurs="0"/>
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
    "getEmisionResult"
})
@XmlRootElement(name = "Get_EmisionResponse")
public class GetEmisionResponse {

    @XmlElement(name = "Get_EmisionResult")
    protected Poliza getEmisionResult;

    /**
     * Gets the value of the getEmisionResult property.
     * 
     * @return
     *     possible object is
     *     {@link Poliza }
     *     
     */
    public Poliza getGetEmisionResult() {
        return getEmisionResult;
    }

    /**
     * Sets the value of the getEmisionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link Poliza }
     *     
     */
    public void setGetEmisionResult(Poliza value) {
        this.getEmisionResult = value;
    }

}
