package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatCalificaEstatus  implements Serializable{
	private Long   idCalificaEstatus;
	private String descripcion;
	
	public FmatfTCatCalificaEstatus() {
	}
	
	public FmatfTCatCalificaEstatus(Long idCalificaEstatus) {
		this.idCalificaEstatus = idCalificaEstatus;
	}
	
	public FmatfTCatCalificaEstatus(Long idCalificaEstatus, String descripcion) {
		super();
		this.idCalificaEstatus = idCalificaEstatus;
		this.descripcion = descripcion;
	}

	public Long getIdCalificaEstatus() {
		return idCalificaEstatus;
	}

	public void setIdCalificaEstatus(Long idCalificaEstatus) {
		this.idCalificaEstatus = idCalificaEstatus;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
