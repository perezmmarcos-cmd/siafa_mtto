package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.comun.dominio.bussiness.Calculate;


/**
 * VwResumenCobros entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwResumenCobros implements java.io.Serializable 
{	
	private CobrosAmortizacionId id;
	private VwClientesProspecto vwClientesProspecto;
	private VwProsVehiculoCotizacion vwProsVehiculoCotizacion;
	private Double impDisperso;
	private Operaciones operaciones;
	
	private Double comisionTotal;
	private Double comisionTotalPagada;
	
	// Constructors

	
	public VwResumenCobros(CobrosAmortizacionId id,
			Operaciones operaciones) {
		super();
		this.id = id;
		this.operaciones = operaciones;
	}
	
	
	public VwResumenCobros(CobrosAmortizacionId id,
			VwClientesProspecto vwClientesProspecto,
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion,
			Double impDisperso, Operaciones operaciones) {
		super();
		this.id = id;
		this.vwClientesProspecto = vwClientesProspecto;
		this.vwProsVehiculoCotizacion = vwProsVehiculoCotizacion;
		this.impDisperso = impDisperso;
		this.operaciones = operaciones;
	}

	public VwResumenCobros() {
	}

	public CobrosAmortizacionId getId() {
		return id;
	}



	public void setId(CobrosAmortizacionId id) {
		this.id = id;
	}



	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}



	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}



	public VwProsVehiculoCotizacion getVwProsVehiculoCotizacion() {
		return vwProsVehiculoCotizacion;
	}



	public void setVwProsVehiculoCotizacion(
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion) {
		this.vwProsVehiculoCotizacion = vwProsVehiculoCotizacion;
	}



	public VwResumenCobros(CobrosAmortizacionId id,
			VwClientesProspecto vwClientesProspecto,
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion,
			Double impDisperso) {
		super();
		this.id = id;
		this.vwClientesProspecto = vwClientesProspecto;
		this.vwProsVehiculoCotizacion = vwProsVehiculoCotizacion;
		this.impDisperso = impDisperso;
	}



	public Double getImpDisperso() {
		return impDisperso;
	}

	public void setImpDisperso(Double impDisperso) {
		this.impDisperso = impDisperso;
	}



	public Operaciones getOperaciones() {
		return operaciones;
	}



	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	
	public Date getFechaFacturacion()
	{
		if(id == null || id.getAmortizaciones() == null)
			return null;
		return Calculate.venceAmor(id.getAmortizaciones());
	}
	
	public double getImporte()
	{
		double result = 0;
		if(id == null || id.getAmortizaciones() == null)
			return result;
		if(id.getAmortizaciones().getAmortizacion() != null)
			result += id.getAmortizaciones().getAmortizacion();
		if(id.getAmortizaciones().getInteres() != null)
			result += id.getAmortizaciones().getInteres();
		if(id.getAmortizaciones().getIva() != null)
			result += id.getAmortizaciones().getIva();
		if(id.getAmortizaciones().getExtra() != null)
			result += id.getAmortizaciones().getExtra();
		if(getComisionTotal() != null)
			result += getComisionTotal();
		
		return result;
	}


	public Double getComisionTotal() {
		if(comisionTotal!=null){
			return comisionTotal;
		}else{
			return 0.0;
		}
	}


	public void setComisionTotal(Double comisionTotal) {
		this.comisionTotal = comisionTotal;
	}


	public Double getComisionTotalPagada() {
		if(comisionTotalPagada!=null){
			return comisionTotalPagada;
		}else{
			return 0.0;
		}
	}


	public void setComisionTotalPagada(Double comisionTotalPagada) {
		this.comisionTotalPagada = comisionTotalPagada;
	}
	
}