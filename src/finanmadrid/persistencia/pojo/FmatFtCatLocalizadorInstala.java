package finanmadrid.persistencia.pojo;

public class FmatFtCatLocalizadorInstala implements java.io.Serializable {
	private static final long serialVersionUID = 1822874683570915282L;
	
	private Long   statusInstalacion;
	private String descripcion;
	
	public FmatFtCatLocalizadorInstala(Long statusInstalacion, String descripcion) {
		super();
		this.statusInstalacion = statusInstalacion;
		this.descripcion = descripcion;
	}
	
	public FmatFtCatLocalizadorInstala(Long statusInstalacion) {
		super();
		this.statusInstalacion = statusInstalacion;
	}
	
	public FmatFtCatLocalizadorInstala() {
		super();
	}
	
	public Long getStatusInstalacion() {
		return statusInstalacion;
	}
	public void setStatusInstalacion(Long statusInstalacion) {
		this.statusInstalacion = statusInstalacion;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	

}