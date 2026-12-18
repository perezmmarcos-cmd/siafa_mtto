package finanmadrid.dominio.serverClients.ws.schema.mySuite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for TransactionTag complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="TransactionTag"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Request" type="{http://www.fact.com.mx/schema/ws}FactRequest" minOccurs="0"/&gt;
 *         &lt;element name="Response" type="{http://www.fact.com.mx/schema/ws}FactResponse" minOccurs="0"/&gt;
 *         &lt;element name="ResponseData" type="{http://www.fact.com.mx/schema/ws}FactResponseData" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TransactionTag", propOrder = { "request", "response", "responseData" }, namespace = "http://www.fact.com.mx/schema/ws")
public class TransactionTag {

	@XmlElement(name = "Request", namespace = "http://www.fact.com.mx/schema/ws")
	protected FactRequest request;
	@XmlElement(name = "Response", namespace = "http://www.fact.com.mx/schema/ws")
	protected FactResponse response;
	@XmlElement(name = "ResponseData", namespace = "http://www.fact.com.mx/schema/ws")
	protected FactResponseData responseData;

	/**
	 * Gets the value of the request property.
	 * 
	 * @return possible object is {@link FactRequest }
	 * 
	 */
	public FactRequest getRequest() {
		return request;
	}

	/**
	 * Sets the value of the request property.
	 * 
	 * @param value
	 *            allowed object is {@link FactRequest }
	 * 
	 */
	public void setRequest(FactRequest value) {
		this.request = value;
	}

	/**
	 * Gets the value of the response property.
	 * 
	 * @return possible object is {@link FactResponse }
	 * 
	 */
	public FactResponse getResponse() {
		return response;
	}

	/**
	 * Sets the value of the response property.
	 * 
	 * @param value
	 *            allowed object is {@link FactResponse }
	 * 
	 */
	public void setResponse(FactResponse value) {
		this.response = value;
	}

	/**
	 * Gets the value of the responseData property.
	 * 
	 * @return possible object is {@link FactResponseData }
	 * 
	 */
	public FactResponseData getResponseData() {
		return responseData;
	}

	/**
	 * Sets the value of the responseData property.
	 * 
	 * @param value
	 *            allowed object is {@link FactResponseData }
	 * 
	 */
	public void setResponseData(FactResponseData value) {
		this.responseData = value;
	}

}
