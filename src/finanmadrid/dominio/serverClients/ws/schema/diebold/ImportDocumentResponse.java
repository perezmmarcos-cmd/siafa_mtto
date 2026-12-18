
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
 *         &lt;element name="ImportDocumentResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    "importDocumentResult"
})
@XmlRootElement(name = "ImportDocumentResponse", namespace = "http://tempuri.org/")
public class ImportDocumentResponse {

    @XmlElement(name = "ImportDocumentResult", namespace = "http://tempuri.org/")
    protected String importDocumentResult;

    /**
     * Gets the value of the importDocumentResult property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getImportDocumentResult() {
        return importDocumentResult;
    }

    /**
     * Sets the value of the importDocumentResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setImportDocumentResult(String value) {
        this.importDocumentResult = value;
    }

}
