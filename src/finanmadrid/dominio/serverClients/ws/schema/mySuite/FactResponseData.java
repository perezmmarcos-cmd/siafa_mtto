package finanmadrid.dominio.serverClients.ws.schema.mySuite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for FactResponseData complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="FactResponseData"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ResponseData1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ResponseData2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ResponseData3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ResponseDataSet" type="{http://www.w3.org/2001/XMLSchema}anyType" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FactResponseData", propOrder = { "responseData1", "responseData2", "responseData3", "responseDataSet" }, namespace = "http://www.fact.com.mx/schema/ws")
public class FactResponseData {

	@XmlElement(name = "ResponseData1", namespace = "http://www.fact.com.mx/schema/ws")
	protected String responseData1;
	@XmlElement(name = "ResponseData2", namespace = "http://www.fact.com.mx/schema/ws")
	protected String responseData2;
	@XmlElement(name = "ResponseData3", namespace = "http://www.fact.com.mx/schema/ws")
	protected String responseData3;
	@XmlElement(name = "ResponseDataSet", namespace = "http://www.fact.com.mx/schema/ws")
	protected Object responseDataSet;

	/**
	 * Gets the value of the responseData1 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getResponseData1() {
		return responseData1;
	}

	/**
	 * Sets the value of the responseData1 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setResponseData1(String value) {
		this.responseData1 = value;
	}

	/**
	 * Gets the value of the responseData2 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getResponseData2() {
		return responseData2;
	}

	/**
	 * Sets the value of the responseData2 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setResponseData2(String value) {
		this.responseData2 = value;
	}

	/**
	 * Gets the value of the responseData3 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getResponseData3() {
		return responseData3;
	}

	/**
	 * Sets the value of the responseData3 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setResponseData3(String value) {
		this.responseData3 = value;
	}

	/**
	 * Gets the value of the responseDataSet property.
	 * 
	 * @return possible object is {@link Object }
	 * 
	 */
	public Object getResponseDataSet() {
		return responseDataSet;
	}

	/**
	 * Sets the value of the responseDataSet property.
	 * 
	 * @param value
	 *            allowed object is {@link Object }
	 * 
	 */
	public void setResponseDataSet(Object value) {
		this.responseDataSet = value;
	}

}
