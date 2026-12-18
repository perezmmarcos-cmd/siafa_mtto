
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
 *         &lt;element name="Get_SubCanalParametrosResult" type="{http://tempuri.org/}SubCanalParametros" minOccurs="0"/>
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
    "getSubCanalParametrosResult"
})
@XmlRootElement(name = "Get_SubCanalParametrosResponse")
public class GetSubCanalParametrosResponse {

    @XmlElement(name = "Get_SubCanalParametrosResult")
    protected SubCanalParametros getSubCanalParametrosResult;

    /**
     * Gets the value of the getSubCanalParametrosResult property.
     * 
     * @return
     *     possible object is
     *     {@link SubCanalParametros }
     *     
     */
    public SubCanalParametros getGetSubCanalParametrosResult() {
        return getSubCanalParametrosResult;
    }

    /**
     * Sets the value of the getSubCanalParametrosResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link SubCanalParametros }
     *     
     */
    public void setGetSubCanalParametrosResult(SubCanalParametros value) {
        this.getSubCanalParametrosResult = value;
    }

}
