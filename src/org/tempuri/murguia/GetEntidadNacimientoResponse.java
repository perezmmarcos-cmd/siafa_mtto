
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
 *         &lt;element name="Get_EntidadNacimientoResult" type="{http://tempuri.org/}ArrayOfComboElemento" minOccurs="0"/>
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
    "getEntidadNacimientoResult"
})
@XmlRootElement(name = "Get_EntidadNacimientoResponse")
public class GetEntidadNacimientoResponse {

    @XmlElement(name = "Get_EntidadNacimientoResult")
    protected ArrayOfComboElemento getEntidadNacimientoResult;

    /**
     * Gets the value of the getEntidadNacimientoResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfComboElemento }
     *     
     */
    public ArrayOfComboElemento getGetEntidadNacimientoResult() {
        return getEntidadNacimientoResult;
    }

    /**
     * Sets the value of the getEntidadNacimientoResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfComboElemento }
     *     
     */
    public void setGetEntidadNacimientoResult(ArrayOfComboElemento value) {
        this.getEntidadNacimientoResult = value;
    }

}
