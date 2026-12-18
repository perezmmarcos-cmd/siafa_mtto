
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Aseguradora complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Aseguradora">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Clave" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Valor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NombreCorto" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Estado" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="DataImagen" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LigaCondicionesAutos" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LigaCondicionesCamiones" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Aseguradora", propOrder = {
    "id",
    "clave",
    "valor",
    "nombreCorto",
    "estado",
    "dataImagen",
    "ligaCondicionesAutos",
    "ligaCondicionesCamiones"
})
public class Aseguradora {

    @XmlElement(name = "Id")
    protected int id;
    @XmlElement(name = "Clave")
    protected String clave;
    @XmlElement(name = "Valor")
    protected String valor;
    @XmlElement(name = "NombreCorto")
    protected String nombreCorto;
    @XmlElement(name = "Estado")
    protected int estado;
    @XmlElement(name = "DataImagen")
    protected String dataImagen;
    @XmlElement(name = "LigaCondicionesAutos")
    protected String ligaCondicionesAutos;
    @XmlElement(name = "LigaCondicionesCamiones")
    protected String ligaCondicionesCamiones;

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
     * Gets the value of the clave property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClave() {
        return clave;
    }

    /**
     * Sets the value of the clave property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClave(String value) {
        this.clave = value;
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
     * Gets the value of the nombreCorto property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreCorto() {
        return nombreCorto;
    }

    /**
     * Sets the value of the nombreCorto property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreCorto(String value) {
        this.nombreCorto = value;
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
     * Gets the value of the dataImagen property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDataImagen() {
        return dataImagen;
    }

    /**
     * Sets the value of the dataImagen property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDataImagen(String value) {
        this.dataImagen = value;
    }

    /**
     * Gets the value of the ligaCondicionesAutos property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLigaCondicionesAutos() {
        return ligaCondicionesAutos;
    }

    /**
     * Sets the value of the ligaCondicionesAutos property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLigaCondicionesAutos(String value) {
        this.ligaCondicionesAutos = value;
    }

    /**
     * Gets the value of the ligaCondicionesCamiones property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLigaCondicionesCamiones() {
        return ligaCondicionesCamiones;
    }

    /**
     * Sets the value of the ligaCondicionesCamiones property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLigaCondicionesCamiones(String value) {
        this.ligaCondicionesCamiones = value;
    }

}
