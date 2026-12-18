
package org.tempuri.murguia;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for poliza complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="poliza">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="idDocumento" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Documento" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DirectorioId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Nombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Asegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="VendedorId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="EjecutivoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="EjecutivoMail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Ejecutivo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SubRamo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BienAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EjecutivoCia" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ClaveAmis" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Modelo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="BienAseguradoId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Estatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FechaCancelacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Motivo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FechaInicio" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FechaFin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MonedaId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Moneda" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AgenteId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Agente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrimaNeta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PrimaTotal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DerechoPoliza" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="IVA" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="Recargos" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         &lt;element name="FormaPago" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NumTarjeta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="listaDocumentos" type="{http://tempuri.org/}ArrayOfString" minOccurs="0"/>
 *         &lt;element name="listaRecibos" type="{http://tempuri.org/}ArrayOfRecibo" minOccurs="0"/>
 *         &lt;element name="numeroSolicitud" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExceptionMessage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "poliza", propOrder = {
    "idDocumento",
    "documento",
    "directorioId",
    "nombre",
    "asegurado",
    "vendedorId",
    "ejecutivoId",
    "ejecutivoMail",
    "ejecutivo",
    "subRamo",
    "bienAsegurado",
    "ejecutivoCia",
    "claveAmis",
    "modelo",
    "bienAseguradoId",
    "estatus",
    "fechaCancelacion",
    "motivo",
    "fechaInicio",
    "fechaFin",
    "monedaId",
    "moneda",
    "agenteId",
    "agente",
    "primaNeta",
    "primaTotal",
    "derechoPoliza",
    "iva",
    "recargos",
    "formaPago",
    "numTarjeta",
    "listaDocumentos",
    "listaRecibos",
    "numeroSolicitud",
    "exceptionMessage"
})
public class Poliza {

    protected int idDocumento;
    @XmlElement(name = "Documento")
    protected String documento;
    @XmlElement(name = "DirectorioId")
    protected int directorioId;
    @XmlElement(name = "Nombre")
    protected String nombre;
    @XmlElement(name = "Asegurado")
    protected String asegurado;
    @XmlElement(name = "VendedorId")
    protected int vendedorId;
    @XmlElement(name = "EjecutivoId")
    protected int ejecutivoId;
    @XmlElement(name = "EjecutivoMail")
    protected String ejecutivoMail;
    @XmlElement(name = "Ejecutivo")
    protected String ejecutivo;
    @XmlElement(name = "SubRamo")
    protected String subRamo;
    @XmlElement(name = "BienAsegurado")
    protected String bienAsegurado;
    @XmlElement(name = "EjecutivoCia")
    protected int ejecutivoCia;
    @XmlElement(name = "ClaveAmis")
    protected String claveAmis;
    @XmlElement(name = "Modelo")
    protected int modelo;
    @XmlElement(name = "BienAseguradoId")
    protected int bienAseguradoId;
    @XmlElement(name = "Estatus")
    protected String estatus;
    @XmlElement(name = "FechaCancelacion")
    protected String fechaCancelacion;
    @XmlElement(name = "Motivo")
    protected String motivo;
    @XmlElement(name = "FechaInicio")
    protected String fechaInicio;
    @XmlElement(name = "FechaFin")
    protected String fechaFin;
    @XmlElement(name = "MonedaId")
    protected int monedaId;
    @XmlElement(name = "Moneda")
    protected String moneda;
    @XmlElement(name = "AgenteId")
    protected int agenteId;
    @XmlElement(name = "Agente")
    protected String agente;
    @XmlElement(name = "PrimaNeta")
    protected String primaNeta;
    @XmlElement(name = "PrimaTotal")
    protected String primaTotal;
    @XmlElement(name = "DerechoPoliza")
    protected double derechoPoliza;
    @XmlElement(name = "IVA")
    protected double iva;
    @XmlElement(name = "Recargos")
    protected double recargos;
    @XmlElement(name = "FormaPago")
    protected String formaPago;
    @XmlElement(name = "NumTarjeta")
    protected String numTarjeta;
    protected ArrayOfString listaDocumentos;
    protected ArrayOfRecibo listaRecibos;
    protected String numeroSolicitud;
    @XmlElement(name = "ExceptionMessage")
    protected String exceptionMessage;

    /**
     * Gets the value of the idDocumento property.
     * 
     */
    public int getIdDocumento() {
        return idDocumento;
    }

    /**
     * Sets the value of the idDocumento property.
     * 
     */
    public void setIdDocumento(int value) {
        this.idDocumento = value;
    }

    /**
     * Gets the value of the documento property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocumento() {
        return documento;
    }

    /**
     * Sets the value of the documento property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocumento(String value) {
        this.documento = value;
    }

    /**
     * Gets the value of the directorioId property.
     * 
     */
    public int getDirectorioId() {
        return directorioId;
    }

    /**
     * Sets the value of the directorioId property.
     * 
     */
    public void setDirectorioId(int value) {
        this.directorioId = value;
    }

    /**
     * Gets the value of the nombre property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Sets the value of the nombre property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombre(String value) {
        this.nombre = value;
    }

    /**
     * Gets the value of the asegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAsegurado() {
        return asegurado;
    }

    /**
     * Sets the value of the asegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAsegurado(String value) {
        this.asegurado = value;
    }

    /**
     * Gets the value of the vendedorId property.
     * 
     */
    public int getVendedorId() {
        return vendedorId;
    }

    /**
     * Sets the value of the vendedorId property.
     * 
     */
    public void setVendedorId(int value) {
        this.vendedorId = value;
    }

