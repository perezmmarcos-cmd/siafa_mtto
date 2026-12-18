
package finanmadrid.dominio.serverClients.ws.schema.murguia;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ArrayOfCotizacionRespuesta complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ArrayOfCotizacionRespuesta">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CotizacionRespuesta" type="{http://tempuri.org/}CotizacionRespuesta" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ArrayOfCotizacionRespuesta", propOrder = {
    "cotizacionRespuesta"
})
public class ArrayOfCotizacionRespuesta {

    @XmlElement(name = "CotizacionRespuesta", nillable = true,namespace = "http://tempuri.org/")
    protected List<CotizacionRespuesta> cotizacionRespuesta;

    /**
     * Gets the value of the cotizacionRespuesta property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the cotizacionRespuesta property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCotizacionRespuesta().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CotizacionRespuesta }
     * 
     * 
     */
    public List<CotizacionRespuesta> getCotizacionRespuesta() {
        if (cotizacionRespuesta == null) {
            cotizacionRespuesta = new ArrayList<CotizacionRespuesta>();
        }
        return this.cotizacionRespuesta;
    }

}
