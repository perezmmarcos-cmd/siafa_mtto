package finanmadrid.dominio.serverClients.ws.schema.mySuite;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for DocID complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="DocID"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Country" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Entity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="FiscalName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="AYear" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ANumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Batch" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Serial" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DocumentGUID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="IssuedTimeStamp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EnrolledTimeStamp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PaidTimeStamp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="CancelledTimeStamp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="InternalID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchTimeStamp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchRequestorCountry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchRequestorEntity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="BatchPosition" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ReceiverCountry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ReceiverEntity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ReceiverTaxID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ReceiverName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ClaveAgente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="NumeroDePoliza" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="TotalAmount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Type1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Type2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SuggestedFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="SuggestedFileName2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Observaciones" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ObservacionesHtml" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DocID", propOrder = { "country", "entity", "fiscalName", "aYear", "aNumber", "batch", "serial", "documentGUID", "issuedTimeStamp", "enrolledTimeStamp", "paidTimeStamp",
		"cancelledTimeStamp", "internalID", "batchID", "batchTimeStamp", "batchRequestorCountry", "batchRequestorEntity", "batchPosition", "receiverCountry", "receiverEntity", "receiverTaxID",
		"receiverName", "claveAgente", "numeroDePoliza", "currency", "totalAmount", "type1", "type2", "suggestedFileName", "suggestedFileName2", "observaciones", "observacionesHtml" })
public class DocID {

	@XmlElement(name = "Country")
	protected String country;
	@XmlElement(name = "Entity")
	protected String entity;
	@XmlElement(name = "FiscalName")
	protected String fiscalName;
	@XmlElement(name = "AYear")
	protected String aYear;
	@XmlElement(name = "ANumber")
	protected String aNumber;
	@XmlElement(name = "Batch")
	protected String batch;
	@XmlElement(name = "Serial")
	protected String serial;
	@XmlElement(name = "DocumentGUID")
	protected String documentGUID;
	@XmlElement(name = "IssuedTimeStamp")
	protected String issuedTimeStamp;
	@XmlElement(name = "EnrolledTimeStamp")
	protected String enrolledTimeStamp;
	@XmlElement(name = "PaidTimeStamp")
	protected String paidTimeStamp;
	@XmlElement(name = "CancelledTimeStamp")
	protected String cancelledTimeStamp;
	@XmlElement(name = "InternalID")
	protected String internalID;
	@XmlElement(name = "BatchID")
	protected String batchID;
	@XmlElement(name = "BatchTimeStamp")
	protected String batchTimeStamp;
	@XmlElement(name = "BatchRequestorCountry")
	protected String batchRequestorCountry;
	@XmlElement(name = "BatchRequestorEntity")
	protected String batchRequestorEntity;
	@XmlElement(name = "BatchPosition")
	protected String batchPosition;
	@XmlElement(name = "ReceiverCountry")
	protected String receiverCountry;
	@XmlElement(name = "ReceiverEntity")
	protected String receiverEntity;
	@XmlElement(name = "ReceiverTaxID")
	protected String receiverTaxID;
	@XmlElement(name = "ReceiverName")
	protected String receiverName;
	@XmlElement(name = "ClaveAgente")
	protected String claveAgente;
	@XmlElement(name = "NumeroDePoliza")
	protected String numeroDePoliza;
	@XmlElement(name = "Currency")
	protected String currency;
	@XmlElement(name = "TotalAmount")
	protected String totalAmount;
	@XmlElement(name = "Type1")
	protected String type1;
	@XmlElement(name = "Type2")
	protected String type2;
	@XmlElement(name = "SuggestedFileName")
	protected String suggestedFileName;
	@XmlElement(name = "SuggestedFileName2")
	protected String suggestedFileName2;
	@XmlElement(name = "Observaciones")
	protected String observaciones;
	@XmlElement(name = "ObservacionesHtml")
	protected String observacionesHtml;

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
	 * Gets the value of the fiscalName property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getFiscalName() {
		return fiscalName;
	}

