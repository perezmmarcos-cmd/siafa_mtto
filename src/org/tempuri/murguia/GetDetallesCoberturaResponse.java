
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
 *         &lt;element name="Get_DetallesCoberturaResult" type="{http://tempuri.org/}ArrayOfDetallesCobertura" minOccurs="0"/>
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
    "getDetallesCoberturaResult"
})
@XmlRootElement(name = "Get_DetallesCoberturaResponse")
public class GetDetallesCoberturaResponse {

    @XmlElement(name = "Get_DetallesCoberturaResult")
    protected ArrayOfDetallesCobertura getDetallesCoberturaResult;

    /**
     * Gets the value of the getDetallesCoberturaResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfDetallesCobertura }
     *     
     */
    public ArrayOfDetallesCobertura getGetDetallesCoberturaResult() {
        return getDetallesCoberturaResult;
    }

    /**
     * Sets the value of the getDetallesCoberturaResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfDetallesCobertura }
     *     
     */
    public void setGetDetallesCoberturaResult(ArrayOfDetallesCobertura value) {
        this.getDetallesCoberturaResult = value;
    }

}
