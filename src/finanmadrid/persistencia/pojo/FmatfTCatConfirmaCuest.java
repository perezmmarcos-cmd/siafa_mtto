package finanmadrid.persistencia.pojo;

public class FmatfTCatConfirmaCuest implements java.io.Serializable {

	private static final long serialVersionUID = -6801470347738741924L;

	private Long   idConfirmacionCuestionario;
	private String descripcion;
	
	public FmatfTCatConfirmaCuest(Long idConfirmacionCuestionario,
			String descripcion) {
		super();
		this.idConfirmacionCuestionario = idConfirmacionCuestionario;
		this.descripcion = descripcion;
	}

	public FmatfTCatConfirmaCuest(Long idConfirmacionCuestionario) {
		this.idConfirmacionCuestionario =idConfirmacionCuestionario;
	}

	public FmatfTCatConfirmaCuest() {
	}
	
	public Long getIdConfirmacionCuestionario() {
		return idConfirmacionCuestionario;
	}

	public void setIdConfirmacionCuestionario(Long idConfirmacionCuestionario) {
		this.idConfirmacionCuestionario = idConfirmacionCuestionario;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	

}