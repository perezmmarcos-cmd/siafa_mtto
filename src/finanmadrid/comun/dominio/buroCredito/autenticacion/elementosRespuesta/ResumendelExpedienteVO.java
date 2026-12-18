package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("unused")
public class ResumendelExpedienteVO implements Serializable {

	private static final long serialVersionUID = 2900026041646135029L;

	public ResumendelExpedienteVO() {
		super();
	}

	private Date fechadeingresoalaBasedeDatos;
	private String numerodeMOP07yoMOP9;
	private String numerodeMOP06yoMOP08;
	private String numerodeMOP05;
	private String numerodeMOP04;
	private String numerodeMOP03;
	private String numerodeMOP02;
	private String numerodeMOP01;
	private String numerodeMOP00;
	private String numerodeMOPUR;
	private String numerodeCuentas;
	private String cuentasdePagosFijoseHipotecas;
	private String cuentasRovolventesyAbiertas;
	private String cuentasCerradas;
	private String cuentasNegativas;
	private String cuentasconHistoriaNegativa;
	private String cuentasenDisputa;
	private String numerodeSolicitudese6Meses;
	private String indicadordeNuevaDireccion;
	private String mensajesdeAlerta;
	private String indicadordeExistenciadeDeclaraciones;
	private String tipodeMoneda;
	private String totalCreditosCuentasRevolventesyAbiertas;
	private String totaldeLimitesdeCreditosCuentasAbiertasyRevolventes;
	private String totaldeSaldosActualesCuentasAbiertasyRovolventes;
	private String totalSaldosVencidosCuentasAbiertasyRevolventes;
	private String totaldePagosCuentasRevolventesyAbiertas;
	private String porcentajedeLimitedeCreditoparaCuentasRevolventes;
	private String totaldeCreditosMaximosparaCuentasPagosFijoseHipotecas;
	private String totaldeSaldosActualesparaCuentasPF;
	private String totalSaldosVencidosCuentasPF;
	private String importedePagosCuentasPF;
	private String numerodeMOP96;
	private String numerodeMOP97;
	private String numerodeMOP99;
	private Date fechaAperturaCuentamasAntigua;
	private Date fechaAperturaCuentasmasReciente;
	private String numeroTotaldeSolicitudesdeReportedeCredito;
	private Date fechaUltimoReporte;
	private String numerodeCuentasenCobranza;
	private Date fechamasRecientedeCuentaenCobranza;
	private String numerodeSolicitudesDespachosdeCobranza;
	private Date fechaSolicitudRecienteDespachodeCobranza;
	
	private String mensajeAlerta1;
	private String mensajeAlerta2;
	private String mensajeAlerta3;
	private String mensajeAlerta4;

	public Date getFechadeingresoalaBasedeDatos() {
		return fechadeingresoalaBasedeDatos;
	}

	public void setFechadeingresoalaBasedeDatos(
			Date fechadeingresoalaBasedeDatos) {
		this.fechadeingresoalaBasedeDatos = fechadeingresoalaBasedeDatos;
	}

	public String getNumerodeMOP07yoMOP9() {
		return numerodeMOP07yoMOP9;
	}

	public void setNumerodeMOP07yoMOP9(String numerodeMOP07yoMOP9) {
		this.numerodeMOP07yoMOP9 = numerodeMOP07yoMOP9;
	}

	public String getNumerodeMOP06yoMOP08() {
		return numerodeMOP06yoMOP08;
	}

	public void setNumerodeMOP06yoMOP08(String numerodeMOP06yoMOP08) {
		this.numerodeMOP06yoMOP08 = numerodeMOP06yoMOP08;
	}

	public String getNumerodeMOP05() {
		return numerodeMOP05;
	}

	public void setNumerodeMOP05(String numerodeMOP05) {
		this.numerodeMOP05 = numerodeMOP05;
	}

	public String getNumerodeMOP04() {
		return numerodeMOP04;
	}

	public void setNumerodeMOP04(String numerodeMOP04) {
		this.numerodeMOP04 = numerodeMOP04;
	}

	public String getNumerodeMOP03() {
		return numerodeMOP03;
	}

	public void setNumerodeMOP03(String numerodeMOP03) {
		this.numerodeMOP03 = numerodeMOP03;
	}

	public String getNumerodeMOP02() {
		return numerodeMOP02;
	}

