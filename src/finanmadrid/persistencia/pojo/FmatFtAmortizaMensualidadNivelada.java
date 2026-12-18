package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatFtAmortizaMensualidadNivelada implements java.io.Serializable {

	private Long idAmortizaMensualidadNivelada;
	private Operaciones operaciones;
	private ProspectoOperaciones prospectoOperaciones;
	private FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza;
	private Long numeroRecibo;
	private Date fechaInicio;
	private Date fechaFinal;
	private Double insoluto;
	private Double amortizacion;
	private Double interes;
	private Double iva;
	private Double extra;
	private FmatFtCatProcesoMensNivelada fmatFtCatProcesoMensNivelada;
	private Long conteoEjecucion;
	
	private CatStatusRecibo catStatusRecibo;
	private CatTiposAmortizacion catTiposAmortizacion;
	private String provision;
	private Double comisionApertura;
	private Double comisionCedida;

	
	
	
	public FmatFtAmortizaMensualidadNivelada() {
		super();
	}

	public FmatFtAmortizaMensualidadNivelada(Long idAmortizaMensualidadNivelada, Operaciones operaciones,
			ProspectoOperaciones prospectoOperaciones, FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza,
			Long numeroRecibo, Date fechaInicio, Date fechaFinal, Double insoluto, Double amortizacion, Double interes,
			Double iva, Double extra, FmatFtCatProcesoMensNivelada fmatFtCatProcesoMensNivelada, Long conteoEjecucion,
			CatStatusRecibo catStatusRecibo, CatTiposAmortizacion catTiposAmortizacion, String provision,
			Double comisionApertura, Double comisionCedida) {
		super();
		this.idAmortizaMensualidadNivelada = idAmortizaMensualidadNivelada;
		this.operaciones = operaciones;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
		this.numeroRecibo = numeroRecibo;
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
		this.insoluto = insoluto;
		this.amortizacion = amortizacion;
		this.interes = interes;
		this.iva = iva;
		this.extra = extra;
		this.fmatFtCatProcesoMensNivelada = fmatFtCatProcesoMensNivelada;
		this.conteoEjecucion = conteoEjecucion;
		this.catStatusRecibo = catStatusRecibo;
		this.catTiposAmortizacion = catTiposAmortizacion;
		this.provision = provision;
		this.comisionApertura = comisionApertura;
		this.comisionCedida = comisionCedida;
	}

	public Long getIdAmortizaMensualidadNivelada() {
		return idAmortizaMensualidadNivelada;
	}

	public void setIdAmortizaMensualidadNivelada(Long idAmortizaMensualidadNivelada) {
		this.idAmortizaMensualidadNivelada = idAmortizaMensualidadNivelada;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public FmatfTCatAccesorioAmortiza getFmatfTCatAccesorioAmortiza() {
		return fmatfTCatAccesorioAmortiza;
	}

	public void setFmatfTCatAccesorioAmortiza(FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza) {
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Date getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(Date fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	public Double getAmortizacion() {
		return amortizacion;
	}

	public void setAmortizacion(Double amortizacion) {
		this.amortizacion = amortizacion;
	}

	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Double getExtra() {
		return extra;
	}

	public void setExtra(Double extra) {
		this.extra = extra;
	}

	public FmatFtCatProcesoMensNivelada getFmatFtCatProcesoMensNivelada() {
		return fmatFtCatProcesoMensNivelada;
	}

	public void setFmatFtCatProcesoMensNivelada(FmatFtCatProcesoMensNivelada fmatFtCatProcesoMensNivelada) {
		this.fmatFtCatProcesoMensNivelada = fmatFtCatProcesoMensNivelada;
	}

	public Long getConteoEjecucion() {
		return conteoEjecucion;
	}

	public void setConteoEjecucion(Long conteoEjecucion) {
		this.conteoEjecucion = conteoEjecucion;
	}

	public CatStatusRecibo getCatStatusRecibo() {
		return catStatusRecibo;
	}

	public void setCatStatusRecibo(CatStatusRecibo catStatusRecibo) {
		this.catStatusRecibo = catStatusRecibo;
	}

	public CatTiposAmortizacion getCatTiposAmortizacion() {
		return catTiposAmortizacion;
	}

	public void setCatTiposAmortizacion(CatTiposAmortizacion catTiposAmortizacion) {
		this.catTiposAmortizacion = catTiposAmortizacion;
	}

	public String getProvision() {
		return provision;
	}

	public void setProvision(String provision) {
		this.provision = provision;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getComisionCedida() {
		return comisionCedida;
	}

	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}
	
	
}