package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.pojo.SqlAccionistasPld;


public class DictamenPldForm extends AutorizacionPldForm{
	private static final long serialVersionUID = 1L;

	private String estatusRestringidasA;
	private String estatusValidacionA;
	private String clasificacion;
	
	private String estatusRestringidasT;
	private String estatusValidacionT;
	
	private String estatusRestringidasA2;
	private String estatusValidacionA2;
	
	private Long estatus;
	private Long solicitud;
	
	private String proveedorRecursos = "";
	
	private List<SqlAccionistasPld> listaAccionistas;
	
	public List<SqlAccionistasPld> getListaAccionistas() {
		if(listaAccionistas == null) {
			listaAccionistas = new ArrayList<SqlAccionistasPld>();
		}
		return listaAccionistas;
	}

	public void setListaAccionistas(List<SqlAccionistasPld> listaAccionistas) {
		this.listaAccionistas = listaAccionistas;
	}
	public String getProveedorRecursos() {
		return proveedorRecursos;
	}
	public void setProveedorRecursos(String proveedorRecursos) {
		this.proveedorRecursos = proveedorRecursos;
	}
	
	
	public Long getEstatus() {
		return estatus;
	}
	public void setEstatus(Long estatus) {
		this.estatus = estatus;
	}
	public Long getSolicitud() {
		return solicitud;
	}
	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}
	public String getEstatusRestringidasA() {
		return estatusRestringidasA;
	}
	public void setEstatusRestringidasA(String estatusRestringidasA) {
		this.estatusRestringidasA = estatusRestringidasA;
	}
	public String getEstatusValidacionA() {
		return estatusValidacionA;
	}
	public void setEstatusValidacionA(String estatusValidacionA) {
		this.estatusValidacionA = estatusValidacionA;
	}
	public String getClasificacion() {
		return clasificacion;
	}
	public void setClasificacion(String clasificacion) {
		this.clasificacion = clasificacion;
	}
	public String getEstatusRestringidasT() {
		return estatusRestringidasT;
	}
	public void setEstatusRestringidasT(String estatusRestringidasT) {
		this.estatusRestringidasT = estatusRestringidasT;
	}
	public String getEstatusValidacionT() {
		return estatusValidacionT;
	}
	public void setEstatusValidacionT(String estatusValidacionT) {
		this.estatusValidacionT = estatusValidacionT;
	}
	public String getEstatusRestringidasA2() {
		return estatusRestringidasA2;
	}
	public void setEstatusRestringidasA2(String estatusRestringidasA2) {
		this.estatusRestringidasA2 = estatusRestringidasA2;
	}
	public String getEstatusValidacionA2() {
		return estatusValidacionA2;
	}
	public void setEstatusValidacionA2(String estatusValidacionA2) {
		this.estatusValidacionA2 = estatusValidacionA2;
	}
	
	
}
