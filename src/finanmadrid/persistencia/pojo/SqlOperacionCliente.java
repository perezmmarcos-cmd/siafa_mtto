package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * 
 * @author AMARROQUIN
 *
 */
@Entity
@Immutable
public class SqlOperacionCliente implements Serializable {

	private static final long serialVersionUID = 6148859549148630277L;

	private Long  idOper;
	private String numeroContrato;
	private String referencia;
	private Date fechaFirma;
	private Date fechaActivacion;
	private String cveStatus;
	private String estatus;
	private Double montoFinanciado;
	private String propietario;
	private String tipoCartera;
	private String exentoIVA;
	
	private Long  idCliente;
	private Long  tipoPersona;
	private String nombre;
	private String paterno;
	private String materno;
	private String rfc;
	
	private String domicilio;
	private String telefonos;
	private String correo;
	private String etapaActual;
	
	private String clabeStp;
	private String contratoLD;
		
	public SqlOperacionCliente() {
		super();
	}
	
	public SqlOperacionCliente(Long idOper) {
		super();
		this.idOper = idOper;
	}

	public SqlOperacionCliente(Long idOper, String numeroContrato, Date fechaActivacion, String cveStatus, String estatus, Double montoFinanciado, Long idCliente, Long tipoPersona, String nombre,
			String paterno, String materno) {
		super();
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.fechaActivacion = fechaActivacion;
		this.cveStatus = cveStatus;
		this.estatus = estatus;
		this.montoFinanciado = montoFinanciado;
		this.idCliente = idCliente;
		this.tipoPersona = tipoPersona;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
	}

	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="numero_contrato")
	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	@Column(name="referencia")
	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	@Column(name="fecha_firma")
	public Date getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	@Column(name="fecha_activacion")
	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	
	@Column(name="cve_status")
	public String getCveStatus() {
		return cveStatus;
	}

	public void setCveStatus(String cveStatus) {
		this.cveStatus = cveStatus;
	}

	@Column(name="estatus")
	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	@Column(name="monto_financiado")
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}

	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

	@Column(name="propietario")
	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	@Column(name="tipo_cartera")
	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	
	@Column(name="exento_iva")
	public String getExentoIVA() {
		return exentoIVA;
	}

	public void setExentoIVA(String exentoIVA) {
		this.exentoIVA = exentoIVA;
	}

	@Column(name="id_cliente")
	public Long getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Long idCliente) {
		this.idCliente = idCliente;
	}

	@Column(name="tipo_persona")
	public Long getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	@Column(name="nombre")
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Column(name="paterno")
	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	@Column(name="materno")
	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	@Column(name="rfc")
	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	@Column(name="domicilio")
	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	@Column(name="telefonos")
	public String getTelefonos() {
		return telefonos;
	}

	public void setTelefonos(String telefonos) {
		this.telefonos = telefonos;
	}

	@Column(name="correo")
	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	@Column(name="etapa_actual")
	public String getEtapaActual() {
		return etapaActual;
	}

	public void setEtapaActual(String etapaActual) {
		this.etapaActual = etapaActual;
	}

	@Column(name="clabe_STP")
	public String getClabeStp() {
		return clabeStp;
	}

	public void setClabeStp(String clabeStp) {
		this.clabeStp = clabeStp;
	}
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getContratoLD() {
		return contratoLD;
	}

	public void setContratoLD(String contratoLD) {
		this.contratoLD = contratoLD;
	}
	
	
	
}
