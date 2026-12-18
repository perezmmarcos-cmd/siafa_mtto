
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
 *         &lt;element name="Get_UsrTotalDeCanalesResult" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "getUsrTotalDeCanalesResult"
})
@XmlRootElement(name = "Get_UsrTotalDeCanalesResponse")
public class GetUsrTotalDeCanalesResponse {

    @XmlElement(name = "Get_UsrTotalDeCanalesResult")
    protected int getUsrTotalDeCanalesResult;

    /**
     * Gets the value of the getUsrTotalDeCanalesResult property.
     * 
     */
    public int getGetUsrTotalDeCanalesResult() {
        return getUsrTotalDeCanalesResult;
    }

    /**
     * Sets the value of the getUsrTotalDeCanalesResult property.
     * 
     */
    public void setGetUsrTotalDeCanalesResult(int value) {
        this.getUsrTotalDeCanalesResult = value;
    }

}
