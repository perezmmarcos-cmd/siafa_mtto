package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatRegimenFiscal implements java.io.Serializable {

	private Long   idRegimenFiscal;
	private String codigo;
	private String descripcion;
	private String clasificaFisico;
	private String clasificaMoral;
	
	
	public FmatfTCatRegimenFiscal(Long idRegimenFiscal) {
		super();
		this.idRegimenFiscal = idRegimenFiscal;
	}

	public FmatfTCatRegimenFiscal() {
	}

	

	public FmatfTCatRegimenFiscal(Long idRegimenFiscal, String codigo,
			String descripcion, String clasificaFisico, String clasificaMoral) {
		super();
		this.idRegimenFiscal = idRegimenFiscal;
		this.codigo = codigo;
		this.descripcion = descripcion;
		this.clasificaFisico = clasificaFisico;
		this.clasificaMoral = clasificaMoral;
	}

	public Long getIdRegimenFiscal() {
		return idRegimenFiscal;
	}

	public void setIdRegimenFiscal(Long idRegimenFiscal) {
		this.idRegimenFiscal = idRegimenFiscal;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	public String getClasificaFisico() {
		return clasificaFisico;
	}

	public void setClasificaFisico(String clasificaFisico) {
		this.clasificaFisico = clasificaFisico;
	}

	public String getClasificaMoral() {
		return clasificaMoral;
	}

	public void setClasificaMoral(String clasificaMoral) {
		this.clasificaMoral = clasificaMoral;
	}


	
}