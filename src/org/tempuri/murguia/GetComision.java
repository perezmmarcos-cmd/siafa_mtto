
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
 *         &lt;element name="IdSubCanal" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Agente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IdAutoTipo" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "idSubCanal",
    "agente",
    "idAutoTipo"
})
@XmlRootElement(name = "Get_Comision")
public class GetComision {

    @XmlElement(name = "IdSubCanal")
    protected int idSubCanal;
    @XmlElement(name = "Agente")
    protected String agente;
    @XmlElement(name = "IdAutoTipo")
    protected int idAutoTipo;

    /**
     * Gets the value of the idSubCanal property.
     * 
     */
    public int getIdSubCanal() {
        return idSubCanal;
    }

    /**
     * Sets the value of the idSubCanal property.
     * 
     */
    public void setIdSubCanal(int value) {
        this.idSubCanal = value;
    }

    /**
     * Gets the value of the agente property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgente() {
        return agente;
    }

    /**
     * Sets the value of the agente property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgente(String value) {
        this.agente = value;
    }

    /**
     * Gets the value of the idAutoTipo property.
     * 
     */
    public int getIdAutoTipo() {
        return idAutoTipo;
    }

    /**
     * Sets the value of the idAutoTipo property.
     * 
     */
    public void setIdAutoTipo(int value) {
        this.idAutoTipo = value;
    }

}
