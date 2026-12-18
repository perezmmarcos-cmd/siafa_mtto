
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
 *         &lt;element name="Get_Cotizacion_VigenciaCerradaResult" type="{http://tempuri.org/}ArrayOfCotizacionRespuesta" minOccurs="0"/>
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
    "getCotizacionVigenciaCerradaResult"
})
@XmlRootElement(name = "Get_Cotizacion_VigenciaCerradaResponse")
public class GetCotizacionVigenciaCerradaResponse {

    @XmlElement(name = "Get_Cotizacion_VigenciaCerradaResult")
    protected ArrayOfCotizacionRespuesta getCotizacionVigenciaCerradaResult;

    /**
     * Gets the value of the getCotizacionVigenciaCerradaResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCotizacionRespuesta }
     *     
     */
    public ArrayOfCotizacionRespuesta getGetCotizacionVigenciaCerradaResult() {
        return getCotizacionVigenciaCerradaResult;
    }

    /**
     * Sets the value of the getCotizacionVigenciaCerradaResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCotizacionRespuesta }
     *     
     */
    public void setGetCotizacionVigenciaCerradaResult(ArrayOfCotizacionRespuesta value) {
        this.getCotizacionVigenciaCerradaResult = value;
    }

}
