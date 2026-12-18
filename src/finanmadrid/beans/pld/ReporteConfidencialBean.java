package finanmadrid.beans.pld;

import java.util.Date;

public class ReporteConfidencialBean {

	private Long   idBitacoraConf;
	private String rptConfidencial;
	private Date   fechaRecepcion;
	private String estatus;
	private String fechaDictamen;
	
	public ReporteConfidencialBean() {
	}	
	
	
	public ReporteConfidencialBean(Long idBitacoraConf, String rptConfidencial,
			Date fechaRecepcion, String estatus, String fechaDictamen) {
		super();
		this.idBitacoraConf = idBitacoraConf;
		this.rptConfidencial = rptConfidencial;
		this.fechaRecepcion = fechaRecepcion;
		this.estatus = estatus;
		this.fechaDictamen = fechaDictamen;
	}


	public String getFechaDictamen() {
		return fechaDictamen;
	}

	public void setFechaDictamen(String fechaDictamen) {
		this.fechaDictamen = fechaDictamen;
	}
	public Long getIdBitacoraConf() {
		return idBitacoraConf;
	}
	public void setIdBitacoraConf(Long idBitacoraConf) {
		this.idBitacoraConf = idBitacoraConf;
	}
	public String getRptConfidencial() {
		return rptConfidencial;
	}
	public void setRptConfidencial(String rptConfidencial) {
		this.rptConfidencial = rptConfidencial;
	}
	public Date getFechaRecepcion() {
		return fechaRecepcion;
	}
	public void setFechaRecepcion(Date fechaRecepcion) {
		this.fechaRecepcion = fechaRecepcion;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	} 
	

}
