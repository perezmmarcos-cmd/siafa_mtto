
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
 *         &lt;element name="IdSubcanal" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CompaniaID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "idSubcanal",
    "companiaID"
})
@XmlRootElement(name = "Get_LlavesPagoLinea")
public class GetLlavesPagoLinea {

    @XmlElement(name = "IdSubcanal")
    protected int idSubcanal;
    @XmlElement(name = "CompaniaID")
    protected String companiaID;

    /**
     * Gets the value of the idSubcanal property.
     * 
     */
    public int getIdSubcanal() {
        return idSubcanal;
    }

    /**
     * Sets the value of the idSubcanal property.
     * 
     */
    public void setIdSubcanal(int value) {
        this.idSubcanal = value;
    }

    /**
     * Gets the value of the companiaID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCompaniaID() {
        return companiaID;
    }

    /**
     * Sets the value of the companiaID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCompaniaID(String value) {
        this.companiaID = value;
    }

}
