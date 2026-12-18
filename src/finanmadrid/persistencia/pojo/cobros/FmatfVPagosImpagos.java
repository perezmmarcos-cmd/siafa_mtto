package finanmadrid.persistencia.pojo.cobros;

import java.math.BigDecimal;
import java.util.Date;

/**
 * FmatfVPagosImpagos entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfVPagosImpagos implements java.io.Serializable {

	// Fields

		private Long idOper;
		private Date fechaInicio;
		private Date primerExigible;
		private BigDecimal insultoInicial;
		private BigDecimal numeroCobros;
		private Date ultimaFechaCobro;
		private BigDecimal amortizaciones;
		private Date fechaVencimientoPago;
		private BigDecimal mesesAtraso;
		private BigDecimal factuacionesImpagadas;
		private BigDecimal insoluto;
		private BigDecimal saldoImpagado;
		private BigDecimal capitalVencido;
		private BigDecimal interesMes;
		private BigDecimal ivaMes;

		private BigDecimal interesVencido;
		private BigDecimal importeMoratorios;
		private BigDecimal ivaVencido;
		private BigDecimal ivaMoratorios;
		
		// Constructors

		/** default constructor */
		public FmatfVPagosImpagos() {
		}

		/** minimal constructor */
		public FmatfVPagosImpagos(Long idOper) {
			this.idOper = idOper;
		}

		/** full constructor */
		public FmatfVPagosImpagos(Long idOper, Date fechaInicio,
				Date primerExigible, BigDecimal insultoInicial,
				BigDecimal numeroCobros, Date ultimaFechaCobro,
				BigDecimal amortizaciones, Date fechaVencimientoPago,
				BigDecimal mesesAtraso, BigDecimal factuacionesImpagadas,
				BigDecimal insoluto, BigDecimal saldoImpagado,
				BigDecimal capitalVencido, BigDecimal interesMes, BigDecimal ivaMes) {
			this.idOper = idOper;
			this.fechaInicio = fechaInicio;
			this.primerExigible = primerExigible;
			this.insultoInicial = insultoInicial;
			this.numeroCobros = numeroCobros;
			this.ultimaFechaCobro = ultimaFechaCobro;
			this.amortizaciones = amortizaciones;
			this.fechaVencimientoPago = fechaVencimientoPago;
			this.mesesAtraso = mesesAtraso;
			this.factuacionesImpagadas = factuacionesImpagadas;
			this.insoluto = insoluto;
			this.saldoImpagado = saldoImpagado;
			this.capitalVencido = capitalVencido;
			this.interesMes = interesMes;
			this.ivaMes = ivaMes;
		}

		// Property accessors
		
		public Long getIdOper() {
			return this.idOper;
		}

		public BigDecimal getIvaMoratorios() {
			return ivaMoratorios;
		}

		public void setIvaMoratorios(BigDecimal ivaMoratorios) {
			this.ivaMoratorios = ivaMoratorios;
		}

		public BigDecimal getInteresVencido() {
			return interesVencido;
		}

		public void setInteresVencido(BigDecimal interesVencido) {
			this.interesVencido = interesVencido;
		}

		public BigDecimal getImporteMoratorios() {
			return importeMoratorios;
		}

		public void setImporteMoratorios(BigDecimal importeMoratorios) {
			this.importeMoratorios = importeMoratorios;
		}

		public BigDecimal getIvaVencido() {
			return ivaVencido;
		}

		public void setIvaVencido(BigDecimal ivaVencido) {
			this.ivaVencido = ivaVencido;
		}

		
		public void setIdOper(Long idOper) {
			this.idOper = idOper;
		}

		public Date getFechaInicio() {
			return this.fechaInicio;
		}

		public void setFechaInicio(Date fechaInicio) {
			this.fechaInicio = fechaInicio;
		}

		public Date getPrimerExigible() {
			return this.primerExigible;
		}

		public void setPrimerExigible(Date primerExigible) {
			this.primerExigible = primerExigible;
		}

		public BigDecimal getInsultoInicial() {
			return this.insultoInicial;
		}

		public void setInsultoInicial(BigDecimal insultoInicial) {
			this.insultoInicial = insultoInicial;
		}

		public BigDecimal getNumeroCobros() {
			return this.numeroCobros;
		}

		public void setNumeroCobros(BigDecimal numeroCobros) {
			this.numeroCobros = numeroCobros;
		}

		public Date getUltimaFechaCobro() {
			return this.ultimaFechaCobro;
		}

		public void setUltimaFechaCobro(Date ultimaFechaCobro) {
			this.ultimaFechaCobro = ultimaFechaCobro;
		}

		public BigDecimal getAmortizaciones() {
			return this.amortizaciones;
		}

		public void setAmortizaciones(BigDecimal amortizaciones) {
			this.amortizaciones = amortizaciones;
		}

		public Date getFechaVencimientoPago() {
			return this.fechaVencimientoPago;
		}

		public void setFechaVencimientoPago(Date fechaVencimientoPago) {
			this.fechaVencimientoPago = fechaVencimientoPago;
		}

		public BigDecimal getMesesAtraso() {
			return this.mesesAtraso;
		}

		public void setMesesAtraso(BigDecimal mesesAtraso) {
			this.mesesAtraso = mesesAtraso;
		}

		public BigDecimal getFactuacionesImpagadas() {
			return this.factuacionesImpagadas;
		}

		public void setFactuacionesImpagadas(BigDecimal factuacionesImpagadas) {
			this.factuacionesImpagadas = factuacionesImpagadas;
		}

		public BigDecimal getInsoluto() {
			return this.insoluto;
		}

		public void setInsoluto(BigDecimal insoluto) {
			this.insoluto = insoluto;
		}

		public BigDecimal getSaldoImpagado() {
			return this.saldoImpagado;
		}

		public void setSaldoImpagado(BigDecimal saldoImpagado) {
			this.saldoImpagado = saldoImpagado;
		}

		public BigDecimal getCapitalVencido() {
			return this.capitalVencido;
		}

		public void setCapitalVencido(BigDecimal capitalVencido) {
			this.capitalVencido = capitalVencido;
		}

		public BigDecimal getInteresMes() {
			return this.interesMes;
		}

		public void setInteresMes(BigDecimal interesMes) {
			this.interesMes = interesMes;
		}

		public BigDecimal getIvaMes() {
			return this.ivaMes;
		}

		public void setIvaMes(BigDecimal ivaMes) {
			this.ivaMes = ivaMes;
		}

		public boolean equals(Object other) {
			if ((this == other))
				return true;
			if ((other == null))
				return false;
			if (!(other instanceof FmatfVPagosImpagos))
				return false;
			
			FmatfVPagosImpagos castOther = (FmatfVPagosImpagos) other;

			return ((this.getIdOper() == castOther.getIdOper()) || (this
					.getIdOper() != null && castOther.getIdOper() != null && this
					.getIdOper().equals(castOther.getIdOper())));
		}

		public int hashCode() {
			int result = 17;

			result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
			
			return result;
		}


}