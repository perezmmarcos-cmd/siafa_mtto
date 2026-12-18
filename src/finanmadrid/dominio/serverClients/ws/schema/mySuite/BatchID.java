package finanmadrid.dominio.serverClients.ws.schema.mySuite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for BatchID complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="BatchID"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="BatchId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchTimeStamp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchRequestorCountry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchRequestorEntity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchPosition" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BatchID", propOrder = { "batchId", "batchTimeStamp", "batchRequestorCountry", "batchRequestorEntity", "batchPosition" })
public class BatchID {

	@XmlElement(name = "BatchId")
	protected String batchId;
	@XmlElement(name = "BatchTimeStamp")
	protected String batchTimeStamp;
	@XmlElement(name = "BatchRequestorCountry")
	protected String batchRequestorCountry;
	@XmlElement(name = "BatchRequestorEntity")
	protected String batchRequestorEntity;
	@XmlElement(name = "BatchPosition")
	protected String batchPosition;

	/**
	 * Gets the value of the batchId property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBatchId() {
		return batchId;
	}

	/**
	 * Sets the value of the batchId property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setBatchId(String value) {
		this.batchId = value;
	}

	/**
	 * Gets the value of the batchTimeStamp property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBatchTimeStamp() {
		return batchTimeStamp;
	}

	/**
	 * Sets the value of the batchTimeStamp property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setBatchTimeStamp(String value) {
		this.batchTimeStamp = value;
	}

	/**
	 * Gets the value of the batchRequestorCountry property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBatchRequestorCountry() {
		return batchRequestorCountry;
	}

	/**
	 * Sets the value of the batchRequestorCountry property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setBatchRequestorCountry(String value) {
		this.batchRequestorCountry = value;
	}

	/**
	 * Gets the value of the batchRequestorEntity property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBatchRequestorEntity() {
		return batchRequestorEntity;
	}

	/**
	 * Sets the value of the batchRequestorEntity property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setBatchRequestorEntity(String value) {
		this.batchRequestorEntity = value;
	}

	/**
	 * Gets the value of the batchPosition property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBatchPosition() {
		return batchPosition;
	}

	/**
	 * Sets the value of the batchPosition property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setBatchPosition(String value) {
		this.batchPosition = value;
	}

}
