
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
 *         &lt;element name="Get_Cotizacion_simulador_JsonResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "getCotizacionSimuladorJsonResult"
})
@XmlRootElement(name = "Get_Cotizacion_simulador_JsonResponse")
public class GetCotizacionSimuladorJsonResponse {

    @XmlElement(name = "Get_Cotizacion_simulador_JsonResult")
    protected String getCotizacionSimuladorJsonResult;

    /**
     * Gets the value of the getCotizacionSimuladorJsonResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGetCotizacionSimuladorJsonResult() {
        return getCotizacionSimuladorJsonResult;
    }

    /**
     * Sets the value of the getCotizacionSimuladorJsonResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGetCotizacionSimuladorJsonResult(String value) {
        this.getCotizacionSimuladorJsonResult = value;
    }

}
