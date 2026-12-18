package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class FmatfTSaldoComisionInteres implements java.io.Serializable, GuiableOperacion {

	private Long idSaldoComisionInteres;
	private Operaciones operaciones;
	private DetCobros detCobros;
	private Double comision;
	private Double iva_comision;
	private Date fechaAuditoria;
	private ProspectoOperaciones prospectoOperaciones;
	private Long recibo;
	
	public FmatfTSaldoComisionInteres() {
		super();
	}
	
	public FmatfTSaldoComisionInteres(Long idSaldoComisionInteres) {
		super();
		this.idSaldoComisionInteres = idSaldoComisionInteres;
	}
	
	
	
	public Long getRecibo() {
		return recibo;
	}

	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Long getIdSaldoComisionInteres() {
		return idSaldoComisionInteres;
	}
	public void setIdSaldoComisionInteres(Long idSaldoComisionInteres) {
		this.idSaldoComisionInteres = idSaldoComisionInteres;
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
	public Double getComision() {
		return comision;
	}
	public void setComision(Double comision) {
		this.comision = comision;
	}
	public Double getIva_comision() {
		return iva_comision;
	}
	public void setIva_comision(Double ivaComision) {
		iva_comision = ivaComision;
	}
	public Date getFechaAuditoria() {
		return fechaAuditoria;
	}
	public void setFechaAuditoria(Date fechaAuditoria) {
		this.fechaAuditoria = fechaAuditoria;
	}


	@Override
	public Long getIdOper() {
		return operaciones.getIdOper();
	}


	@Override
	public Long getIdBanco() {
		detCobros.getCobros().getCatBancos().getIdBanco();
		return null;
	}

	@Override
	public Long getNumeroRecibo() {
		return recibo;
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
	public Long getIdTipoCartera() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public Long getIdEstatusCartera() {
		// TODO Auto-generated method stub
		return null;
	}

	
}