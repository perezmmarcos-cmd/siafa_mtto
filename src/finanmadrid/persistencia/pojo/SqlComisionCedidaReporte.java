package finanmadrid.persistencia.pojo;

import java.util.Date;
/**
 * 
 * @author amarroqu
 *
 */
public class SqlComisionCedidaReporte {
	private Long idOper;
	private String numeroContrato;
	private Date fechaActivacion;
	private String estatus;
	private Double financiado;
	private Double comisionCedida;
	private Double acumulado;
	private Double pendiente;
	private Double comisionPagada;
	private Double provisionPeriodo;
	private String cartera;
	
	private Double comisionCedidaIni;
	private Double comisionesPagadasComi;
	private Double comisionPagadaDos;
	private Double baseComisionamiento;
	private Double baseComisionamientoAnt;
	private Double tasaComisionamiento;
	private Double puntos;
	

	public Double getPuntos() {
		return puntos;
	}

	public void setPuntos(Double puntos) {
		this.puntos = puntos;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Double getFinanciado() {
		return financiado;
	}

	public void setFinanciado(Double financiado) {
		this.financiado = financiado;
	}

	public Double getComisionCedida() {
		return comisionCedida;
	}

	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}

	public Double getComisionPagada() {
		return comisionPagada;
	}

	public void setComisionPagada(Double comisionPagada) {
		this.comisionPagada = comisionPagada;
	}

	public Double getAcumulado() {
		return acumulado;
	}

	public void setAcumulado(Double acumulado) {
		this.acumulado = acumulado;
	}

	public Double getPendiente() {
		return pendiente;
	}

	public void setPendiente(Double pendiente) {
		this.pendiente = pendiente;
	}

	public Double getProvisionPeriodo() {
		return provisionPeriodo;
	}

	public void setProvisionPeriodo(Double provisionPeriodo) {
		this.provisionPeriodo = provisionPeriodo;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	public Double getComisionCedidaIni() {
		return comisionCedidaIni;
	}

	public void setComisionCedidaIni(Double comisionCedidaIni) {
		this.comisionCedidaIni = comisionCedidaIni;
	}

	public Double getComisionesPagadasComi() {
		return comisionesPagadasComi;
	}

	public void setComisionesPagadasComi(Double comisionesPagadasComi) {
		this.comisionesPagadasComi = comisionesPagadasComi;
	}

	public Double getComisionPagadaDos() {
		return comisionPagadaDos;
	}

	public void setComisionPagadaDos(Double comisionPagadaDos) {
		this.comisionPagadaDos = comisionPagadaDos;
	}

	public Double getBaseComisionamiento() {
		return baseComisionamiento;
	}

	public void setBaseComisionamiento(Double baseComisionamiento) {
		this.baseComisionamiento = baseComisionamiento;
	}

	public Double getTasaComisionamiento() {
		return tasaComisionamiento;
	}

	public void setTasaComisionamiento(Double tasaComisionamiento) {
		this.tasaComisionamiento = tasaComisionamiento;
	}

	public Double getBaseComisionamientoAnt() {
		return baseComisionamientoAnt;
	}

	public void setBaseComisionamientoAnt(Double baseComisionamientoAnt) {
		this.baseComisionamientoAnt = baseComisionamientoAnt;
	}

	
}
