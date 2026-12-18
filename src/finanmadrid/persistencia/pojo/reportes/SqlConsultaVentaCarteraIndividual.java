package finanmadrid.persistencia.pojo.reportes;

public class SqlConsultaVentaCarteraIndividual implements java.io.Serializable {
	private static final long serialVersionUID = -2548830556992427874L;

	private Long   idOper;
	private Long   idPeriodo;
	private Long   idSubEstatus;

	private String numeroContrato;
	private String cliente;
	private String rfc;
	private String tipoCartera;
	private String etapa;
	
	private Double capital;
	private Double interes;
	private Double totalCartera;
	private Double iva;

	private String fechaActivacion;
	private String fechaFirma;
	
	private String fechaVencimiento;
	private Long totalRecibos;
	private Double tasaBase;
	private Long diasAtraso;
	
	private Double comisionApertura;
	private Double ivaComisionApertura;
	private Double capitalVigenteNoExigible;
	private Double capitalVigenteExigible;
	private Double capitalVencidoNoExigible;
	private Double capitalVencidoExigible;
	private Double interesVigenteNoExigible;
	private Double interesVigenteExigible;
	private Double interesVencidoNoExigible;
	private Double interesVencidoExigible;
	private Double ivaVigenteNoExigible;
	private Double ivaVigenteExigible;
	private Double ivaVencidoNoExigible;
	private Double ivaVencidoExigible;
	private Double comisionInteresDiferidoVigenteNoExigible;
	private Double comisionInteresDiferidoVigenteExigible;
	private Double comisionInteresDiferidoVencidoNoExigible;
	private Double comisionInteresDiferidoVencidoExigible;
	private Double comisionIvaDiferidoVigenteNoExigible;
	private Double comisionIvaDiferidoVigenteExigible;
	private Double comisionIvaDiferidoVencidoNoExigible;
	private Double comisionIvaDiferidoVencidoExigible;
	private Double comisionPorCobrar;
	private Double ivaComisionPorCobrar;
	private Double montoReserva;
	private String propietario;
	private String ventaCarteraEstatus;
	private String estatus;
	

	
	public SqlConsultaVentaCarteraIndividual() {
		super();
	}

