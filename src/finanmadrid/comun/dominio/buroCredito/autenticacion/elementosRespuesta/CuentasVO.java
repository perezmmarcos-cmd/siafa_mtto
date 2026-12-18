package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.constantes.AutorizacionesConstantes.FormaPago;
import finanmadrid.constantes.AutorizacionesConstantes.FrecuenciaPagos;
import finanmadrid.constantes.AutorizacionesConstantes.TipoContratoCuenta;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCuenta;
import finanmadrid.constantes.AutorizacionesConstantes.TipoObservacionBuro;
import finanmadrid.constantes.AutorizacionesConstantes.TipoResponsabilidad;

public class CuentasVO implements Serializable {

	private static final long serialVersionUID = 2706123893458604665L;

	public CuentasVO() {
		super();
	}

	private Date fechadeActualizacion;
	private String registroImpugnado;
	private String clavedelotorgante;
	private String nombredelotorgante;
	private String telefonodelOtorgante;
	private String numerodeCuentaActual;
	private String idTipodeResponsabilidad;
	private String tipodeResponsabilidad;
	private String idTipodeCuenta;
	private String tipodeCuenta;
	private String idTipodeContrato;
	private String tipodeContrato;
	private String claveMoneda;
	private String valorActivo;
	private String numerodePagos;
	private String frecuenciadePagos;
	private String idFrecuenciadePagos;
	private Date fechadeApertura;
	private Date fechadeultimoPago;
	private Date fechadeultimaCompra;
	private Date fechadeCierre;
	private Date fechadeReporte;
	private String mododeReportar;
	private Date ultimafechaenCeros;
	private String garantia;
	private String signoSaldoActual;

	private String montoaPagar;
	private String creditoMaximo;
	private String saldoActual;
	private String limitedeCredito;
	private String saldoVencido;
	
	private String numerodePagosVencidos;
	private String formadePagoMOPActual;
	private String idFormadePagoMOPActual;
	private String historicodePagos;
	private Date fechaRecientedelHistoricodePagos;
	private Date fechamasAntiguadeHistoricodePagos;
	private String clavedeObservacion;
	private String observacionCuenta;
	private String totalPagosReportados;
	private String totalPagosMOP02;
	private String totalPagosMOP03;
	private String totalPagosMOP04;
	private String totalPagosMOP05;
	private String importeSaldoMorosidadmasGrave;
	private Date fechaHistoricadeMorosidadmasGrave;
	private String mopHistoricomasGrave;
	private Date fechaInicioFinRestructura;
	private String anioUnoHistoricoPagos;
	private String anioDosHistoricoPagos;
	private String anioTresHistoricoPagos;
	private String mesesUnoHistoricoPagos;
	private String mesesDosHistoricoPagos;
	private String mesesTresHistoricoPagos;
	private String historicoPagosUno;
	private String historicoPagosDos;
	private String historicoPagosTres;

	public String getClavedelotorgante() {
		return clavedelotorgante;
	}

	public void setClavedelotorgante(String clavedelotorgante) {
		this.clavedelotorgante = clavedelotorgante;
	}

	public String getClavedeObservacion() {
		return clavedeObservacion;
	}

	public void setClavedeObservacion(String clavedeObservacion) {
		this.observacionCuenta = TipoObservacionBuro.valueOf(clavedeObservacion).getDescripcion();
		this.clavedeObservacion = clavedeObservacion;
	}

	public String getClaveMoneda() {
		return claveMoneda;
	}

	public void setClaveMoneda(String claveMoneda) {
		this.claveMoneda = claveMoneda;
	}

	public String getCreditoMaximo() {
		return creditoMaximo;
	}

	public void setCreditoMaximo(String creditoMaximo) {
		this.creditoMaximo = creditoMaximo;
	}

	public Date getFechadeActualizacion() {
		return this.fechadeActualizacion;
	}

	public void setFechadeActualizacion(Date fechadeActualizacion) {
		this.fechadeActualizacion = fechadeActualizacion;
	}

	public Date getFechadeApertura() {
		return this.fechadeApertura;
	}

	public void setFechadeApertura(Date fechadeApertura) {
		this.fechadeApertura = fechadeApertura;
	}

