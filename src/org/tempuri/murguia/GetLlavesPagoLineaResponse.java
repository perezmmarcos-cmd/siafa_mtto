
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
 *         &lt;element name="Get_LlavesPagoLineaResult" type="{http://tempuri.org/}PagoLineaQTS" minOccurs="0"/>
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
    "getLlavesPagoLineaResult"
})
@XmlRootElement(name = "Get_LlavesPagoLineaResponse")
public class GetLlavesPagoLineaResponse {

    @XmlElement(name = "Get_LlavesPagoLineaResult")
    protected PagoLineaQTS getLlavesPagoLineaResult;

    /**
     * Gets the value of the getLlavesPagoLineaResult property.
     * 
     * @return
     *     possible object is
     *     {@link PagoLineaQTS }
     *     
     */
    public PagoLineaQTS getGetLlavesPagoLineaResult() {
        return getLlavesPagoLineaResult;
    }

    /**
     * Sets the value of the getLlavesPagoLineaResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link PagoLineaQTS }
     *     
     */
    public void setGetLlavesPagoLineaResult(PagoLineaQTS value) {
        this.getLlavesPagoLineaResult = value;
    }

}
