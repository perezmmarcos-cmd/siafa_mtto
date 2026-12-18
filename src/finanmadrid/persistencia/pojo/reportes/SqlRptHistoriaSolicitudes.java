package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("serial")
public class SqlRptHistoriaSolicitudes implements Serializable {

	private Long idPeriodo;
	private String mes;
	private Long noSolicitudesIngresadas;
	
	private Long vigentes;
	private Long liquidados;
	private Long rechazados;
	private Long cancelados;
	private Long anulados;
	
	private Long reconsiderar;
	private Long condicionada;
	private Long ingresada;
	private Long parcial;
	private Long aprobado;
	private Long impreso;

	public SqlRptHistoriaSolicitudes() {
		super();
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getMes() {
		return mes;
	}

	public void setMes(String mes) {
		this.mes = mes;
	}

	public Long getNoSolicitudesIngresadas() {
		return noSolicitudesIngresadas;
	}

	public void setNoSolicitudesIngresadas(Long noSolicitudesIngresadas) {
		this.noSolicitudesIngresadas = noSolicitudesIngresadas;
	}

	public Long getVigentes() {
		return vigentes;
	}

	public void setVigentes(Long vigentes) {
		this.vigentes = vigentes;
	}

	public Long getLiquidados() {
		return liquidados;
	}

	public void setLiquidados(Long liquidados) {
		this.liquidados = liquidados;
	}

	public Long getRechazados() {
		return rechazados;
	}

	public void setRechazados(Long rechazados) {
		this.rechazados = rechazados;
	}

	public Long getCancelados() {
		return cancelados;
	}

	public void setCancelados(Long cancelados) {
		this.cancelados = cancelados;
	}

	public Long getAnulados() {
		return anulados;
	}

	public void setAnulados(Long anulados) {
		this.anulados = anulados;
	}

	public Long getReconsiderar() {
		return reconsiderar;
	}

	public void setReconsiderar(Long reconsiderar) {
		this.reconsiderar = reconsiderar;
	}

	public Long getCondicionada() {
		return condicionada;
	}

	public void setCondicionada(Long condicionada) {
		this.condicionada = condicionada;
	}

	public Long getIngresada() {
		return ingresada;
	}

	public void setIngresada(Long ingresada) {
		this.ingresada = ingresada;
	}

	public Long getParcial() {
		return parcial;
	}

	public void setParcial(Long parcial) {
		this.parcial = parcial;
	}

	public Long getAprobado() {
		return aprobado;
	}

	public void setAprobado(Long aprobado) {
		this.aprobado = aprobado;
	}

	public Long getImpreso() {
		return impreso;
	}

	public void setImpreso(Long impreso) {
		this.impreso = impreso;
	}

}
