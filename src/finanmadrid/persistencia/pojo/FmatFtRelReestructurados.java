package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatFtRelReestructurados implements java.io.Serializable {
	private Long idReestructura;
	private Operaciones operaciones;
	private ProspectoOperaciones prospectoOperaciones;
	private Double importeFinanciado;
	private Long plazoReestructura;
	private Long plazoIncrementado;
	private Double tasaReestructura;
	private Date fecha;
	
	private Double importePrincipal;
	private Double importeSeguroVida;
	private Double importeSeguroAuto;
	private Double importeComiApertura;
	private Double importeIvaApertura;
	
	private Double importeCovidInteres;
	private Double importeCovidIva;
	
	private Long cveTarifa;
	private String periodoMesAnio;
	
	private Double mensualidadNormal;
	private Double mensualidadCovid;
	private Date   fechaVencimiento;
	
	private String aprobacionCredito;

	

	public FmatFtRelReestructurados(Long idReestructura,
			Operaciones operaciones, ProspectoOperaciones prospectoOperaciones,
			Double importeFinanciado, Long plazoReestructura,
			Long plazoIncrementado, Double tasaReestructura, Date fecha,
			Double importePrincipal, Double importeSeguroVida,
			Double importeSeguroAuto, Double importeComiApertura,
			Double importeIvaApertura, Double importeCovidInteres,
			Double importeCovidIva, Long cveTarifa, String periodoMesAnio,
			Double mensualidadNormal, Double mensualidadCovid,
			Date fechaVencimiento, String aprobacionCredito) {
		super();
		this.idReestructura = idReestructura;
		this.operaciones = operaciones;
		this.prospectoOperaciones = prospectoOperaciones;
		this.importeFinanciado = importeFinanciado;
		this.plazoReestructura = plazoReestructura;
		this.plazoIncrementado = plazoIncrementado;
		this.tasaReestructura = tasaReestructura;
		this.fecha = fecha;
		this.importePrincipal = importePrincipal;
		this.importeSeguroVida = importeSeguroVida;
		this.importeSeguroAuto = importeSeguroAuto;
		this.importeComiApertura = importeComiApertura;
		this.importeIvaApertura = importeIvaApertura;
		this.importeCovidInteres = importeCovidInteres;
		this.importeCovidIva = importeCovidIva;
		this.cveTarifa = cveTarifa;
		this.periodoMesAnio = periodoMesAnio;
		this.mensualidadNormal = mensualidadNormal;
		this.mensualidadCovid = mensualidadCovid;
		this.fechaVencimiento = fechaVencimiento;
		this.aprobacionCredito = aprobacionCredito;
	}

	public FmatFtRelReestructurados() {

	}
	
	public String getAprobacionCredito() {
		return aprobacionCredito;
	}

	public void setAprobacionCredito(String aprobacionCredito) {
		this.aprobacionCredito = aprobacionCredito;
	}

	public Double getMensualidadNormal() {
		return mensualidadNormal;
	}


	public void setMensualidadNormal(Double mensualidadNormal) {
		this.mensualidadNormal = mensualidadNormal;
	}


	public Double getMensualidadCovid() {
		return mensualidadCovid;
	}


	public void setMensualidadCovid(Double mensualidadCovid) {
		this.mensualidadCovid = mensualidadCovid;
	}


	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}


	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}


	public String getPeriodoMesAnio() {
		return periodoMesAnio;
	}

	public void setPeriodoMesAnio(String periodoMesAnio) {
		this.periodoMesAnio = periodoMesAnio;
	}

	public Long getCveTarifa() {
		return cveTarifa;
	}


	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}


	public Long getPlazoIncrementado() {
		return plazoIncrementado;
	}


	public void setPlazoIncrementado(Long plazoIncrementado) {
		this.plazoIncrementado = plazoIncrementado;
	}


	public Double getImporteCovidInteres() {
		return importeCovidInteres;
	}

	public void setImporteCovidInteres(Double importeCovidInteres) {
		this.importeCovidInteres = importeCovidInteres;
	}

	public Double getImporteCovidIva() {
		return importeCovidIva;
	}

	public void setImporteCovidIva(Double importeCovidIva) {
		this.importeCovidIva = importeCovidIva;
	}

	public Double getImportePrincipal() {
		return importePrincipal;
	}

	public void setImportePrincipal(Double importePrincipal) {
		this.importePrincipal = importePrincipal;
	}

	public Double getImporteSeguroVida() {
		return importeSeguroVida;
	}

	public void setImporteSeguroVida(Double importeSeguroVida) {
		this.importeSeguroVida = importeSeguroVida;
	}


	public Double getImporteSeguroAuto() {
		return importeSeguroAuto;
	}


	public void setImporteSeguroAuto(Double importeSeguroAuto) {
		this.importeSeguroAuto = importeSeguroAuto;
	}


	public Double getImporteComiApertura() {
		return importeComiApertura;
	}


	public void setImporteComiApertura(Double importeComiApertura) {
		this.importeComiApertura = importeComiApertura;
	}


	public Double getImporteIvaApertura() {
		return importeIvaApertura;
	}

	public void setImporteIvaApertura(Double importeIvaApertura) {
		this.importeIvaApertura = importeIvaApertura;
	}

	public Double getTasaReestructura() {
		return tasaReestructura;
	}

	public void setTasaReestructura(Double tasaReestructura) {
		this.tasaReestructura = tasaReestructura;
	}


	public Double getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	public Long getPlazoReestructura() {
		return plazoReestructura;
	}

	public void setPlazoReestructura(Long plazoReestructura) {
		this.plazoReestructura = plazoReestructura;
	}


	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Long getIdReestructura() {
		return idReestructura;
	}
	public void setIdReestructura(Long idReestructura) {
		this.idReestructura = idReestructura;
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

	
	
	
}