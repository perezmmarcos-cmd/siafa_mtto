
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
 *         &lt;element name="Get_TipoTarjetasQualitasResult" type="{http://tempuri.org/}ArrayOfComboElemento" minOccurs="0"/>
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
    "getTipoTarjetasQualitasResult"
})
@XmlRootElement(name = "Get_TipoTarjetasQualitasResponse")
public class GetTipoTarjetasQualitasResponse {

    @XmlElement(name = "Get_TipoTarjetasQualitasResult")
    protected ArrayOfComboElemento getTipoTarjetasQualitasResult;

    /**
     * Gets the value of the getTipoTarjetasQualitasResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfComboElemento }
     *     
     */
    public ArrayOfComboElemento getGetTipoTarjetasQualitasResult() {
        return getTipoTarjetasQualitasResult;
    }

    /**
     * Sets the value of the getTipoTarjetasQualitasResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfComboElemento }
     *     
     */
    public void setGetTipoTarjetasQualitasResult(ArrayOfComboElemento value) {
        this.getTipoTarjetasQualitasResult = value;
    }

}
