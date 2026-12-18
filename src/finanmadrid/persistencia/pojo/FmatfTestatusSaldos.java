package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTestatusSaldos implements java.io.Serializable {

	private Long idEstatusSaldos;
	private String descripcion;

	
	public FmatfTestatusSaldos() {
	}

	public FmatfTestatusSaldos(Long idEstatusSaldos) {
		super();
		this.idEstatusSaldos = idEstatusSaldos;
	}

	public FmatfTestatusSaldos(Long idEstatusSaldos, String descripcion) {
		super();
		this.idEstatusSaldos = idEstatusSaldos;
		this.descripcion = descripcion;
	}

	public Long getIdEstatusSaldos() {
		return idEstatusSaldos;
	}

	public void setIdEstatusSaldos(Long idEstatusSaldos) {
		this.idEstatusSaldos = idEstatusSaldos;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
}