package finanmadrid.dominio.serverClients.ws.schema.mySuite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for anonymous complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Requestor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Transaction" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Country" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Entity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="User" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="UserName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Data1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Data2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Data3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "requestor", "transaction", "country", "entity", "user", "userName", "data1", "data2", "data3" })
@XmlRootElement(name = "RequestTransaction", namespace = "http://www.fact.com.mx/schema/ws")
public class RequestTransaction {

	@XmlElement(name = "Requestor", namespace = "http://www.fact.com.mx/schema/ws")
	protected String requestor;
	@XmlElement(name = "Transaction", namespace = "http://www.fact.com.mx/schema/ws")
	protected String transaction;
	@XmlElement(name = "Country", namespace = "http://www.fact.com.mx/schema/ws")
	protected String country;
	@XmlElement(name = "Entity", namespace = "http://www.fact.com.mx/schema/ws")
	protected String entity;
	@XmlElement(name = "User", namespace = "http://www.fact.com.mx/schema/ws")
	protected String user;
	@XmlElement(name = "UserName", namespace = "http://www.fact.com.mx/schema/ws")
	protected String userName;
	@XmlElement(name = "Data1", namespace = "http://www.fact.com.mx/schema/ws")
	protected String data1;
	@XmlElement(name = "Data2", namespace = "http://www.fact.com.mx/schema/ws")
	protected String data2;
	@XmlElement(name = "Data3", namespace = "http://www.fact.com.mx/schema/ws")
	protected String data3;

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
	 * Gets the value of the transaction property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getTransaction() {
		return transaction;
	}

	/**
	 * Sets the value of the transaction property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setTransaction(String value) {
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
	 * Gets the value of the data1 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getData1() {
		return data1;
	}

	/**
	 * Sets the value of the data1 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setData1(String value) {
		this.data1 = value;
	}

	/**
	 * Gets the value of the data2 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getData2() {
		return data2;
	}

	/**
	 * Sets the value of the data2 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setData2(String value) {
		this.data2 = value;
	}

	/**
	 * Gets the value of the data3 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getData3() {
		return data3;
	}

	/**
	 * Sets the value of the data3 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setData3(String value) {
		this.data3 = value;
	}

}
