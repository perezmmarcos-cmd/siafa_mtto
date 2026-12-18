package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;

public class FmatfTSaldosDevoluciones implements java.io.Serializable,GuiableOperacion {
	private static final long serialVersionUID = 1L;
	
	private Long idSaldosDevolucion;
	private Date fechaLiquidacion;
	private Date fechaNotificacion;
	private Double saldoAfavor;
	private Double saldoPagado;
	private Double saldoPorPagar;
	private Date fechaSaldoApagar;
	private String observacion;
	private String paterno;
	private String materno;
	private String nombre;
	private FmatfTestatusSaldos fmatfTestatusSaldos;
	private CatBancos catBancos;
	private String cuenta;
	private String rfc;
	private Operaciones operaciones;
	private CatTiposCuenta catTiposCuenta;
	private CatPeriodosContables catPeriodosContables;
	private FmatfTCatTipoPago catTipoPago;
	private Date fechaPago;
	private String contrato;
	private Date fechaValidarPorPagar;
	
	
	public FmatfTSaldosDevoluciones(){
	}
	

	public FmatfTSaldosDevoluciones(Long idSaldosDevolucion,
			Date fechaLiquidacion, Date fechaNotificacion, Double saldoAfavor,
			Double saldoPagado, Double saldoPorPagar, Date fechaSaldoApagar,
			String observacion, String paterno, String materno, String nombre,
			FmatfTestatusSaldos fmatfTestatusSaldos, CatBancos catBancos,
			String cuenta, String rfc, Operaciones operaciones,
			CatTiposCuenta catTiposCuenta,
			CatPeriodosContables catPeriodosContables,
			FmatfTCatTipoPago catTipoPago, Date fechaPago, String contrato,
			Date fechaValidarPorPagar) {
		super();
		this.idSaldosDevolucion = idSaldosDevolucion;
		this.fechaLiquidacion = fechaLiquidacion;
		this.fechaNotificacion = fechaNotificacion;
		this.saldoAfavor = saldoAfavor;
		this.saldoPagado = saldoPagado;
		this.saldoPorPagar = saldoPorPagar;
		this.fechaSaldoApagar = fechaSaldoApagar;
		this.observacion = observacion;
		this.paterno = paterno;
		this.materno = materno;
		this.nombre = nombre;
		this.fmatfTestatusSaldos = fmatfTestatusSaldos;
		this.catBancos = catBancos;
		this.cuenta = cuenta;
		this.rfc = rfc;
		this.operaciones = operaciones;
		this.catTiposCuenta = catTiposCuenta;
		this.catPeriodosContables = catPeriodosContables;
		this.catTipoPago = catTipoPago;
		this.fechaPago = fechaPago;
		this.contrato = contrato;
		this.fechaValidarPorPagar = fechaValidarPorPagar;
	}






	public Date getFechaValidarPorPagar() {
		return fechaValidarPorPagar;
	}

	public void setFechaValidarPorPagar(Date fechaValidarPorPagar) {
		this.fechaValidarPorPagar = fechaValidarPorPagar;
	}

	public Date getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public FmatfTCatTipoPago getCatTipoPago() {
		return catTipoPago;
	}

	public void setCatTipoPago(FmatfTCatTipoPago catTipoPago) {
		this.catTipoPago = catTipoPago;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return catPeriodosContables;
	}

	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public Long getIdSaldosDevolucion() {
		return idSaldosDevolucion;
	}

	public void setIdSaldosDevolucion(Long idSaldosDevolucion) {
		this.idSaldosDevolucion = idSaldosDevolucion;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public String getDecoraNombreCompleto(){
		return getNombre()+" "+((getPaterno()==null?"":getPaterno()))+" "+(getMaterno()==null?"":getMaterno());
	}
	
	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public CatTiposCuenta getCatTiposCuenta() {
		return catTiposCuenta;
	}

	public void setCatTiposCuenta(CatTiposCuenta catTiposCuenta) {
		this.catTiposCuenta = catTiposCuenta;
	}

	public CatBancos getCatBancos() {
		return catBancos;
	}

	public void setCatBancos(CatBancos catBancos) {
		this.catBancos = catBancos;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

		public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}

	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}


	public Date getFechaNotificacion() {
		return fechaNotificacion;
	}

	public void setFechaNotificacion(Date fechaNotificacion) {
		this.fechaNotificacion = fechaNotificacion;
	}

	public Double getSaldoAfavor() {
		return saldoAfavor;
	}

	public void setSaldoAfavor(Double saldoAfavor) {
		this.saldoAfavor = saldoAfavor;
	}

	public Double getSaldoPagado() {
		return saldoPagado;
	}

	public void setSaldoPagado(Double saldoPagado) {
		this.saldoPagado = saldoPagado;
	}

	public Double getSaldoPorPagar() {
		return saldoPorPagar;
	}

	public void setSaldoPorPagar(Double saldoPorPagar) {
		this.saldoPorPagar = saldoPorPagar;
	}

	public Date getFechaSaldoApagar() {
		return fechaSaldoApagar;
	}

	public void setFechaSaldoApagar(Date fechaSaldoApagar) {
		this.fechaSaldoApagar = fechaSaldoApagar;
	}


	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public FmatfTestatusSaldos getFmatfTestatusSaldos() {
		return fmatfTestatusSaldos;
	}

	public void setFmatfTestatusSaldos(FmatfTestatusSaldos fmatfTestatusSaldos) {
		this.fmatfTestatusSaldos = fmatfTestatusSaldos;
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
	public Long getIdBanco() {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Long getNumeroRecibo() {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Long getReferencia() {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Long getTipoReferencia() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
