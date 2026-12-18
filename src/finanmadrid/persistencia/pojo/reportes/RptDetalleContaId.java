package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class RptDetalleContaId  implements Serializable{
	private String	contrato;
	private Integer numeroRecibo;
	private Long 	idPeriodo;
	private Double 	interes;
	private String 	vencimiento;
	private Long 	idProceso;
	private Long 	reverso;
	private String 	fechaContable;
	
	
	public String getFechaContable() {
		return fechaContable;
	}

	public void setFechaContable(String fechaContable) {
		this.fechaContable = fechaContable;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public String getVencimiento() {
		return vencimiento;
	}

	public void setVencimiento(String vencimiento) {
		this.vencimiento = vencimiento;
	}

	public Long getIdProceso() {
		return idProceso;
	}

	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}

	public Long getReverso() {
		return reverso;
	}

	public void setReverso(Long reverso) {
		this.reverso = reverso;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public Integer getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Integer numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}	
}
