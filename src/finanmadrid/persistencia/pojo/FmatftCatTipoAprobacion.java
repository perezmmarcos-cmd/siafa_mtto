package finanmadrid.persistencia.pojo;


public class FmatftCatTipoAprobacion implements java.io.Serializable {
	private static final long serialVersionUID = -5625212606102058219L;
	
	private Long   idTipoAprobacion;
	private String descripcion;
	
	public FmatftCatTipoAprobacion() {
		super();
	}

	public FmatftCatTipoAprobacion(Long idTipoAprobacion) {
		super();
		this.idTipoAprobacion = idTipoAprobacion;
	}
	
	public FmatftCatTipoAprobacion(Long idTipoAprobacion, String descripcion) {
		super();
		this.idTipoAprobacion = idTipoAprobacion;
		this.descripcion = descripcion;
	}

	public Long getIdTipoAprobacion() {
		return idTipoAprobacion;
	}

	public void setIdTipoAprobacion(Long idTipoAprobacion) {
		this.idTipoAprobacion = idTipoAprobacion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}