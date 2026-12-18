
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Caracteristicas_vehiculo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Caracteristicas_vehiculo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Usos" type="{http://tempuri.org/}ArrayOfUso" minOccurs="0"/>
 *         &lt;element name="Estados" type="{http://tempuri.org/}ArrayOfEstado" minOccurs="0"/>
 *         &lt;element name="Tipos" type="{http://tempuri.org/}ArrayOfTipo" minOccurs="0"/>
 *         &lt;element name="Familias" type="{http://tempuri.org/}ArrayOfFamilia" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Caracteristicas_vehiculo", propOrder = {
    "usos",
    "estados",
    "tipos",
    "familias"
})
public class CaracteristicasVehiculo {

    @XmlElement(name = "Usos")
    protected ArrayOfUso usos;
    @XmlElement(name = "Estados")
    protected ArrayOfEstado estados;
    @XmlElement(name = "Tipos")
    protected ArrayOfTipo tipos;
    @XmlElement(name = "Familias")
    protected ArrayOfFamilia familias;

    /**
     * Gets the value of the usos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfUso }
     *     
     */
    public ArrayOfUso getUsos() {
        return usos;
    }

    /**
     * Sets the value of the usos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfUso }
     *     
     */
    public void setUsos(ArrayOfUso value) {
        this.usos = value;
    }

    /**
     * Gets the value of the estados property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfEstado }
     *     
     */
    public ArrayOfEstado getEstados() {
        return estados;
    }

    /**
     * Sets the value of the estados property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfEstado }
     *     
     */
    public void setEstados(ArrayOfEstado value) {
        this.estados = value;
    }

    /**
     * Gets the value of the tipos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfTipo }
     *     
     */
    public ArrayOfTipo getTipos() {
        return tipos;
    }

    /**
     * Sets the value of the tipos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfTipo }
     *     
     */
    public void setTipos(ArrayOfTipo value) {
        this.tipos = value;
    }

    /**
     * Gets the value of the familias property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfFamilia }
     *     
     */
    public ArrayOfFamilia getFamilias() {
        return familias;
    }

    /**
     * Sets the value of the familias property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfFamilia }
     *     
     */
    public void setFamilias(ArrayOfFamilia value) {
        this.familias = value;
    }

}
