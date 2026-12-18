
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
 *         &lt;element name="Get_Agente_Aseguradoras_SubcanalResult" type="{http://tempuri.org/}ArrayOfAseguradora" minOccurs="0"/>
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
    "getAgenteAseguradorasSubcanalResult"
})
@XmlRootElement(name = "Get_Agente_Aseguradoras_SubcanalResponse")
public class GetAgenteAseguradorasSubcanalResponse {

    @XmlElement(name = "Get_Agente_Aseguradoras_SubcanalResult")
    protected ArrayOfAseguradora getAgenteAseguradorasSubcanalResult;

    /**
     * Gets the value of the getAgenteAseguradorasSubcanalResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfAseguradora }
     *     
     */
    public ArrayOfAseguradora getGetAgenteAseguradorasSubcanalResult() {
        return getAgenteAseguradorasSubcanalResult;
    }

    /**
     * Sets the value of the getAgenteAseguradorasSubcanalResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfAseguradora }
     *     
     */
    public void setGetAgenteAseguradorasSubcanalResult(ArrayOfAseguradora value) {
        this.getAgenteAseguradorasSubcanalResult = value;
    }

}
