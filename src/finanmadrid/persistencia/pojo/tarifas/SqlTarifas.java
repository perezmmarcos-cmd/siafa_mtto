/**
 * 
 */
package finanmadrid.persistencia.pojo.tarifas;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * 
 * 
 * @author AMARROQUIN
 * @since 20170914
 * 
 */

@Entity
@Immutable
@SuppressWarnings("serial")
public class SqlTarifas implements Serializable {

	private Long cveTarifa;
	private String nombre;
	private Date fechaInicioVigencia;
	private Date fechaFinVigencia;
	private Long antiguedad;
	private String tipoAutoTarifa;
	private String tipoPersonaTarifa;
	private String variante;
	private String clienteEmpleado;
	private String tasa; // CatTipoTasas
	private Long plazoInicial;
	private Long plazoFinal;
	private Double tasaBase;
	private Double sobreTasa;
	private Double enganche;
	private Double comisionPrescriptor;
	private Double comisionApertura;
	private Double comisionUDI;
	private String estatus;
	private String ramo;
	private String uso;
	private String plazo;

	private String canales;

	public SqlTarifas() {
	}

	public SqlTarifas(Long cveTarifa, String nombre, Date fechaInicioVigencia, Date fechaFinVigencia, Long antiguedad, String tipoAutoTarifa, String tipoPersonaTarifa, String clienteEmpleado,
			Long plazoInicial, Long plazoFinal, Double tasaBase, Double sobreTasa, Double enganche, Double comisionPrescriptor, Double comisionApertura, Double comisionUDI, String tasa) {
		super();
		this.cveTarifa = cveTarifa;
		this.nombre = nombre;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.fechaFinVigencia = fechaFinVigencia;
		this.antiguedad = antiguedad;
		this.tipoAutoTarifa = tipoAutoTarifa;
		this.tipoPersonaTarifa = tipoPersonaTarifa;
		this.clienteEmpleado = clienteEmpleado;
		this.tasa = tasa;
		this.plazoInicial = plazoInicial;
		this.plazoFinal = plazoFinal;
		this.tasaBase = tasaBase;
		this.sobreTasa = sobreTasa;
		this.enganche = enganche;
		this.comisionPrescriptor = comisionPrescriptor;
		this.comisionApertura = comisionApertura;
		this.comisionUDI = comisionUDI;
	}

	public SqlTarifas(Long cveTarifa, String nombre, Date fechaInicioVigencia, Date fechaFinVigencia, Long antiguedad, String tipoAutoTarifa, String tipoPersonaTarifa, String clienteEmpleado,
			Long plazoInicial, Long plazoFinal, Double tasaBase, Double sobreTasa, Double enganche, Double comisionPrescriptor, Double comisionApertura, Double comisionUDI, String tasa, String canales) {
		super();
		this.cveTarifa = cveTarifa;
		this.nombre = nombre;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.fechaFinVigencia = fechaFinVigencia;
		this.antiguedad = antiguedad;
		this.tipoAutoTarifa = tipoAutoTarifa;
		this.tipoPersonaTarifa = tipoPersonaTarifa;
		this.clienteEmpleado = clienteEmpleado;
		this.tasa = tasa;
		this.plazoInicial = plazoInicial;
		this.plazoFinal = plazoFinal;
		this.tasaBase = tasaBase;
		this.sobreTasa = sobreTasa;
		this.enganche = enganche;
		this.comisionPrescriptor = comisionPrescriptor;
		this.comisionApertura = comisionApertura;
		this.comisionUDI = comisionUDI;
		this.canales = canales;
	}

	public SqlTarifas(Long cveTarifa, String nombre, Date fechaInicioVigencia, Date fechaFinVigencia, Long antiguedad, String tipoAutoTarifa, String tipoPersonaTarifa, String clienteEmpleado,
			Long plazoInicial, Long plazoFinal, Double tasaBase, Double sobreTasa, Double enganche, Double comisionPrescriptor, Double comisionApertura, Double comisionUDI, String tasa,
			String variante, String estatus) {
		super();
		this.cveTarifa = cveTarifa;
		this.nombre = nombre;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.fechaFinVigencia = fechaFinVigencia;
		this.antiguedad = antiguedad;
		this.tipoAutoTarifa = tipoAutoTarifa;
		this.tipoPersonaTarifa = tipoPersonaTarifa;
		this.clienteEmpleado = clienteEmpleado;
		this.tasa = tasa;
		this.plazoInicial = plazoInicial;
		this.plazoFinal = plazoFinal;
		this.tasaBase = tasaBase;
		this.sobreTasa = sobreTasa;
		this.enganche = enganche;
		this.comisionPrescriptor = comisionPrescriptor;
		this.comisionApertura = comisionApertura;
		this.comisionUDI = comisionUDI;
		this.variante = variante;
		this.estatus = estatus;
	}

