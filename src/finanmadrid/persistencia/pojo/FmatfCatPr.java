package finanmadrid.persistencia.pojo;


public class FmatfCatPr implements java.io.Serializable {

	private static final long serialVersionUID = 3816961642075112784L;
	private Long idPrCat;
	private String descripcion;
	
	public FmatfCatPr(Long idPrCat) {
		this.idPrCat = idPrCat;
	}
	
	public FmatfCatPr(Long idPrCat, String descripcion) {
		super();
		this.idPrCat = idPrCat;
		this.descripcion = descripcion;
	}

	public FmatfCatPr() {

	}

	public Long getIdPrCat() {
		return idPrCat;
	}

	public void setIdPrCat(Long idPrCat) {
		this.idPrCat = idPrCat;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}