package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlRptPagoComisiones implements Serializable {
	private static final long serialVersionUID = 3581420969220164968L;

	private Long contrato;
	
	private String excentoIva;
	private Double  tasaIva;
	private String tipoCartera;
	
	private Double financiadoAuto;
	private Double localizador;
	private Double mttoFinanciado;
	private Double interes;
	private Long plazo;
	private Double tasa;
	private Double tasaApertura;
	private Double comisionPrescriptor;
	private Double comisionInicial;
//	private Double comisionPagada;
	
	private Double importePercibido;
	private Double ivaAcreditable;
	private Double ivaRetenido;
	private Double isrRetenido;
	private Double isrAsimilado;
	private Double isrSimplificado;
	private Double importeTotal;
	
	
	public SqlRptPagoComisiones() {
		super();
	}
	
	public SqlRptPagoComisiones(Long contrato, Double financiadoAuto, Double localizador, Double mttoFinanciado, Double interes, Long plazo, Double tasa, Double tasaApertura,
			Double comisionPrescriptor, Double comisionInicial) {
		super();
		this.contrato = contrato;
		this.financiadoAuto = financiadoAuto;
		this.localizador = localizador;
		this.mttoFinanciado = mttoFinanciado;
		this.interes = interes;
		this.plazo = plazo;
		this.tasa = tasa;
		this.tasaApertura = tasaApertura;
		this.comisionPrescriptor = comisionPrescriptor;
		this.comisionInicial = comisionInicial;
	}


	public Long getContrato() {
		return contrato;
	}
	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}
	public Double getFinanciadoAuto() {
		return financiadoAuto;
	}
	public void setFinanciadoAuto(Double financiadoAuto) {
		this.financiadoAuto = financiadoAuto;
	}
	public Double getLocalizador() {
		return localizador;
	}
	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}
	public Double getMttoFinanciado() {
		return mttoFinanciado;
	}
	public void setMttoFinanciado(Double mttoFinanciado) {
		this.mttoFinanciado = mttoFinanciado;
	}
	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public Double getTasa() {
		return tasa;
	}
	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}
	public Double getTasaApertura() {
		return tasaApertura;
	}
	public void setTasaApertura(Double tasaApertura) {
		this.tasaApertura = tasaApertura;
	}
	public Double getComisionPrescriptor() {
		return comisionPrescriptor;
	}
	public void setComisionPrescriptor(Double comisionPrescriptor) {
		this.comisionPrescriptor = comisionPrescriptor;
	}
	public Double getComisionInicial() {
		return comisionInicial;
	}
	public void setComisionInicial(Double comisionInicial) {
		this.comisionInicial = comisionInicial;
	}

	public String getExcentoIva() {
		return excentoIva;
	}

	public void setExcentoIva(String excentoIva) {
		this.excentoIva = excentoIva;
	}

	public Double getTasaIva() {
		return tasaIva;
	}

	public void setTasaIva(Double tasaIva) {
		this.tasaIva = tasaIva;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public Double getImportePercibido() {
		return importePercibido;
	}

	public void setImportePercibido(Double importePercibido) {
		this.importePercibido = importePercibido;
	}

	public Double getIvaAcreditable() {
		return ivaAcreditable;
	}

	public void setIvaAcreditable(Double ivaAcreditable) {
		this.ivaAcreditable = ivaAcreditable;
	}

	public Double getIvaRetenido() {
		return ivaRetenido;
	}

	public void setIvaRetenido(Double ivaRetenido) {
		this.ivaRetenido = ivaRetenido;
	}

	public Double getIsrRetenido() {
		return isrRetenido;
	}

	public void setIsrRetenido(Double isrRetenido) {
		this.isrRetenido = isrRetenido;
	}

	public Double getImporteTotal() {
		return importeTotal;
	}

	public void setImporteTotal(Double importeTotal) {
		this.importeTotal = importeTotal;
	}

	public Double getIsrAsimilado() {
		return isrAsimilado;
	}

	public void setIsrAsimilado(Double isrAsimilado) {
		this.isrAsimilado = isrAsimilado;
	}

	public Double getIsrSimplificado() {
		return isrSimplificado;
	}

	public void setIsrSimplificado(Double isrSimplificado) {
		this.isrSimplificado = isrSimplificado;
	}

}
