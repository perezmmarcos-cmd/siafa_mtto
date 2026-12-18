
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
 *         &lt;element name="ClaveAgente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "claveAgente"
})
@XmlRootElement(name = "InfDoc_Get_IdAgenteSicas")
public class InfDocGetIdAgenteSicas {

    @XmlElement(name = "ClaveAgente")
    protected String claveAgente;

    /**
     * Gets the value of the claveAgente property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClaveAgente() {
        return claveAgente;
    }

    /**
     * Sets the value of the claveAgente property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClaveAgente(String value) {
        this.claveAgente = value;
    }

}
