
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Condiciones complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Condiciones">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Deducibles" type="{http://tempuri.org/}ArrayOfDeducible" minOccurs="0"/>
 *         &lt;element name="Udis" type="{http://tempuri.org/}ArrayOfUdi" minOccurs="0"/>
 *         &lt;element name="Indemnizaciones" type="{http://tempuri.org/}ArrayOfIndemnizacion" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Condiciones", propOrder = {
    "deducibles",
    "udis",
    "indemnizaciones"
})
public class Condiciones {

    @XmlElement(name = "Deducibles")
    protected ArrayOfDeducible deducibles;
    @XmlElement(name = "Udis")
    protected ArrayOfUdi udis;
    @XmlElement(name = "Indemnizaciones")
    protected ArrayOfIndemnizacion indemnizaciones;

    /**
     * Gets the value of the deducibles property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfDeducible }
     *     
     */
    public ArrayOfDeducible getDeducibles() {
        return deducibles;
    }

    /**
     * Sets the value of the deducibles property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfDeducible }
     *     
     */
    public void setDeducibles(ArrayOfDeducible value) {
        this.deducibles = value;
    }

    /**
     * Gets the value of the udis property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfUdi }
     *     
     */
    public ArrayOfUdi getUdis() {
        return udis;
    }

    /**
     * Sets the value of the udis property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfUdi }
     *     
     */
    public void setUdis(ArrayOfUdi value) {
        this.udis = value;
    }

    /**
     * Gets the value of the indemnizaciones property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfIndemnizacion }
     *     
     */
    public ArrayOfIndemnizacion getIndemnizaciones() {
        return indemnizaciones;
    }

    /**
     * Sets the value of the indemnizaciones property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfIndemnizacion }
     *     
     */
    public void setIndemnizaciones(ArrayOfIndemnizacion value) {
        this.indemnizaciones = value;
    }

}
