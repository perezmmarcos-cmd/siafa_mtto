
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Canal complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Canal">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Valor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IdCliente" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="SubCanales" type="{http://tempuri.org/}ArrayOfSubCanal" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Canal", propOrder = {
    "id",
    "valor",
    "idCliente",
    "estado",
    "subCanales"
})
public class Canal {

    @XmlElement(name = "Id")
    protected int id;
    @XmlElement(name = "Valor")
    protected String valor;
    @XmlElement(name = "IdCliente")
    protected int idCliente;
    @XmlElement(name = "Estado")
    protected int estado;
    @XmlElement(name = "SubCanales")
    protected ArrayOfSubCanal subCanales;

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
     * Gets the value of the idCliente property.
     * 
     */
    public int getIdCliente() {
        return idCliente;
    }

    /**
     * Sets the value of the idCliente property.
     * 
     */
    public void setIdCliente(int value) {
        this.idCliente = value;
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

    /**
     * Gets the value of the subCanales property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfSubCanal }
     *     
     */
    public ArrayOfSubCanal getSubCanales() {
        return subCanales;
    }

    /**
     * Sets the value of the subCanales property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfSubCanal }
     *     
     */
    public void setSubCanales(ArrayOfSubCanal value) {
        this.subCanales = value;
    }

}
