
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
 *         &lt;element name="Get_Agente_Subcanal_JsonResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "getAgenteSubcanalJsonResult"
})
@XmlRootElement(name = "Get_Agente_Subcanal_JsonResponse")
public class GetAgenteSubcanalJsonResponse {

    @XmlElement(name = "Get_Agente_Subcanal_JsonResult")
    protected String getAgenteSubcanalJsonResult;

    /**
     * Gets the value of the getAgenteSubcanalJsonResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGetAgenteSubcanalJsonResult() {
        return getAgenteSubcanalJsonResult;
    }

    /**
     * Sets the value of the getAgenteSubcanalJsonResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGetAgenteSubcanalJsonResult(String value) {
        this.getAgenteSubcanalJsonResult = value;
    }

}
