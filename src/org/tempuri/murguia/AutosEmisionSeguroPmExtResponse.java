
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
 *         &lt;element name="AutosEmisionSeguroPmExtResult" type="{http://tempuri.org/}poliza" minOccurs="0"/>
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
    "autosEmisionSeguroPmExtResult"
})
@XmlRootElement(name = "AutosEmisionSeguroPmExtResponse")
public class AutosEmisionSeguroPmExtResponse {

    @XmlElement(name = "AutosEmisionSeguroPmExtResult")
    protected Poliza autosEmisionSeguroPmExtResult;

    /**
     * Gets the value of the autosEmisionSeguroPmExtResult property.
     * 
     * @return
     *     possible object is
     *     {@link Poliza }
     *     
     */
    public Poliza getAutosEmisionSeguroPmExtResult() {
        return autosEmisionSeguroPmExtResult;
    }

    /**
     * Sets the value of the autosEmisionSeguroPmExtResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link Poliza }
     *     
     */
    public void setAutosEmisionSeguroPmExtResult(Poliza value) {
        this.autosEmisionSeguroPmExtResult = value;
    }

}
