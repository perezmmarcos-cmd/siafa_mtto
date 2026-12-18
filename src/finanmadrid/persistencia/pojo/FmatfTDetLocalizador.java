package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatfTDetLocalizador implements java.io.Serializable {
	private static final long serialVersionUID = 745991574218287198L;
	
	private Long idProsOper;
	private Date fechaInstalacion;
	private Date fechaCaptura;
	private String nombreContacto;
	private Integer tipoDomicilio;
	private FmatFtCatLocalizadorInstala fmatFtCatLocalizadorInstala;
	private Long idDomicilio;
	private Long idDomicilioOtros;
	private String usuario;
	private String acceso;
	
	public FmatfTDetLocalizador(Long idProsOper, Date fechaInstalacion, Date fechaCaptura, String nombreContacto,
			Integer tipoDomicilio, FmatFtCatLocalizadorInstala fmatFtCatLocalizadorInstala, Long idDomicilio,
			Long idDomicilioOtros, String usuario, String acceso) {
		super();
		this.idProsOper = idProsOper;
		this.fechaInstalacion = fechaInstalacion;
		this.fechaCaptura = fechaCaptura;
		this.nombreContacto = nombreContacto;
		this.tipoDomicilio = tipoDomicilio;
		this.fmatFtCatLocalizadorInstala = fmatFtCatLocalizadorInstala;
		this.idDomicilio = idDomicilio;
		this.idDomicilioOtros = idDomicilioOtros;
		this.usuario = usuario;
		this.acceso = acceso;
	}

	public FmatfTDetLocalizador() {
	
	}
	

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getAcceso() {
		return acceso;
	}

	public void setAcceso(String acceso) {
		this.acceso = acceso;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Date getFechaInstalacion() {
		return fechaInstalacion;
	}

	public void setFechaInstalacion(Date fechaInstalacion) {
		this.fechaInstalacion = fechaInstalacion;
	}

	public Date getFechaCaptura() {
		return fechaCaptura;
	}

	public void setFechaCaptura(Date fechaCaptura) {
		this.fechaCaptura = fechaCaptura;
	}

	public String getNombreContacto() {
		return nombreContacto;
	}

	public void setNombreContacto(String nombreContacto) {
		this.nombreContacto = nombreContacto;
	}

	public Integer getTipoDomicilio() {
		return tipoDomicilio;
	}

	public void setTipoDomicilio(Integer tipoDomicilio) {
		this.tipoDomicilio = tipoDomicilio;
	}
	
	public FmatFtCatLocalizadorInstala getFmatFtCatLocalizadorInstala() {
		return fmatFtCatLocalizadorInstala;
	}

	public void setFmatFtCatLocalizadorInstala(FmatFtCatLocalizadorInstala fmatFtCatLocalizadorInstala) {
		this.fmatFtCatLocalizadorInstala = fmatFtCatLocalizadorInstala;
	}

	public Long getIdDomicilio() {
		return idDomicilio;
	}

	public void setIdDomicilio(Long idDomicilio) {
		this.idDomicilio = idDomicilio;
	}

	public Long getIdDomicilioOtros() {
		return idDomicilioOtros;
	}

	public void setIdDomicilioOtros(Long idDomicilioOtros) {
		this.idDomicilioOtros = idDomicilioOtros;
	}


}