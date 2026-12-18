
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SubCanal complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SubCanal">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Valor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IdCanal" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Programa" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IdComportamiento" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PagoContado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="PolizaTipos" type="{http://tempuri.org/}ArrayOfPolizaTipo" minOccurs="0"/>
 *         &lt;element name="PolizaPlazos" type="{http://tempuri.org/}ArrayOfPolizaPlazo" minOccurs="0"/>
 *         &lt;element name="Metodos_pago" type="{http://tempuri.org/}ArrayOfPago" minOccurs="0"/>
 *         &lt;element name="Paquetes" type="{http://tempuri.org/}ArrayOfPaquete" minOccurs="0"/>
 *         &lt;element name="Caracteristicas" type="{http://tempuri.org/}Caracteristicas_vehiculo" minOccurs="0"/>
 *         &lt;element name="Condiciones" type="{http://tempuri.org/}Condiciones" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SubCanal", propOrder = {
    "id",
    "valor",
    "idCanal",
    "programa",
    "idComportamiento",
    "estado",
    "pagoContado",
    "polizaTipos",
    "polizaPlazos",
    "metodosPago",
    "paquetes",
    "caracteristicas",
    "condiciones"
})
public class SubCanal {

    @XmlElement(name = "Id")
    protected int id;
    @XmlElement(name = "Valor")
    protected String valor;
    @XmlElement(name = "IdCanal")
    protected int idCanal;
    @XmlElement(name = "Programa")
    protected String programa;
    @XmlElement(name = "IdComportamiento")
    protected int idComportamiento;
    @XmlElement(name = "Estado")
    protected int estado;
    @XmlElement(name = "PagoContado")
    protected int pagoContado;
    @XmlElement(name = "PolizaTipos")
    protected ArrayOfPolizaTipo polizaTipos;
    @XmlElement(name = "PolizaPlazos")
    protected ArrayOfPolizaPlazo polizaPlazos;
    @XmlElement(name = "Metodos_pago")
    protected ArrayOfPago metodosPago;
    @XmlElement(name = "Paquetes")
    protected ArrayOfPaquete paquetes;
    @XmlElement(name = "Caracteristicas")
    protected CaracteristicasVehiculo caracteristicas;
    @XmlElement(name = "Condiciones")
    protected Condiciones condiciones;

    /**
     * Gets the value of the id property.
     * 
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the value of the id property.
     * 
     */
    public void setId(int value) {
        this.id = value;
    }

    /**
     * Gets the value of the valor property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValor() {
        return valor;
    }

    /**
     * Sets the value of the valor property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValor(String value) {
        this.valor = value;
    }

    /**
     * Gets the value of the idCanal property.
     * 
     */
    public int getIdCanal() {
        return idCanal;
    }

    /**
     * Sets the value of the idCanal property.
     * 
     */
    public void setIdCanal(int value) {
        this.idCanal = value;
    }

    /**
     * Gets the value of the programa property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrograma() {
        return programa;
    }

    /**
     * Sets the value of the programa property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrograma(String value) {
        this.programa = value;
    }

    /**
     * Gets the value of the idComportamiento property.
     * 
     */
    public int getIdComportamiento() {
        return idComportamiento;
    }

    /**
     * Sets the value of the idComportamiento property.
     * 
     */
    public void setIdComportamiento(int value) {
        this.idComportamiento = value;
    }

    /**
     * Gets the value of the estado property.
     * 
     */
    public int getEstado() {
        return estado;
    }

    /**
     * Sets the value of the estado property.
     * 
     */
    public void setEstado(int value) {
        this.estado = value;
    }

    /**
     * Gets the value of the pagoContado property.
     * 
     */
    public int getPagoContado() {
        return pagoContado;
    }

    /**
     * Sets the value of the pagoContado property.
     * 
     */
    public void setPagoContado(int value) {
        this.pagoContado = value;
    }

    /**
     * Gets the value of the polizaTipos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfPolizaTipo }
     *     
     */
    public ArrayOfPolizaTipo getPolizaTipos() {
        return polizaTipos;
    }

    /**
     * Sets the value of the polizaTipos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfPolizaTipo }
     *     
     */
    public void setPolizaTipos(ArrayOfPolizaTipo value) {
        this.polizaTipos = value;
    }

    /**
     * Gets the value of the polizaPlazos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfPolizaPlazo }
     *     
     */
    public ArrayOfPolizaPlazo getPolizaPlazos() {
        return polizaPlazos;
    }

    /**
     * Sets the value of the polizaPlazos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfPolizaPlazo }
     *     
     */
    public void setPolizaPlazos(ArrayOfPolizaPlazo value) {
        this.polizaPlazos = value;
    }

    /**
     * Gets the value of the metodosPago property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfPago }
     *     
     */
    public ArrayOfPago getMetodosPago() {
        return metodosPago;
    }

    /**
     * Sets the value of the metodosPago property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfPago }
     *     
     */
    public void setMetodosPago(ArrayOfPago value) {
        this.metodosPago = value;
    }

    /**
     * Gets the value of the paquetes property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfPaquete }
     *     
     */
    public ArrayOfPaquete getPaquetes() {
        return paquetes;
    }

    /**
     * Sets the value of the paquetes property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfPaquete }
     *     
     */
    public void setPaquetes(ArrayOfPaquete value) {
        this.paquetes = value;
    }

    /**
     * Gets the value of the caracteristicas property.
     * 
     * @return
     *     possible object is
     *     {@link CaracteristicasVehiculo }
     *     
     */
    public CaracteristicasVehiculo getCaracteristicas() {
        return caracteristicas;
    }

    /**
     * Sets the value of the caracteristicas property.
     * 
     * @param value
     *     allowed object is
     *     {@link CaracteristicasVehiculo }
     *     
     */
    public void setCaracteristicas(CaracteristicasVehiculo value) {
        this.caracteristicas = value;
    }

    /**
     * Gets the value of the condiciones property.
     * 
     * @return
     *     possible object is
     *     {@link Condiciones }
     *     
     */
    public Condiciones getCondiciones() {
        return condiciones;
    }

    /**
     * Sets the value of the condiciones property.
     * 
     * @param value
     *     allowed object is
     *     {@link Condiciones }
     *     
     */
    public void setCondiciones(Condiciones value) {
        this.condiciones = value;
    }

}
