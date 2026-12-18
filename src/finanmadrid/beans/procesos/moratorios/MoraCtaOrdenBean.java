package finanmadrid.beans.procesos.moratorios;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class MoraCtaOrdenBean implements GuiableOperacion {
	
	private Long idOper;
	private Long	numeroRecibo;
	private double importe;
	private double iva;
		
	public double getIva() {
		return iva;
	}
	public void setIva(double iva) {
		this.iva = iva;
	}
	public double getImporte() {
		return importe;
	}
	public void setImporte(double importe) {
		this.importe = importe;
	}
	
	@Override
	public Long getIdOper() {
		return this.idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	@Override
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Long	numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	@Override
	public Long getReferencia() {
		return null;
	}
	@Override
	public Long getTipoReferencia() {
		return null;
	}
	@Override
	public Long getIdBanco() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Long getIdEstatusCartera() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Long getIdTipoCartera() {
		// TODO Auto-generated method stub
		return null;
	}
}
