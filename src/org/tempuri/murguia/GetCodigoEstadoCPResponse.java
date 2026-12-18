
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
 *         &lt;element name="Get_CodigoEstado_CPResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "getCodigoEstadoCPResult"
})
@XmlRootElement(name = "Get_CodigoEstado_CPResponse")
public class GetCodigoEstadoCPResponse {

    @XmlElement(name = "Get_CodigoEstado_CPResult")
    protected String getCodigoEstadoCPResult;

    /**
     * Gets the value of the getCodigoEstadoCPResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGetCodigoEstadoCPResult() {
        return getCodigoEstadoCPResult;
    }

    /**
     * Sets the value of the getCodigoEstadoCPResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGetCodigoEstadoCPResult(String value) {
        this.getCodigoEstadoCPResult = value;
    }

}
