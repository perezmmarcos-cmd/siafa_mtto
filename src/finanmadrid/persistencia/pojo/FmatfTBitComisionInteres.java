package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.TiposReferencia;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class FmatfTBitComisionInteres implements java.io.Serializable, GuiableOperacion {



	/**
	 * 
	 */
	private static final long serialVersionUID = 3816961642075112784L;
	private Long idComisionInteres;
	private ProspectoOperaciones prospectoOperaciones;
	private Double comision;
	private Double iva_comision;
	private Long recibo;
	private Date fechaEntrada;
	private Date fechaAuditoria;
	private FmatfTBitAmortizaModifica fmatfTBitAmortizaModifica;
	private String pagoCapitalActivo;
	private Operaciones operaciones;
	private DetCobros detCobros;
	
	public FmatfTBitComisionInteres() {
	}

	public FmatfTBitComisionInteres(Long idComisionInteres,
			ProspectoOperaciones prospectoOperaciones, Double comision,
			Double ivaComision, Long recibo, Date fechaEntrada,
			Date fechaAuditoria,
			FmatfTBitAmortizaModifica fmatfTBitAmortizaModifica,
			String pagoCapitalActivo) {
		super();
		this.idComisionInteres = idComisionInteres;
		this.prospectoOperaciones = prospectoOperaciones;
		this.comision = comision;
		iva_comision = ivaComision;
		this.recibo = recibo;
		this.fechaEntrada = fechaEntrada;
		this.fechaAuditoria = fechaAuditoria;
		this.fmatfTBitAmortizaModifica = fmatfTBitAmortizaModifica;
		this.pagoCapitalActivo = pagoCapitalActivo;
	}

	
	
	
	public DetCobros getDetCobros() {
		return detCobros;
	}

	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public String getPagoCapitalActivo() {
		return pagoCapitalActivo;
	}

	public void setPagoCapitalActivo(String pagoCapitalActivo) {
		this.pagoCapitalActivo = pagoCapitalActivo;
	}

	public FmatfTBitComisionInteres(Long idComisionInteres) {
		super();
		this.idComisionInteres = idComisionInteres;
	}

	public FmatfTBitAmortizaModifica getFmatfTBitAmortizaModifica() {
		return fmatfTBitAmortizaModifica;
	}


	public void setFmatfTBitAmortizaModifica(
			FmatfTBitAmortizaModifica fmatfTBitAmortizaModifica) {
		this.fmatfTBitAmortizaModifica = fmatfTBitAmortizaModifica;
	}


	public Long getIdComisionInteres() {
		return idComisionInteres;
	}




	public void setIdComisionInteres(Long idComisionInteres) {
		this.idComisionInteres = idComisionInteres;
	}




	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}




	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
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




	public Long getRecibo() {
		return recibo;
	}

	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}


	public Date getFechaEntrada() {
		return fechaEntrada;
	}

	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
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
		if(detCobros==null){
			return null;
		}else {
			return detCobros.getCobros().getCatBancos().getIdBanco();
		}
		
	}

	@Override
	public Long getNumeroRecibo() {
		return recibo;
	}

	@Override
	public Long getReferencia() {
		if(detCobros==null){
			return null;
		}else {
			return detCobros.getIdDetCobro();
		}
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

	@Override
	public String toString() {
		return "FmatfTBitComisionInteres [comision=" + comision
				+ ", iva_comision=" + iva_comision + ", recibo=" + recibo
				+ ", fechaEntrada=" + Parser.mkDiaMesAnio(fechaEntrada)  //+ ", fechaAuditoria=" + fechaAuditoria 
				+ "]";
	}
	
}