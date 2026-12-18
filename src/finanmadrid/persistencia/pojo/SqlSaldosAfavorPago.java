package finanmadrid.persistencia.pojo;

import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

/**
 * CobrosPenalizacion entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class SqlSaldosAfavorPago implements java.io.Serializable,GuiableOperacion {

	private Double importe;
	private Operaciones operaciones;
	private DetCobros detCobros;
	
	public SqlSaldosAfavorPago() {
	}
	
	
	public SqlSaldosAfavorPago(Double importe,
			Operaciones operaciones, DetCobros detCobros) {
		super();
		this.importe = importe;
		this.operaciones = operaciones;
		this.detCobros = detCobros;
	}

	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public DetCobros getDetCobros() {
		return detCobros;
	}
	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}
	@Override
	public Long getIdEstatusCartera() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Long getIdOper() {
		return operaciones.getIdOper();
	}
	@Override
	public Long getIdTipoCartera() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Long getReferencia() {
		return detCobros.getIdDetCobro();

	}

	@Override
	public Long getTipoReferencia() {
		return TiposReferencia.APLICACION_COBROS.getId();
	}

	@Override
	public Long getIdBanco() {
		return detCobros.getCobros().getCatBancos().getIdBanco();
	}


	@Override
	public Long getNumeroRecibo() {
		// TODO Auto-generated method stub
		return null;
	}
	
}