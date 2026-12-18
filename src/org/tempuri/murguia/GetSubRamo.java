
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
 *         &lt;element name="IdAutoTipo" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "idAutoTipo"
})
@XmlRootElement(name = "Get_SubRamo")
public class GetSubRamo {

    @XmlElement(name = "IdAutoTipo")
    protected int idAutoTipo;

    /**
     * Gets the value of the idAutoTipo property.
     * 
     */
    public int getIdAutoTipo() {
        return idAutoTipo;
    }

    /**
     * Sets the value of the idAutoTipo property.
     * 
     */
    public void setIdAutoTipo(int value) {
        this.idAutoTipo = value;
    }

}
