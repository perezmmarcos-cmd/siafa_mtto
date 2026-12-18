package finanmadrid.persistencia.ext.pojo;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class VwEdoCtaDet implements Serializable 
{
	private Long idOper;
	private Operaciones operaciones;
	private VwClientesProspecto vwClientesProspecto;
	private VwProsVehiculoCotizacion vwProsVehiculoCotizacion;
	private VwMontoFinanciado vwMontoFinanciado;
	
	public VwEdoCtaDet(Long idOper, Operaciones operaciones, VwClientesProspecto vwClientesProspecto, 
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion, VwMontoFinanciado vwMontoFinanciado) 
	{
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.vwClientesProspecto = vwClientesProspecto;
		this.vwProsVehiculoCotizacion = vwProsVehiculoCotizacion;
		this.vwMontoFinanciado = vwMontoFinanciado;
	}
	public VwEdoCtaDet() {
		super();
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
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
	public VwMontoFinanciado getVwMontoFinanciado() {
		return vwMontoFinanciado;
	}
	public void setVwMontoFinanciado(VwMontoFinanciado vwMontoFinanciado) {
		this.vwMontoFinanciado = vwMontoFinanciado;
	}
    
}
