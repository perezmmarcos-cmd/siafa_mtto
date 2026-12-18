package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatFtPuestoExtranjeroPepBuc implements java.io.Serializable {

	private Long idPuestoExtranjeroPepBuc;
	private String descripcion;
	
	public FmatFtPuestoExtranjeroPepBuc() {

	}
	
	public FmatFtPuestoExtranjeroPepBuc(Long idPuestoExtranjeroPepBuc) {
		this.idPuestoExtranjeroPepBuc = idPuestoExtranjeroPepBuc;
	}
	
	public FmatFtPuestoExtranjeroPepBuc(Long idPuestoExtranjeroPepBuc,
			String descripcion) {
		super();
		this.idPuestoExtranjeroPepBuc = idPuestoExtranjeroPepBuc;
		this.descripcion = descripcion;
	}
	public Long getIdPuestoExtranjeroPepBuc() {
		return idPuestoExtranjeroPepBuc;
	}
	public void setIdPuestoExtranjeroPepBuc(Long idPuestoExtranjeroPepBuc) {
		this.idPuestoExtranjeroPepBuc = idPuestoExtranjeroPepBuc;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
}