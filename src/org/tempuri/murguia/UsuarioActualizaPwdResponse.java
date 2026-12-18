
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
 *         &lt;element name="Usuario_ActualizaPwdResult" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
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
    "usuarioActualizaPwdResult"
})
@XmlRootElement(name = "Usuario_ActualizaPwdResponse")
public class UsuarioActualizaPwdResponse {

    @XmlElement(name = "Usuario_ActualizaPwdResult")
    protected boolean usuarioActualizaPwdResult;

    /**
     * Gets the value of the usuarioActualizaPwdResult property.
     * 
     */
    public boolean isUsuarioActualizaPwdResult() {
        return usuarioActualizaPwdResult;
    }

    /**
     * Sets the value of the usuarioActualizaPwdResult property.
     * 
     */
    public void setUsuarioActualizaPwdResult(boolean value) {
        this.usuarioActualizaPwdResult = value;
    }

}
