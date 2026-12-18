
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
 *         &lt;element name="IdDeducible" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "idDeducible"
})
@XmlRootElement(name = "Get_DmRt")
public class GetDmRt {

    @XmlElement(name = "IdDeducible")
    protected int idDeducible;

    /**
     * Gets the value of the idDeducible property.
     * 
     */
    public int getIdDeducible() {
        return idDeducible;
    }

    /**
     * Sets the value of the idDeducible property.
     * 
     */
    public void setIdDeducible(int value) {
        this.idDeducible = value;
    }

}
