
package finanmadrid.dominio.serverClients.ws.schema.diebold;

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
 *         &lt;element name="ConsultaDocTypeIdResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    "consultaDocTypeIdResult"
})
@XmlRootElement(name = "ConsultaDocTypeIdResponse", namespace = "http://tempuri.org/")
public class ConsultaDocTypeIdResponse {

    @XmlElement(name = "ConsultaDocTypeIdResult", namespace = "http://tempuri.org/")
    protected String consultaDocTypeIdResult;

    /**
     * Gets the value of the consultaDocTypeIdResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConsultaDocTypeIdResult() {
        return consultaDocTypeIdResult;
    }

    /**
     * Sets the value of the consultaDocTypeIdResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConsultaDocTypeIdResult(String value) {
        this.consultaDocTypeIdResult = value;
    }

}
