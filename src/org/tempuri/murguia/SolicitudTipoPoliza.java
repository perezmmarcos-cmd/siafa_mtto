
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Solicitud_TipoPoliza complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Solicitud_TipoPoliza">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Contado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Id_TipoPoliza" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Id_PlazoPoliza" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Solicitud_TipoPoliza", propOrder = {
    "contado",
    "idTipoPoliza",
    "idPlazoPoliza"
})
public class SolicitudTipoPoliza {

    @XmlElement(name = "Contado")
    protected int contado;
    @XmlElement(name = "Id_TipoPoliza")
    protected int idTipoPoliza;
    @XmlElement(name = "Id_PlazoPoliza")
    protected int idPlazoPoliza;

    /**
     * Gets the value of the contado property.
     * 
     */
    public int getContado() {
        return contado;
    }

    /**
     * Sets the value of the contado property.
     * 
     */
    public void setContado(int value) {
        this.contado = value;
    }

    /**
     * Gets the value of the idTipoPoliza property.
     * 
     */
    public int getIdTipoPoliza() {
        return idTipoPoliza;
    }

    /**
     * Sets the value of the idTipoPoliza property.
     * 
     */
    public void setIdTipoPoliza(int value) {
        this.idTipoPoliza = value;
    }

    /**
     * Gets the value of the idPlazoPoliza property.
     * 
     */
    public int getIdPlazoPoliza() {
        return idPlazoPoliza;
    }

    /**
     * Sets the value of the idPlazoPoliza property.
     * 
     */
    public void setIdPlazoPoliza(int value) {
        this.idPlazoPoliza = value;
    }

}
