
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Deducible complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Deducible">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Valor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Dm" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Rt" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Deducible", propOrder = {
    "id",
    "valor",
    "dm",
    "rt",
    "estado"
})
public class Deducible {

    @XmlElement(name = "Id")
    protected int id;
    @XmlElement(name = "Valor")
    protected String valor;
    @XmlElement(name = "Dm")
    protected int dm;
    @XmlElement(name = "Rt")
    protected int rt;
    @XmlElement(name = "Estado")
    protected int estado;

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
     * Gets the value of the valor property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValor() {
        return valor;
    }

    /**
     * Sets the value of the valor property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValor(String value) {
        this.valor = value;
    }

    /**
     * Gets the value of the dm property.
     * 
     */
    public int getDm() {
        return dm;
    }

    /**
     * Sets the value of the dm property.
     * 
     */
    public void setDm(int value) {
        this.dm = value;
    }

    /**
     * Gets the value of the rt property.
     * 
     */
    public int getRt() {
        return rt;
    }

    /**
     * Sets the value of the rt property.
     * 
     */
    public void setRt(int value) {
        this.rt = value;
    }

    /**
     * Gets the value of the estado property.
     * 
     */
    public int getEstado() {
        return estado;
    }

    /**
     * Sets the value of the estado property.
     * 
     */
    public void setEstado(int value) {
        this.estado = value;
    }

}