	public Date getFechadeCierre() {
		return this.fechadeCierre;
	}

	public void setFechadeCierre(Date fechadeCierre) {
		this.fechadeCierre = fechadeCierre;
	}

	public Date getFechadeReporte() {
		return fechadeReporte;
	}

	public void setFechadeReporte(Date fechadeReporte) {
		this.fechadeReporte = fechadeReporte;
	}

	public Date getFechadeultimaCompra() {
		return this.fechadeultimaCompra;
	}

	public void setFechadeultimaCompra(Date fechadeultimaCompra) {
		this.fechadeultimaCompra = fechadeultimaCompra;
	}

	public Date getFechadeultimoPago() {
		return this.fechadeultimoPago;
	}

	public void setFechadeultimoPago(Date fechadeultimoPago) {
		this.fechadeultimoPago = fechadeultimoPago;
	}

	public Date getFechaHistoricadeMorosidadmasGrave() {
		return this.fechaHistoricadeMorosidadmasGrave;
	}

	public void setFechaHistoricadeMorosidadmasGrave(
			Date fechaHistoricadeMorosidadmasGrave) {
		this.fechaHistoricadeMorosidadmasGrave = fechaHistoricadeMorosidadmasGrave;
	}

	public Date getFechaInicioFinRestructura() {
		return fechaInicioFinRestructura;
	}

	public void setFechaInicioFinRestructura(Date fechaInicioFinRestructura) {
		this.fechaInicioFinRestructura = fechaInicioFinRestructura;
	}

	public Date getFechamasAntiguadeHistoricodePagos() {
		return fechamasAntiguadeHistoricodePagos;
	}

	public void setFechamasAntiguadeHistoricodePagos(
			Date fechamasAntiguadeHistoricodePagos) {
		this.fechamasAntiguadeHistoricodePagos = fechamasAntiguadeHistoricodePagos;
	}

	public Date getFechaRecientedelHistoricodePagos() {
		return fechaRecientedelHistoricodePagos;
	}

	public void setFechaRecientedelHistoricodePagos(
			Date fechaRecientedelHistoricodePagos) {
		this.fechaRecientedelHistoricodePagos = fechaRecientedelHistoricodePagos;
	}

	public String getFormadePagoMOPActual() {
		return formadePagoMOPActual;
	}

	public void setFormadePagoMOPActual(String formadePagoMOPActual) {
		this.setIdFormadePagoMOPActual(formadePagoMOPActual);
		this.formadePagoMOPActual = FormaPago.valueOf("F"+formadePagoMOPActual).getDescripcion();
	}

	public String getFrecuenciadePagos() {
		return frecuenciadePagos;
	}

	public String getIdFrecuenciadePagos() {
		return idFrecuenciadePagos;
	}
	
	public void setIdFrecuenciadePagos(String idFrecuenciadePagos) {
		this.idFrecuenciadePagos = idFrecuenciadePagos;
	}
	
	public void setFrecuenciadePagos(String frecuenciadePagos) {
		this.setIdFrecuenciadePagos(frecuenciadePagos);
		this.frecuenciadePagos = FrecuenciaPagos.valueOf(frecuenciadePagos).getDescripcion();
	}

	public String getGarantia() {
		return garantia;
	}

	public void setGarantia(String garantia) {
		this.garantia = garantia;
	}

	public String getHistoricodePagos() {
		return historicodePagos;
	}

	public void setHistoricodePagos(String historicodePagos) {
		this.historicodePagos = historicodePagos;
	}

	public String getImporteSaldoMorosidadmasGrave() {
		return importeSaldoMorosidadmasGrave;
	}

	public void setImporteSaldoMorosidadmasGrave(
			String importeSaldoMorosidadmasGrave) {
		this.importeSaldoMorosidadmasGrave = importeSaldoMorosidadmasGrave;
	}

	public String getLimitedeCredito() {
		return limitedeCredito;
	}

	public void setLimitedeCredito(String limitedeCredito) {
		this.limitedeCredito = limitedeCredito;
	}

	public String getMododeReportar() {
		return mododeReportar;
	}

