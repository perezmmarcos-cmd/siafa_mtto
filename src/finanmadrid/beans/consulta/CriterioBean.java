package finanmadrid.beans.consulta;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.consulta.ConsultaForm;
import finanmadrid.persistencia.pojo.CatProveedores;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class CriterioBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private VwClientesProspecto cliente;
	private DatosPerNiveles prescriptor; 
	private Operaciones opera;
	private CatProveedores proveedor;
	private ConsultaForm form;
	private Cotizaciones cotizacion;
	
	public VwClientesProspecto getCliente() {
		return cliente;
	}
	public void setCliente(VwClientesProspecto cliente) {
		this.cliente = cliente;
	}
	public DatosPerNiveles getPrescriptor() {
		return prescriptor;
	}
	public void setPrescriptor(DatosPerNiveles prescriptor) {
		this.prescriptor = prescriptor;
	}
	public Operaciones getOpera() {
		return opera;
	}
	public void setOpera(Operaciones opera) {
		this.opera = opera;
	}
	public CatProveedores getProveedor() {
		return proveedor;
	}
	public void setProveedor(CatProveedores proveedor) {
		this.proveedor = proveedor;
	}
	public ConsultaForm getForm() {
		return form;
	}
	public void setForm(ConsultaForm form) {
		this.form = form;
	}
	public Cotizaciones getCotizacion() {
		return cotizacion;
	}
	public void setCotizacion(Cotizaciones cotizacion) {
		this.cotizacion = cotizacion;
	}
}
