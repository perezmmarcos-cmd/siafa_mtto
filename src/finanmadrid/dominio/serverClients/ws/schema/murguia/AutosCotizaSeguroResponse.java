
package finanmadrid.dominio.serverClients.ws.schema.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AutosCotizaSeguroResult" type="{http://tempuri.org/}ArrayOfCotizacionRespuesta" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "autosCotizaSeguroResult"
})
@XmlRootElement(name = "AutosCotizaSeguroResponse",namespace = "http://tempuri.org/")
public class AutosCotizaSeguroResponse {

    @XmlElement(name = "AutosCotizaSeguroResult",namespace = "http://tempuri.org/")
    protected ArrayOfCotizacionRespuesta autosCotizaSeguroResult;

    /**
     * Gets the value of the autosCotizaSeguroResult property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCotizacionRespuesta }
     *     
     */
    public ArrayOfCotizacionRespuesta getAutosCotizaSeguroResult() {
        return autosCotizaSeguroResult;
    }

    /**
     * Sets the value of the autosCotizaSeguroResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCotizacionRespuesta }
     *     
     */
    public void setAutosCotizaSeguroResult(ArrayOfCotizacionRespuesta value) {
        this.autosCotizaSeguroResult = value;
    }

}
