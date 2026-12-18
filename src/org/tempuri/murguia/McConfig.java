
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Mc_config complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Mc_config">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Clientes" type="{http://tempuri.org/}ArrayOfCliente" minOccurs="0"/>
 *         &lt;element name="ExceptionMessage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Mc_config", propOrder = {
    "clientes",
    "exceptionMessage"
})
public class McConfig {

    @XmlElement(name = "Clientes")
    protected ArrayOfCliente clientes;
    @XmlElement(name = "ExceptionMessage")
    protected String exceptionMessage;

    /**
     * Gets the value of the clientes property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCliente }
     *     
     */
    public ArrayOfCliente getClientes() {
        return clientes;
    }

    /**
     * Sets the value of the clientes property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCliente }
     *     
     */
    public void setClientes(ArrayOfCliente value) {
        this.clientes = value;
    }

    /**
     * Gets the value of the exceptionMessage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExceptionMessage() {
        return exceptionMessage;
    }

    /**
     * Sets the value of the exceptionMessage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExceptionMessage(String value) {
        this.exceptionMessage = value;
    }

}
