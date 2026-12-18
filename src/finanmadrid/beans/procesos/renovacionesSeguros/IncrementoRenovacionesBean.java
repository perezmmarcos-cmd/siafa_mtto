package finanmadrid.beans.procesos.renovacionesSeguros;

import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class IncrementoRenovacionesBean implements GuiableOperacion {
	
	private Long idOper;
	private Long reciboIncremento;
	private Double monto;
	private Long idPolizaSeguro;

	public IncrementoRenovacionesBean() {
		super();
	}

	public IncrementoRenovacionesBean(Long idOper, Long reciboIncremento,
			Double monto, Long idPolizaSeguro) {
		super();
		this.idOper = idOper;
		this.reciboIncremento = reciboIncremento;
		this.monto = monto;
		this.idPolizaSeguro = idPolizaSeguro;
	}
	
	@Override
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getReciboIncremento() {
		return reciboIncremento;
	}

	public void setReciboIncremento(Long reciboIncremento) {
		this.reciboIncremento = reciboIncremento;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public Long getIdPolizaSeguro() {
		return idPolizaSeguro;
	}

	public void setIdPolizaSeguro(Long idPolizaSeguro) {
		this.idPolizaSeguro = idPolizaSeguro;
	}

	@Override
	public Long getIdBanco() {		
		return null;
	}

	
	
	@Override
	public Long getNumeroRecibo() {
		return this.reciboIncremento;
	}

	@Override
	public Long getReferencia() {		
		return this.idPolizaSeguro;
	}

	@Override
	public Long getTipoReferencia() {		
		return TiposReferencia.RENOVACION_SEGURO.getId();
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
