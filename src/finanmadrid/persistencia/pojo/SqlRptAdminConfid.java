package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlRptAdminConfid implements Serializable{
	private Long   idBitacoraConf;
	private String rptConfidencial;
	private Date   fechaRecepcion;
	private String estatus; 
	
	private Long   idRptConfidencial;
	private String tipoConducta;
	private String numeroContrato;
	private Long   solicitud;
	private String descripcion;
	private Long   idCalificaEstatus;
	private String inusualidad;
	private String dictamenResultado;
	
	private String fechaDictamen;
	private String usuario;
	
	
	public SqlRptAdminConfid() {
	}
	
	
	

	public SqlRptAdminConfid(Long idBitacoraConf, String rptConfidencial,
			Date fechaRecepcion, String estatus, Long idRptConfidencial,
			String tipoConducta, String numeroContrato, Long solicitud,
			String descripcion, Long idCalificaEstatus, String inusualidad,
			String dictamenResultado, String fechaDictamen, String usuario) {
		super();
		this.idBitacoraConf = idBitacoraConf;
		this.rptConfidencial = rptConfidencial;
		this.fechaRecepcion = fechaRecepcion;
		this.estatus = estatus;
		this.idRptConfidencial = idRptConfidencial;
		this.tipoConducta = tipoConducta;
		this.numeroContrato = numeroContrato;
		this.solicitud = solicitud;
		this.descripcion = descripcion;
		this.idCalificaEstatus = idCalificaEstatus;
		this.inusualidad = inusualidad;
		this.dictamenResultado = dictamenResultado;
		this.fechaDictamen = fechaDictamen;
		this.usuario = usuario;
	}




	public String getFechaDictamen() {
		return fechaDictamen;
	}

	public void setFechaDictamen(String fechaDictamen) {
		this.fechaDictamen = fechaDictamen;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getDictamenResultado() {
		return dictamenResultado;
	}
	public void setDictamenResultado(String dictamenResultado) {
		this.dictamenResultado = dictamenResultado;
	}
	public String getInusualidad() {
		return inusualidad;
	}
	public void setInusualidad(String inusualidad) {
		this.inusualidad = inusualidad;
	}
	public Long getIdCalificaEstatus() {
		return idCalificaEstatus;
	}
	public void setIdCalificaEstatus(Long idCalificaEstatus) {
		this.idCalificaEstatus = idCalificaEstatus;
	}
	public Long getIdRptConfidencial() {
		return idRptConfidencial;
	}
	public void setIdRptConfidencial(Long idRptConfidencial) {
		this.idRptConfidencial = idRptConfidencial;
	}
	public String getTipoConducta() {
		return tipoConducta;
	}
	public void setTipoConducta(String tipoConducta) {
		this.tipoConducta = tipoConducta;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getSolicitud() {
		return solicitud;
	}
	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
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
	
}
