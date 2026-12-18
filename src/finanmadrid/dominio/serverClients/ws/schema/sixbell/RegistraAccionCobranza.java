package finanmadrid.dominio.serverClients.ws.schema.sixbell;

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
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="id_llamada" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="campania" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="contrato" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="usuario_siafa" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cve_accion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "idLlamada", "campania", "contrato",
		"usuarioSiafa", "cveAccion" })
@XmlRootElement(name = "registra_accion_cobranza")
public class RegistraAccionCobranza {

	@XmlElement(name = "id_llamada")
	protected Long idLlamada;
	protected String campania;
	protected String contrato;
	@XmlElement(name = "usuario_siafa")
	protected String usuarioSiafa;
	@XmlElement(name = "cve_accion")
	protected int cveAccion;

	/**
	 * Gets the value of the idLlamada property.
	 * 
	 */
	public Long getIdLlamada() {
		return idLlamada;
	}

	/**
	 * Sets the value of the idLlamada property.
	 * 
	 */
	public void setIdLlamada(Long value) {
		this.idLlamada = value;
	}

	/**
	 * Gets the value of the campania property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getCampania() {
		return campania;
	}

	/**
	 * Sets the value of the campania property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setCampania(String value) {
		this.campania = value;
	}

	/**
	 * Gets the value of the contrato property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getContrato() {
		return contrato;
	}

	/**
	 * Sets the value of the contrato property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setContrato(String value) {
		this.contrato = value;
	}

	/**
	 * Gets the value of the usuarioSiafa property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getUsuarioSiafa() {
		return usuarioSiafa;
	}

	/**
	 * Sets the value of the usuarioSiafa property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setUsuarioSiafa(String value) {
		this.usuarioSiafa = value;
	}

	/**
	 * Gets the value of the cveAccion property.
	 * 
	 */
	public int getCveAccion() {
		return cveAccion;
	}

	/**
	 * Sets the value of the cveAccion property.
	 * 
	 */
	public void setCveAccion(int value) {
		this.cveAccion = value;
	}

	@Override
	public String toString() {
		return "RegistraAccionCobranza [idLlamada=" + idLlamada + ", campania="
				+ campania + ", contrato=" + contrato + ", usuarioSiafa="
				+ usuarioSiafa + ", cveAccion=" + cveAccion + "]";
	}

}
