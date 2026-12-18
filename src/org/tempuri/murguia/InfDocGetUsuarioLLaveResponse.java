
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
 *         &lt;element name="InfDoc_Get_UsuarioLLaveResult" type="{http://tempuri.org/}SubCanalUsuarioLLave" minOccurs="0"/>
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
    "infDocGetUsuarioLLaveResult"
})
@XmlRootElement(name = "InfDoc_Get_UsuarioLLaveResponse")
public class InfDocGetUsuarioLLaveResponse {

    @XmlElement(name = "InfDoc_Get_UsuarioLLaveResult")
    protected SubCanalUsuarioLLave infDocGetUsuarioLLaveResult;

    /**
     * Gets the value of the infDocGetUsuarioLLaveResult property.
     * 
     * @return
     *     possible object is
     *     {@link SubCanalUsuarioLLave }
     *     
     */
    public SubCanalUsuarioLLave getInfDocGetUsuarioLLaveResult() {
        return infDocGetUsuarioLLaveResult;
    }

    /**
     * Sets the value of the infDocGetUsuarioLLaveResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link SubCanalUsuarioLLave }
     *     
     */
    public void setInfDocGetUsuarioLLaveResult(SubCanalUsuarioLLave value) {
        this.infDocGetUsuarioLLaveResult = value;
    }

}
