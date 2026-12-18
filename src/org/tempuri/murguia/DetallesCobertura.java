
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for DetallesCobertura complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="DetallesCobertura">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CoberturaID" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Riesgo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SumaAsegurada" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Deducible" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DetallesCobertura", propOrder = {
    "coberturaID",
    "riesgo",
    "sumaAsegurada",
    "deducible"
})
public class DetallesCobertura {

    @XmlElement(name = "CoberturaID")
    protected int coberturaID;
    @XmlElement(name = "Riesgo")
    protected String riesgo;
    @XmlElement(name = "SumaAsegurada")
    protected String sumaAsegurada;
    @XmlElement(name = "Deducible")
    protected String deducible;

    /**
     * Gets the value of the coberturaID property.
     * 
     */
    public int getCoberturaID() {
        return coberturaID;
    }

    /**
     * Sets the value of the coberturaID property.
     * 
     */
    public void setCoberturaID(int value) {
        this.coberturaID = value;
    }

    /**
     * Gets the value of the riesgo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRiesgo() {
        return riesgo;
    }

    /**
     * Sets the value of the riesgo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRiesgo(String value) {
        this.riesgo = value;
    }

    /**
     * Gets the value of the sumaAsegurada property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSumaAsegurada() {
        return sumaAsegurada;
    }

    /**
     * Sets the value of the sumaAsegurada property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSumaAsegurada(String value) {
        this.sumaAsegurada = value;
    }

    /**
     * Gets the value of the deducible property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeducible() {
        return deducible;
    }

    /**
     * Sets the value of the deducible property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeducible(String value) {
        this.deducible = value;
    }

}
