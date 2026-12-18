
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
 *         &lt;element name="Usuario_CreaResult" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "usuarioCreaResult"
})
@XmlRootElement(name = "Usuario_CreaResponse")
public class UsuarioCreaResponse {

    @XmlElement(name = "Usuario_CreaResult")
    protected int usuarioCreaResult;

    /**
     * Gets the value of the usuarioCreaResult property.
     * 
     */
    public int getUsuarioCreaResult() {
        return usuarioCreaResult;
    }

    /**
     * Sets the value of the usuarioCreaResult property.
     * 
     */
    public void setUsuarioCreaResult(int value) {
        this.usuarioCreaResult = value;
    }

}
