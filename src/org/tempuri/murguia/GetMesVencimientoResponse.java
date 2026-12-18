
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
 *         &lt;element name="Get_MesVencimientoResult" type="{http://tempuri.org/}ArrayOfComboElemento" minOccurs="0"/>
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
    "getMesVencimientoResult"
})
@XmlRootElement(name = "Get_MesVencimientoResponse")
public class GetMesVencimientoResponse {

    @XmlElement(name = "Get_MesVencimientoResult")
    protected ArrayOfComboElemento getMesVencimientoResult;

    /**
     * Gets the value of the getMesVencimientoResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfComboElemento }
     *     
     */
    public ArrayOfComboElemento getGetMesVencimientoResult() {
        return getMesVencimientoResult;
    }

    /**
     * Sets the value of the getMesVencimientoResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfComboElemento }
     *     
     */
    public void setGetMesVencimientoResult(ArrayOfComboElemento value) {
        this.getMesVencimientoResult = value;
    }

}
