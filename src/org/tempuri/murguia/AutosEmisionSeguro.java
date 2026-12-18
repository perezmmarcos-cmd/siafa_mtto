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
 *         &lt;element name="usuario" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="clave" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cotizacionID" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="paterno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="materno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="primerNombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="segundoNombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RFC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Homoclave" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoDireccion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="estado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="cp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="poblacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="colonia" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="calle" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="noExt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="noInt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="telefono" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="genero" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="celular" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="eMail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroMotor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroSerie" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="placas" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="numeroSolicitud" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoPersona" type="{http://tempuri.org/}TipoPersona"/>
 *         &lt;element name="fechaNacimiento" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="curp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nacionalidad" type="{http://tempuri.org/}Nacionalidad"/>
 *         &lt;element name="PaisNacimiento" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="profesion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="giro" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="ocupacion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="segundoeMail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RegimenFiscal" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="RegimenCapital" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="TipoIdentificacion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="NumeroIdentificacion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TipoDomicilioExtrangero" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="DomicilioExtranjero" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrabajoGobiernoAsegurado" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="DescripcionCargoGobiernoAsegurado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ActoObjetoSocial" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="apoderadoLegal" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="apoderadoLegalRFC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="nacionalidadAdministrador" type="{http://tempuri.org/}Nacionalidad"/>
 *         &lt;element name="PaisNacimientoAdministrador" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="fechaNacimientoApoderado" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoResidencia" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="folioMercantil" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RazonSocialCorta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="UsoCFDI" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "usuario",
    "clave",
    "cotizacionID",
    "paterno",
    "materno",
    "primerNombre",
    "segundoNombre",
    "rfc",
    "homoclave",
    "tipoDireccion",
    "estado",
    "cp",
    "poblacion",
    "colonia",
    "calle",
    "noExt",
    "noInt",
    "telefono",
    "genero",
    "celular",
    "eMail",
    "numeroMotor",
    "numeroSerie",
    "placas",
    "numeroSolicitud",
    "tipoPersona",
    "fechaNacimiento",
    "curp",
    "nacionalidad",
    "paisNacimiento",
    "profesion",
    "giro",
    "ocupacion",
    "segundoeMail",
    "regimenFiscal",
    "regimenCapital",
    "tipoIdentificacion",
    "numeroIdentificacion",
    "tipoDomicilioExtrangero",
    "domicilioExtranjero",
    "trabajoGobiernoAsegurado",
    "descripcionCargoGobiernoAsegurado",
    "actoObjetoSocial",
    "apoderadoLegal",
    "apoderadoLegalRFC",
    "nacionalidadAdministrador",
    "paisNacimientoAdministrador",
    "fechaNacimientoApoderado",
    "tipoResidencia",
    "folioMercantil",
    "razonSocialCorta",
    "usoCFDI"
})
@XmlRootElement(name = "AutosEmisionSeguro")
public class AutosEmisionSeguro {

    protected String usuario;
    protected String clave;
    protected int cotizacionID;
    protected String paterno;
    protected String materno;
    protected String primerNombre;
    protected String segundoNombre;
    @XmlElement(name = "RFC")
    protected String rfc;
    @XmlElement(name = "Homoclave")
    protected String homoclave;
    protected String tipoDireccion;
    protected String estado;
    protected String cp;
    protected String poblacion;
    protected String colonia;
    protected String calle;
    protected String noExt;
    protected String noInt;
    protected String telefono;
    protected String genero;
    protected String celular;
    protected String eMail;
    protected String numeroMotor;
    protected String numeroSerie;
    protected String placas;
    protected String numeroSolicitud;
    @XmlElement(required = true)
    protected TipoPersona tipoPersona;
    protected String fechaNacimiento;
    protected String curp;
    @XmlElement(required = true)
    protected Nacionalidad nacionalidad;
    @XmlElement(name = "PaisNacimiento")
    protected int paisNacimiento;
    protected int profesion;
    protected int giro;
    protected int ocupacion;
    protected String segundoeMail;
    @XmlElement(name = "RegimenFiscal")
    protected int regimenFiscal;
    @XmlElement(name = "RegimenCapital")
    protected int regimenCapital;
    @XmlElement(name = "TipoIdentificacion")
    protected int tipoIdentificacion;
    @XmlElement(name = "NumeroIdentificacion")
    protected String numeroIdentificacion;
    @XmlElement(name = "TipoDomicilioExtrangero")
    protected int tipoDomicilioExtrangero;
    @XmlElement(name = "DomicilioExtranjero")
    protected String domicilioExtranjero;
    @XmlElement(name = "TrabajoGobiernoAsegurado")
    protected boolean trabajoGobiernoAsegurado;
    @XmlElement(name = "DescripcionCargoGobiernoAsegurado")
    protected String descripcionCargoGobiernoAsegurado;
    @XmlElement(name = "ActoObjetoSocial")
    protected String actoObjetoSocial;
    protected String apoderadoLegal;
    protected String apoderadoLegalRFC;
    @XmlElement(required = true)
    protected Nacionalidad nacionalidadAdministrador;
    @XmlElement(name = "PaisNacimientoAdministrador")
    protected int paisNacimientoAdministrador;
    protected String fechaNacimientoApoderado;
    protected int tipoResidencia;
    protected String folioMercantil;
    @XmlElement(name = "RazonSocialCorta")
    protected String razonSocialCorta;
    @XmlElement(name = "UsoCFDI")
    protected int usoCFDI;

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
     * Gets the value of the paterno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaterno() {
        return paterno;
    }

