
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CotizacionRespuesta complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CotizacionRespuesta">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="numeroSolicitud" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CotizacionID" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CompaniaID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CompaniaNombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Plan" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrimaNeta" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="DerechoPoliza" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="IVA" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="Recargos" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="PrimaTotal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="PrimerRecibo" type="{http://tempuri.org/}ReciboDesglose" minOccurs="0"/>
 *         &lt;element name="RecibosSubsecuentes" type="{http://tempuri.org/}ReciboDesglose" minOccurs="0"/>
 *         &lt;element name="NumeroRecibos" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="NumeroRecibosSubsecuentes" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ExceptionMessage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Guid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CotizacionRespuesta", propOrder = {
    "numeroSolicitud",
    "cotizacionID",
    "companiaID",
    "companiaNombre",
    "plan",
    "primaNeta",
    "derechoPoliza",
    "iva",
    "recargos",
    "primaTotal",
    "primerRecibo",
    "recibosSubsecuentes",
    "numeroRecibos",
    "numeroRecibosSubsecuentes",
    "exceptionMessage",
    "guid"
})
public class CotizacionRespuesta {

    protected String numeroSolicitud;
    @XmlElement(name = "CotizacionID")
    protected int cotizacionID;
    @XmlElement(name = "CompaniaID")
    protected String companiaID;
    @XmlElement(name = "CompaniaNombre")
    protected String companiaNombre;
    @XmlElement(name = "Plan")
    protected String plan;
    @XmlElement(name = "PrimaNeta")
    protected double primaNeta;
    @XmlElement(name = "DerechoPoliza")
    protected double derechoPoliza;
    @XmlElement(name = "IVA")
    protected double iva;
    @XmlElement(name = "Recargos")
    protected double recargos;
    @XmlElement(name = "PrimaTotal")
    protected double primaTotal;
    @XmlElement(name = "PrimerRecibo")
    protected ReciboDesglose primerRecibo;
    @XmlElement(name = "RecibosSubsecuentes")
    protected ReciboDesglose recibosSubsecuentes;
    @XmlElement(name = "NumeroRecibos")
    protected int numeroRecibos;
    @XmlElement(name = "NumeroRecibosSubsecuentes")
    protected int numeroRecibosSubsecuentes;
    @XmlElement(name = "ExceptionMessage")
    protected String exceptionMessage;
    @XmlElement(name = "Guid")
    protected String guid;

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
     * Gets the value of the cotizacionID property.
     * 
     */
    public int getCotizacionID() {
        return cotizacionID;
    }

    /**
     * Sets the value of the cotizacionID property.
     * 
     */
    public void setCotizacionID(int value) {
        this.cotizacionID = value;
    }

    /**
     * Gets the value of the companiaID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCompaniaID() {
        return companiaID;
    }

    /**
     * Sets the value of the companiaID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCompaniaID(String value) {
        this.companiaID = value;
    }

    /**
     * Gets the value of the companiaNombre property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCompaniaNombre() {
        return companiaNombre;
    }

    /**
     * Sets the value of the companiaNombre property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCompaniaNombre(String value) {
        this.companiaNombre = value;
    }

    /**
     * Gets the value of the plan property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlan() {
        return plan;
    }

    /**
     * Sets the value of the plan property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlan(String value) {
        this.plan = value;
    }

    /**
     * Gets the value of the primaNeta property.
     * 
     */
    public double getPrimaNeta() {
        return primaNeta;
    }

    /**
     * Sets the value of the primaNeta property.
     * 
     */
    public void setPrimaNeta(double value) {
        this.primaNeta = value;
    }

    /**
     * Gets the value of the derechoPoliza property.
     * 
     */
    public double getDerechoPoliza() {
        return derechoPoliza;
    }

    /**
     * Sets the value of the derechoPoliza property.
     * 
     */
    public void setDerechoPoliza(double value) {
        this.derechoPoliza = value;
    }

    /**
     * Gets the value of the iva property.
     * 
     */
    public double getIVA() {
        return iva;
    }

    /**
     * Sets the value of the iva property.
     * 
     */
    public void setIVA(double value) {
        this.iva = value;
    }

    /**
     * Gets the value of the recargos property.
     * 
     */
    public double getRecargos() {
        return recargos;
    }

    /**
     * Sets the value of the recargos property.
     * 
     */
    public void setRecargos(double value) {
        this.recargos = value;
    }

    /**
     * Gets the value of the primaTotal property.
     * 
     */
    public double getPrimaTotal() {
        return primaTotal;
    }

    /**
     * Sets the value of the primaTotal property.
     * 
     */
    public void setPrimaTotal(double value) {
        this.primaTotal = value;
    }

    /**
     * Gets the value of the primerRecibo property.
     * 
     * @return
     *     possible object is
     *     {@link ReciboDesglose }
     *     
     */
    public ReciboDesglose getPrimerRecibo() {
        return primerRecibo;
    }

    /**
     * Sets the value of the primerRecibo property.
     * 
     * @param value
     *     allowed object is
     *     {@link ReciboDesglose }
     *     
     */
    public void setPrimerRecibo(ReciboDesglose value) {
        this.primerRecibo = value;
    }

    /**
     * Gets the value of the recibosSubsecuentes property.
     * 
     * @return
     *     possible object is
     *     {@link ReciboDesglose }
     *     
     */
    public ReciboDesglose getRecibosSubsecuentes() {
        return recibosSubsecuentes;
    }

    /**
     * Sets the value of the recibosSubsecuentes property.
     * 
     * @param value
     *     allowed object is
     *     {@link ReciboDesglose }
     *     
     */
    public void setRecibosSubsecuentes(ReciboDesglose value) {
        this.recibosSubsecuentes = value;
    }

    /**
     * Gets the value of the numeroRecibos property.
     * 
     */
    public int getNumeroRecibos() {
        return numeroRecibos;
    }

    /**
     * Sets the value of the numeroRecibos property.
     * 
     */
    public void setNumeroRecibos(int value) {
        this.numeroRecibos = value;
    }

    /**
     * Gets the value of the numeroRecibosSubsecuentes property.
     * 
     */
    public int getNumeroRecibosSubsecuentes() {
        return numeroRecibosSubsecuentes;
    }

    /**
     * Sets the value of the numeroRecibosSubsecuentes property.
     * 
     */
    public void setNumeroRecibosSubsecuentes(int value) {
        this.numeroRecibosSubsecuentes = value;
    }

    /**
     * Gets the value of the exceptionMessage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExceptionMessage() {
        return exceptionMessage;
    }

    /**
     * Sets the value of the exceptionMessage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExceptionMessage(String value) {
        this.exceptionMessage = value;
    }

    /**
     * Gets the value of the guid property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGuid() {
        return guid;
    }

    /**
     * Sets the value of the guid property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGuid(String value) {
        this.guid = value;
    }

}
