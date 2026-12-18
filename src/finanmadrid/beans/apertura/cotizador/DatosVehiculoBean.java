package finanmadrid.beans.apertura.cotizador;

import java.util.List;

import finanmadrid.beans.solicitud.AccesorioBean;


public class DatosVehiculoBean  
{
	private AccesorioBean acc;
	private List<AccesorioBean> vehiculos;
	private List<AccesorioBean> cotizas;
	
	public AccesorioBean getAcc() {
		return acc;
	}
	public void setAcc(AccesorioBean acc) {
		this.acc = acc;
	}
	public List<AccesorioBean> getVehiculos() {
		return vehiculos;
	}
	public void setVehiculos(List<AccesorioBean> vehiculos) {
		this.vehiculos = vehiculos;
	}
	public List<AccesorioBean> getCotizas() {
		return cotizas;
	}
	public void setCotizas(List<AccesorioBean> cotizas) {
		this.cotizas = cotizas;
	}	
}
