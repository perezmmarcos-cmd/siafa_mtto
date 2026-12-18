package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTCuentaTercero implements java.io.Serializable{
	private Long 	idCuentaTercero;
	private Cotizaciones cotizaciones;
	private FmatfTCatEstatusCtatercero fmatfTCatEstatusCtatercero;
	private String  nombreTercero;
	private String  rfcTercero;
	private Date fechaEnvio; 
	private Long idBanco;
	private Long cveTipoCuenta;
	private String numCuenta;
	private String domiciliado;
	
	public FmatfTCuentaTercero() {

	}
	
	public FmatfTCuentaTercero(Long idCuentaTercero) {
		super();
		this.idCuentaTercero = idCuentaTercero;
	}

	public FmatfTCuentaTercero(Long idCuentaTercero, Cotizaciones cotizaciones,
			FmatfTCatEstatusCtatercero fmatfTCatEstatusCtatercero,
			String nombreTercero, String rfcTercero, Date fechaEnvio) {
		super();
		this.idCuentaTercero = idCuentaTercero;
		this.cotizaciones = cotizaciones;
		this.fmatfTCatEstatusCtatercero = fmatfTCatEstatusCtatercero;
		this.nombreTercero = nombreTercero;
		this.rfcTercero = rfcTercero;
		this.fechaEnvio = fechaEnvio;
	}

	public Long getIdCuentaTercero() {
		return idCuentaTercero;
	}

	public void setIdCuentaTercero(Long idCuentaTercero) {
		this.idCuentaTercero = idCuentaTercero;
	}

	public Cotizaciones getCotizaciones() {
		return cotizaciones;
	}

	public void setCotizaciones(Cotizaciones cotizaciones) {
		this.cotizaciones = cotizaciones;
	}

	public FmatfTCatEstatusCtatercero getFmatfTCatEstatusCtatercero() {
		return fmatfTCatEstatusCtatercero;
	}

	public void setFmatfTCatEstatusCtatercero(
			FmatfTCatEstatusCtatercero fmatfTCatEstatusCtatercero) {
		this.fmatfTCatEstatusCtatercero = fmatfTCatEstatusCtatercero;
	}

	public String getNombreTercero() {
		return nombreTercero;
	}

	public void setNombreTercero(String nombreTercero) {
		this.nombreTercero = nombreTercero;
	}

	public String getRfcTercero() {
		return rfcTercero;
	}

	public void setRfcTercero(String rfcTercero) {
		this.rfcTercero = rfcTercero;
	}

	public Date getFechaEnvio() {
		return fechaEnvio;
	}

	public void setFechaEnvio(Date fechaEnvio) {
		this.fechaEnvio = fechaEnvio;
	}

	public Long getIdBanco() {
		return idBanco;
	}

	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}

	public Long getCveTipoCuenta() {
		return cveTipoCuenta;
	}

	public void setCveTipoCuenta(Long cveTipoCuenta) {
		this.cveTipoCuenta = cveTipoCuenta;
	}

	public String getNumCuenta() {
		return numCuenta;
	}

	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}

	public String getDomiciliado() {
		return domiciliado;
	}

	public void setDomiciliado(String domiciliado) {
		this.domiciliado = domiciliado;
	}

}