	public SqlConsultaVentaCarteraIndividual(Long idOper, Long idPeriodo, Long idSubEstatus, String numeroContrato,
			String cliente, String rfc, String tipoCartera, String etapa, Double capital, Double interes,
			Double totalCartera, Double iva, String fechaActivacion, String fechaFirma, String fechaVencimiento,
			Long totalRecibos, Double tasaBase, Long diasAtraso, Double comisionApertura, Double ivaComisionApertura,
			Double capitalVigenteNoExigible, Double capitalVigenteExigible, Double capitalVencidoNoExigible,
			Double capitalVencidoExigible, Double interesVigenteNoExigible, Double interesVigenteExigible,
			Double interesVencidoNoExigible, Double interesVencidoExigible, Double ivaVigenteNoExigible,
			Double ivaVigenteExigible, Double ivaVencidoNoExigible, Double ivaVencidoExigible,
			Double comisionInteresDiferidoVigenteNoExigible, Double comisionInteresDiferidoVigenteExigible,
			Double comisionInteresDiferidoVencidoNoExigible, Double comisionInteresDiferidoVencidoExigible,
			Double comisionIvaDiferidoVigenteNoExigible, Double comisionIvaDiferidoVigenteExigible,
			Double comisionIvaDiferidoVencidoNoExigible, Double comisionIvaDiferidoVencidoExigible,
			Double comisionPorCobrar, Double ivaComisionPorCobrar, Double montoReserva, String propietario,
			String ventaCarteraEstatus, String estatus) {
		super();
		this.idOper = idOper;
		this.idPeriodo = idPeriodo;
		this.idSubEstatus = idSubEstatus;
		this.numeroContrato = numeroContrato;
		this.cliente = cliente;
		this.rfc = rfc;
		this.tipoCartera = tipoCartera;
		this.etapa = etapa;
		this.capital = capital;
		this.interes = interes;
		this.totalCartera = totalCartera;
		this.iva = iva;
		this.fechaActivacion = fechaActivacion;
		this.fechaFirma = fechaFirma;
		this.fechaVencimiento = fechaVencimiento;
		this.totalRecibos = totalRecibos;
		this.tasaBase = tasaBase;
		this.diasAtraso = diasAtraso;
		this.comisionApertura = comisionApertura;
		this.ivaComisionApertura = ivaComisionApertura;
		this.capitalVigenteNoExigible = capitalVigenteNoExigible;
		this.capitalVigenteExigible = capitalVigenteExigible;
		this.capitalVencidoNoExigible = capitalVencidoNoExigible;
		this.capitalVencidoExigible = capitalVencidoExigible;
		this.interesVigenteNoExigible = interesVigenteNoExigible;
		this.interesVigenteExigible = interesVigenteExigible;
		this.interesVencidoNoExigible = interesVencidoNoExigible;
		this.interesVencidoExigible = interesVencidoExigible;
		this.ivaVigenteNoExigible = ivaVigenteNoExigible;
		this.ivaVigenteExigible = ivaVigenteExigible;
		this.ivaVencidoNoExigible = ivaVencidoNoExigible;
		this.ivaVencidoExigible = ivaVencidoExigible;
		this.comisionInteresDiferidoVigenteNoExigible = comisionInteresDiferidoVigenteNoExigible;
		this.comisionInteresDiferidoVigenteExigible = comisionInteresDiferidoVigenteExigible;
		this.comisionInteresDiferidoVencidoNoExigible = comisionInteresDiferidoVencidoNoExigible;
		this.comisionInteresDiferidoVencidoExigible = comisionInteresDiferidoVencidoExigible;
		this.comisionIvaDiferidoVigenteNoExigible = comisionIvaDiferidoVigenteNoExigible;
		this.comisionIvaDiferidoVigenteExigible = comisionIvaDiferidoVigenteExigible;
		this.comisionIvaDiferidoVencidoNoExigible = comisionIvaDiferidoVencidoNoExigible;
		this.comisionIvaDiferidoVencidoExigible = comisionIvaDiferidoVencidoExigible;
		this.comisionPorCobrar = comisionPorCobrar;
		this.ivaComisionPorCobrar = ivaComisionPorCobrar;
		this.montoReserva = montoReserva;
		this.propietario = propietario;
		this.ventaCarteraEstatus = ventaCarteraEstatus;
		this.estatus = estatus;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}



