package finanmadrid.persistencia.pojo.reportesCIBanco;

/**
 * @author MCHAVEZ
 * @since 10/07/2017
 */

public class ReporteCNR {
	private 	String 	fechaEntrega;			//     - Fecha entrega 
	
	private 	Long	idProducto; 			// (1) - Identificador del producto	
	private 	String	folioCredito;			// (2) - Folio de credito 				
	private 	String	folioCliente;			// (3) - Folio del Cliente
	private 	Integer	reestructura;			// (4) - Reestructura
	private 	String	fechaInicioCredito;		// (5) - Fecha de Inicio del Crédito
	private		String	fechaReestructuracion;	// (6) - Fecha Reestructuracion
	private 	String	fechaTVencimiento;		// (7) - Fecha Teórica de Vencimiento del Crédito
	private 	Integer	escalaPeriodos; 		// (8) - Escala de los Períodos de Facturación del Crédito - default value 50
	private 	Integer	plazoTotal;				// (9) - Plazo Total
	private 	Double	importeOriginalCredito;	// (19) - Importe Original del Crédito
	private 	Double	valorOriginalBien;		// (11) - Valor Original del Bien	
	private 	Double	tasaInteres;			// (12) - Tasa de interes
	private 	Integer	mecanismoPago;			// (13) - Mecanismo de Pago
	private 	String	fechaCorte; 			// (14) - Fecha de Corte
	private 	Double	saldoCredito;			// (15) - Saldo del Crédito
	private 	Double	montoExigible;			// (16) - Monto Exigible
	private 	Double	montoExigibleCapital;	// (17) - Monto ExigibleCapital
	private 	Double	montoExigibleInteres;	// (18) - Monto ExigibleInteres
	private 	Double	montoExigibleComision;	// (19) - Monto ExigibleComision
	private 	Double	montoExigibleIva;		// (20) - Monto ExigibleIva
	private 	Double	montoExigibleComFP;		// (21) - Monto ExigibleComFP
	private 	Double	pagoRealizado;			// (22) - Pago Realizado
	private 	Double	pagoRealizadoCapital;	// (23) - Pago RealizadoCapital
	private 	Double	pagoRealizadoInteres;	// (24) - Pago RealizadoInteres
	private 	Double	pagoRealizadoComision;	// (25) - Pago RealizadoComision
	private 	Double	pagoRealizadoIva;		// (26) - Pago RealizadoIva
	private 	Double	pagoRealizadoComFP;		// (27) - Pago RealizadoComFP
	private 	Integer	clasificacionCredito;	// (28) - Clasificación del Crédito al Fin de Mes
	private 	Double	qcbd; 					// (29) - Quitas, Condonaciones , Bonificaciones y Descuentos
	private 	Integer	relAcreditado; 			// (30) - Relación del Acreditado con la Institución
	private 	Integer	cveConsulta;			// (31) - Clave de Consulta a la Sociedad de Información Crediticia - 0 default value
	private 	Integer	indicadorGarantia;		// (32) - Indicador de Garantia
	private 	Integer	numeroGarantias;		// (33) - Numero de Garantías
	private 	Double	promedioPorcentajePR; 	// (34) - Promedio de porcentaje de pagos realizados
	private 	Integer	diasAtraso;				// (35) - Dias de atraso
	private 	Double	atr;					// (36) - Numero de atrasos (ATR)
	private 	Integer	mesesSics;				// (37) - Meses transcurridos
	private		Integer segmentoRiesgo;			// (38) - Segmento de Riesgo
	private 	Double	montoSics;				// (39) - Monto a pagar
	private 	Double	cociente;				// (40)	- Endeudamiento
	private 	Integer antiguedadAcreditado;	// (41) - Antigüedad del Acreditado
	private 	Double 	ingresoMensual;			// (42) - Ingreso Mensual
	private		Double	expIncumplimiento;		// (43) - Exposicion Incumplimiento Total
	private 	Double	montoReserva; 			// (44) - Monto reserva
	private 	Integer	metodologia; 			// (45) - Metodologia utilizada para el cálculo de reservas - 0 default value
	private 	Double 	piInterna; 				// (46) - Probabilidad de incumplimiento interna
	private 	Double 	severidadPerdidaInterna;// (47) - Severidad Perdida Interna - campo vacio
	private 	Double 	expIncumpInterna;		// (48) - Exp Incumplimiento Interna - campo vacio
	private 	Double 	montoReservasConst;		// (49) - MONTO DE RESERVAS A CONSTITUIR PARA EL CRÉDITO, INTERNO. - campo vacio
	private 	Double 	aforo;					// (50) - Aforo
	private		Double 	enganche;				// (51) - Enganche
	private 	Double 	valorTotalBienACredito; // (52) - Valor total del bien a credito
	private 	Double 	cat;					// (53) - Cat calculado por la institucion
	private 	Double 	catPublicidad;			// (54) - CAT publicado
	private 	Double 	montoExigibleSinSeguros;// (55) - Monto exigible sin seguros y comisiones
	private		Integer catalogoModCAT;			// (56) - Catalogo de modalidad del calculo del CAT que utilice la institucion para el credito reportado. 
	private 	Double 	primaSeguroObligatorio;	// (57) - Primas de seguros obligatorios (Excluyendo el seguro de daños)
	private 	Double 	primaSeguroDanios;		// (58) - Prima de seguro de daños.	
	