	public void setNumerodeMOP02(String numerodeMOP02) {
		this.numerodeMOP02 = numerodeMOP02;
	}

	public String getNumerodeMOP01() {
		return numerodeMOP01;
	}

	public void setNumerodeMOP01(String numerodeMOP01) {
		this.numerodeMOP01 = numerodeMOP01;
	}

	public String getNumerodeMOP00() {
		return numerodeMOP00;
	}

	public void setNumerodeMOP00(String numerodeMOP00) {
		this.numerodeMOP00 = numerodeMOP00;
	}

	public String getNumerodeMOPUR() {
		return numerodeMOPUR;
	}

	public void setNumerodeMOPUR(String numerodeMOPUR) {
		this.numerodeMOPUR = numerodeMOPUR;
	}

	public String getNumerodeCuentas() {
		return numerodeCuentas;
	}

	public void setNumerodeCuentas(String numerodeCuentas) {
		this.numerodeCuentas = numerodeCuentas;
	}

	public String getCuentasdePagosFijoseHipotecas() {
		return cuentasdePagosFijoseHipotecas;
	}

	public void setCuentasdePagosFijoseHipotecas(
			String cuentasdePagosFijoseHipotecas) {
		this.cuentasdePagosFijoseHipotecas = cuentasdePagosFijoseHipotecas;
	}

	public String getCuentasRovolventesyAbiertas() {
		return cuentasRovolventesyAbiertas;
	}

	public void setCuentasRovolventesyAbiertas(
			String cuentasRovolventesyAbiertas) {
		this.cuentasRovolventesyAbiertas = cuentasRovolventesyAbiertas;
	}

	public String getCuentasCerradas() {
		return cuentasCerradas;
	}

	public void setCuentasCerradas(String cuentasCerradas) {
		this.cuentasCerradas = cuentasCerradas;
	}

	public String getCuentasNegativas() {
		return cuentasNegativas;
	}

	public void setCuentasNegativas(String cuentasNegativas) {
		this.cuentasNegativas = cuentasNegativas;
	}

	public String getCuentasconHistoriaNegativa() {
		return cuentasconHistoriaNegativa;
	}

	public void setCuentasconHistoriaNegativa(String cuentasconHistoriaNegativa) {
		this.cuentasconHistoriaNegativa = cuentasconHistoriaNegativa;
	}

	public String getCuentasenDisputa() {
		return cuentasenDisputa;
	}

	public void setCuentasenDisputa(String cuentasenDisputa) {
		this.cuentasenDisputa = cuentasenDisputa;
	}

	public String getNumerodeSolicitudese6Meses() {
		return numerodeSolicitudese6Meses;
	}

	public void setNumerodeSolicitudese6Meses(String numerodeSolicitudese6Meses) {
		this.numerodeSolicitudese6Meses = numerodeSolicitudese6Meses;
	}

	public String getIndicadordeNuevaDireccion() {
		return indicadordeNuevaDireccion;
	}

	public void setIndicadordeNuevaDireccion(String indicadordeNuevaDireccion) {
		this.indicadordeNuevaDireccion = indicadordeNuevaDireccion;
	}

	public String getMensajesdeAlerta() {
		return mensajesdeAlerta;
	}

	public void setMensajesdeAlerta(String mensajesdeAlerta) {
		this.mensajesdeAlerta = mensajesdeAlerta;
	}

	public String getIndicadordeExistenciadeDeclaraciones() {
		return indicadordeExistenciadeDeclaraciones;
	}

	public void setIndicadordeExistenciadeDeclaraciones(
			String indicadordeExistenciadeDeclaraciones) {
		this.indicadordeExistenciadeDeclaraciones = indicadordeExistenciadeDeclaraciones;
	}

	public String getTipodeMoneda() {
		return tipodeMoneda;
	}

	public void setTipodeMoneda(String tipodeMoneda) {
		this.tipodeMoneda = tipodeMoneda;
	}

	public String getTotalCreditosCuentasRevolventesyAbiertas() {
		return totalCreditosCuentasRevolventesyAbiertas;
	}

	public void setTotalCreditosCuentasRevolventesyAbiertas(
			String totalCreditosCuentasRevolventesyAbiertas) {
		this.totalCreditosCuentasRevolventesyAbiertas = totalCreditosCuentasRevolventesyAbiertas;
	}