	public Long getIdPeriodo() {
		return idPeriodo;
	}



	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}



	public Long getIdSubEstatus() {
		return idSubEstatus;
	}



	public void setIdSubEstatus(Long idSubEstatus) {
		this.idSubEstatus = idSubEstatus;
	}



	public String getNumeroContrato() {
		return numeroContrato;
	}



	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}



	public String getCliente() {
		return cliente;
	}



	public void setCliente(String cliente) {
		this.cliente = cliente;
	}



	public String getRfc() {
		return rfc;
	}



	public void setRfc(String rfc) {
		this.rfc = rfc;
	}



	public String getTipoCartera() {
		return tipoCartera;
	}



	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}



	public String getEtapa() {
		return etapa;
	}



	public void setEtapa(String etapa) {
		this.etapa = etapa;
	}



	public Double getCapital() {
		return capital;
	}



	public void setCapital(Double capital) {
		this.capital = capital;
	}



	public Double getInteres() {
		return interes;
	}



	public void setInteres(Double interes) {
		this.interes = interes;
	}



	public Double getTotalCartera() {
		return totalCartera;
	}



	public void setTotalCartera(Double totalCartera) {
		this.totalCartera = totalCartera;
	}



	public Double getIva() {
		return iva;
	}



	public void setIva(Double iva) {
		this.iva = iva;
	}



	public String getFechaActivacion() {
		return fechaActivacion;
	}



	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}



	public String getFechaFirma() {
		return fechaFirma;
	}



	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}



	public String getFechaVencimiento() {
		return fechaVencimiento;
	}



	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}



	public Long getTotalRecibos() {
		return totalRecibos;
	}



	public void setTotalRecibos(Long totalRecibos) {
		this.totalRecibos = totalRecibos;
	}



	public Double getTasaBase() {
		return tasaBase;
	}



	public void setTasaBase(Double tasaBase) {
		this.tasaBase = tasaBase;
	}



	public Long getDiasAtraso() {
		return diasAtraso;
	}



	public void setDiasAtraso(Long diasAtraso) {
		this.diasAtraso = diasAtraso;
	}



	public Double getComisionApertura() {
		return comisionApertura;
	}



	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}



	public Double getIvaComisionApertura() {
		return ivaComisionApertura;
	}



	public void setIvaComisionApertura(Double ivaComisionApertura) {
		this.ivaComisionApertura = ivaComisionApertura;
	}



	public Double getCapitalVigenteNoExigible() {
		return capitalVigenteNoExigible;
	}



	public void setCapitalVigenteNoExigible(Double capitalVigenteNoExigible) {
		this.capitalVigenteNoExigible = capitalVigenteNoExigible;
	}



	public Double getCapitalVigenteExigible() {
		return capitalVigenteExigible;
	}



	public void setCapitalVigenteExigible(Double capitalVigenteExigible) {
		this.capitalVigenteExigible = capitalVigenteExigible;
	}



	public Double getCapitalVencidoNoExigible() {
		return capitalVencidoNoExigible;
	}



	public void setCapitalVencidoNoExigible(Double capitalVencidoNoExigible) {
		this.capitalVencidoNoExigible = capitalVencidoNoExigible;
	}



	public Double getCapitalVencidoExigible() {
		return capitalVencidoExigible;
	}



	public void setCapitalVencidoExigible(Double capitalVencidoExigible) {
		this.capitalVencidoExigible = capitalVencidoExigible;
	}



	public Double getInteresVigenteNoExigible() {
		return interesVigenteNoExigible;
	}



	public void setInteresVigenteNoExigible(Double interesVigenteNoExigible) {
		this.interesVigenteNoExigible = interesVigenteNoExigible;
	}



	public Double getInteresVigenteExigible() {
		return interesVigenteExigible;
	}



	public void setInteresVigenteExigible(Double interesVigenteExigible) {
		this.interesVigenteExigible = interesVigenteExigible;
	}



	public Double getInteresVencidoNoExigible() {
		return interesVencidoNoExigible;
	}



	public void setInteresVencidoNoExigible(Double interesVencidoNoExigible) {
		this.interesVencidoNoExigible = interesVencidoNoExigible;
	}



	public Double getInteresVencidoExigible() {
		return interesVencidoExigible;
	}



	public void setInteresVencidoExigible(Double interesVencidoExigible) {
		this.interesVencidoExigible = interesVencidoExigible;
	}



	public Double getIvaVigenteNoExigible() {
		return ivaVigenteNoExigible;
	}



	public void setIvaVigenteNoExigible(Double ivaVigenteNoExigible) {
		this.ivaVigenteNoExigible = ivaVigenteNoExigible;
	}



	public Double getIvaVigenteExigible() {
		return ivaVigenteExigible;
	}



	public void setIvaVigenteExigible(Double ivaVigenteExigible) {
		this.ivaVigenteExigible = ivaVigenteExigible;
	}



	public Double getIvaVencidoNoExigible() {
		return ivaVencidoNoExigible;
	}



	public void setIvaVencidoNoExigible(Double ivaVencidoNoExigible) {
		this.ivaVencidoNoExigible = ivaVencidoNoExigible;
	}



	public Double getIvaVencidoExigible() {
		return ivaVencidoExigible;
	}



	public void setIvaVencidoExigible(Double ivaVencidoExigible) {
		this.ivaVencidoExigible = ivaVencidoExigible;
	}



	public Double getComisionInteresDiferidoVigenteNoExigible() {
		return comisionInteresDiferidoVigenteNoExigible;
	}



	public void setComisionInteresDiferidoVigenteNoExigible(Double comisionInteresDiferidoVigenteNoExigible) {
		this.comisionInteresDiferidoVigenteNoExigible = comisionInteresDiferidoVigenteNoExigible;
	}



	public Double getComisionInteresDiferidoVigenteExigible() {
		return comisionInteresDiferidoVigenteExigible;
	}



	public void setComisionInteresDiferidoVigenteExigible(Double comisionInteresDiferidoVigenteExigible) {
		this.comisionInteresDiferidoVigenteExigible = comisionInteresDiferidoVigenteExigible;
	}



	public Double getComisionInteresDiferidoVencidoNoExigible() {
		return comisionInteresDiferidoVencidoNoExigible;
	}



	public void setComisionInteresDiferidoVencidoNoExigible(Double comisionInteresDiferidoVencidoNoExigible) {
		this.comisionInteresDiferidoVencidoNoExigible = comisionInteresDiferidoVencidoNoExigible;
	}



	public Double getComisionInteresDiferidoVencidoExigible() {
		return comisionInteresDiferidoVencidoExigible;
	}



	public void setComisionInteresDiferidoVencidoExigible(Double comisionInteresDiferidoVencidoExigible) {
		this.comisionInteresDiferidoVencidoExigible = comisionInteresDiferidoVencidoExigible;
	}



	public Double getComisionIvaDiferidoVigenteNoExigible() {
		return comisionIvaDiferidoVigenteNoExigible;
	}



	public void setComisionIvaDiferidoVigenteNoExigible(Double comisionIvaDiferidoVigenteNoExigible) {
		this.comisionIvaDiferidoVigenteNoExigible = comisionIvaDiferidoVigenteNoExigible;
	}



	public Double getComisionIvaDiferidoVigenteExigible() {
		return comisionIvaDiferidoVigenteExigible;
	}



	public void setComisionIvaDiferidoVigenteExigible(Double comisionIvaDiferidoVigenteExigible) {
		this.comisionIvaDiferidoVigenteExigible = comisionIvaDiferidoVigenteExigible;
	}



	public Double getComisionIvaDiferidoVencidoNoExigible() {
		return comisionIvaDiferidoVencidoNoExigible;
	}



	public void setComisionIvaDiferidoVencidoNoExigible(Double comisionIvaDiferidoVencidoNoExigible) {
		this.comisionIvaDiferidoVencidoNoExigible = comisionIvaDiferidoVencidoNoExigible;
	}



	public Double getComisionIvaDiferidoVencidoExigible() {
		return comisionIvaDiferidoVencidoExigible;
	}



	public void setComisionIvaDiferidoVencidoExigible(Double comisionIvaDiferidoVencidoExigible) {
		this.comisionIvaDiferidoVencidoExigible = comisionIvaDiferidoVencidoExigible;
	}



	public Double getComisionPorCobrar() {
		return comisionPorCobrar;
	}



	public void setComisionPorCobrar(Double comisionPorCobrar) {
		this.comisionPorCobrar = comisionPorCobrar;
	}



	public Double getIvaComisionPorCobrar() {
		return ivaComisionPorCobrar;
	}



	public void setIvaComisionPorCobrar(Double ivaComisionPorCobrar) {
		this.ivaComisionPorCobrar = ivaComisionPorCobrar;
	}



	public Double getMontoReserva() {
		return montoReserva;
	}



	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}


	public String getPropietario() {
		return propietario;
	}


	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}







	public String getVentaCarteraEstatus() {
		return ventaCarteraEstatus;
	}







	public void setVentaCarteraEstatus(String ventaCarteraEstatus) {
		this.ventaCarteraEstatus = ventaCarteraEstatus;
	}
	
	
	

}
