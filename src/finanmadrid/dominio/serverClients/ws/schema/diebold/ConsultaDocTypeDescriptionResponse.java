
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
 *         &lt;element name="ConsultaDocTypeDescriptionResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    "consultaDocTypeDescriptionResult"
})
@XmlRootElement(name = "ConsultaDocTypeDescriptionResponse", namespace = "http://tempuri.org/")
public class ConsultaDocTypeDescriptionResponse {

    @XmlElement(name = "ConsultaDocTypeDescriptionResult", namespace = "http://tempuri.org/")
    protected String consultaDocTypeDescriptionResult;

    /**
     * Gets the value of the consultaDocTypeDescriptionResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConsultaDocTypeDescriptionResult() {
        return consultaDocTypeDescriptionResult;
    }

    /**
     * Sets the value of the consultaDocTypeDescriptionResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConsultaDocTypeDescriptionResult(String value) {
        this.consultaDocTypeDescriptionResult = value;
    }

}
