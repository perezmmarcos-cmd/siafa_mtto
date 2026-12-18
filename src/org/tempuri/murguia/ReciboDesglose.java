
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ReciboDesglose complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ReciboDesglose">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PrimaNeta" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="DerechoPoliza" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="IVA" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="Recargos" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="PrimaTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReciboDesglose", propOrder = {
    "primaNeta",
    "derechoPoliza",
    "iva",
    "recargos",
    "primaTotal"
})
public class ReciboDesglose {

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

}
