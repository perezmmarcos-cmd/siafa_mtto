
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
 *         &lt;element name="ConsultaPoliza_v2Result" type="{http://tempuri.org/}poliza" minOccurs="0"/>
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
    "consultaPolizaV2Result"
})
@XmlRootElement(name = "ConsultaPoliza_v2Response")
public class ConsultaPolizaV2Response {

    @XmlElement(name = "ConsultaPoliza_v2Result")
    protected Poliza consultaPolizaV2Result;

    /**
     * Gets the value of the consultaPolizaV2Result property.
     * 
     * @return
     *     possible object is
     *     {@link Poliza }
     *     
     */
    public Poliza getConsultaPolizaV2Result() {
        return consultaPolizaV2Result;
    }

    /**
     * Sets the value of the consultaPolizaV2Result property.
     * 
     * @param value
     *     allowed object is
     *     {@link Poliza }
     *     
     */
    public void setConsultaPolizaV2Result(Poliza value) {
        this.consultaPolizaV2Result = value;
    }

}
