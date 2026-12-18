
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
 *         &lt;element name="Get_Cotizacion_CoberturasAdicionalesResult" type="{http://tempuri.org/}ArrayOfCotizacionRespuesta" minOccurs="0"/>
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
    "getCotizacionCoberturasAdicionalesResult"
})
@XmlRootElement(name = "Get_Cotizacion_CoberturasAdicionalesResponse")
public class GetCotizacionCoberturasAdicionalesResponse {

    @XmlElement(name = "Get_Cotizacion_CoberturasAdicionalesResult")
    protected ArrayOfCotizacionRespuesta getCotizacionCoberturasAdicionalesResult;

    /**
     * Gets the value of the getCotizacionCoberturasAdicionalesResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCotizacionRespuesta }
     *     
     */
    public ArrayOfCotizacionRespuesta getGetCotizacionCoberturasAdicionalesResult() {
        return getCotizacionCoberturasAdicionalesResult;
    }

    /**
     * Sets the value of the getCotizacionCoberturasAdicionalesResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCotizacionRespuesta }
     *     
     */
    public void setGetCotizacionCoberturasAdicionalesResult(ArrayOfCotizacionRespuesta value) {
        this.getCotizacionCoberturasAdicionalesResult = value;
    }

}