	public void setMododeReportar(String mododeReportar) {
		this.mododeReportar = mododeReportar;
	}

	public String getMontoaPagar() {
		return montoaPagar;
	}

	public void setMontoaPagar(String montoaPagar) {
		this.montoaPagar = montoaPagar;
	}

	public String getNombredelotorgante() {
		return nombredelotorgante;
	}

	public void setNombredelotorgante(String nombredelotorgante) {
		this.nombredelotorgante = nombredelotorgante;
	}

	public String getNumerodeCuentaActual() {
		return numerodeCuentaActual;
	}

	public void setNumerodeCuentaActual(String numerodeCuentaActual) {
		this.numerodeCuentaActual = numerodeCuentaActual;
	}

	public String getNumerodePagos() {
		return numerodePagos;
	}

	public void setNumerodePagos(String numerodePagos) {
		this.numerodePagos = numerodePagos;
	}

	public String getNumerodePagosVencidos() {
		return numerodePagosVencidos;
	}

	public void setNumerodePagosVencidos(String numerodePagosVencidos) {
		this.numerodePagosVencidos = numerodePagosVencidos;
	}

	public String getRegistroImpugnado() {
		return registroImpugnado;
	}

	public void setRegistroImpugnado(String registroImpugnado) {
		this.registroImpugnado = registroImpugnado;
	}

	public String getSaldoActual() {
		return saldoActual;
	}

	public void setSaldoActual(String saldoActual) {
		this.saldoActual = saldoActual;
	}

	public String getSaldoVencido() {
		return saldoVencido;
	}

	public void setSaldoVencido(String saldoVencido) {
		this.saldoVencido = saldoVencido;
	}

	public String getTelefonodelOtorgante() {
		return telefonodelOtorgante;
	}

	public void setTelefonodelOtorgante(String telefonodelOtorgante) {
		this.telefonodelOtorgante = telefonodelOtorgante;
	}

	public String getTipodeContrato() {
		return tipodeContrato;
	}

	public void setTipodeContrato(String tipodeContrato) {
		this.setIdTipodeContrato(tipodeContrato);
		this.tipodeContrato = TipoContratoCuenta.valueOf(tipodeContrato).getDescripcion();
	}

	public String getTipodeCuenta() {
		return tipodeCuenta;
	}

	public void setTipodeCuenta(String tipodeCuenta) {
		this.setIdTipodeCuenta(tipodeCuenta);
		this.tipodeCuenta = TipoCuenta.valueOf(tipodeCuenta).getDescripcion();
	}

	public String getTipodeResponsabilidad() {
		return tipodeResponsabilidad;
	}

	public void setTipodeResponsabilidad(String tipodeResponsabilidad) {
		this.setIdTipodeResponsabilidad(tipodeResponsabilidad);
		this.tipodeResponsabilidad = TipoResponsabilidad.valueOf(tipodeResponsabilidad).getDescripcion();
	}

	public String getTotalPagosMOP02() {
		return totalPagosMOP02;
	}

	public void setTotalPagosMOP02(String totalPagosMOP02) {
		this.totalPagosMOP02 = totalPagosMOP02;
	}

	public String getTotalPagosMOP03() {
		return totalPagosMOP03;
	}

	public void setTotalPagosMOP03(String totalPagosMOP03) {
		this.totalPagosMOP03 = totalPagosMOP03;
	}

	public String getTotalPagosMOP04() {
		return totalPagosMOP04;
	}

	public void setTotalPagosMOP04(String totalPagosMOP04) {
		this.totalPagosMOP04 = totalPagosMOP04;
	}

	public String getTotalPagosMOP05() {
		return totalPagosMOP05;
	}

	public void setTotalPagosMOP05(String totalPagosMOP05) {
		this.totalPagosMOP05 = totalPagosMOP05;
	}

	public String getTotalPagosReportados() {
		return totalPagosReportados;
	}

	public void setTotalPagosReportados(String totalPagosReportados) {
		this.totalPagosReportados = totalPagosReportados;
	}

	public Date getUltimafechaenCeros() {
		return this.ultimafechaenCeros;
	}

