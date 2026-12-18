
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
 *         &lt;element name="Get_TipoTarjetasAtlasResult" type="{http://tempuri.org/}ArrayOfComboElemento" minOccurs="0"/>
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
    "getTipoTarjetasAtlasResult"
})
@XmlRootElement(name = "Get_TipoTarjetasAtlasResponse")
public class GetTipoTarjetasAtlasResponse {

    @XmlElement(name = "Get_TipoTarjetasAtlasResult")
    protected ArrayOfComboElemento getTipoTarjetasAtlasResult;

    /**
     * Gets the value of the getTipoTarjetasAtlasResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfComboElemento }
     *     
     */
    public ArrayOfComboElemento getGetTipoTarjetasAtlasResult() {
        return getTipoTarjetasAtlasResult;
    }

    /**
     * Sets the value of the getTipoTarjetasAtlasResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfComboElemento }
     *     
     */
    public void setGetTipoTarjetasAtlasResult(ArrayOfComboElemento value) {
        this.getTipoTarjetasAtlasResult = value;
    }

}
