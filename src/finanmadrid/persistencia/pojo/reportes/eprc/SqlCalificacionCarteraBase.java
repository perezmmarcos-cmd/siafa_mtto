package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlCalificacionCarteraBase implements Serializable {

	private	Long	idOper;
	private	Date	fechaReg;
	private	Date	fechaVto;
	private	String	contrato;
	private	String	nombreCliente;
	private	Double	saldoCapitalCierre;
	private	Double	interesesDevengadosCierre;
	private	Double	reserva;
	private	Double	importeFinanciado;
	private	Double	tasaAnual;
	private	Double	mensualidad;
	private	String	actividad;
	private	String	cveCiudad;
	private	String	localidad;
	private	String	codigoPostal;
	private	String	ciudad;
	private	String	estado;
	private String  claveBanxico;
	
	public SqlCalificacionCarteraBase() {
		super();
	}

	public SqlCalificacionCarteraBase(Long idOper, Date fechaReg,
			Date fechaVto, String contrato, String nombreCliente,
			Double saldoCapitalCierre, Double interesesDevengadosCierre,
			Double reserva, Double importeFinanciado, Double tasaAnual,
			Double mensualidad, String actividad, String cveCiudad,
			String localidad, String codigoPostal, String ciudad, String estado,String claveBanxico) {
		super();
		this.idOper = idOper;
		this.fechaReg = fechaReg;
		this.fechaVto = fechaVto;
		this.contrato = contrato;
		this.nombreCliente = nombreCliente;
		this.saldoCapitalCierre = saldoCapitalCierre;
		this.interesesDevengadosCierre = interesesDevengadosCierre;
		this.reserva = reserva;
		this.importeFinanciado = importeFinanciado;
		this.tasaAnual = tasaAnual;
		this.mensualidad = mensualidad;
		this.actividad = actividad;
		this.cveCiudad = cveCiudad;
		this.localidad = localidad;
		this.codigoPostal = codigoPostal;
		this.ciudad = ciudad;
		this.estado = estado;
		this.claveBanxico = claveBanxico;
	}

	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	@Column(name="FECHA_REGISTRO")
	public Date getFechaReg() {
		return fechaReg;
	}

	public void setFechaReg(Date fechaReg) {
		this.fechaReg = fechaReg;
	}

	@Column(name="FECHA_VENCIMIENTO")
	public Date getFechaVto() {
		return fechaVto;
	}

	public void setFechaVto(Date fechaVto) {
		this.fechaVto = fechaVto;
	}

	@Column(name="NUMERO_CONTRATO")
	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	@Column(name="NOMBRE_CLIENTE")
	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	@Column(name="CAPITAL")
	public Double getSaldoCapitalCierre() {
		return saldoCapitalCierre;
	}

	public void setSaldoCapitalCierre(Double saldoCapitalCierre) {
		this.saldoCapitalCierre = saldoCapitalCierre;
	}

	@Column(name="INTERES")
	public Double getInteresesDevengadosCierre() {
		return interesesDevengadosCierre;
	}

	public void setInteresesDevengadosCierre(Double interesesDevengadosCierre) {
		this.interesesDevengadosCierre = interesesDevengadosCierre;
	}

	@Column(name="RESERVA")
	public Double getReserva() {
		return reserva;
	}

	public void setReserva(Double reserva) {
		this.reserva = reserva;
	}

	@Column(name="IMPORTE_FINANCIADO")
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	@Column(name="TASA_ANUAL")
	public Double getTasaAnual() {
		return tasaAnual;
	}

	public void setTasaAnual(Double tasaAnual) {
		this.tasaAnual = tasaAnual;
	}

	@Column(name="MENSUALIDAD")
	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	@Column(name="ACTIVIDAD")
	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	@Column(name="CVE_CIUDAD")
	public String getCveCiudad() {
		return cveCiudad;
	}

	public void setCveCiudad(String cveCiudad) {
		this.cveCiudad = cveCiudad;
	}

	@Column(name="LOCALIDAD")
	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	@Column(name="CODIGO_POSTAL")
	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	@Column(name="CIUDAD")
	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	@Column(name="ESTADO")
	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	@Column(name="CLAVE_BANXICO")
	public String getClaveBanxico() {
		return claveBanxico;
	}

	public void setClaveBanxico(String claveBanxico) {
		this.claveBanxico = claveBanxico;
	}

}