	public void setUltimafechaenCeros(Date ultimafechaenCeros) {
		this.ultimafechaenCeros = ultimafechaenCeros;
	}

	public String getValorActivo() {
		return valorActivo;
	}

	public void setValorActivo(String valorActivo) {
		this.valorActivo = valorActivo;
	}

	public String getMopHistoricomasGrave() {
		return mopHistoricomasGrave;
	}

	public void setMopHistoricomasGrave(String mopHistoricomasGrave) {
		this.mopHistoricomasGrave = mopHistoricomasGrave;
	}

	public String getAnioDosHistoricoPagos() {
		return anioDosHistoricoPagos;
	}

	public void setAnioDosHistoricoPagos(String anioDosHistoricoPagos) {
		this.anioDosHistoricoPagos = anioDosHistoricoPagos;
	}

	public String getAnioTresHistoricoPagos() {
		return anioTresHistoricoPagos;
	}

	public void setAnioTresHistoricoPagos(String anioTresHistoricoPagos) {
		this.anioTresHistoricoPagos = anioTresHistoricoPagos;
	}

	public String getAnioUnoHistoricoPagos() {
		return anioUnoHistoricoPagos;
	}

	public void setAnioUnoHistoricoPagos(String anioUnoHistoricoPagos) {
		this.anioUnoHistoricoPagos = anioUnoHistoricoPagos;
	}

	public String getHistoricoPagosDos() {
		return historicoPagosDos;
	}

	public void setHistoricoPagosDos(String historicoPagosDos) {
		this.historicoPagosDos = historicoPagosDos;
	}

	public String getHistoricoPagosTres() {
		return historicoPagosTres;
	}

	public void setHistoricoPagosTres(String historicoPagosTres) {
		this.historicoPagosTres = historicoPagosTres;
	}

	public String getHistoricoPagosUno() {
		return historicoPagosUno;
	}

	public void setHistoricoPagosUno(String historicoPagosUno) {
		this.historicoPagosUno = historicoPagosUno;
	}

	public String getMesesDosHistoricoPagos() {
		return mesesDosHistoricoPagos;
	}

	public void setMesesDosHistoricoPagos(String mesesDosHistoricoPagos) {
		this.mesesDosHistoricoPagos = mesesDosHistoricoPagos;
	}

	public String getMesesTresHistoricoPagos() {
		return mesesTresHistoricoPagos;
	}

	public void setMesesTresHistoricoPagos(String mesesTresHistoricoPagos) {
		this.mesesTresHistoricoPagos = mesesTresHistoricoPagos;
	}

	public String getMesesUnoHistoricoPagos() {
		return mesesUnoHistoricoPagos;
	}

	public void setMesesUnoHistoricoPagos(String mesesUnoHistoricoPagos) {
		this.mesesUnoHistoricoPagos = mesesUnoHistoricoPagos;
	}

	public String getSignoSaldoActual() {
		return signoSaldoActual;
	}

	public void setSignoSaldoActual(String signoSaldoActual) {
		this.signoSaldoActual = signoSaldoActual;
	}

	public String getIdFormadePagoMOPActual() {
		return idFormadePagoMOPActual;
	}

	public void setIdFormadePagoMOPActual(String idFormadePagoMOPActual) {
		this.idFormadePagoMOPActual = idFormadePagoMOPActual;
	}

	public String getIdTipodeResponsabilidad() {
		return idTipodeResponsabilidad;
	}

	public void setIdTipodeResponsabilidad(String idTipodeResponsabilidad) {
		this.idTipodeResponsabilidad = idTipodeResponsabilidad;
	}

	public String getIdTipodeCuenta() {
		return idTipodeCuenta;
	}

	public void setIdTipodeCuenta(String idTipodeCuenta) {
		this.idTipodeCuenta = idTipodeCuenta;
	}

	public String getIdTipodeContrato() {
		return idTipodeContrato;
	}

	public void setIdTipodeContrato(String idTipodeContrato) {
		this.idTipodeContrato = idTipodeContrato;
	}

	public String getObservacionCuenta() {
		return observacionCuenta;
	}

	public void setObservacionCuenta(String observacionCuenta) {
		this.observacionCuenta = observacionCuenta;
	}

}
