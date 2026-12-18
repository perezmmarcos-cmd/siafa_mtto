
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Solicitud_Caracteristicas_vehiculo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Solicitud_Caracteristicas_vehiculo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ClaveVehiculo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Id_Uso" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Id_Estado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Id_Tipo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Id_Familia" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Solicitud_Caracteristicas_vehiculo", propOrder = {
    "claveVehiculo",
    "idUso",
    "idEstado",
    "idTipo",
    "idFamilia"
})
public class SolicitudCaracteristicasVehiculo {

    @XmlElement(name = "ClaveVehiculo")
    protected String claveVehiculo;
    @XmlElement(name = "Id_Uso")
    protected int idUso;
    @XmlElement(name = "Id_Estado")
    protected int idEstado;
    @XmlElement(name = "Id_Tipo")
    protected int idTipo;
    @XmlElement(name = "Id_Familia")
    protected int idFamilia;

    /**
     * Gets the value of the claveVehiculo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClaveVehiculo() {
        return claveVehiculo;
    }

    /**
     * Sets the value of the claveVehiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClaveVehiculo(String value) {
        this.claveVehiculo = value;
    }

    /**
     * Gets the value of the idUso property.
     * 
     */
    public int getIdUso() {
        return idUso;
    }

    /**
     * Sets the value of the idUso property.
     * 
     */
    public void setIdUso(int value) {
        this.idUso = value;
    }

    /**
     * Gets the value of the idEstado property.
     * 
     */
    public int getIdEstado() {
        return idEstado;
    }

    /**
     * Sets the value of the idEstado property.
     * 
     */
    public void setIdEstado(int value) {
        this.idEstado = value;
    }

    /**
     * Gets the value of the idTipo property.
     * 
     */
    public int getIdTipo() {
        return idTipo;
    }

    /**
     * Sets the value of the idTipo property.
     * 
     */
    public void setIdTipo(int value) {
        this.idTipo = value;
    }

    /**
     * Gets the value of the idFamilia property.
     * 
     */
    public int getIdFamilia() {
        return idFamilia;
    }

    /**
     * Sets the value of the idFamilia property.
     * 
     */
    public void setIdFamilia(int value) {
        this.idFamilia = value;
    }

}
