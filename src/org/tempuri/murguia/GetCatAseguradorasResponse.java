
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
 *         &lt;element name="Get_CatAseguradorasResult" type="{http://tempuri.org/}ArrayOfAseguradora" minOccurs="0"/>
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
    "getCatAseguradorasResult"
})
@XmlRootElement(name = "Get_CatAseguradorasResponse")
public class GetCatAseguradorasResponse {

    @XmlElement(name = "Get_CatAseguradorasResult")
    protected ArrayOfAseguradora getCatAseguradorasResult;

    /**
     * Gets the value of the getCatAseguradorasResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAseguradora }
     *     
     */
    public ArrayOfAseguradora getGetCatAseguradorasResult() {
        return getCatAseguradorasResult;
    }

    /**
     * Sets the value of the getCatAseguradorasResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAseguradora }
     *     
     */
    public void setGetCatAseguradorasResult(ArrayOfAseguradora value) {
        this.getCatAseguradorasResult = value;
    }

}
