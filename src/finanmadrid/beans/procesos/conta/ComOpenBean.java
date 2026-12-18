package finanmadrid.beans.procesos.conta;

import finanmadrid.bo.VO.ValueObject;

public class ComOpenBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private double montoFinanciado = 0;
	private double importeComision= 0;
	private double importePendiente= 0;
	private double comisionVencida= 0;
	private double contabilizada= 0;
	private double provisionMes= 0;

	public double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	public double getImporteComision() {
		return importeComision;
	}
	public void setImporteComision(double importeComision) {
		this.importeComision = importeComision;
	}
	public double getImportePendiente() {
		return importePendiente;
	}
	public void setImportePendiente(double importePendiente) {
		this.importePendiente = importePendiente;
	}
	public double getComisionVencida() {
		return comisionVencida;
	}
	public void setComisionVencida(double comisionVencida) {
		this.comisionVencida = comisionVencida;
	}
	public double getContabilizada() {
		return contabilizada;
	}
	public void setContabilizada(double contabilizada) {
		this.contabilizada = contabilizada;
	}
	public double getProvisionMes() {
		return provisionMes;
	}
	public void setProvisionMes(double provisionMes) {
		this.provisionMes = provisionMes;
	}
}
