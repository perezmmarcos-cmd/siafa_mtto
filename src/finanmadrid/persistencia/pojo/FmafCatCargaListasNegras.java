package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmafCatCargaListasNegras implements java.io.Serializable {

	private Long   idCarga;
	private String descripcion;

	public FmafCatCargaListasNegras() {
		super();
	}
	
	public FmafCatCargaListasNegras(Long idCarga) {
		super();
		this.idCarga = idCarga;
	}

	public FmafCatCargaListasNegras(Long idCarga, String descripcion) {
		super();
		this.idCarga = idCarga;
		this.descripcion = descripcion;
	}

	public Long getIdCarga() {
		return idCarga;
	}

	public void setIdCarga(Long idCarga) {
		this.idCarga = idCarga;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	

}