
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for Solicitud complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Solicitud">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="NumeroSolicitud" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Id_SubCanal" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CodigoPostal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Id_Metodo_Pago" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Id_Paquete" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Solicitud_TipoPoliza" type="{http://tempuri.org/}Solicitud_TipoPoliza" minOccurs="0"/>
 *         &lt;element name="Caracteristicas_vehiculo" type="{http://tempuri.org/}Solicitud_Caracteristicas_vehiculo" minOccurs="0"/>
 *         &lt;element name="Condiciones" type="{http://tempuri.org/}Solicitud_Condiciones" minOccurs="0"/>
 *         &lt;element name="FechaNacimiento" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
 *         &lt;element name="Genero" type="{http://tempuri.org/}Genero"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Solicitud", propOrder = {
    "numeroSolicitud",
    "idSubCanal",
    "codigoPostal",
    "idMetodoPago",
    "idPaquete",
    "solicitudTipoPoliza",
    "caracteristicasVehiculo",
    "condiciones",
    "fechaNacimiento",
    "genero"
})
public class Solicitud {

    @XmlElement(name = "NumeroSolicitud")
    protected String numeroSolicitud;
    @XmlElement(name = "Id_SubCanal")
    protected int idSubCanal;
    @XmlElement(name = "CodigoPostal")
    protected String codigoPostal;
    @XmlElement(name = "Id_Metodo_Pago")
    protected int idMetodoPago;
    @XmlElement(name = "Id_Paquete")
    protected int idPaquete;
    @XmlElement(name = "Solicitud_TipoPoliza")
    protected SolicitudTipoPoliza solicitudTipoPoliza;
    @XmlElement(name = "Caracteristicas_vehiculo")
    protected SolicitudCaracteristicasVehiculo caracteristicasVehiculo;
    @XmlElement(name = "Condiciones")
    protected SolicitudCondiciones condiciones;
    @XmlElement(name = "FechaNacimiento", required = true, nillable = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fechaNacimiento;
    @XmlElement(name = "Genero", required = true, nillable = true)
    protected Genero genero;

    /**
     * Gets the value of the numeroSolicitud property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroSolicitud() {
        return numeroSolicitud;
    }

    /**
     * Sets the value of the numeroSolicitud property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroSolicitud(String value) {
        this.numeroSolicitud = value;
    }

    /**
     * Gets the value of the idSubCanal property.
     * 
     */
    public int getIdSubCanal() {
        return idSubCanal;
    }

    /**
     * Sets the value of the idSubCanal property.
     * 
     */
    public void setIdSubCanal(int value) {
        this.idSubCanal = value;
    }

    /**
     * Gets the value of the codigoPostal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoPostal() {
        return codigoPostal;
    }

    /**
     * Sets the value of the codigoPostal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoPostal(String value) {
        this.codigoPostal = value;
    }

    /**
     * Gets the value of the idMetodoPago property.
     * 
     */
    public int getIdMetodoPago() {
        return idMetodoPago;
    }

    /**
     * Sets the value of the idMetodoPago property.
     * 
     */
    public void setIdMetodoPago(int value) {
        this.idMetodoPago = value;
    }

    /**
     * Gets the value of the idPaquete property.
     * 
     */
    public int getIdPaquete() {
        return idPaquete;
    }

    /**
     * Sets the value of the idPaquete property.
     * 
     */
    public void setIdPaquete(int value) {
        this.idPaquete = value;
    }

    /**
     * Gets the value of the solicitudTipoPoliza property.
     * 
     * @return
     *     possible object is
     *     {@link SolicitudTipoPoliza }
     *     
     */
    public SolicitudTipoPoliza getSolicitudTipoPoliza() {
        return solicitudTipoPoliza;
    }

    /**
     * Sets the value of the solicitudTipoPoliza property.
     * 
     * @param value
     *     allowed object is
     *     {@link SolicitudTipoPoliza }
     *     
     */
    public void setSolicitudTipoPoliza(SolicitudTipoPoliza value) {
        this.solicitudTipoPoliza = value;
    }

    /**
     * Gets the value of the caracteristicasVehiculo property.
     * 
     * @return
     *     possible object is
     *     {@link SolicitudCaracteristicasVehiculo }
     *     
     */
    public SolicitudCaracteristicasVehiculo getCaracteristicasVehiculo() {
        return caracteristicasVehiculo;
    }

    /**
     * Sets the value of the caracteristicasVehiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link SolicitudCaracteristicasVehiculo }
     *     
     */
    public void setCaracteristicasVehiculo(SolicitudCaracteristicasVehiculo value) {
        this.caracteristicasVehiculo = value;
    }

    /**
     * Gets the value of the condiciones property.
     * 
     * @return
     *     possible object is
     *     {@link SolicitudCondiciones }
     *     
     */
    public SolicitudCondiciones getCondiciones() {
        return condiciones;
    }

    /**
     * Sets the value of the condiciones property.
     * 
     * @param value
     *     allowed object is
     *     {@link SolicitudCondiciones }
     *     
     */
    public void setCondiciones(SolicitudCondiciones value) {
        this.condiciones = value;
    }

    /**
     * Gets the value of the fechaNacimiento property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Sets the value of the fechaNacimiento property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFechaNacimiento(XMLGregorianCalendar value) {
        this.fechaNacimiento = value;
    }

    /**
     * Gets the value of the genero property.
     * 
     * @return
     *     possible object is
     *     {@link Genero }
     *     
     */
    public Genero getGenero() {
        return genero;
    }

    /**
     * Sets the value of the genero property.
     * 
     * @param value
     *     allowed object is
     *     {@link Genero }
     *     
     */
    public void setGenero(Genero value) {
        this.genero = value;
    }

}
