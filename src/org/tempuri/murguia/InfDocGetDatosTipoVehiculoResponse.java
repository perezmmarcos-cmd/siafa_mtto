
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
 *         &lt;element name="InfDoc_Get_DatosTipoVehiculoResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "infDocGetDatosTipoVehiculoResult"
})
@XmlRootElement(name = "InfDoc_Get_DatosTipoVehiculoResponse")
public class InfDocGetDatosTipoVehiculoResponse {

    @XmlElement(name = "InfDoc_Get_DatosTipoVehiculoResult")
    protected String infDocGetDatosTipoVehiculoResult;

    /**
     * Gets the value of the infDocGetDatosTipoVehiculoResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInfDocGetDatosTipoVehiculoResult() {
        return infDocGetDatosTipoVehiculoResult;
    }

    /**
     * Sets the value of the infDocGetDatosTipoVehiculoResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInfDocGetDatosTipoVehiculoResult(String value) {
        this.infDocGetDatosTipoVehiculoResult = value;
    }

}
