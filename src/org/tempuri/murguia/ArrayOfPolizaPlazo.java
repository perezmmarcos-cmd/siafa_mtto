
package org.tempuri.murguia;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfPolizaPlazo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfPolizaPlazo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PolizaPlazo" type="{http://tempuri.org/}PolizaPlazo" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfPolizaPlazo", propOrder = {
    "polizaPlazo"
})
public class ArrayOfPolizaPlazo {

    @XmlElement(name = "PolizaPlazo", nillable = true)
    protected List<PolizaPlazo> polizaPlazo;

    /**
     * Gets the value of the polizaPlazo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the polizaPlazo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPolizaPlazo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PolizaPlazo }
     * 
     * 
     */
    public List<PolizaPlazo> getPolizaPlazo() {
        if (polizaPlazo == null) {
            polizaPlazo = new ArrayList<PolizaPlazo>();
        }
        return this.polizaPlazo;
    }

}
