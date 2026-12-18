package finanmadrid.beans.apertura.subprime;

import java.util.Date;

public class DatosDocumentosAvalSubprimeBean implements java.io.Serializable {
	private static final long serialVersionUID = -5661096149674057387L;

	private Long   idDocumentoAval;//CatDocumentos catDocumentos;
	private String numeroIdentificacionAval;	
	private Date   fechaExpiracionAval;
	
	public DatosDocumentosAvalSubprimeBean() {
		super();
	}

	public DatosDocumentosAvalSubprimeBean(Long idDocumentoAval, String numeroIdentificacionAval,
			Date fechaExpiracionAval) {
		super();
		this.idDocumentoAval = idDocumentoAval;
		this.numeroIdentificacionAval = numeroIdentificacionAval;
		this.fechaExpiracionAval = fechaExpiracionAval;
	}

	public Long getIdDocumentoAval() {
		return idDocumentoAval;
	}

	public void setIdDocumentoAval(Long idDocumentoAval) {
		this.idDocumentoAval = idDocumentoAval;
	}

	public String getNumeroIdentificacionAval() {
		return numeroIdentificacionAval;
	}

	public void setNumeroIdentificacionAval(String numeroIdentificacionAval) {
		this.numeroIdentificacionAval = numeroIdentificacionAval;
	}

	public Date getFechaExpiracionAval() {
		return fechaExpiracionAval;
	}

	public void setFechaExpiracionAval(Date fechaExpiracionAval) {
		this.fechaExpiracionAval = fechaExpiracionAval;
	}
	
}