	public String getTotaldeLimitesdeCreditosCuentasAbiertasyRevolventes() {
		return totaldeLimitesdeCreditosCuentasAbiertasyRevolventes;
	}

	public void setTotaldeLimitesdeCreditosCuentasAbiertasyRevolventes(
			String totaldeLimitesdeCreditosCuentasAbiertasyRevolventes) {
		this.totaldeLimitesdeCreditosCuentasAbiertasyRevolventes = totaldeLimitesdeCreditosCuentasAbiertasyRevolventes;
	}

	public String getTotaldeSaldosActualesCuentasAbiertasyRovolventes() {
		return totaldeSaldosActualesCuentasAbiertasyRovolventes;
	}

	public void setTotaldeSaldosActualesCuentasAbiertasyRovolventes(
			String totaldeSaldosActualesCuentasAbiertasyRovolventes) {
		this.totaldeSaldosActualesCuentasAbiertasyRovolventes = totaldeSaldosActualesCuentasAbiertasyRovolventes;
	}

	public String getTotalSaldosVencidosCuentasAbiertasyRevolventes() {
		return totalSaldosVencidosCuentasAbiertasyRevolventes;
	}

	public void setTotalSaldosVencidosCuentasAbiertasyRevolventes(
			String totalSaldosVencidosCuentasAbiertasyRevolventes) {
		this.totalSaldosVencidosCuentasAbiertasyRevolventes = totalSaldosVencidosCuentasAbiertasyRevolventes;
	}

	public String getTotaldePagosCuentasRevolventesyAbiertas() {
		return totaldePagosCuentasRevolventesyAbiertas;
	}

	public void setTotaldePagosCuentasRevolventesyAbiertas(
			String totaldePagosCuentasRevolventesyAbiertas) {
		this.totaldePagosCuentasRevolventesyAbiertas = totaldePagosCuentasRevolventesyAbiertas;
	}

	public String getPorcentajedeLimitedeCreditoparaCuentasRevolventes() {
		return porcentajedeLimitedeCreditoparaCuentasRevolventes;
	}

	public void setPorcentajedeLimitedeCreditoparaCuentasRevolventes(
			String porcentajedeLimitedeCreditoparaCuentasRevolventes) {
		this.porcentajedeLimitedeCreditoparaCuentasRevolventes = porcentajedeLimitedeCreditoparaCuentasRevolventes;
	}

	public String getTotaldeCreditosMaximosparaCuentasPagosFijoseHipotecas() {
		return totaldeCreditosMaximosparaCuentasPagosFijoseHipotecas;
	}

	public void setTotaldeCreditosMaximosparaCuentasPagosFijoseHipotecas(
			String totaldeCreditosMaximosparaCuentasPagosFijoseHipotecas) {
		this.totaldeCreditosMaximosparaCuentasPagosFijoseHipotecas = totaldeCreditosMaximosparaCuentasPagosFijoseHipotecas;
	}

	public String getTotaldeSaldosActualesparaCuentasPF() {
		return totaldeSaldosActualesparaCuentasPF;
	}

	public void setTotaldeSaldosActualesparaCuentasPF(
			String totaldeSaldosActualesparaCuentasPF) {
		this.totaldeSaldosActualesparaCuentasPF = totaldeSaldosActualesparaCuentasPF;
	}

	public String getTotalSaldosVencidosCuentasPF() {
		return totalSaldosVencidosCuentasPF;
	}

	public void setTotalSaldosVencidosCuentasPF(
			String totalSaldosVencidosCuentasPF) {
		this.totalSaldosVencidosCuentasPF = totalSaldosVencidosCuentasPF;
	}

	public String getImportedePagosCuentasPF() {
		return importedePagosCuentasPF;
	}

	public void setImportedePagosCuentasPF(String importedePagosCuentasPF) {
		this.importedePagosCuentasPF = importedePagosCuentasPF;
	}

	public String getNumerodeMOP96() {
		return numerodeMOP96;
	}

	public void setNumerodeMOP96(String numerodeMOP96) {
		this.numerodeMOP96 = numerodeMOP96;
	}

	public String getNumerodeMOP97() {
		return numerodeMOP97;
	}

	public void setNumerodeMOP97(String numerodeMOP97) {
		this.numerodeMOP97 = numerodeMOP97;
	}

	public String getNumerodeMOP99() {
		return numerodeMOP99;
	}

