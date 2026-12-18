package finanmadrid.forms.catalogos.tarifas;

import java.util.Date;

import finanmadrid.forms.catalogos.CatalogosSiafaForm;

/**
 * 
 * @author AMARROQUIN
 * @since 20170922
 * 
 */
@SuppressWarnings("serial")
public class TarifaForm extends CatalogosSiafaForm {

	private Long cveTarifa;
	private Long idCondicion;
	private String nombre;
	private Date fechaInicioVigencia;
	private Date fechaFinVigencia;
	private Long antiguedad;
	private Long idEstatusTarifa;
	private String estatusTarifa;
	
	private String tipoAutoTarifa;
	private String tipoPersonaTarifa;
	private String clienteEmpleado;
	private String tipoPlan;
	
	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	public Long getIdCondicion() {
		return idCondicion;
	}

	public void setIdCondicion(Long idCondicion) {
		this.idCondicion = idCondicion;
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

	public void setFechaInicioVigencia(Date fechaInicioVigencia) {
		this.fechaInicioVigencia = fechaInicioVigencia;
	}

	public Date getFechaFinVigencia() {
		return fechaFinVigencia;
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

	public String getTipoAutoTarifa() {
		return tipoAutoTarifa;
	}

	public void setTipoAutoTarifa(String tipoAutoTarifa) {
		this.tipoAutoTarifa = tipoAutoTarifa;
	}

	public String getTipoPersonaTarifa() {
		return tipoPersonaTarifa;
	}

	public void setTipoPersonaTarifa(String tipoPersonaTarifa) {
		this.tipoPersonaTarifa = tipoPersonaTarifa;
	}

	public String getClienteEmpleado() {
		return clienteEmpleado;
	}

	public void setClienteEmpleado(String clienteEmpleado) {
		this.clienteEmpleado = clienteEmpleado;
	}

	public String getTipoPlan() {
		return tipoPlan;
	}

	public void setTipoPlan(String tipoPlan) {
		this.tipoPlan = tipoPlan;
	}

	public Long getIdEstatusTarifa() {
		return idEstatusTarifa;
	}

	public void setIdEstatusTarifa(Long idEstatusTarifa) {
		this.idEstatusTarifa = idEstatusTarifa;
	}

	public String getEstatusTarifa() {
		return estatusTarifa;
	}

	public void setEstatusTarifa(String estatusTarifa) {
		this.estatusTarifa = estatusTarifa;
	}
	
}
