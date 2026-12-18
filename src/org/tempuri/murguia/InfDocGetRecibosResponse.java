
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
 *         &lt;element name="InfDoc_Get_RecibosResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "infDocGetRecibosResult"
})
@XmlRootElement(name = "InfDoc_Get_RecibosResponse")
public class InfDocGetRecibosResponse {

    @XmlElement(name = "InfDoc_Get_RecibosResult")
    protected String infDocGetRecibosResult;

    /**
     * Gets the value of the infDocGetRecibosResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInfDocGetRecibosResult() {
        return infDocGetRecibosResult;
    }

    /**
     * Sets the value of the infDocGetRecibosResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInfDocGetRecibosResult(String value) {
        this.infDocGetRecibosResult = value;
    }

}