	@Id
	@Column(name = "cve_Tarifa")
	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	@Column(name = "nombre")
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Column(name = "fecha_Inicio_Vigencia")
	public Date getFechaInicioVigencia() {
		return fechaInicioVigencia;
	}

	public void setFechaInicioVigencia(Date fechaInicioVigencia) {
		this.fechaInicioVigencia = fechaInicioVigencia;
	}

	@Column(name = "fecha_Fin_Vigencia")
	public Date getFechaFinVigencia() {
		return fechaFinVigencia;
	}

	public void setFechaFinVigencia(Date fechaFinVigencia) {
		this.fechaFinVigencia = fechaFinVigencia;
	}

	@Column(name = "antiguedad")
	public Long getAntiguedad() {
		return antiguedad;
	}

	public void setAntiguedad(Long antiguedad) {
		this.antiguedad = antiguedad;
	}

	@Column(name = "tipo_Auto_Tarifa")
	public String getTipoAutoTarifa() {
		return tipoAutoTarifa;
	}

	public void setTipoAutoTarifa(String tipoAutoTarifa) {
		this.tipoAutoTarifa = tipoAutoTarifa;
	}

	@Column(name = "tipo_Persona_Tarifa")
	public String getTipoPersonaTarifa() {
		return tipoPersonaTarifa;
	}

	public void setTipoPersonaTarifa(String tipoPersonaTarifa) {
		this.tipoPersonaTarifa = tipoPersonaTarifa;
	}

	@Column(name = "variante")
	public String getVariante() {
		return variante;
	}

	public void setVariante(String variante) {
		this.variante = variante;
	}

	@Column(name = "cliente_Empleado")
	public String getClienteEmpleado() {
		return clienteEmpleado;
	}

	public void setClienteEmpleado(String clienteEmpleado) {
		this.clienteEmpleado = clienteEmpleado;
	}

	@Column(name = "tasa")
	public String getTasa() {
		return tasa;
	}

	public void setTasa(String tasa) {
		this.tasa = tasa;
	}

	@Column(name = "plazo_Inicial")
	public Long getPlazoInicial() {
		return plazoInicial;
	}

	public void setPlazoInicial(Long plazoInicial) {
		this.plazoInicial = plazoInicial;
	}

	@Column(name = "plazo_Final")
	public Long getPlazoFinal() {
		return plazoFinal;
	}

	public void setPlazoFinal(Long plazoFinal) {
		this.plazoFinal = plazoFinal;
	}

	@Column(name = "tasa_Base")
	public Double getTasaBase() {
		return tasaBase;
	}

	public void setTasaBase(Double tasaBase) {
		this.tasaBase = tasaBase;
	}

	@Column(name = "sobre_Tasa")
	public Double getSobreTasa() {
		return sobreTasa;
	}

	public void setSobreTasa(Double sobreTasa) {
		this.sobreTasa = sobreTasa;
	}

	@Column(name = "enganche")
	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	@Column(name = "comision_Prescriptor")
	public Double getComisionPrescriptor() {
		return comisionPrescriptor;
	}

	public void setComisionPrescriptor(Double comisionPrescriptor) {
		this.comisionPrescriptor = comisionPrescriptor;
	}

	@Column(name = "comision_Apertura")
	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	@Column(name = "comision_UDI")
	public Double getComisionUDI() {
		return comisionUDI;
	}

	public void setComisionUDI(Double comisionUDI) {
		this.comisionUDI = comisionUDI;
	}

	@Column(name = "estatus")
	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	@Column(name = "ramo")
	public String getRamo() {
		return ramo;
	}

	public void setRamo(String ramo) {
		this.ramo = ramo;
	}

	@Column(name = "uso")
	public String getUso() {
		return uso;
	}

	public void setUso(String uso) {
		this.uso = uso;
	}

	@Column(name = "canales")
	public String getCanales() {
		return canales;
	}

	public void setCanales(String canales) {
		this.canales = canales;
	}

	@Column(name = "plazo")
	public String getPlazo() {
		return plazo;
	}

	public void setPlazo(String plazo) {
		this.plazo = plazo;
	}
	
	
	
	
	

}
