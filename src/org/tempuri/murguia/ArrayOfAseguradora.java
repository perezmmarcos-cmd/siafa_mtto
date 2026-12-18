
package org.tempuri.murguia;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfAseguradora complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfAseguradora">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Aseguradora" type="{http://tempuri.org/}Aseguradora" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfAseguradora", propOrder = {
    "aseguradora"
})
public class ArrayOfAseguradora {

    @XmlElement(name = "Aseguradora", nillable = true)
    protected List<Aseguradora> aseguradora;

    /**
     * Gets the value of the aseguradora property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the aseguradora property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAseguradora().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Aseguradora }
     * 
     * 
     */
    public List<Aseguradora> getAseguradora() {
        if (aseguradora == null) {
            aseguradora = new ArrayList<Aseguradora>();
        }
        return this.aseguradora;
    }

}
