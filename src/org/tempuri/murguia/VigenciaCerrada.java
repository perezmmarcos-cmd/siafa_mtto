
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for VigenciaCerrada complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="VigenciaCerrada">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Aplica" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="FechaVigenciaCerrada" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VigenciaCerrada", propOrder = {
    "aplica",
    "fechaVigenciaCerrada"
})
public class VigenciaCerrada {

    @XmlElement(name = "Aplica")
    protected int aplica;
    @XmlElement(name = "FechaVigenciaCerrada")
    protected String fechaVigenciaCerrada;

    /**
     * Gets the value of the aplica property.
     * 
     */
    public int getAplica() {
        return aplica;
    }

    /**
     * Sets the value of the aplica property.
     * 
     */
    public void setAplica(int value) {
        this.aplica = value;
    }

    /**
     * Gets the value of the fechaVigenciaCerrada property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaVigenciaCerrada() {
        return fechaVigenciaCerrada;
    }

    /**
     * Sets the value of the fechaVigenciaCerrada property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaVigenciaCerrada(String value) {
        this.fechaVigenciaCerrada = value;
    }

}
