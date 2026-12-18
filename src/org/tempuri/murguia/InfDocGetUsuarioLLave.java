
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
 *         &lt;element name="pIdSubcanal" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "pIdSubcanal"
})
@XmlRootElement(name = "InfDoc_Get_UsuarioLLave")
public class InfDocGetUsuarioLLave {

    protected int pIdSubcanal;

    /**
     * Gets the value of the pIdSubcanal property.
     * 
     */
    public int getPIdSubcanal() {
        return pIdSubcanal;
    }

    /**
     * Sets the value of the pIdSubcanal property.
     * 
     */
    public void setPIdSubcanal(int value) {
        this.pIdSubcanal = value;
    }

}
