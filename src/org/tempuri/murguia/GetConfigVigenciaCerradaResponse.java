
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
 *         &lt;element name="Get_ConfigVigenciaCerradaResult" type="{http://tempuri.org/}VigenciaCerrada" minOccurs="0"/>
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
    "getConfigVigenciaCerradaResult"
})
@XmlRootElement(name = "Get_ConfigVigenciaCerradaResponse")
public class GetConfigVigenciaCerradaResponse {

    @XmlElement(name = "Get_ConfigVigenciaCerradaResult")
    protected VigenciaCerrada getConfigVigenciaCerradaResult;

    /**
     * Gets the value of the getConfigVigenciaCerradaResult property.
     * 
     * @return
     *     possible object is
     *     {@link VigenciaCerrada }
     *     
     */
    public VigenciaCerrada getGetConfigVigenciaCerradaResult() {
        return getConfigVigenciaCerradaResult;
    }

    /**
     * Sets the value of the getConfigVigenciaCerradaResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link VigenciaCerrada }
     *     
     */
    public void setGetConfigVigenciaCerradaResult(VigenciaCerrada value) {
        this.getConfigVigenciaCerradaResult = value;
    }

}
