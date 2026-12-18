package finanmadrid.dominio.serverClients.ws.schema.sixbell;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for respuestaXML complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="respuestaXML">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="respuesta_sixbell" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="descripcion_respuesta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "respuestaXML", propOrder = { "respuestaSixbell",
		"descripcionRespuesta" })
public class RespuestaXML {

	@XmlElement(name = "respuesta_sixbell")
	protected String respuestaSixbell;
	@XmlElement(name = "descripcion_respuesta")
	protected String descripcionRespuesta;

	/**
	 * Gets the value of the respuestaSixbell property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRespuestaSixbell() {
		return respuestaSixbell;
	}

	/**
	 * Sets the value of the respuestaSixbell property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setRespuestaSixbell(String value) {
		this.respuestaSixbell = value;
	}

	/**
	 * Gets the value of the descripcionRespuesta property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDescripcionRespuesta() {
		return descripcionRespuesta;
	}

	/**
	 * Sets the value of the descripcionRespuesta property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setDescripcionRespuesta(String value) {
		this.descripcionRespuesta = value;
	}

}
