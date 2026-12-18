package finanmadrid.persistencia.pojo.tarifas;

import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;

/**
 * VwTarifas entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwTarifas implements java.io.Serializable {
	
	private Long cveTarifa;
	private Long idVariante;
	private String nombre;
	private Date fechaInicioVigencia;
	private Date fechaFinVigencia;
	private Long antiguedad;
	private Long idTipoAutoTarifa;
	private String descTipoAutoTarifa;
	private Long idTipoPersonaTarifa;
	private String descTipoPersonaTarifa;	
	private String descVariante;
	private Long idClienteEmpleado;
	private String descClienteEmpleado;
	private Long idEstatusTarifa;
	private String descEstatusTarifa;
	private Double tasaBase;
	private Long numCotizaciones;

	public VwTarifas() {
		super();
	}

	public VwTarifas(Long cveTarifa, Long idVariante, String nombre,
			Date fechaInicioVigencia, Date fechaFinVigencia, Long antiguedad,
			Long idTipoAutoTarifa, String descTipoAutoTarifa,
			Long idTipoPersonaTarifa, String descTipoPersonaTarifa,
			String descVariante, Long idClienteEmpleado) {
		super();
		this.cveTarifa = cveTarifa;
		this.idVariante = idVariante;
		this.nombre = nombre;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.fechaFinVigencia = fechaFinVigencia;
		this.antiguedad = antiguedad;
		this.idTipoAutoTarifa = idTipoAutoTarifa;
		this.descTipoAutoTarifa = descTipoAutoTarifa;
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
		this.descTipoPersonaTarifa = descTipoPersonaTarifa;
		this.descVariante = descVariante;
		this.idClienteEmpleado =idClienteEmpleado ;  
	}

	public Long getCveTarifa() {
		return cveTarifa;
	}
	
	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	public Long getIdVariante() {
		return idVariante;
	}

	public void setIdVariante(Long idVariante) {
		this.idVariante = idVariante;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Date getFechaInicioVigencia() {
		return fechaInicioVigencia;
	}
	
	public String getFechaInicioVigenciaF() {
		return Parser.shDate(fechaInicioVigencia);
	}

	public void setFechaInicioVigencia(Date fechaInicioVigencia) {
		this.fechaInicioVigencia = fechaInicioVigencia;
	}

	public Date getFechaFinVigencia() {
		return fechaFinVigencia;
	}
	
	public String getFechaFinVigenciaF() {
		return Parser.shDate(fechaFinVigencia);
	}

	public void setFechaFinVigencia(Date fechaFinVigencia) {
		this.fechaFinVigencia = fechaFinVigencia;
	}

	public Long getAntiguedad() {
		return antiguedad;
	}

	public void setAntiguedad(Long antiguedad) {
		this.antiguedad = antiguedad;
	}

	public Long getIdTipoAutoTarifa() {
		return idTipoAutoTarifa;
	}

	public void setIdTipoAutoTarifa(Long idTipoAutoTarifa) {
		this.idTipoAutoTarifa = idTipoAutoTarifa;
	}

	public String getDescTipoAutoTarifa() {
		return descTipoAutoTarifa;
	}

	public void setDescTipoAutoTarifa(String descTipoAutoTarifa) {
		this.descTipoAutoTarifa = descTipoAutoTarifa;
	}

	public Long getIdTipoPersonaTarifa() {
		return idTipoPersonaTarifa;
	}

	public void setIdTipoPersonaTarifa(Long idTipoPersonaTarifa) {
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
	}

	public String getDescTipoPersonaTarifa() {
		return descTipoPersonaTarifa;
	}

	public void setDescTipoPersonaTarifa(String descTipoPersonaTarifa) {
		this.descTipoPersonaTarifa = descTipoPersonaTarifa;
	}

	public String getDescVariante() {
		return descVariante;
	}

	public void setDescVariante(String descVariante) {
		this.descVariante = descVariante;
	}

	public Long getIdClienteEmpleado() {
		return idClienteEmpleado;
	}

	public void setIdClienteEmpleado(Long idClienteEmpleado) {
		this.idClienteEmpleado = idClienteEmpleado;
	}

	public String getDescClienteEmpleado() {
		return descClienteEmpleado;
	}

	public void setDescClienteEmpleado(String descClienteEmpleado) {
		this.descClienteEmpleado = descClienteEmpleado;
	}

	public Long getIdEstatusTarifa() {
		return idEstatusTarifa;
	}

	public void setIdEstatusTarifa(Long idEstatusTarifa) {
		this.idEstatusTarifa = idEstatusTarifa;
	}

	public String getDescEstatusTarifa() {
		return descEstatusTarifa;
	}

	public void setDescEstatusTarifa(String descEstatusTarifa) {
		this.descEstatusTarifa = descEstatusTarifa;
	}

	public Double getTasaBase() {
		return tasaBase;
	}

	public void setTasaBase(Double tasaBase) {
		this.tasaBase = tasaBase;
	}

	public Long getNumCotizaciones() {
		return numCotizaciones;
	}

	public void setNumCotizaciones(Long numCotizaciones) {
		this.numCotizaciones = numCotizaciones;
	}

}