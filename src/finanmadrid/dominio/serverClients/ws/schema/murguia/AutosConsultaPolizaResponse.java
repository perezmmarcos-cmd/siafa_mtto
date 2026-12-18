
package finanmadrid.dominio.serverClients.ws.schema.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AutosConsultaPolizaResult" type="{http://tempuri.org/}poliza" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "autosConsultaPolizaResult"
})
@XmlRootElement(name = "AutosConsultaPolizaResponse",namespace = "http://tempuri.org/")
public class AutosConsultaPolizaResponse {

    @XmlElement(name = "AutosConsultaPolizaResult",namespace = "http://tempuri.org/")
    protected Poliza autosConsultaPolizaResult;

    /**
     * Gets the value of the autosConsultaPolizaResult property.
     * 
     * @return
     *     possible object is
     *     {@link Poliza }
     *     
     */
    public Poliza getAutosConsultaPolizaResult() {
        return autosConsultaPolizaResult;
    }

    /**
     * Sets the value of the autosConsultaPolizaResult property.
     * 
     * @param value
     *     allowed object is
     *     {@link Poliza }
     *     
     */
    public void setAutosConsultaPolizaResult(Poliza value) {
        this.autosConsultaPolizaResult = value;
    }

}