    /**
     * Sets the value of the paterno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaterno(String value) {
        this.paterno = value;
    }

    /**
     * Gets the value of the materno property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMaterno() {
        return materno;
    }

    /**
     * Sets the value of the materno property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMaterno(String value) {
        this.materno = value;
    }

    /**
     * Gets the value of the primerNombre property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimerNombre() {
        return primerNombre;
    }

    /**
     * Sets the value of the primerNombre property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimerNombre(String value) {
        this.primerNombre = value;
    }

    /**
     * Gets the value of the segundoNombre property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSegundoNombre() {
        return segundoNombre;
    }

    /**
     * Sets the value of the segundoNombre property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSegundoNombre(String value) {
        this.segundoNombre = value;
    }

    /**
     * Gets the value of the rfc property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRFC() {
        return rfc;
    }

    /**
     * Sets the value of the rfc property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRFC(String value) {
        this.rfc = value;
    }

    /**
     * Gets the value of the homoclave property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHomoclave() {
        return homoclave;
    }

    /**
     * Sets the value of the homoclave property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHomoclave(String value) {
        this.homoclave = value;
    }

    /**
     * Gets the value of the tipoDireccion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoDireccion() {
        return tipoDireccion;
    }

    /**
     * Sets the value of the tipoDireccion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoDireccion(String value) {
        this.tipoDireccion = value;
    }

    /**
     * Gets the value of the estado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Sets the value of the estado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEstado(String value) {
        this.estado = value;
    }

    /**
     * Gets the value of the cp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCp() {
        return cp;
    }

    /**
     * Sets the value of the cp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCp(String value) {
        this.cp = value;
    }

    /**
     * Gets the value of the poblacion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPoblacion() {
        return poblacion;
    }

    /**
     * Sets the value of the poblacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPoblacion(String value) {
        this.poblacion = value;
    }

    /**
     * Gets the value of the colonia property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getColonia() {
        return colonia;
    }

    /**
     * Sets the value of the colonia property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setColonia(String value) {
        this.colonia = value;
    }

    /**
     * Gets the value of the calle property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCalle() {
        return calle;
    }

    /**
     * Sets the value of the calle property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCalle(String value) {
        this.calle = value;
    }

    /**
     * Gets the value of the noExt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNoExt() {
        return noExt;
    }

    /**
     * Sets the value of the noExt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNoExt(String value) {
        this.noExt = value;
    }

    /**
     * Gets the value of the noInt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNoInt() {
        return noInt;
    }

    /**
     * Sets the value of the noInt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNoInt(String value) {
        this.noInt = value;
    }

    /**
     * Gets the value of the telefono property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Sets the value of the telefono property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTelefono(String value) {
        this.telefono = value;
    }

    /**
     * Gets the value of the genero property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGenero() {
        return genero;
    }

    /**
     * Sets the value of the genero property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGenero(String value) {
        this.genero = value;
    }

    /**
     * Gets the value of the celular property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCelular() {
        return celular;
    }

    /**
     * Sets the value of the celular property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCelular(String value) {
        this.celular = value;
    }

    /**
     * Gets the value of the eMail property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEMail() {
        return eMail;
    }

    /**
     * Sets the value of the eMail property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEMail(String value) {
        this.eMail = value;
    }

    /**
     * Gets the value of the numeroMotor property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroMotor() {
        return numeroMotor;
    }

    /**
     * Sets the value of the numeroMotor property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroMotor(String value) {
        this.numeroMotor = value;
    }

    /**
     * Gets the value of the numeroSerie property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroSerie() {
        return numeroSerie;
    }

    /**
     * Sets the value of the numeroSerie property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroSerie(String value) {
        this.numeroSerie = value;
    }

    /**
     * Gets the value of the placas property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlacas() {
        return placas;
    }

    /**
     * Sets the value of the placas property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlacas(String value) {
        this.placas = value;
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
     * Gets the value of the tipoPersona property.
     * 
     * @return
     *     possible object is
     *     {@link TipoPersona }
     *     
     */
    public TipoPersona getTipoPersona() {
        return tipoPersona;
    }

