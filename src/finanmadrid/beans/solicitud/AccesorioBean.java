package finanmadrid.beans.solicitud;

import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;

/**
 * objeto atributo de las solicitudes
 * @author jbaldera
 *
 */
public class AccesorioBean 
	implements /*lista de accesorios*/
		AccDomiciliable,
		AccTelefonable,
		AccVehiculable,
		AccCotizable
		/*missing mapeados manejador
		 FACTURA
		 PROSPECTO_FISICO
		 PROSPECTOS_MORALES
		 --etc no mapeados*/
{
	private Object vo;
	private Prospecto map;
	private boolean persiste;
	
	public boolean isPersiste() {
		return persiste;
	}
	public void setPersiste(boolean persiste) {
		this.persiste = persiste;
	}
	public Object getVo() {
		return vo;
	}
	public void setVo(Object vo) {
		this.vo = vo;
	}
	public Prospecto getMap() {
		return map;
	}
	public void setMap(Prospecto map) {
		this.map = map;
	}
	@Override
	public Domicilios getDomicilio() {
		if(vo instanceof Domicilios)
			return (Domicilios)vo;
		return null;
	}
	@Override
	public void setDomicilio(Domicilios domicilios) {
		vo = domicilios;
	}
	@Override
	public Telefonos getTelefono() {
		if(vo instanceof Telefonos)
			return (Telefonos)vo;
		return null;
	}
	@Override
	public void setTelefono(Telefonos telefono) {
		vo = telefono;
	}
	@Override
	public Vehiculos getVehiculo() {
		if(vo instanceof Telefonos)
			return (Vehiculos)vo;
		return null;
	}
	@Override
	public void setVehiculo(Vehiculos vehiculo) {
		vo = vehiculo;
	}
	@Override
	public Cotizaciones getCotizacion() {
		if(vo instanceof Telefonos)
			return (Cotizaciones)vo;
		return null;
	}
	@Override
	public void setCotizacion(Cotizaciones cotizacion) {
		vo = cotizacion;
	}
}
