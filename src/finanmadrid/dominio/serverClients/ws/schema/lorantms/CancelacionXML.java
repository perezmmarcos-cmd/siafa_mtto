
package finanmadrid.dominio.serverClients.ws.schema.lorantms;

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
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Cancela" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "cancela"
})
@XmlRootElement(name = "Cancelacion_XML", namespace = "http://tempuri.org/lmscover_serv1/Service1")
public class CancelacionXML {

    @XmlElement(name = "Cancela", namespace = "http://tempuri.org/lmscover_serv1/Service1")
    protected String cancela;

    /**
     * Gets the value of the cancela property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCancela() {
        return cancela;
    }

    /**
     * Sets the value of the cancela property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCancela(String value) {
        this.cancela = value;
    }

}
