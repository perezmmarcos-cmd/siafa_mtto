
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
 *         &lt;element name="Set_CancelaPolizaResult" type="{http://tempuri.org/}RespuestaCancelacion" minOccurs="0"/>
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
    "setCancelaPolizaResult"
})
@XmlRootElement(name = "Set_CancelaPolizaResponse")
public class SetCancelaPolizaResponse {

    @XmlElement(name = "Set_CancelaPolizaResult")
    protected RespuestaCancelacion setCancelaPolizaResult;

    /**
     * Gets the value of the setCancelaPolizaResult property.
     * 
     * @return
     *     possible object is
     *     {@link RespuestaCancelacion }
     *     
     */
    public RespuestaCancelacion getSetCancelaPolizaResult() {
        return setCancelaPolizaResult;
    }

    /**
     * Sets the value of the setCancelaPolizaResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link RespuestaCancelacion }
     *     
     */
    public void setSetCancelaPolizaResult(RespuestaCancelacion value) {
        this.setCancelaPolizaResult = value;
    }

}