    /**
     * Sets the value of the tipoPersona property.
     * 
     * @param value
     *     allowed object is
     *     {@link TipoPersona }
     *     
     */
    public void setTipoPersona(TipoPersona value) {
        this.tipoPersona = value;
    }

    /**
     * Gets the value of the fechaNacimiento property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Sets the value of the fechaNacimiento property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaNacimiento(String value) {
        this.fechaNacimiento = value;
    }

    /**
     * Gets the value of the curp property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurp() {
        return curp;
    }

    /**
     * Sets the value of the curp property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurp(String value) {
        this.curp = value;
    }

    /**
     * Gets the value of the nacionalidad property.
     * 
     * @return
     *     possible object is
     *     {@link Nacionalidad }
     *     
     */
    public Nacionalidad getNacionalidad() {
        return nacionalidad;
    }

    /**
     * Sets the value of the nacionalidad property.
     * 
     * @param value
     *     allowed object is
     *     {@link Nacionalidad }
     *     
     */
    public void setNacionalidad(Nacionalidad value) {
        this.nacionalidad = value;
    }

    /**
     * Gets the value of the paisNacimiento property.
     * 
     */
    public int getPaisNacimiento() {
        return paisNacimiento;
    }

    /**
     * Sets the value of the paisNacimiento property.
     * 
     */
    public void setPaisNacimiento(int value) {
        this.paisNacimiento = value;
    }

    /**
     * Gets the value of the profesion property.
     * 
     */
    public int getProfesion() {
        return profesion;
    }

    /**
     * Sets the value of the profesion property.
     * 
     */
    public void setProfesion(int value) {
        this.profesion = value;
    }

    /**
     * Gets the value of the giro property.
     * 
     */
    public int getGiro() {
        return giro;
    }

    /**
     * Sets the value of the giro property.
     * 
     */
    public void setGiro(int value) {
        this.giro = value;
    }

    /**
     * Gets the value of the ocupacion property.
     * 
     */
    public int getOcupacion() {
        return ocupacion;
    }

    /**
     * Sets the value of the ocupacion property.
     * 
     */
    public void setOcupacion(int value) {
        this.ocupacion = value;
    }

    /**
     * Gets the value of the segundoeMail property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSegundoeMail() {
        return segundoeMail;
    }

    /**
     * Sets the value of the segundoeMail property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSegundoeMail(String value) {
        this.segundoeMail = value;
    }

    /**
     * Gets the value of the regimenFiscal property.
     * 
     */
    public int getRegimenFiscal() {
        return regimenFiscal;
    }

    /**
     * Sets the value of the regimenFiscal property.
     * 
     */
    public void setRegimenFiscal(int value) {
        this.regimenFiscal = value;
    }

    /**
     * Gets the value of the regimenCapital property.
     * 
     */
    public int getRegimenCapital() {
        return regimenCapital;
    }

    /**
     * Sets the value of the regimenCapital property.
     * 
     */
    public void setRegimenCapital(int value) {
        this.regimenCapital = value;
    }

    /**
     * Gets the value of the tipoIdentificacion property.
     * 
     */
    public int getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    /**
     * Sets the value of the tipoIdentificacion property.
     * 
     */
    public void setTipoIdentificacion(int value) {
        this.tipoIdentificacion = value;
    }

    /**
     * Gets the value of the numeroIdentificacion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    /**
     * Sets the value of the numeroIdentificacion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroIdentificacion(String value) {
        this.numeroIdentificacion = value;
    }

    /**
     * Gets the value of the tipoDomicilioExtrangero property.
     * 
     */
    public int getTipoDomicilioExtrangero() {
        return tipoDomicilioExtrangero;
    }