	public String getFechaEntrega() {
		return fechaEntrega;
	}
	public void setFechaEntrega(String fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}
	public Long getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(Long idProducto) {
		this.idProducto = idProducto;
	}
	public String getFolioCredito() {
		return folioCredito;
	}
	public void setFolioCredito(String folioCredito) {
		this.folioCredito = folioCredito;
	}
	public String getFolioCliente() {
		return folioCliente;
	}
	public void setFolioCliente(String folioCliente) {
		this.folioCliente = folioCliente;
	}
	public Integer getReestructura() {
		return reestructura;
	}
	public void setReestructura(Integer reestructura) {
		this.reestructura = reestructura;
	}
	public String getFechaInicioCredito() {
		return fechaInicioCredito;
	}
	public void setFechaInicioCredito(String fechaInicioCredito) {
		this.fechaInicioCredito = fechaInicioCredito;
	}
	public String getFechaReestructuracion() {
		return fechaReestructuracion;
	}
	public void setFechaReestructuracion(String fechaReestructuracion) {
		this.fechaReestructuracion = fechaReestructuracion;
	}
	public String getFechaTVencimiento() {
		return fechaTVencimiento;
	}
	public void setFechaTVencimiento(String fechaTVencimiento) {
		this.fechaTVencimiento = fechaTVencimiento;
	}
	public Integer getEscalaPeriodos() {
		return escalaPeriodos;
	}
	public void setEscalaPeriodos(Integer escalaPeriodos) {
		this.escalaPeriodos = escalaPeriodos;
	}
	public Integer getPlazoTotal() {
		return plazoTotal;
	}
	public void setPlazoTotal(Integer plazoTotal) {
		this.plazoTotal = plazoTotal;
	}
	public Double getImporteOriginalCredito() {
		return importeOriginalCredito;
	}
	public void setImporteOriginalCredito(Double importeOriginalCredito) {
		this.importeOriginalCredito = importeOriginalCredito;
	}
	public Double getValorOriginalBien() {
		return valorOriginalBien;
	}
	public void setValorOriginalBien(Double valorOriginalBien) {
		this.valorOriginalBien = valorOriginalBien;
	}
	public Double getTasaInteres() {
		return tasaInteres;
	}
	public void setTasaInteres(Double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}
	public Integer getMecanismoPago() {
		return mecanismoPago;
	}
	public void setMecanismoPago(Integer mecanismoPago) {
		this.mecanismoPago = mecanismoPago;
	}
	public String getFechaCorte() {
		return fechaCorte;
	}
	public void setFechaCorte(String fechaCorte) {
		this.fechaCorte = fechaCorte;
	}
	public Double getSaldoCredito() {
		return saldoCredito;
	}
	public void setSaldoCredito(Double saldoCredito) {
		this.saldoCredito = saldoCredito;
	}
	public Double getMontoExigible() {
		return montoExigible;
	}
	public void setMontoExigible(Double montoExigible) {
		this.montoExigible = montoExigible;
	}
	public Double getMontoExigibleCapital() {
		return montoExigibleCapital;
	}
	public void setMontoExigibleCapital(Double montoExigibleCapital) {
		this.montoExigibleCapital = montoExigibleCapital;
	}
	public Double getMontoExigibleInteres() {
		return montoExigibleInteres;
	}
	public void setMontoExigibleInteres(Double montoExigibleInteres) {
		this.montoExigibleInteres = montoExigibleInteres;
	}
	public Double getMontoExigibleComision() {
		return montoExigibleComision;
	}
	public void setMontoExigibleComision(Double montoExigibleComision) {
		this.montoExigibleComision = montoExigibleComision;
	}
	public Double getMontoExigibleIva() {
		return montoExigibleIva;
	}
	public void setMontoExigibleIva(Double montoExigibleIva) {
		this.montoExigibleIva = montoExigibleIva;
	}
	public Double getMontoExigibleComFP() {
		return montoExigibleComFP;
	}
	public void setMontoExigibleComFP(Double montoExigibleComFP) {
		this.montoExigibleComFP = montoExigibleComFP;
	}
	public Double getPagoRealizado() {
		return pagoRealizado;
	}
	public void setPagoRealizado(Double pagoRealizado) {
		this.pagoRealizado = pagoRealizado;
	}
	public Double getPagoRealizadoCapital() {
		return pagoRealizadoCapital;
	}
	public void setPagoRealizadoCapital(Double pagoRealizadoCapital) {
		this.pagoRealizadoCapital = pagoRealizadoCapital;
	}
	public Double getPagoRealizadoInteres() {
		return pagoRealizadoInteres;
	}
	public void setPagoRealizadoInteres(Double pagoRealizadoInteres) {
		this.pagoRealizadoInteres = pagoRealizadoInteres;
	}
	public Double getPagoRealizadoComision() {
		return pagoRealizadoComision;
	}
	public void setPagoRealizadoComision(Double pagoRealizadoComision) {
		this.pagoRealizadoComision = pagoRealizadoComision;
	}
	public Double getPagoRealizadoIva() {
		return pagoRealizadoIva;
	}
	public void setPagoRealizadoIva(Double pagoRealizadoIva) {
		this.pagoRealizadoIva = pagoRealizadoIva;
	}
	public Double getPagoRealizadoComFP() {
		return pagoRealizadoComFP;
	}
	public void setPagoRealizadoComFP(Double pagoRealizadoComFP) {
		this.pagoRealizadoComFP = pagoRealizadoComFP;
	}
	public Integer getClasificacionCredito() {
		return clasificacionCredito;
	}
	public void setClasificacionCredito(Integer clasificacionCredito) {
		this.clasificacionCredito = clasificacionCredito;
	}
	public Double getQcbd() {
		return qcbd;
	}
	public void setQcbd(Double qcbd) {
		this.qcbd = qcbd;
	}
	public Integer getRelAcreditado() {
		return relAcreditado;
	}
	public void setRelAcreditado(Integer relAcreditado) {
		this.relAcreditado = relAcreditado;
	}
	public Integer getCveConsulta() {
		return cveConsulta;
	}
	public void setCveConsulta(Integer cveConsulta) {
		this.cveConsulta = cveConsulta;
	}
	public Integer getIndicadorGarantia() {
		return indicadorGarantia;
	}
	public void setIndicadorGarantia(Integer indicadorGarantia) {
		this.indicadorGarantia = indicadorGarantia;
	}
	public Integer getNumeroGarantias() {
		return numeroGarantias;
	}
	public void setNumeroGarantias(Integer numeroGarantias) {
		this.numeroGarantias = numeroGarantias;
	}
	public Double getPromedioPorcentajePR() {
		return promedioPorcentajePR;
	}
	public void setPromedioPorcentajePR(Double promedioPorcentajePR) {
		this.promedioPorcentajePR = promedioPorcentajePR;
	}
	public Integer getDiasAtraso() {
		return diasAtraso;
	}
	public void setDiasAtraso(Integer diasAtraso) {
		this.diasAtraso = diasAtraso;
	}
	public Double getAtr() {
		return atr;
	}
	public void setAtr(Double atr) {
		this.atr = atr;
	}
	public Integer getMesesSics() {
		return mesesSics;
	}
	public void setMesesSics(Integer mesesSics) {
		this.mesesSics = mesesSics;
	}
	public Integer getSegmentoRiesgo() {
		return segmentoRiesgo;
	}
	public void setSegmentoRiesgo(Integer segmentoRiesgo) {
		this.segmentoRiesgo = segmentoRiesgo;
	}
	public Double getMontoSics() {
		return montoSics;
	}
	public void setMontoSics(Double montoSics) {
		this.montoSics = montoSics;
	}
	public Double getCociente() {
		return cociente;
	}
	public void setCociente(Double cociente) {
		this.cociente = cociente;
	}
	public Integer getAntiguedadAcreditado() {
		return antiguedadAcreditado;
	}
	public void setAntiguedadAcreditado(Integer antiguedadAcreditado) {
		this.antiguedadAcreditado = antiguedadAcreditado;
	}
	public Double getIngresoMensual() {
		return ingresoMensual;
	}
	public void setIngresoMensual(Double ingresoMensual) {
		this.ingresoMensual = ingresoMensual;
	}
	public Double getExpIncumplimiento() {
		return expIncumplimiento;
	}
	public void setExpIncumplimiento(Double expIncumplimiento) {
		this.expIncumplimiento = expIncumplimiento;
	}
	public Double getMontoReserva() {
		return montoReserva;
	}
	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}
	public Integer getMetodologia() {
		return metodologia;
	}
	public void setMetodologia(Integer metodologia) {
		this.metodologia = metodologia;
	}
	public Double getPiInterna() {
		return piInterna;
	}
	public void setPiInterna(Double piInterna) {
		this.piInterna = piInterna;
	}
	public Double getSeveridadPerdidaInterna() {
		return severidadPerdidaInterna;
	}
	public void setSeveridadPerdidaInterna(Double severidadPerdidaInterna) {
		this.severidadPerdidaInterna = severidadPerdidaInterna;
	}
	public Double getExpIncumpInterna() {
		return expIncumpInterna;
	}
	public void setExpIncumpInterna(Double expIncumpInterna) {
		this.expIncumpInterna = expIncumpInterna;
	}
	public Double getMontoReservasConst() {
		return montoReservasConst;
	}
	public void setMontoReservasConst(Double montoReservasConst) {
		this.montoReservasConst = montoReservasConst;
	}
	public Double getAforo() {
		return aforo;
	}
	public void setAforo(Double aforo) {
		this.aforo = aforo;
	}
	public Double getEnganche() {
		return enganche;
	}
	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}
	public Double getValorTotalBienACredito() {
		return valorTotalBienACredito;
	}
	public void setValorTotalBienACredito(Double valorTotalBienACredito) {
		this.valorTotalBienACredito = valorTotalBienACredito;
	}
	public Double getCat() {
		return cat;
	}
	public void setCat(Double cat) {
		this.cat = cat;
	}
	public Double getCatPublicidad() {
		return catPublicidad;
	}
	public void setCatPublicidad(Double catPublicidad) {
		this.catPublicidad = catPublicidad;
	}
	public Double getMontoExigibleSinSeguros() {
		return montoExigibleSinSeguros;
	}
	public void setMontoExigibleSinSeguros(Double montoExigibleSinSeguros) {
		this.montoExigibleSinSeguros = montoExigibleSinSeguros;
	}
	public Integer getCatalogoModCAT() {
		return catalogoModCAT;
	}
	public void setCatalogoModCAT(Integer catalogoModCAT) {
		this.catalogoModCAT = catalogoModCAT;
	}
	public Double getPrimaSeguroObligatorio() {
		return primaSeguroObligatorio;
	}
	public void setPrimaSeguroObligatorio(Double primaSeguroObligatorio) {
		this.primaSeguroObligatorio = primaSeguroObligatorio;
	}
	public Double getPrimaSeguroDanios() {
		return primaSeguroDanios;
	}
	public void setPrimaSeguroDanios(Double primaSeguroDanios) {
		this.primaSeguroDanios = primaSeguroDanios;
	}

	
	
}