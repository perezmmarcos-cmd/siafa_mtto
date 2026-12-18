package finanmadrid.dominio.serverClients.ws.schema.mySuite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

/**
 * <p>
 * Java class for FactResponse complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="FactResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Result" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="TimeStamp" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="LastResult" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="Description" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Hint" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Data" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Processor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Identifier" type="{http://www.fact.com.mx/schema/ws}DocID" minOccurs="0"/&gt;
 *         &lt;element name="BatchIdentifier" type="{http://www.fact.com.mx/schema/ws}BatchID" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FactResponse", propOrder = { "result", "timeStamp", "lastResult", "code", "description", "hint", "data", "processor", "identifier", "batchIdentifier" }, namespace = "http://www.fact.com.mx/schema/ws")
public class FactResponse {

	@XmlElement(name = "Result", namespace = "http://www.fact.com.mx/schema/ws")
	protected boolean result;
	@XmlElement(name = "TimeStamp", required = true, namespace = "http://www.fact.com.mx/schema/ws")
	@XmlSchemaType(name = "dateTime")
	protected XMLGregorianCalendar timeStamp;
	@XmlElement(name = "LastResult", namespace = "http://www.fact.com.mx/schema/ws")
	protected String lastResult;
	@XmlElement(name = "Code")
	protected int code;
	@XmlElement(name = "Description", namespace = "http://www.fact.com.mx/schema/ws")
	protected String description;
	@XmlElement(name = "Hint")
	protected String hint;
	@XmlElement(name = "Data", namespace = "http://www.fact.com.mx/schema/ws")
	protected String data;
	@XmlElement(name = "Processor", namespace = "http://www.fact.com.mx/schema/ws")
	protected String processor;
	@XmlElement(name = "Identifier", namespace = "http://www.fact.com.mx/schema/ws")
	protected DocID identifier;
	@XmlElement(name = "BatchIdentifier", namespace = "http://www.fact.com.mx/schema/ws")
	protected BatchID batchIdentifier;

	/**
	 * Gets the value of the result property.
	 * 
	 */
	public boolean isResult() {
		return result;
	}

	/**
	 * Sets the value of the result property.
	 * 
	 */
	public void setResult(boolean value) {
		this.result = value;
	}

	/**
	 * Gets the value of the timeStamp property.
	 * 
	 * @return possible object is {@link XMLGregorianCalendar }
	 * 
	 */
	public XMLGregorianCalendar getTimeStamp() {
		return timeStamp;
	}

	/**
	 * Sets the value of the timeStamp property.
	 * 
	 * @param value
	 *            allowed object is {@link XMLGregorianCalendar }
	 * 
	 */
	public void setTimeStamp(XMLGregorianCalendar value) {
		this.timeStamp = value;
	}

	/**
	 * Gets the value of the lastResult property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getLastResult() {
		return lastResult;
	}

	/**
	 * Sets the value of the lastResult property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setLastResult(String value) {
		this.lastResult = value;
	}

	/**
	 * Gets the value of the code property.
	 * 
	 */
	public int getCode() {
		return code;
	}

	/**
	 * Sets the value of the code property.
	 * 
	 */
	public void setCode(int value) {
		this.code = value;
	}

	/**
	 * Gets the value of the description property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets the value of the description property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setDescription(String value) {
		this.description = value;
	}

	/**
	 * Gets the value of the hint property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getHint() {
		return hint;
	}

	/**
	 * Sets the value of the hint property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setHint(String value) {
		this.hint = value;
	}

	/**
	 * Gets the value of the data property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getData() {
		return data;
	}

	/**
	 * Sets the value of the data property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setData(String value) {
		this.data = value;
	}

	/**
	 * Gets the value of the processor property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getProcessor() {
		return processor;
	}

	/**
	 * Sets the value of the processor property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setProcessor(String value) {
		this.processor = value;
	}

	/**
	 * Gets the value of the identifier property.
	 * 
	 * @return possible object is {@link DocID }
	 * 
	 */
	public DocID getIdentifier() {
		return identifier;
	}

	/**
	 * Sets the value of the identifier property.
	 * 
	 * @param value
	 *            allowed object is {@link DocID }
	 * 
	 */
	public void setIdentifier(DocID value) {
		this.identifier = value;
	}

	/**
	 * Gets the value of the batchIdentifier property.
	 * 
	 * @return possible object is {@link BatchID }
	 * 
	 */
	public BatchID getBatchIdentifier() {
		return batchIdentifier;
	}

	/**
	 * Sets the value of the batchIdentifier property.
	 * 
	 * @param value
	 *            allowed object is {@link BatchID }
	 * 
	 */
	public void setBatchIdentifier(BatchID value) {
		this.batchIdentifier = value;
	}

}
