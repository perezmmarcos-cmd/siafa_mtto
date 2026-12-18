package finanmadrid.beans.solicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwBitCotizaciones;
import finanmadrid.persistencia.pojo.VwProspectoProveedor;

public class DatosUnidadBean {
	
	private Cotizaciones cotizacion;
	private List<ResidenciaMovtosCotizacion> financiamientos;
	private VwProspectoProveedor proveedor;
	private Vehiculos vehiculo;
	private List<VwBitCotizaciones> bitacora;
	private Double totalFinanciado;
	private List<VariantesExtra> pagosIrregulares;
	private int numPagosIrregulares;
	private Double totalPagosIrregulares;
	

	public Cotizaciones getCotizacion() {
		if (cotizacion == null){
			cotizacion = new Cotizaciones();
		}
		return cotizacion;
	}

	public void setCotizacion(Cotizaciones cotizacion) {
		this.cotizacion = cotizacion;
	}

	public List<ResidenciaMovtosCotizacion> getFinanciamientos() {
		if (financiamientos == null){
			financiamientos = new ArrayList<ResidenciaMovtosCotizacion>();
		}
		return financiamientos;
	}

	public void setFinanciamientos(List<ResidenciaMovtosCotizacion> financiamientos) {
		this.financiamientos = financiamientos;
	}

	public VwProspectoProveedor getProveedor() {
		if (proveedor == null){
			proveedor = new VwProspectoProveedor();
		}
		return proveedor;
	}

	public void setProveedor(VwProspectoProveedor proveedor) {
		this.proveedor = proveedor;
	}

	public Vehiculos getVehiculo() {
		if (vehiculo == null){
			vehiculo = new Vehiculos();
		}
		return vehiculo;
	}

	public void setVehiculo(Vehiculos vehiculo) {
		this.vehiculo = vehiculo;
	}

	public List<VwBitCotizaciones> getBitacora() {
		if (bitacora == null){
			bitacora = new ArrayList<VwBitCotizaciones>();
		}
		return bitacora;
	}

	public void setBitacora(List<VwBitCotizaciones> bitacora) {
		this.bitacora = bitacora;
	}

	public Double getTotalFinanciado() {
		return totalFinanciado;
	}

	public void setTotalFinanciado(Double totalFinanciado) {
		this.totalFinanciado = totalFinanciado;
	}

	public List<VariantesExtra> getPagosIrregulares() {
		if (pagosIrregulares == null){
			pagosIrregulares = new ArrayList<VariantesExtra>();
		}
		return pagosIrregulares;
	}

	public void setPagosIrregulares(List<VariantesExtra> pagosIrregulares) {
		this.pagosIrregulares = pagosIrregulares;
	}

	public int getNumPagosIrregulares() {
		return numPagosIrregulares;
	}

	public void setNumPagosIrregulares(int numPagosIrregulares) {
		this.numPagosIrregulares = numPagosIrregulares;
	}

	public Double getTotalPagosIrregulares() {
		return totalPagosIrregulares;
	}

	public void setTotalPagosIrregulares(Double totalPagosIrregulares) {
		this.totalPagosIrregulares = totalPagosIrregulares;
	}



}
