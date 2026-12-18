
package finanmadrid.dominio.serverClients.ws.schema.murguia;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfRecibo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfRecibo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="recibo" type="{http://tempuri.org/}recibo" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfRecibo", propOrder = {
    "recibo"
})
public class ArrayOfRecibo {

    @XmlElement(nillable = true,namespace = "http://tempuri.org/" )
    protected List<Recibo> recibo;

    /**
     * Gets the value of the recibo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the recibo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRecibo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Recibo }
     * 
     * 
     */
    public List<Recibo> getRecibo() {
        if (recibo == null) {
            recibo = new ArrayList<Recibo>();
        }
        return this.recibo;
    }

}
