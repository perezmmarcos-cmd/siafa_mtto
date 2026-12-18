package finanmadrid.persistencia.pojo.reportes;

public class SqlConsultaVentaCartera implements java.io.Serializable {
	private static final long serialVersionUID = -7820196227993506764L;
	
	private Long   identificador;
	private Long   idPeriodo;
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
	private Long   idSubEstatus;
	private String tipoCartera;
	
	private Double capital;
	private Double interes;
	private Double totalCartera;
	private Double iva;
	
	public SqlConsultaVentaCartera() {
		super();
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

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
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

	public Long getIdSubEstatus() {
		return idSubEstatus;
	}

	public void setIdSubEstatus(Long idSubEstatus) {
		this.idSubEstatus = idSubEstatus;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	

}
