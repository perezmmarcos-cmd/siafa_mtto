package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;

/**
 *
 * 
 * @author flagunas
 * @author amarroqu
 */
public class DetalleSolAnterioresForm extends DetalleSolicitudForm {

	private static final long serialVersionUID = 1L;
	private String prescriptor;
	private CatProveedores proveedor;
	private Vehiculos vehiculo;
	private Cotizaciones cotizacion;
	private List<ResidenciaMovtosCotizacion> financiamientos;
	private Double totalFinanciado;
	private Double porcentajeEnganche;
	private List<VariantesExtra> pagosIrregulares;
	private int numPagosIrregulares;
	private Double totalPagosIrregulares;
	private List<ObservacionOperaciones> observaciones;
	private List<SqlConsultaAmortizaciones> amortizaciones;
	private Long idProsOper;
	
	
	public Double getPorcentajeEnganche() {
		porcentajeEnganche = 0.0;
		if (getCotizacion().getEnganche() != null && getCotizacion().getValorVehiculo() != null && getCotizacion().getValorVehiculo() > 0){
			porcentajeEnganche = (getCotizacion().getEnganche() * 100) / getCotizacion().getValorVehiculo();
		}	
		return porcentajeEnganche;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public CatProveedores getProveedor() {
		if (proveedor == null){
			proveedor =  new CatProveedores();
		}
		return proveedor;
	}
	public void setProveedor(CatProveedores proveedor) {
		this.proveedor = proveedor;
	}
	public Vehiculos getVehiculo() {
		if (vehiculo == null){
			vehiculo =  new Vehiculos();
		}
		return vehiculo;
	}
	public void setVehiculo(Vehiculos vehiculo) {
		this.vehiculo = vehiculo;
	}
	public Cotizaciones getCotizacion() {
		if (cotizacion == null){
			cotizacion=  new Cotizaciones();
		}
		return cotizacion;
	}
	public void setCotizacion(Cotizaciones cotizacion) {
		this.cotizacion = cotizacion;
	}
	public List<ResidenciaMovtosCotizacion> getFinanciamientos() {
		if ( financiamientos == null){
			financiamientos =  new  ArrayList<ResidenciaMovtosCotizacion>();
		}
		return financiamientos;
	}
	public void setFinanciamientos(List<ResidenciaMovtosCotizacion> financiamientos) {
		this.financiamientos = financiamientos;
	}
	public Double getTotalFinanciado() {
		return totalFinanciado;
	}
	public void setTotalFinanciado(Double totalFinanciado) {
		this.totalFinanciado = totalFinanciado;
	}
	public List<VariantesExtra> getPagosIrregulares() {
		if ( pagosIrregulares == null){
			pagosIrregulares =  new ArrayList<VariantesExtra>();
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
	public List<ObservacionOperaciones> getObservaciones() {
		if (observaciones == null){
			observaciones =  new ArrayList<ObservacionOperaciones>();
		}
		return observaciones;
	}
	public void setObservaciones(List<ObservacionOperaciones> observaciones) {
		this.observaciones = observaciones;
	}
	public List<SqlConsultaAmortizaciones> getAmortizaciones() {
		if ( amortizaciones == null){
			amortizaciones =  new ArrayList<SqlConsultaAmortizaciones>();
		}
		return amortizaciones;
	}
	public void setAmortizaciones(List<SqlConsultaAmortizaciones> amortizaciones) {
		this.amortizaciones = amortizaciones;
	}
	public String getPrescriptor() {
		return prescriptor;
	}
	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}

}
