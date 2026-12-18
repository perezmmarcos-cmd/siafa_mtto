
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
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
 *         &lt;element name="pCodigoPostal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="pNombreColonia" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "pCodigoPostal",
    "pNombreColonia"
})
@XmlRootElement(name = "Get_PoblacionPorCpColonia")
public class GetPoblacionPorCpColonia {

    protected String pCodigoPostal;
    protected String pNombreColonia;

    /**
     * Gets the value of the pCodigoPostal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPCodigoPostal() {
        return pCodigoPostal;
    }

    /**
     * Sets the value of the pCodigoPostal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPCodigoPostal(String value) {
        this.pCodigoPostal = value;
    }

    /**
     * Gets the value of the pNombreColonia property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPNombreColonia() {
        return pNombreColonia;
    }

    /**
     * Sets the value of the pNombreColonia property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPNombreColonia(String value) {
        this.pNombreColonia = value;
    }

}
