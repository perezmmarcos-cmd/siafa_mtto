package finanmadrid.persistencia.pojo.tarifas;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.pojo.FmatfTCatClienteEmpleado;
import finanmadrid.persistencia.pojo.seguros.FmatFtCatTipoPolizaTarifa;

/**
 * CatTarifas entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatTarifas implements java.io.Serializable {

	// Fields

	private Long cveTarifa;
	private CatTipoAutoTarifa catTipoAutoTarifa;
	private CatTipoPersonaTarifa catTipoPersonaTarifa;
	private FmatfTCatClienteEmpleado fmatfTCatClienteEmpleado;
	private String nombre;
	private Date fechaFinVigencia;
	private Date fechaInicioVigencia;
	private Long antiguedad;
	private FmatfTCatEstatusTarifa fmatfTCatEstatusTarifa;
	private FmatFtCatTipoPolizaTarifa   fmatFtCatTipoPolizaTarifa;
	
	private Set<RelDatosPerNivTarifas> relDatosPerNivTarifases = new HashSet<RelDatosPerNivTarifas>(0);
	private Set<CondicionesTarifa> condicionesTarifas = new HashSet<CondicionesTarifa>(0);
	private Set<RelTarifaCanal> relTarifaCanals = new HashSet<RelTarifaCanal>(0);
	private Set<RelTarifaUsuario> relTarifaUsuarios = new HashSet<RelTarifaUsuario>(0);
	
	// Constructors

	/** default constructor */
	public CatTarifas() {
	}
	
	public CatTarifas(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	/** minimal constructor */
	public CatTarifas(Long cveTarifa, String nombre, Date fechaFinVigencia,
			Date fechaInicioVigencia) {
		this.cveTarifa = cveTarifa;
		this.nombre = nombre;
		this.fechaFinVigencia = fechaFinVigencia;
		this.fechaInicioVigencia = fechaInicioVigencia;
	}

	
	public CatTarifas(Long cveTarifa, CatTipoAutoTarifa catTipoAutoTarifa,
			CatTipoPersonaTarifa catTipoPersonaTarifa, String nombre,
			Date fechaFinVigencia, Date fechaInicioVigencia, Long antiguedad,
			Set<RelDatosPerNivTarifas> relDatosPerNivTarifases, Set<CondicionesTarifa> condicionesTarifas,
			Set<RelTarifaCanal> relTarifaCanals, Set<RelTarifaUsuario> relTarifaUsuarios) {
		this.cveTarifa = cveTarifa;
		this.catTipoAutoTarifa = catTipoAutoTarifa;
		this.catTipoPersonaTarifa = catTipoPersonaTarifa;
		this.nombre = nombre;
		this.fechaFinVigencia = fechaFinVigencia;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.antiguedad = antiguedad;
		this.relDatosPerNivTarifases = relDatosPerNivTarifases;
		this.condicionesTarifas = condicionesTarifas;
		this.relTarifaCanals = relTarifaCanals;
		this.relTarifaUsuarios = relTarifaUsuarios;
	}

	
	
	/** full constructor */
	public CatTarifas(Long cveTarifa, CatTipoAutoTarifa catTipoAutoTarifa, CatTipoPersonaTarifa catTipoPersonaTarifa, FmatfTCatClienteEmpleado fmatfTCatClienteEmpleado, String nombre,
			Date fechaFinVigencia, Date fechaInicioVigencia, Long antiguedad, Set<RelDatosPerNivTarifas> relDatosPerNivTarifases, Set<CondicionesTarifa> condicionesTarifas,
			Set<RelTarifaCanal> relTarifaCanals, Set<RelTarifaUsuario> relTarifaUsuarios) {
		super();
		this.cveTarifa = cveTarifa;
		this.catTipoAutoTarifa = catTipoAutoTarifa;
		this.catTipoPersonaTarifa = catTipoPersonaTarifa;
		this.fmatfTCatClienteEmpleado = fmatfTCatClienteEmpleado;
		this.nombre = nombre;
		this.fechaFinVigencia = fechaFinVigencia;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.antiguedad = antiguedad;
		this.relDatosPerNivTarifases = relDatosPerNivTarifases;
		this.condicionesTarifas = condicionesTarifas;
		this.relTarifaCanals = relTarifaCanals;
		this.relTarifaUsuarios = relTarifaUsuarios;
	}

	// Property accessors
	
	public Long getCveTarifa() {
		return this.cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	public CatTipoAutoTarifa getCatTipoAutoTarifa() {
		return this.catTipoAutoTarifa;
	}

	public void setCatTipoAutoTarifa(CatTipoAutoTarifa catTipoAutoTarifa) {
		this.catTipoAutoTarifa = catTipoAutoTarifa;
	}

	public CatTipoPersonaTarifa getCatTipoPersonaTarifa() {
		return this.catTipoPersonaTarifa;
	}

	public void setCatTipoPersonaTarifa(
			CatTipoPersonaTarifa catTipoPersonaTarifa) {
		this.catTipoPersonaTarifa = catTipoPersonaTarifa;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Date getFechaFinVigencia() {
		return this.fechaFinVigencia;
	}

	public void setFechaFinVigencia(Date fechaFinVigencia) {
		this.fechaFinVigencia = fechaFinVigencia;
	}

	public Date getFechaInicioVigencia() {
		return this.fechaInicioVigencia;
	}

	public void setFechaInicioVigencia(Date fechaInicioVigencia) {
		this.fechaInicioVigencia = fechaInicioVigencia;
	}

	public Long getAntiguedad() {
		return this.antiguedad;
	}

	public void setAntiguedad(Long antiguedad) {
		this.antiguedad = antiguedad;
	}

	public Set<RelDatosPerNivTarifas> getRelDatosPerNivTarifases() {
		return this.relDatosPerNivTarifases;
	}

	public void setRelDatosPerNivTarifases(Set<RelDatosPerNivTarifas> relDatosPerNivTarifases) {
		this.relDatosPerNivTarifases = relDatosPerNivTarifases;
	}

	public Set<CondicionesTarifa> getCondicionesTarifas() {
		return this.condicionesTarifas;
	}

	public void setCondicionesTarifas(Set<CondicionesTarifa> condicionesTarifas) {
		this.condicionesTarifas = condicionesTarifas;
	}

	public Set<RelTarifaCanal> getRelTarifaCanals() {
		return this.relTarifaCanals;
	}

	public void setRelTarifaCanals(Set<RelTarifaCanal> relTarifaCanals) {
		this.relTarifaCanals = relTarifaCanals;
	}

	public Set<RelTarifaUsuario> getRelTarifaUsuarios() {
		return this.relTarifaUsuarios;
	}

	public void setRelTarifaUsuarios(Set<RelTarifaUsuario> relTarifaUsuarios) {
		this.relTarifaUsuarios = relTarifaUsuarios;
	}

	public FmatfTCatClienteEmpleado getFmatfTCatClienteEmpleado() {
		return fmatfTCatClienteEmpleado;
	}

	public void setFmatfTCatClienteEmpleado(FmatfTCatClienteEmpleado fmatfTCatClienteEmpleado) {
		this.fmatfTCatClienteEmpleado = fmatfTCatClienteEmpleado;
	}

	public FmatfTCatEstatusTarifa getFmatfTCatEstatusTarifa() {
		return fmatfTCatEstatusTarifa;
	}

	public void setFmatfTCatEstatusTarifa(FmatfTCatEstatusTarifa fmatfTCatEstatusTarifa) {
		this.fmatfTCatEstatusTarifa = fmatfTCatEstatusTarifa;
	}

	public FmatFtCatTipoPolizaTarifa getFmatFtCatTipoPolizaTarifa() {
		return fmatFtCatTipoPolizaTarifa;
	}

	public void setFmatFtCatTipoPolizaTarifa(FmatFtCatTipoPolizaTarifa fmatFtCatTipoPolizaTarifa) {
		this.fmatFtCatTipoPolizaTarifa = fmatFtCatTipoPolizaTarifa;
	}
	
}