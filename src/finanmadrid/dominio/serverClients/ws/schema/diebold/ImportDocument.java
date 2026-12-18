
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
 *         &lt;element name="sFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="xmlAtt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    "sFileName",
    "xmlAtt"
})
@XmlRootElement(name = "ImportDocument", namespace = "http://tempuri.org/")
public class ImportDocument {

	@XmlElement(name = "sFileName", namespace = "http://tempuri.org/")
    protected String sFileName;
	
	@XmlElement(name = "xmlAtt", namespace = "http://tempuri.org/")
    protected String xmlAtt;

    public ImportDocument() {
		super();
	}

	public ImportDocument(String sFileName, String xmlAtt) {
		super();
		this.sFileName = sFileName;
		this.xmlAtt = xmlAtt;
	}

	/**
     * Gets the value of the sFileName property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSFileName() {
        return sFileName;
    }

    /**
     * Sets the value of the sFileName property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSFileName(String value) {
        this.sFileName = value;
    }

    /**
     * Gets the value of the xmlAtt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXmlAtt() {
        return xmlAtt;
    }

    /**
     * Sets the value of the xmlAtt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXmlAtt(String value) {
        this.xmlAtt = value;
    }

}
