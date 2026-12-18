
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RespuestaCancelacion complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RespuestaCancelacion">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Poliza" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Endoso" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MsgError" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Exitoso" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaCancelacion", propOrder = {
    "poliza",
    "endoso",
    "msgError",
    "exitoso"
})
public class RespuestaCancelacion {

    @XmlElement(name = "Poliza")
    protected String poliza;
    @XmlElement(name = "Endoso")
    protected String endoso;
    @XmlElement(name = "MsgError")
    protected String msgError;
    @XmlElement(name = "Exitoso")
    protected int exitoso;

    /**
     * Gets the value of the poliza property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPoliza() {
        return poliza;
    }

    /**
     * Sets the value of the poliza property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPoliza(String value) {
        this.poliza = value;
    }

    /**
     * Gets the value of the endoso property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEndoso() {
        return endoso;
    }

    /**
     * Sets the value of the endoso property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEndoso(String value) {
        this.endoso = value;
    }

    /**
     * Gets the value of the msgError property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMsgError() {
        return msgError;
    }

    /**
     * Sets the value of the msgError property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMsgError(String value) {
        this.msgError = value;
    }

    /**
     * Gets the value of the exitoso property.
     * 
     */
    public int getExitoso() {
        return exitoso;
    }

    /**
     * Sets the value of the exitoso property.
     * 
     */
    public void setExitoso(int value) {
        this.exitoso = value;
    }

}
