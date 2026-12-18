package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class FmatFtPuestoPepBuc implements java.io.Serializable {

	private Long idPuestoPepBuc;
	private String descripcion;
	
	public FmatFtPuestoPepBuc() {

	}
	public FmatFtPuestoPepBuc(Long idPuestoPepBuc) {
		this.idPuestoPepBuc = idPuestoPepBuc;
	}
	
	public FmatFtPuestoPepBuc(Long idPuestoPepBuc, String descripcion) {
		super();
		this.idPuestoPepBuc = idPuestoPepBuc;
		this.descripcion = descripcion;
	}
	public Long getIdPuestoPepBuc() {
		return idPuestoPepBuc;
	}
	public void setIdPuestoPepBuc(Long idPuestoPepBuc) {
		this.idPuestoPepBuc = idPuestoPepBuc;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	

}