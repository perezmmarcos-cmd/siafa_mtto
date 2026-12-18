package finanmadrid.persistencia.pojo;

public class CatModalidades {
	private Long idModalidad;
	private String cveModalidad;
	private String descripcion;
	public CatModalidades() {
		super();
	}
	public CatModalidades(Long idModalidad, String cveModalidad,
			String descripcion) {
		super();
		this.idModalidad = idModalidad;
		this.cveModalidad = cveModalidad;
		this.descripcion = descripcion;
	}
	public Long getIdModalidad() {
		return idModalidad;
	}
	public void setIdModalidad(Long idModalidad) {
		this.idModalidad = idModalidad;
	}
	public String getCveModalidad() {
		return cveModalidad;
	}
	public void setCveModalidad(String cveModalidad) {
		this.cveModalidad = cveModalidad;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
}
