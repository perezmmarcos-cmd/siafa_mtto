package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatFtActividadesPuc implements java.io.Serializable {

	private Long idActividadesPuc;
	private String descripcion;
	
	public FmatFtActividadesPuc() {

	}
	
	public FmatFtActividadesPuc(Long idActividadesPuc, String descripcion) {
		super();
		this.idActividadesPuc = idActividadesPuc;
		this.descripcion = descripcion;
	}
	public Long getIdActividadesPuc() {
		return idActividadesPuc;
	}
	public void setIdActividadesPuc(Long idActividadesPuc) {
		this.idActividadesPuc = idActividadesPuc;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	

	
	
	
}