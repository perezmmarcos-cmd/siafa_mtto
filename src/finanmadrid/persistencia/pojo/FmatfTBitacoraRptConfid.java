package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTBitacoraRptConfid  implements Serializable{
	private Long   idBitacoraConf;
	private FmatfTCatRptConfidencial fmatfTCatRptConfidencial;  
	private FmatfTCatInusualidadPrinci fmatfTCatInusualidadPrinci;
	private FmatfTCatCalificaEstatus fmatfTCatCalificaEstatus;
	private String numeroContrato;
	private Long   solicitud;
	private String descripcion;
	private Date   fecha;  
	private String dictamenResultado;
	private Date   fechaDictamen;
	private String usuario;
	
	public FmatfTBitacoraRptConfid() {
	}

	public FmatfTBitacoraRptConfid(Long idBitacoraConf) {
		this.idBitacoraConf = idBitacoraConf;

	}	
	
	public FmatfTBitacoraRptConfid(Long idBitacoraConf,
			FmatfTCatRptConfidencial fmatfTCatRptConfidencial,
			FmatfTCatInusualidadPrinci fmatfTCatInusualidadPrinci,
			FmatfTCatCalificaEstatus fmatfTCatCalificaEstatus,
			String numeroContrato, Long solicitud, String descripcion,
			Date fecha) {
		super();
		this.idBitacoraConf = idBitacoraConf;
		this.fmatfTCatRptConfidencial = fmatfTCatRptConfidencial;
		this.fmatfTCatInusualidadPrinci = fmatfTCatInusualidadPrinci;
		this.fmatfTCatCalificaEstatus = fmatfTCatCalificaEstatus;
		this.numeroContrato = numeroContrato;
		this.solicitud = solicitud;
		this.descripcion = descripcion;
		this.fecha = fecha;
	}

	public FmatfTCatCalificaEstatus getFmatfTCatCalificaEstatus() {
		return fmatfTCatCalificaEstatus;
	}

	public void setFmatfTCatCalificaEstatus(
			FmatfTCatCalificaEstatus fmatfTCatCalificaEstatus) {
		this.fmatfTCatCalificaEstatus = fmatfTCatCalificaEstatus;
	}

	public Long getIdBitacoraConf() {
		return idBitacoraConf;
	}

	public void setIdBitacoraConf(Long idBitacoraConf) {
		this.idBitacoraConf = idBitacoraConf;
	}

	public FmatfTCatRptConfidencial getFmatfTCatRptConfidencial() {
		return fmatfTCatRptConfidencial;
	}

	public void setFmatfTCatRptConfidencial(
			FmatfTCatRptConfidencial fmatfTCatRptConfidencial) {
		this.fmatfTCatRptConfidencial = fmatfTCatRptConfidencial;
	}

	public FmatfTCatInusualidadPrinci getFmatfTCatInusualidadPrinci() {
		return fmatfTCatInusualidadPrinci;
	}

	public void setFmatfTCatInusualidadPrinci(
			FmatfTCatInusualidadPrinci fmatfTCatInusualidadPrinci) {
		this.fmatfTCatInusualidadPrinci = fmatfTCatInusualidadPrinci;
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

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getDictamenResultado() {
		return dictamenResultado;
	}

	public void setDictamenResultado(String dictamenResultado) {
		this.dictamenResultado = dictamenResultado;
	}

	public Date getFechaDictamen() {
		return fechaDictamen;
	}

	public void setFechaDictamen(Date fechaDictamen) {
		this.fechaDictamen = fechaDictamen;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	
}