	/**
	 * Sets the value of the fiscalName property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setFiscalName(String value) {
		this.fiscalName = value;
	}

	/**
	 * Gets the value of the aYear property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAYear() {
		return aYear;
	}

	/**
	 * Sets the value of the aYear property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setAYear(String value) {
		this.aYear = value;
	}

	/**
	 * Gets the value of the aNumber property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getANumber() {
		return aNumber;
	}

	/**
	 * Sets the value of the aNumber property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setANumber(String value) {
		this.aNumber = value;
	}

	/**
	 * Gets the value of the batch property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBatch() {
		return batch;
	}

	/**
	 * Sets the value of the batch property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setBatch(String value) {
		this.batch = value;
	}

	/**
	 * Gets the value of the serial property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getSerial() {
		return serial;
	}

	/**
	 * Sets the value of the serial property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setSerial(String value) {
		this.serial = value;
	}

	/**
	 * Gets the value of the documentGUID property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDocumentGUID() {
		return documentGUID;
	}

	/**
	 * Sets the value of the documentGUID property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setDocumentGUID(String value) {
		this.documentGUID = value;
	}

	/**
	 * Gets the value of the issuedTimeStamp property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getIssuedTimeStamp() {
		return issuedTimeStamp;
	}

	/**
	 * Sets the value of the issuedTimeStamp property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setIssuedTimeStamp(String value) {
		this.issuedTimeStamp = value;
	}

	/**
	 * Gets the value of the enrolledTimeStamp property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getEnrolledTimeStamp() {
		return enrolledTimeStamp;
	}

	/**
	 * Sets the value of the enrolledTimeStamp property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setEnrolledTimeStamp(String value) {
		this.enrolledTimeStamp = value;
	}

	/**
	 * Gets the value of the paidTimeStamp property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getPaidTimeStamp() {
		return paidTimeStamp;
	}

	/**
	 * Sets the value of the paidTimeStamp property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setPaidTimeStamp(String value) {
		this.paidTimeStamp = value;
	}

	/**
	 * Gets the value of the cancelledTimeStamp property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getCancelledTimeStamp() {
		return cancelledTimeStamp;
	}

	/**
	 * Sets the value of the cancelledTimeStamp property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setCancelledTimeStamp(String value) {
		this.cancelledTimeStamp = value;
	}

	/**
	 * Gets the value of the internalID property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getInternalID() {
		return internalID;
	}

	/**
	 * Sets the value of the internalID property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setInternalID(String value) {
		this.internalID = value;
	}

	/**
	 * Gets the value of the batchID property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBatchID() {
		return batchID;
	}

	/**
	 * Sets the value of the batchID property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setBatchID(String value) {
		this.batchID = value;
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

	/**
	 * Gets the value of the receiverCountry property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getReceiverCountry() {
		return receiverCountry;
	}

	/**
	 * Sets the value of the receiverCountry property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setReceiverCountry(String value) {
		this.receiverCountry = value;
	}

	/**
	 * Gets the value of the receiverEntity property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getReceiverEntity() {
		return receiverEntity;
	}

	/**
	 * Sets the value of the receiverEntity property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setReceiverEntity(String value) {
		this.receiverEntity = value;
	}

	/**
	 * Gets the value of the receiverTaxID property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getReceiverTaxID() {
		return receiverTaxID;
	}

	/**
	 * Sets the value of the receiverTaxID property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setReceiverTaxID(String value) {
		this.receiverTaxID = value;
	}

	/**
	 * Gets the value of the receiverName property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getReceiverName() {
		return receiverName;
	}

	/**
	 * Sets the value of the receiverName property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setReceiverName(String value) {
		this.receiverName = value;
	}

	/**
	 * Gets the value of the claveAgente property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getClaveAgente() {
		return claveAgente;
	}

	/**
	 * Sets the value of the claveAgente property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setClaveAgente(String value) {
		this.claveAgente = value;
	}

	/**
	 * Gets the value of the numeroDePoliza property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getNumeroDePoliza() {
		return numeroDePoliza;
	}

	/**
	 * Sets the value of the numeroDePoliza property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setNumeroDePoliza(String value) {
		this.numeroDePoliza = value;
	}

	/**
	 * Gets the value of the currency property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getCurrency() {
		return currency;
	}

	/**
	 * Sets the value of the currency property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setCurrency(String value) {
		this.currency = value;
	}

	/**
	 * Gets the value of the totalAmount property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getTotalAmount() {
		return totalAmount;
	}

	/**
	 * Sets the value of the totalAmount property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setTotalAmount(String value) {
		this.totalAmount = value;
	}

	/**
	 * Gets the value of the type1 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getType1() {
		return type1;
	}

	/**
	 * Sets the value of the type1 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setType1(String value) {
		this.type1 = value;
	}

	/**
	 * Gets the value of the type2 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getType2() {
		return type2;
	}

	/**
	 * Sets the value of the type2 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setType2(String value) {
		this.type2 = value;
	}

	/**
	 * Gets the value of the suggestedFileName property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getSuggestedFileName() {
		return suggestedFileName;
	}

	/**
	 * Sets the value of the suggestedFileName property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setSuggestedFileName(String value) {
		this.suggestedFileName = value;
	}

	/**
	 * Gets the value of the suggestedFileName2 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getSuggestedFileName2() {
		return suggestedFileName2;
	}

	/**
	 * Sets the value of the suggestedFileName2 property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setSuggestedFileName2(String value) {
		this.suggestedFileName2 = value;
	}

	/**
	 * Gets the value of the observaciones property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getObservaciones() {
		return observaciones;
	}

	/**
	 * Sets the value of the observaciones property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setObservaciones(String value) {
		this.observaciones = value;
	}

	/**
	 * Gets the value of the observacionesHtml property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getObservacionesHtml() {
		return observacionesHtml;
	}

	/**
	 * Sets the value of the observacionesHtml property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setObservacionesHtml(String value) {
		this.observacionesHtml = value;
	}

}
