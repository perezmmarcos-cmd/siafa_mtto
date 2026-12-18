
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
 *         &lt;element name="InfDoc_Get_IdDocumentoResult" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "infDocGetIdDocumentoResult"
})
@XmlRootElement(name = "InfDoc_Get_IdDocumentoResponse")
public class InfDocGetIdDocumentoResponse {

    @XmlElement(name = "InfDoc_Get_IdDocumentoResult")
    protected int infDocGetIdDocumentoResult;

    /**
     * Gets the value of the infDocGetIdDocumentoResult property.
     * 
     */
    public int getInfDocGetIdDocumentoResult() {
        return infDocGetIdDocumentoResult;
    }

    /**
     * Sets the value of the infDocGetIdDocumentoResult property.
     * 
     */
    public void setInfDocGetIdDocumentoResult(int value) {
        this.infDocGetIdDocumentoResult = value;
    }

}
