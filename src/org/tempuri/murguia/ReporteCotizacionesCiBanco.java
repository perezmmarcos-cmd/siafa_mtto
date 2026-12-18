
package org.tempuri.murguia;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ReporteCotizacionesCiBanco complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ReporteCotizacionesCiBanco">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="IdRegistro" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="MarcaVehiculo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DescripcionVehiculo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Modelo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CodigoPostal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Plazo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Uso" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CHUBB" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="QUALITAS" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="HDI" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="GNP" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         &lt;element name="Programa" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="UDI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="IdUsuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Usuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CveAgteCHUBB" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CveAgteQUALITAS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CveAgteHDI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CveAgteGNP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReporteCotizacionesCiBanco", propOrder = {
    "idRegistro",
    "marcaVehiculo",
    "descripcionVehiculo",
    "modelo",
    "codigoPostal",
    "plazo",
    "uso",
    "chubb",
    "qualitas",
    "hdi",
    "gnp",
    "programa",
    "udi",
    "idUsuario",
    "usuario",
    "cveAgteCHUBB",
    "cveAgteQUALITAS",
    "cveAgteHDI",
    "cveAgteGNP"
})
public class ReporteCotizacionesCiBanco {

    @XmlElement(name = "IdRegistro")
    protected int idRegistro;
    @XmlElement(name = "MarcaVehiculo")
    protected String marcaVehiculo;
    @XmlElement(name = "DescripcionVehiculo")
    protected String descripcionVehiculo;
    @XmlElement(name = "Modelo")
    protected int modelo;
    @XmlElement(name = "CodigoPostal")
    protected String codigoPostal;
    @XmlElement(name = "Plazo")
    protected int plazo;
    @XmlElement(name = "Uso")
    protected String uso;
    @XmlElement(name = "CHUBB", required = true)
    protected BigDecimal chubb;
    @XmlElement(name = "QUALITAS", required = true)
    protected BigDecimal qualitas;
    @XmlElement(name = "HDI", required = true)
    protected BigDecimal hdi;
    @XmlElement(name = "GNP", required = true)
    protected BigDecimal gnp;
    @XmlElement(name = "Programa")
    protected String programa;
    @XmlElement(name = "UDI")
    protected String udi;
    @XmlElement(name = "IdUsuario")
    protected String idUsuario;
    @XmlElement(name = "Usuario")
    protected String usuario;
    @XmlElement(name = "CveAgteCHUBB")
    protected String cveAgteCHUBB;
    @XmlElement(name = "CveAgteQUALITAS")
    protected String cveAgteQUALITAS;
    @XmlElement(name = "CveAgteHDI")
    protected String cveAgteHDI;
    @XmlElement(name = "CveAgteGNP")
    protected String cveAgteGNP;

    /**
     * Gets the value of the idRegistro property.
     * 
     */
    public int getIdRegistro() {
        return idRegistro;
    }

    /**
     * Sets the value of the idRegistro property.
     * 
     */
    public void setIdRegistro(int value) {
        this.idRegistro = value;
    }

    /**
     * Gets the value of the marcaVehiculo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMarcaVehiculo() {
        return marcaVehiculo;
    }

    /**
     * Sets the value of the marcaVehiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMarcaVehiculo(String value) {
        this.marcaVehiculo = value;
    }

    /**
     * Gets the value of the descripcionVehiculo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionVehiculo() {
        return descripcionVehiculo;
    }

    /**
     * Sets the value of the descripcionVehiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcionVehiculo(String value) {
        this.descripcionVehiculo = value;
    }

    /**
     * Gets the value of the modelo property.
     * 
     */
    public int getModelo() {
        return modelo;
    }

    /**
     * Sets the value of the modelo property.
     * 
     */
    public void setModelo(int value) {
        this.modelo = value;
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
     * Gets the value of the plazo property.
     * 
     */
    public int getPlazo() {
        return plazo;
    }

    /**
     * Sets the value of the plazo property.
     * 
     */
    public void setPlazo(int value) {
        this.plazo = value;
    }

    /**
     * Gets the value of the uso property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUso() {
        return uso;
    }

    /**
     * Sets the value of the uso property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUso(String value) {
        this.uso = value;
    }

    /**
     * Gets the value of the chubb property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCHUBB() {
        return chubb;
    }

    /**
     * Sets the value of the chubb property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCHUBB(BigDecimal value) {
        this.chubb = value;
    }

    /**
     * Gets the value of the qualitas property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getQUALITAS() {
        return qualitas;
    }

    /**
     * Sets the value of the qualitas property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setQUALITAS(BigDecimal value) {
        this.qualitas = value;
    }

    /**
     * Gets the value of the hdi property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getHDI() {
        return hdi;
    }

    /**
     * Sets the value of the hdi property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setHDI(BigDecimal value) {
        this.hdi = value;
    }

    /**
     * Gets the value of the gnp property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getGNP() {
        return gnp;
    }

    /**
     * Sets the value of the gnp property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setGNP(BigDecimal value) {
        this.gnp = value;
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
     * Gets the value of the udi property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUDI() {
        return udi;
    }

    /**
     * Sets the value of the udi property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUDI(String value) {
        this.udi = value;
    }

    /**
     * Gets the value of the idUsuario property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdUsuario() {
        return idUsuario;
    }

    /**
     * Sets the value of the idUsuario property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdUsuario(String value) {
        this.idUsuario = value;
    }

    /**
     * Gets the value of the usuario property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Sets the value of the usuario property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUsuario(String value) {
        this.usuario = value;
    }

    /**
     * Gets the value of the cveAgteCHUBB property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCveAgteCHUBB() {
        return cveAgteCHUBB;
    }

    /**
     * Sets the value of the cveAgteCHUBB property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCveAgteCHUBB(String value) {
        this.cveAgteCHUBB = value;
    }

    /**
     * Gets the value of the cveAgteQUALITAS property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCveAgteQUALITAS() {
        return cveAgteQUALITAS;
    }

    /**
     * Sets the value of the cveAgteQUALITAS property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCveAgteQUALITAS(String value) {
        this.cveAgteQUALITAS = value;
    }

    /**
     * Gets the value of the cveAgteHDI property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCveAgteHDI() {
        return cveAgteHDI;
    }

    /**
     * Sets the value of the cveAgteHDI property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCveAgteHDI(String value) {
        this.cveAgteHDI = value;
    }

    /**
     * Gets the value of the cveAgteGNP property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCveAgteGNP() {
        return cveAgteGNP;
    }

    /**
     * Sets the value of the cveAgteGNP property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCveAgteGNP(String value) {
        this.cveAgteGNP = value;
    }

}
