
package org.tempuri.murguia;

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
 *         &lt;element name="IdVehiculo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IdCotizacion" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "idVehiculo",
    "idCotizacion"
})
@XmlRootElement(name = "Get_DetallesCobertura")
public class GetDetallesCobertura {

    @XmlElement(name = "IdVehiculo")
    protected String idVehiculo;
    @XmlElement(name = "IdCotizacion")
    protected int idCotizacion;

    /**
     * Gets the value of the idVehiculo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdVehiculo() {
        return idVehiculo;
    }

    /**
     * Sets the value of the idVehiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdVehiculo(String value) {
        this.idVehiculo = value;
    }

    /**
     * Gets the value of the idCotizacion property.
     * 
     */
    public int getIdCotizacion() {
        return idCotizacion;
    }

    /**
     * Sets the value of the idCotizacion property.
     * 
     */
    public void setIdCotizacion(int value) {
        this.idCotizacion = value;
    }

}
