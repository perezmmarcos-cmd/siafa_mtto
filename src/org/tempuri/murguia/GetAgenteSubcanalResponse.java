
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
 *         &lt;element name="Get_Agente_SubcanalResult" type="{http://tempuri.org/}ArrayOfAgenteCanal" minOccurs="0"/>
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
    "getAgenteSubcanalResult"
})
@XmlRootElement(name = "Get_Agente_SubcanalResponse")
public class GetAgenteSubcanalResponse {

    @XmlElement(name = "Get_Agente_SubcanalResult")
    protected ArrayOfAgenteCanal getAgenteSubcanalResult;

    /**
     * Gets the value of the getAgenteSubcanalResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAgenteCanal }
     *     
     */
    public ArrayOfAgenteCanal getGetAgenteSubcanalResult() {
        return getAgenteSubcanalResult;
    }

    /**
     * Sets the value of the getAgenteSubcanalResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAgenteCanal }
     *     
     */
    public void setGetAgenteSubcanalResult(ArrayOfAgenteCanal value) {
        this.getAgenteSubcanalResult = value;
    }

}
