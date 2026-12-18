
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for recibo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="recibo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PrimaNeta" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="DerechoPoliza" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="IVA" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="Recargos" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="PrimaTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="Serie" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Endoso" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="estatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FechaCobro" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "recibo", propOrder = {
    "primaNeta",
    "derechoPoliza",
    "iva",
    "recargos",
    "primaTotal",
    "serie",
    "endoso",
    "estatus",
    "fechaCobro"
})
public class Recibo {

    @XmlElement(name = "PrimaNeta")
    protected double primaNeta;
    @XmlElement(name = "DerechoPoliza")
    protected double derechoPoliza;
    @XmlElement(name = "IVA")
    protected double iva;
    @XmlElement(name = "Recargos")
    protected double recargos;
    @XmlElement(name = "PrimaTotal")
    protected double primaTotal;
    @XmlElement(name = "Serie")
    protected String serie;
    @XmlElement(name = "Endoso")
    protected String endoso;
    protected String estatus;
    @XmlElement(name = "FechaCobro")
    protected String fechaCobro;

    /**
     * Gets the value of the primaNeta property.
     * 
     */
    public double getPrimaNeta() {
        return primaNeta;
    }

    /**
     * Sets the value of the primaNeta property.
     * 
     */
    public void setPrimaNeta(double value) {
        this.primaNeta = value;
    }

    /**
     * Gets the value of the derechoPoliza property.
     * 
     */
    public double getDerechoPoliza() {
        return derechoPoliza;
    }

    /**
     * Sets the value of the derechoPoliza property.
     * 
     */
    public void setDerechoPoliza(double value) {
        this.derechoPoliza = value;
    }

    /**
     * Gets the value of the iva property.
     * 
     */
    public double getIVA() {
        return iva;
    }

    /**
     * Sets the value of the iva property.
     * 
     */
    public void setIVA(double value) {
        this.iva = value;
    }

    /**
     * Gets the value of the recargos property.
     * 
     */
    public double getRecargos() {
        return recargos;
    }

    /**
     * Sets the value of the recargos property.
     * 
     */
    public void setRecargos(double value) {
        this.recargos = value;
    }

    /**
     * Gets the value of the primaTotal property.
     * 
     */
    public double getPrimaTotal() {
        return primaTotal;
    }

    /**
     * Sets the value of the primaTotal property.
     * 
     */
    public void setPrimaTotal(double value) {
        this.primaTotal = value;
    }

    /**
     * Gets the value of the serie property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSerie() {
        return serie;
    }

    /**
     * Sets the value of the serie property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSerie(String value) {
        this.serie = value;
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
     * Gets the value of the estatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstatus() {
        return estatus;
    }

    /**
     * Sets the value of the estatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstatus(String value) {
        this.estatus = value;
    }

    /**
     * Gets the value of the fechaCobro property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaCobro() {
        return fechaCobro;
    }

    /**
     * Sets the value of the fechaCobro property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaCobro(String value) {
        this.fechaCobro = value;
    }

}