    /**
     * Gets the value of the ejecutivoId property.
     * 
     */
    public int getEjecutivoId() {
        return ejecutivoId;
    }

    /**
     * Sets the value of the ejecutivoId property.
     * 
     */
    public void setEjecutivoId(int value) {
        this.ejecutivoId = value;
    }

    /**
     * Gets the value of the ejecutivoMail property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEjecutivoMail() {
        return ejecutivoMail;
    }

    /**
     * Sets the value of the ejecutivoMail property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEjecutivoMail(String value) {
        this.ejecutivoMail = value;
    }

    /**
     * Gets the value of the ejecutivo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEjecutivo() {
        return ejecutivo;
    }

    /**
     * Sets the value of the ejecutivo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEjecutivo(String value) {
        this.ejecutivo = value;
    }

    /**
     * Gets the value of the subRamo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubRamo() {
        return subRamo;
    }

    /**
     * Sets the value of the subRamo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubRamo(String value) {
        this.subRamo = value;
    }

    /**
     * Gets the value of the bienAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBienAsegurado() {
        return bienAsegurado;
    }

    /**
     * Sets the value of the bienAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBienAsegurado(String value) {
        this.bienAsegurado = value;
    }

    /**
     * Gets the value of the ejecutivoCia property.
     * 
     */
    public int getEjecutivoCia() {
        return ejecutivoCia;
    }

    /**
     * Sets the value of the ejecutivoCia property.
     * 
     */
    public void setEjecutivoCia(int value) {
        this.ejecutivoCia = value;
    }

    /**
     * Gets the value of the claveAmis property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClaveAmis() {
        return claveAmis;
    }

    /**
     * Sets the value of the claveAmis property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClaveAmis(String value) {
        this.claveAmis = value;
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
     * Gets the value of the bienAseguradoId property.
     * 
     */
    public int getBienAseguradoId() {
        return bienAseguradoId;
    }

    /**
     * Sets the value of the bienAseguradoId property.
     * 
     */
    public void setBienAseguradoId(int value) {
        this.bienAseguradoId = value;
    }

    /**
     * Gets the value of the estatus property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstatus() {
        return estatus;
    }

    /**
     * Sets the value of the estatus property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstatus(String value) {
        this.estatus = value;
    }

    /**
     * Gets the value of the fechaCancelacion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaCancelacion() {
        return fechaCancelacion;
    }

    /**
     * Sets the value of the fechaCancelacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaCancelacion(String value) {
        this.fechaCancelacion = value;
    }

    /**
     * Gets the value of the motivo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMotivo() {
        return motivo;
    }

    /**
     * Sets the value of the motivo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMotivo(String value) {
        this.motivo = value;
    }

    /**
     * Gets the value of the fechaInicio property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaInicio() {
        return fechaInicio;
    }

    /**
     * Sets the value of the fechaInicio property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaInicio(String value) {
        this.fechaInicio = value;
    }

    /**
     * Gets the value of the fechaFin property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaFin() {
        return fechaFin;
    }

    /**
     * Sets the value of the fechaFin property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaFin(String value) {
        this.fechaFin = value;
    }

    /**
     * Gets the value of the monedaId property.
     * 
     */
    public int getMonedaId() {
        return monedaId;
    }

    /**
     * Sets the value of the monedaId property.
     * 
     */
    public void setMonedaId(int value) {
        this.monedaId = value;
    }

    /**
     * Gets the value of the moneda property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMoneda() {
        return moneda;
    }

    /**
     * Sets the value of the moneda property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMoneda(String value) {
        this.moneda = value;
    }

    /**
     * Gets the value of the agenteId property.
     * 
     */
    public int getAgenteId() {
        return agenteId;
    }

    /**
     * Sets the value of the agenteId property.
     * 
     */
    public void setAgenteId(int value) {
        this.agenteId = value;
    }

    /**
     * Gets the value of the agente property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgente() {
        return agente;
    }

    /**
     * Sets the value of the agente property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgente(String value) {
        this.agente = value;
    }

    /**
     * Gets the value of the primaNeta property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimaNeta() {
        return primaNeta;
    }

    /**
     * Sets the value of the primaNeta property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimaNeta(String value) {
        this.primaNeta = value;
    }

    /**
     * Gets the value of the primaTotal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimaTotal() {
        return primaTotal;
    }

    /**
     * Sets the value of the primaTotal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimaTotal(String value) {
        this.primaTotal = value;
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
     * Gets the value of the formaPago property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFormaPago() {
        return formaPago;
    }

    /**
     * Sets the value of the formaPago property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFormaPago(String value) {
        this.formaPago = value;
    }

    /**
     * Gets the value of the numTarjeta property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumTarjeta() {
        return numTarjeta;
    }

    /**
     * Sets the value of the numTarjeta property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumTarjeta(String value) {
        this.numTarjeta = value;
    }

    /**
     * Gets the value of the listaDocumentos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfString }
     *     
     */
    public ArrayOfString getListaDocumentos() {
        return listaDocumentos;
    }

    /**
     * Sets the value of the listaDocumentos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfString }
     *     
     */
    public void setListaDocumentos(ArrayOfString value) {
        this.listaDocumentos = value;
    }

    /**
     * Gets the value of the listaRecibos property.
     * 
     * @return
     *     possible object is
     *     {@link ArrayOfRecibo }
     *     
     */
    public ArrayOfRecibo getListaRecibos() {
        return listaRecibos;
    }

    /**
     * Sets the value of the listaRecibos property.
     * 
     * @param value
     *     allowed object is
     *     {@link ArrayOfRecibo }
     *     
     */
    public void setListaRecibos(ArrayOfRecibo value) {
        this.listaRecibos = value;
    }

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

}
