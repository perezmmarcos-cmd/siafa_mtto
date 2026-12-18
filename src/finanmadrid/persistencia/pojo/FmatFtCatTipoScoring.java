package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatFtCatTipoScoring implements java.io.Serializable {

	private Long   idTipoScoring;
	private String descripcion;
	private Date fechaInicioScoring;
	private Date fechaFinalScoring;
	
	public FmatFtCatTipoScoring() {
		super();
	}

	public FmatFtCatTipoScoring(Long idTipoScoring) {
		this.idTipoScoring = idTipoScoring;
	}

	public FmatFtCatTipoScoring(Long idTipoScoring, String descripcion, Date fechaInicioScoring,
			Date fechaFinalScoring) {
		super();
		this.idTipoScoring = idTipoScoring;
		this.descripcion = descripcion;
		this.fechaInicioScoring = fechaInicioScoring;
		this.fechaFinalScoring = fechaFinalScoring;
	}
	
	public Long getIdTipoScoring() {
		return idTipoScoring;
	}
	public void setIdTipoScoring(Long idTipoScoring) {
		this.idTipoScoring = idTipoScoring;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Date getFechaInicioScoring() {
		return fechaInicioScoring;
	}
	public void setFechaInicioScoring(Date fechaInicioScoring) {
		this.fechaInicioScoring = fechaInicioScoring;
	}
	public Date getFechaFinalScoring() {
		return fechaFinalScoring;
	}
	public void setFechaFinalScoring(Date fechaFinalScoring) {
		this.fechaFinalScoring = fechaFinalScoring;
	}

}