package finanmadrid.beans.apertura.subprime;

import java.util.Date;

public class DatosDocumentosSubprimeBean implements java.io.Serializable {
	private static final long serialVersionUID = 2536997765563261263L;
	
	private Long   idDocumento;//CatDocumentos catDocumentos;
	private String numeroIdentificacion;	
	private Date   fechaExpiracion;
	
	public DatosDocumentosSubprimeBean() {
		super();
	}

	public DatosDocumentosSubprimeBean(Long idDocumento, String numeroIdentificacion, Date fechaExpiracion) {
		super();
		this.idDocumento = idDocumento;
		this.numeroIdentificacion = numeroIdentificacion;
		this.fechaExpiracion = fechaExpiracion;
	}

	public Long getIdDocumento() {
		return idDocumento;
	}

	public void setIdDocumento(Long idDocumento) {
		this.idDocumento = idDocumento;
	}

	public String getNumeroIdentificacion() {
		return numeroIdentificacion;
	}

	public void setNumeroIdentificacion(String numeroIdentificacion) {
		this.numeroIdentificacion = numeroIdentificacion;
	}

	public Date getFechaExpiracion() {
		return fechaExpiracion;
	}

	public void setFechaExpiracion(Date fechaExpiracion) {
		this.fechaExpiracion = fechaExpiracion;
	}

}
