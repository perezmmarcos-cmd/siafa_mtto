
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
 *         &lt;element name="InfDoc_Get_AgenteResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "infDocGetAgenteResult"
})
@XmlRootElement(name = "InfDoc_Get_AgenteResponse")
public class InfDocGetAgenteResponse {

    @XmlElement(name = "InfDoc_Get_AgenteResult")
    protected String infDocGetAgenteResult;

    /**
     * Gets the value of the infDocGetAgenteResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInfDocGetAgenteResult() {
        return infDocGetAgenteResult;
    }

    /**
     * Sets the value of the infDocGetAgenteResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInfDocGetAgenteResult(String value) {
        this.infDocGetAgenteResult = value;
    }

}
