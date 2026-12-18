package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.beans.consulta.EdoCuentable;
/**
 * OBJETO con el detalle de pago por recibo
 * @author jbaldera
 */
public class SqlResumeDetalle implements Serializable, EdoCuentable 
{
	private static final long serialVersionUID = 1L;
	
	private SqlResumeDetalleId id;
	private CobrosAmortizacion cobrosAmortizacion;
	private CobrosPenalizacion cobrosPenalizacion;
	/*
	private Amortizaciones amortizaciones;
	private CobrosAmortizacion cobrosAmortizacion;
	private CobrosPenalizacion cobrosPenalizacion;
	private BitContabilidad bitContabilidad;
	private FmatfTReversosAmortiza reversoAmortiza;
	private Long reverso;
	private Double ingreso;	
	private Double chstAmortiza; 
	private Double chstInteres; 
	private Double chstIva;
	*/
	public SqlResumeDetalleId getId() {
		return id;
	}
	public void setId(SqlResumeDetalleId id) {
		this.id = id;
	}
	public SqlResumeDetalle() {
		super();
	}
	public CobrosAmortizacion getCobrosAmortizacion() {
		return cobrosAmortizacion;
	}
	public void setCobrosAmortizacion(CobrosAmortizacion cobrosAmortizacion) {
		this.cobrosAmortizacion = cobrosAmortizacion;
	}
	public CobrosPenalizacion getCobrosPenalizacion() {
		return cobrosPenalizacion;
	}
	public void setCobrosPenalizacion(CobrosPenalizacion cobrosPenalizacion) {
		this.cobrosPenalizacion = cobrosPenalizacion;
	}
	public SqlResumeDetalle(SqlResumeDetalleId id,
			CobrosAmortizacion cobrosAmortizacion,
			CobrosPenalizacion cobrosPenalizacion) {
		super();
		this.id = id;
		this.cobrosAmortizacion = cobrosAmortizacion;
		this.cobrosPenalizacion = cobrosPenalizacion;
	}

}
