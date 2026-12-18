package finanmadrid.beans.consulta;


public class PucBucDocumentoFormateadoBean {
    private String idPuc;
    private String idDoc;
    private String idUsuario;
    private String nombredocumento;
    private String nombreCategoria;
	private String contrato;
	private boolean leido;
	  
    public PucBucDocumentoFormateadoBean() {
	}

	public String getNombredocumento() {
		return nombredocumento;
	}

	public void setNombredocumento(String nombredocumento) {
		this.nombredocumento = nombredocumento;
	}

	public String getNombreCategoria() {
		return nombreCategoria;
	}

	public void setNombreCategoria(String nombreCategoria) {
		this.nombreCategoria = nombreCategoria;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public boolean isLeido() {
		return leido;
	}

	public void setLeido(boolean leido) {
		this.leido = leido;
	}

	public String getIdPuc() {
		return idPuc;
	}

	public void setIdPuc(String idPuc) {
		this.idPuc = idPuc;
	}

	public String getIdDoc() {
		return idDoc;
	}

	public void setIdDoc(String idDoc) {
		this.idDoc = idDoc;
	}

	public String getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}
	
}
