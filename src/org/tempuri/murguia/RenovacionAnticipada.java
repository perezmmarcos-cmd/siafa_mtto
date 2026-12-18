
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for RenovacionAnticipada complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="RenovacionAnticipada">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Acepta" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="DiasVencimiento" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="DiasAnticipacion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RenovacionAnticipada", propOrder = {
    "acepta",
    "diasVencimiento",
    "diasAnticipacion"
})
public class RenovacionAnticipada {

    @XmlElement(name = "Acepta")
    protected int acepta;
    @XmlElement(name = "DiasVencimiento")
    protected int diasVencimiento;
    @XmlElement(name = "DiasAnticipacion")
    protected int diasAnticipacion;

    /**
     * Gets the value of the acepta property.
     * 
     */
    public int getAcepta() {
        return acepta;
    }

    /**
     * Sets the value of the acepta property.
     * 
     */
    public void setAcepta(int value) {
        this.acepta = value;
    }

    /**
     * Gets the value of the diasVencimiento property.
     * 
     */
    public int getDiasVencimiento() {
        return diasVencimiento;
    }

    /**
     * Sets the value of the diasVencimiento property.
     * 
     */
    public void setDiasVencimiento(int value) {
        this.diasVencimiento = value;
    }

    /**
     * Gets the value of the diasAnticipacion property.
     * 
     */
    public int getDiasAnticipacion() {
        return diasAnticipacion;
    }

    /**
     * Sets the value of the diasAnticipacion property.
     * 
     */
    public void setDiasAnticipacion(int value) {
        this.diasAnticipacion = value;
    }

}