    /**
     * Sets the value of the tipoDomicilioExtrangero property.
     * 
     */
    public void setTipoDomicilioExtrangero(int value) {
        this.tipoDomicilioExtrangero = value;
    }

    /**
     * Gets the value of the domicilioExtranjero property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDomicilioExtranjero() {
        return domicilioExtranjero;
    }

    /**
     * Sets the value of the domicilioExtranjero property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDomicilioExtranjero(String value) {
        this.domicilioExtranjero = value;
    }

    /**
     * Gets the value of the trabajoGobiernoAsegurado property.
     * 
     */
    public boolean isTrabajoGobiernoAsegurado() {
        return trabajoGobiernoAsegurado;
    }

    /**
     * Sets the value of the trabajoGobiernoAsegurado property.
     * 
     */
    public void setTrabajoGobiernoAsegurado(boolean value) {
        this.trabajoGobiernoAsegurado = value;
    }

    /**
     * Gets the value of the descripcionCargoGobiernoAsegurado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionCargoGobiernoAsegurado() {
        return descripcionCargoGobiernoAsegurado;
    }

    /**
     * Sets the value of the descripcionCargoGobiernoAsegurado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcionCargoGobiernoAsegurado(String value) {
        this.descripcionCargoGobiernoAsegurado = value;
    }

    /**
     * Gets the value of the actoObjetoSocial property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActoObjetoSocial() {
        return actoObjetoSocial;
    }

    /**
     * Sets the value of the actoObjetoSocial property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActoObjetoSocial(String value) {
        this.actoObjetoSocial = value;
    }

    /**
     * Gets the value of the apoderadoLegal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getApoderadoLegal() {
        return apoderadoLegal;
    }

    /**
     * Sets the value of the apoderadoLegal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setApoderadoLegal(String value) {
        this.apoderadoLegal = value;
    }

    /**
     * Gets the value of the apoderadoLegalRFC property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getApoderadoLegalRFC() {
        return apoderadoLegalRFC;
    }

    /**
     * Sets the value of the apoderadoLegalRFC property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setApoderadoLegalRFC(String value) {
        this.apoderadoLegalRFC = value;
    }

    /**
     * Gets the value of the nacionalidadAdministrador property.
     * 
     * @return
     *     possible object is
     *     {@link Nacionalidad }
     *     
     */
    public Nacionalidad getNacionalidadAdministrador() {
        return nacionalidadAdministrador;
    }

    /**
     * Sets the value of the nacionalidadAdministrador property.
     * 
     * @param value
     *     allowed object is
     *     {@link Nacionalidad }
     *     
     */
    public void setNacionalidadAdministrador(Nacionalidad value) {
        this.nacionalidadAdministrador = value;
    }

    /**
     * Gets the value of the paisNacimientoAdministrador property.
     * 
     */
    public int getPaisNacimientoAdministrador() {
        return paisNacimientoAdministrador;
    }

    /**
     * Sets the value of the paisNacimientoAdministrador property.
     * 
     */
    public void setPaisNacimientoAdministrador(int value) {
        this.paisNacimientoAdministrador = value;
    }

    /**
     * Gets the value of the fechaNacimientoApoderado property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaNacimientoApoderado() {
        return fechaNacimientoApoderado;
    }

    /**
     * Sets the value of the fechaNacimientoApoderado property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaNacimientoApoderado(String value) {
        this.fechaNacimientoApoderado = value;
    }

    /**
     * Gets the value of the tipoResidencia property.
     * 
     */
    public int getTipoResidencia() {
        return tipoResidencia;
    }

    /**
     * Sets the value of the tipoResidencia property.
     * 
     */
    public void setTipoResidencia(int value) {
        this.tipoResidencia = value;
    }

    /**
     * Gets the value of the folioMercantil property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFolioMercantil() {
        return folioMercantil;
    }

    /**
     * Sets the value of the folioMercantil property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFolioMercantil(String value) {
        this.folioMercantil = value;
    }

    /**
     * Gets the value of the razonSocialCorta property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRazonSocialCorta() {
        return razonSocialCorta;
    }

    /**
     * Sets the value of the razonSocialCorta property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRazonSocialCorta(String value) {
        this.razonSocialCorta = value;
    }

    /**
     * Gets the value of the usoCFDI property.
     * 
     */
    public int getUsoCFDI() {
        return usoCFDI;
    }

    /**
     * Sets the value of the usoCFDI property.
     * 
     */
    public void setUsoCFDI(int value) {
        this.usoCFDI = value;
    }

}
