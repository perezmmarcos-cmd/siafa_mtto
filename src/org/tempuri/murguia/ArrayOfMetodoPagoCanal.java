
package org.tempuri.murguia;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfMetodoPagoCanal complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfMetodoPagoCanal">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="MetodoPagoCanal" type="{http://tempuri.org/}MetodoPagoCanal" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfMetodoPagoCanal", propOrder = {
    "metodoPagoCanal"
})
public class ArrayOfMetodoPagoCanal {

    @XmlElement(name = "MetodoPagoCanal", nillable = true)
    protected List<MetodoPagoCanal> metodoPagoCanal;

    /**
     * Gets the value of the metodoPagoCanal property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the metodoPagoCanal property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMetodoPagoCanal().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link MetodoPagoCanal }
     * 
     * 
     */
    public List<MetodoPagoCanal> getMetodoPagoCanal() {
        if (metodoPagoCanal == null) {
            metodoPagoCanal = new ArrayList<MetodoPagoCanal>();
        }
        return this.metodoPagoCanal;
    }

}
