package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatClienteEmpleado implements Serializable{
	
	private Long idClienteEmpleado;
	private String descripcion;
	private String descripcionCnbv;

	public FmatfTCatClienteEmpleado() {
	}

	public FmatfTCatClienteEmpleado(Long idClienteEmpleado) {
		this.idClienteEmpleado = idClienteEmpleado;
	}
	
	public FmatfTCatClienteEmpleado(Long idClienteEmpleado,
			String descripcion, String descripcionCnbv) {
		super();
		this.idClienteEmpleado = idClienteEmpleado;
		this.descripcion = descripcion;
		this.descripcionCnbv = descripcionCnbv;
	}

	public Long getIdClienteEmpleado() {
		return idClienteEmpleado;
	}
	public void setIdClienteEmpleado(Long idClienteEmpleado) {
		this.idClienteEmpleado = idClienteEmpleado;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getDescripcionCnbv() {
		return descripcionCnbv;
	}
	public void setDescripcionCnbv(String descripcionCnbv) {
		this.descripcionCnbv = descripcionCnbv;
	}
	
	
	
}
