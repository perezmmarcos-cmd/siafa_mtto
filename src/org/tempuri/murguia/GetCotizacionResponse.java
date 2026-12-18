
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
 *         &lt;element name="Get_CotizacionResult" type="{http://tempuri.org/}ArrayOfCotizacionRespuesta" minOccurs="0"/>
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
    "getCotizacionResult"
})
@XmlRootElement(name = "Get_CotizacionResponse")
public class GetCotizacionResponse {

    @XmlElement(name = "Get_CotizacionResult")
    protected ArrayOfCotizacionRespuesta getCotizacionResult;

    /**
     * Gets the value of the getCotizacionResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCotizacionRespuesta }
     *     
     */
    public ArrayOfCotizacionRespuesta getGetCotizacionResult() {
        return getCotizacionResult;
    }

    /**
     * Sets the value of the getCotizacionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCotizacionRespuesta }
     *     
     */
    public void setGetCotizacionResult(ArrayOfCotizacionRespuesta value) {
        this.getCotizacionResult = value;
    }

}
