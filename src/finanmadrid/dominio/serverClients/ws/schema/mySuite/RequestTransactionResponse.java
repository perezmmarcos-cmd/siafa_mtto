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
 *         &lt;element name="RequestTransactionResult" type="{http://www.fact.com.mx/schema/ws}TransactionTag" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 	
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "requestTransactionResult" })
@XmlRootElement(name = "RequestTransactionResponse", namespace = "http://www.fact.com.mx/schema/ws")
public class RequestTransactionResponse {

	@XmlElement(name = "RequestTransactionResult", namespace = "http://www.fact.com.mx/schema/ws")
	protected TransactionTag requestTransactionResult;

	/**
	 * Gets the value of the requestTransactionResult property.
	 * 
	 * @return possible object is {@link TransactionTag }
	 * 
	 */
	public TransactionTag getRequestTransactionResult() {
		return requestTransactionResult;
	}

	/**
	 * Sets the value of the requestTransactionResult property.
	 * 
	 * @param value
	 *            allowed object is {@link TransactionTag }
	 * 
	 */
	public void setRequestTransactionResult(TransactionTag value) {
		this.requestTransactionResult = value;
	}

}
