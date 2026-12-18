package finanmadrid.persistencia.pojo;

/**
 * 
 * @author amarroqu
 *
 */
public class SqlComisionCedidaCuentasContables {
	private Long idOper;
	private String numeroContrato;
	private Double comisionCedida;
	private Double acumulado;
	private Double pendiente;
	private Double comisionPagada;
	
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

}
