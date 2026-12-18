package finanmadrid.persistencia.pojo;

import java.util.Date;


public class FmatfTSCI implements java.io.Serializable{
	private static final long serialVersionUID = 1L;
	private Long        idBitacotaSci;
	private Long        idPeriodoPoliza;
	private String      periodoPoliza;
	private Long        consecutivoPoliza;
	private String      usuario;
	private Date        fechaCreacion;
	private String      estatusGenerar;
	private CatProcesos catProcesos;
	
	public FmatfTSCI() {
		super();
	}

	public FmatfTSCI(Long idBitacotaSci) {
		this.idBitacotaSci = idBitacotaSci;

	}

	public FmatfTSCI(Long idBitacotaSci, Long idPeriodoPoliza, String periodoPoliza,
			Long consecutivoPoliza, String usuario, Date fechaCreacion,
			String estatusGenerar, CatProcesos catProcesos) {
		super();
		this.idBitacotaSci = idBitacotaSci;
		this.idPeriodoPoliza = idPeriodoPoliza;
		this.periodoPoliza = periodoPoliza;
		this.consecutivoPoliza = consecutivoPoliza;
		this.usuario = usuario;
		this.fechaCreacion = fechaCreacion;
		this.estatusGenerar = estatusGenerar;
		this.catProcesos = catProcesos;
	}

	public CatProcesos getCatProcesos() {
		return catProcesos;
	}

	public void setCatProcesos(CatProcesos catProcesos) {
		this.catProcesos = catProcesos;
	}

	public Long getIdPeriodoPoliza() {
		return idPeriodoPoliza;
	}

	public void setIdPeriodoPoliza(Long idPeriodoPoliza) {
		this.idPeriodoPoliza = idPeriodoPoliza;
	}

	public Long getConsecutivoPoliza() {
		return consecutivoPoliza;
	}

	public void setConsecutivoPoliza(Long consecutivoPoliza) {
		this.consecutivoPoliza = consecutivoPoliza;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getPeriodoPoliza() {
		return periodoPoliza;
	}

	public void setPeriodoPoliza(String periodoPoliza) {
		this.periodoPoliza = periodoPoliza;
	}

	public Long getIdBitacotaSci() {
		return idBitacotaSci;
	}

	public void setIdBitacotaSci(Long idBitacotaSci) {
		this.idBitacotaSci = idBitacotaSci;
	}

	public String getEstatusGenerar() {
		return estatusGenerar;
	}

	public void setEstatusGenerar(String estatusGenerar) {
		this.estatusGenerar = estatusGenerar;
	}
	
	
}