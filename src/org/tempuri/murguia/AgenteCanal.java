
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for AgenteCanal complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="AgenteCanal">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="IdSubcanal" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="IdAseguradora" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ClaveAseguradora" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Aseguradora" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Agente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AgenteCanal", propOrder = {
    "id",
    "idSubcanal",
    "idAseguradora",
    "claveAseguradora",
    "aseguradora",
    "agente"
})
public class AgenteCanal {

    @XmlElement(name = "Id")
    protected int id;
    @XmlElement(name = "IdSubcanal")
    protected int idSubcanal;
    @XmlElement(name = "IdAseguradora")
    protected int idAseguradora;
    @XmlElement(name = "ClaveAseguradora")
    protected String claveAseguradora;
    @XmlElement(name = "Aseguradora")
    protected String aseguradora;
    @XmlElement(name = "Agente")
    protected String agente;

    /**
     * Gets the value of the id property.
     * 
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the value of the id property.
     * 
     */
    public void setId(int value) {
        this.id = value;
    }

    /**
     * Gets the value of the idSubcanal property.
     * 
     */
    public int getIdSubcanal() {
        return idSubcanal;
    }

    /**
     * Sets the value of the idSubcanal property.
     * 
     */
    public void setIdSubcanal(int value) {
        this.idSubcanal = value;
    }

    /**
     * Gets the value of the idAseguradora property.
     * 
     */
    public int getIdAseguradora() {
        return idAseguradora;
    }

    /**
     * Sets the value of the idAseguradora property.
     * 
     */
    public void setIdAseguradora(int value) {
        this.idAseguradora = value;
    }

    /**
     * Gets the value of the claveAseguradora property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClaveAseguradora() {
        return claveAseguradora;
    }

    /**
     * Sets the value of the claveAseguradora property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClaveAseguradora(String value) {
        this.claveAseguradora = value;
    }

    /**
     * Gets the value of the aseguradora property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAseguradora() {
        return aseguradora;
    }

    /**
     * Sets the value of the aseguradora property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAseguradora(String value) {
        this.aseguradora = value;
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

}
