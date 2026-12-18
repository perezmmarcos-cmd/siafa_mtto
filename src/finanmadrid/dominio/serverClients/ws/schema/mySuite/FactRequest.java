package finanmadrid.dominio.serverClients.ws.schema.mySuite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

/**
 * <p>
 * Java class for FactRequest complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="FactRequest"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Requestor" type="{http://microsoft.com/wsdl/types/}guid"/&gt;
 *         &lt;element name="RequestorName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RequestorActive" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="Transaction" type="{http://www.fact.com.mx/schema/ws}Transactions"/&gt;
 *         &lt;element name="Country" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Entity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="User" type="{http://microsoft.com/wsdl/types/}guid"/&gt;
 *         &lt;element name="UserName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Id" type="{http://microsoft.com/wsdl/types/}guid"/&gt;
 *         &lt;element name="TimeStamp" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FactRequest", propOrder = { "requestor", "requestorName", "requestorActive", "transaction", "country", "entity", "user", "userName", "id", "timeStamp" }, namespace = "http://www.fact.com.mx/schema/ws")
public class FactRequest {

	@XmlElement(name = "Requestor", required = true, namespace = "http://www.fact.com.mx/schema/ws")
	protected String requestor;
	@XmlElement(name = "RequestorName", namespace = "http://www.fact.com.mx/schema/ws")
	protected String requestorName;
	@XmlElement(name = "RequestorActive", namespace = "http://www.fact.com.mx/schema/ws")
	protected boolean requestorActive;
	@XmlElement(name = "Transaction", required = true, namespace = "http://www.fact.com.mx/schema/ws")
	@XmlSchemaType(name = "string")
	protected Transactions transaction;
	@XmlElement(name = "Country", namespace = "http://www.fact.com.mx/schema/ws")
	protected String country;
	@XmlElement(name = "Entity", namespace = "http://www.fact.com.mx/schema/ws")
	protected String entity;
	@XmlElement(name = "User", required = true, namespace = "http://www.fact.com.mx/schema/ws")
	protected String user;
	@XmlElement(name = "UserName")
	protected String userName;
	@XmlElement(name = "Id", required = true, namespace = "http://www.fact.com.mx/schema/ws")
	protected String id;
	@XmlElement(name = "TimeStamp", required = true, namespace = "http://www.fact.com.mx/schema/ws")
	@XmlSchemaType(name = "dateTime")
	protected XMLGregorianCalendar timeStamp;

	/**
	 * Gets the value of the requestor property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRequestor() {
		return requestor;
	}

	/**
	 * Sets the value of the requestor property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setRequestor(String value) {
		this.requestor = value;
	}

	/**
	 * Gets the value of the requestorName property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRequestorName() {
		return requestorName;
	}

	/**
	 * Sets the value of the requestorName property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setRequestorName(String value) {
		this.requestorName = value;
	}

	/**
	 * Gets the value of the requestorActive property.
	 * 
	 */
	public boolean isRequestorActive() {
		return requestorActive;
	}

	/**
	 * Sets the value of the requestorActive property.
	 * 
	 */
	public void setRequestorActive(boolean value) {
		this.requestorActive = value;
	}

	/**
	 * Gets the value of the transaction property.
	 * 
	 * @return possible object is {@link Transactions }
	 * 
	 */
	public Transactions getTransaction() {
		return transaction;
	}

	/**
	 * Sets the value of the transaction property.
	 * 
	 * @param value
	 *            allowed object is {@link Transactions }
	 * 
	 */
	public void setTransaction(Transactions value) {
		this.transaction = value;
	}

	/**
	 * Gets the value of the country property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getCountry() {
		return country;
	}

	/**
	 * Sets the value of the country property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setCountry(String value) {
		this.country = value;
	}

	/**
	 * Gets the value of the entity property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getEntity() {
		return entity;
	}

	/**
	 * Sets the value of the entity property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setEntity(String value) {
		this.entity = value;
	}

	/**
	 * Gets the value of the user property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getUser() {
		return user;
	}

	/**
	 * Sets the value of the user property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setUser(String value) {
		this.user = value;
	}

	/**
	 * Gets the value of the userName property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * Sets the value of the userName property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setUserName(String value) {
		this.userName = value;
	}

	/**
	 * Gets the value of the id property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getId() {
		return id;
	}

	/**
	 * Sets the value of the id property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setId(String value) {
		this.id = value;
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

}