	public void setNumerodeMOP99(String numerodeMOP99) {
		this.numerodeMOP99 = numerodeMOP99;
	}

	public Date getFechaAperturaCuentamasAntigua() {
		return fechaAperturaCuentamasAntigua;
	}

	public void setFechaAperturaCuentamasAntigua(
			Date fechaAperturaCuentamasAntigua) {
		this.fechaAperturaCuentamasAntigua = fechaAperturaCuentamasAntigua;
	}

	public Date getFechaAperturaCuentasmasReciente() {
		return fechaAperturaCuentasmasReciente;
	}

	public void setFechaAperturaCuentasmasReciente(
			Date fechaAperturaCuentasmasReciente) {
		this.fechaAperturaCuentasmasReciente = fechaAperturaCuentasmasReciente;
	}

	public String getNumeroTotaldeSolicitudesdeReportedeCredito() {
		return numeroTotaldeSolicitudesdeReportedeCredito;
	}

	public void setNumeroTotaldeSolicitudesdeReportedeCredito(
			String numeroTotaldeSolicitudesdeReportedeCredito) {
		this.numeroTotaldeSolicitudesdeReportedeCredito = numeroTotaldeSolicitudesdeReportedeCredito;
	}

	public Date getFechaUltimoReporte() {
		return fechaUltimoReporte;
	}

	public void setFechaUltimoReporte(Date fechaUltimoReporte) {
		this.fechaUltimoReporte = fechaUltimoReporte;
	}

	public String getNumerodeCuentasenCobranza() {
		return numerodeCuentasenCobranza;
	}

	public void setNumerodeCuentasenCobranza(String numerodeCuentasenCobranza) {
		this.numerodeCuentasenCobranza = numerodeCuentasenCobranza;
	}

	public Date getFechamasRecientedeCuentaenCobranza() {
		return fechamasRecientedeCuentaenCobranza;
	}

	public void setFechamasRecientedeCuentaenCobranza(
			Date fechamasRecientedeCuentaenCobranza) {
		this.fechamasRecientedeCuentaenCobranza = fechamasRecientedeCuentaenCobranza;
	}

	public String getNumerodeSolicitudesDespachosdeCobranza() {
		return numerodeSolicitudesDespachosdeCobranza;
	}

	public void setNumerodeSolicitudesDespachosdeCobranza(
			String numerodeSolicitudesDespachosdeCobranza) {
		this.numerodeSolicitudesDespachosdeCobranza = numerodeSolicitudesDespachosdeCobranza;
	}

	public Date getFechaSolicitudRecienteDespachodeCobranza() {
		return fechaSolicitudRecienteDespachodeCobranza;
	}

	public void setFechaSolicitudRecienteDespachodeCobranza(
			Date fechaSolicitudRecienteDespachodeCobranza) {
		this.fechaSolicitudRecienteDespachodeCobranza = fechaSolicitudRecienteDespachodeCobranza;
	}
	
	public String getMensajeAlerta1() {
		if(mensajesdeAlerta!=null)
			if(mensajesdeAlerta.charAt(0)=='Y')
				return "Aparece fecha de defuncion en el archivo.";
		return "";
	}
	public String getMensajeAlerta2() {
		if(mensajesdeAlerta!=null)
			if(mensajesdeAlerta.charAt(1)=='Y')
				return "RFC del cliente no corresponde al RFC del archivo.";
		return "";
	}
	public String getMensajeAlerta3() {
		if(mensajesdeAlerta!=null)
			if(mensajesdeAlerta.charAt(2)=='Y')
				return "Dirección no corresponde a la del archivo.";
		return "";
	}
	public String getMensajeAlerta4() {
		if(mensajesdeAlerta!=null)
			if(mensajesdeAlerta.charAt(4)=='Y')
				return "Dirección invalida en la solicitud.";
		return "";
	}
	public void setMensajeAlerta1(String mensajeAlerta1) {
		this.mensajeAlerta1 = mensajeAlerta1;
	}
	public void setMensajeAlerta2(String mensajeAlerta2) {
		this.mensajeAlerta2 = mensajeAlerta2;
	}
	public void setMensajeAlerta3(String mensajeAlerta3) {
		this.mensajeAlerta3 = mensajeAlerta3;
	}
	public void setMensajeAlerta4(String mensajeAlerta4) {
		this.mensajeAlerta4 = mensajeAlerta4;
	}
	
	
}
