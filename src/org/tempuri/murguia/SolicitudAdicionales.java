
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SolicitudAdicionales complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SolicitudAdicionales">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="_Solicitud" type="{http://tempuri.org/}Solicitud" minOccurs="0"/>
 *         &lt;element name="Adaptaciones" type="{http://tempuri.org/}ArrayOfCoberturasAdicionales" minOccurs="0"/>
 *         &lt;element name="EquipoEspecial" type="{http://tempuri.org/}ArrayOfCoberturasAdicionales" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SolicitudAdicionales", propOrder = {
    "solicitud",
    "adaptaciones",
    "equipoEspecial"
})
public class SolicitudAdicionales {

    @XmlElement(name = "_Solicitud")
    protected Solicitud solicitud;
    @XmlElement(name = "Adaptaciones")
    protected ArrayOfCoberturasAdicionales adaptaciones;
    @XmlElement(name = "EquipoEspecial")
    protected ArrayOfCoberturasAdicionales equipoEspecial;

    /**
     * Gets the value of the solicitud property.
     * 
     * @return
     *     possible object is
     *     {@link Solicitud }
     *     
     */
    public Solicitud getSolicitud() {
        return solicitud;
    }

    /**
     * Sets the value of the solicitud property.
     * 
     * @param value
     *     allowed object is
     *     {@link Solicitud }
     *     
     */
    public void setSolicitud(Solicitud value) {
        this.solicitud = value;
    }

    /**
     * Gets the value of the adaptaciones property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCoberturasAdicionales }
     *     
     */
    public ArrayOfCoberturasAdicionales getAdaptaciones() {
        return adaptaciones;
    }

    /**
     * Sets the value of the adaptaciones property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCoberturasAdicionales }
     *     
     */
    public void setAdaptaciones(ArrayOfCoberturasAdicionales value) {
        this.adaptaciones = value;
    }

    /**
     * Gets the value of the equipoEspecial property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfCoberturasAdicionales }
     *     
     */
    public ArrayOfCoberturasAdicionales getEquipoEspecial() {
        return equipoEspecial;
    }

    /**
     * Sets the value of the equipoEspecial property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfCoberturasAdicionales }
     *     
     */
    public void setEquipoEspecial(ArrayOfCoberturasAdicionales value) {
        this.equipoEspecial = value;
    }

}
