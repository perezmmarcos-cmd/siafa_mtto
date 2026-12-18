package hildebrando.framework.util.jsonNodes;

import java.util.List;

public class AccesorioJson 
{
	private String descripcion;
	private Long idTipoPago;
	private Long calculado;
	private List<ProveedorJson> proveedores;
	
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Long getIdTipoPago() {
		return idTipoPago;
	}
	public void setIdTipoPago(Long idTipoPago) {
		this.idTipoPago = idTipoPago;
	}
	public Long getCalculado() {
		return calculado;
	}
	public void setCalculado(Long calculado) {
		this.calculado = calculado;
	}
	public List<ProveedorJson> getProveedores() {
		return proveedores;
	}
	public void setProveedores(List<ProveedorJson> proveedores) {
		this.proveedores = proveedores;
	}
}
