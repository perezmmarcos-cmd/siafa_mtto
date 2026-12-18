package finanmadrid.persistencia.pojo.reportesCIBanco;

import java.text.DecimalFormat;

public class ReporteBIBM {
	private 	String 	fechaEntrega;			//     - Fecha entrega 
	
	private 	Long	idProducto; 			// (1) - Identificador del producto	
	private 	String	folioCredito;			// (2) - Folio de credito 				
	private 	String	folioCliente;			// (3) - Folio del Cliente
	private 	Integer	reestructura;			// (4) - Reestructura
	private 	String	fechaInicioCredito;		// (5) - Fecha de Inicio del Credito
	private 	String	fechaTVencimiento;		// (6) - Fecha Teorica de Vencimiento del Credito
	private 	Integer	escalaPeriodos; 		// (7) - Escala de los Periodos de Facturacion del Credito - default value 50
	private 	Integer	plazoTotal;				// (8) - Plazo Total
	private 	Double	importeOriginalCredito;	// (9) - Importe Original del Credito
	private 	Double	valorOriginalBien;		// (10) - Valor Original del Bien	
	private 	Double	tasaInteres;			// (11) - Tasa de interes
	private 	Integer	mecanismoPago;			// (12) - Mecanismo de Pago
	private 	String	codigoPostal;			// (13) - Código Postal
	private 	String	fechaCorte; 			// (14) - Fecha de Corte
	private 	Integer plazoRemanente;			// (15) - Plazo Remanente	
	private 	Double	saldoCredito;			// (16) - Saldo del Credito
	private 	Double	montoExigible;			// (17) - Monto Exigible
	private 	Double	pagoRealizado;			// (18) - Pago Realizado
	private 	Double	promedioPorcentajePR; 	// (19) - Promedio de porcentaje de pagos realizados
	private 	Integer	diasAtraso;				// (20) - Dias de atraso
	private 	Integer	numeroAtrasos;			// (21) - Numero de atrasos
	private 	Integer	maxNumAtrasos; 			// (22) - Max. numero de atrasos - reportar en 0
	private 	Integer	indicadorAtrasos; 		// (23) - Indicador de atraso - reportar en 0
	
	private 	Double	sumaExigiblesTC;		// (24) - Suma de Exigibles Teóricos del Credito
	private 	Integer	tipoGarantia;  			// (25) - Tipo garantia - 90 default value
	private 	Double	importeGarantia;		// (26) - Importe de garantia
	private 	String	registroUnicoGM; 		// (27) - Registro Único de Garantías Mobiliarias - NA
	private 	Double	pi; 					// (28) - Probabilidad del incumplimiento
	private 	Long	spNoCubierta; 			// (29) - Severidad Perdida - 65% valor aprox
	private 	Long	spCubierta;				// (30) - Severidad Perdida Cubierta - 0 default value
	private 	Double	expInmNoCubierta;		// (31) - Exposicion Incumplimiento de la parte No Cubierta
	private 	Double	expInmCubierta; 		// (32) - Exposicion Incumplimiento de la parte Cubierta - 0 default value
	private 	Double	montoReserva; 			// (33) - Monto reserva
	private 	Integer	clasificacionCredito;	// (34) - Clasificación del Credito al Fin de Mes
	
	private 	Double	qcbd; 					// (35) - Quitas, Condonaciones , Bonificaciones y Descuentos
	private 	Integer	relAcreditado; 			// (36) - Relación del Acreditado con la Institución
	private 	Integer	cveConsulta;			// (37) - Clave de Consulta a la Sociedad de Información Crediticia - 0 default value
	private 	Integer	metodologia; 			// (38) - Metodologia utilizada para el cálculo de reservas - 0 default value
	private 	Double 	piInterna; 				// (39) - Probabilidad de incumplimiento interna
	private 	Double 	severidadPerdidaInterna;// (40) - Severidad Perdida Interna - campo vacio
	private 	Double 	expIncumpInterna;		// (41) - Exp Incumplimiento Interna - campo vacio
	private 	Double 	montoReservasConst;		// (42) - MONTO DE RESERVAS A CONSTITUIR PARA EL Credito, INTERNO. - campo vacio
	 
	private 	Double 	aforo;					// (43) - Aforo
	private		Double 	enganche;				// (44) - Enganche
	private 	Double 	valorTotalBienACredito; 	// (45) - Valor total del bien a credito
	private 	Double 	cat;						// (46) - Cat calculado por la institucion
	private 	Double 	montoExigibleSinSeguros;	// (47) - Monto exigible sin seguros y comisiones
	private		Integer catalogoModCAT;			// (48) - Catalogo de modalidad del calculo del CAT que utilice la institucion para el credito reportado. 
	private 	Double 	primaSeguroObligatorio;	// (49) - Primas de seguros obligatorios (Excluyendo el seguro de daños)
	private 	Double 	primaSeguroDanios;		// (50) - Prima de seguro de daños.
	
	public String getFechaEntrega() {
		return fechaEntrega;
	}

	public void setFechaEntrega(String fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}

	public void setPlazoRemanente(Integer plazoRemanente) {
		this.plazoRemanente = plazoRemanente;
	}

	public Integer getPlazoRemanente() {
		return plazoRemanente;
	}

	public ReporteBIBM() {
		super();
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


	/**
	 * @return the reestructura
	 */
	public Integer getReestructura() {
		return reestructura;
	}


	/**
	 * @param reestructura the reestructura to set
	 */
	public void setReestructura(Integer reestructura) {
		this.reestructura = reestructura;
	}


	/**
	 * @return the fechaInicioCredito
	 */
	public String getFechaInicioCredito() {
		return fechaInicioCredito;
	}


	/**
	 * @param fechaInicioCredito the fechaInicioCredito to set
	 */
	public void setFechaInicioCredito(String fechaInicioCredito) {
		this.fechaInicioCredito = fechaInicioCredito;
	}


	/**
	 * @return the fechaTVencimiento
	 */
	public String getFechaTVencimiento() {
		return fechaTVencimiento;
	}


	/**
	 * @param fechaTVencimiento the fechaTVencimiento to set
	 */
	public void setFechaTVencimiento(String fechaTVencimiento) {
		this.fechaTVencimiento = fechaTVencimiento;
	}


	/**
	 * @return the escalaPeriodos
	 */
	public Integer getEscalaPeriodos() {
		return escalaPeriodos;
	}


	/**
	 * @param escalaPeriodos the escalaPeriodos to set
	 */
	public void setEscalaPeriodos(Integer escalaPeriodos) {
		this.escalaPeriodos = escalaPeriodos;
	}


	/**
	 * @return the plazoTotal
	 */
	public Integer getPlazoTotal() {
		return plazoTotal;
	}


	/**
	 * @param plazoTotal the plazoTotal to set
	 */
	public void setPlazoTotal(Integer plazoTotal) {
		this.plazoTotal = plazoTotal;
	}


	/**
	 * @return the importeOriginalCredito
	 */
	public Double getImporteOriginalCredito() {
		return importeOriginalCredito;
	}


	/**
	 * @param importeOriginalCredito the importeOriginalCredito to set
	 */
	public void setImporteOriginalCredito(Double importeOriginalCredito) {
		this.importeOriginalCredito = importeOriginalCredito;
	}


	/**
	 * @return the valorOriginalBien
	 */
	public Double getValorOriginalBien() {
		return valorOriginalBien;
	}


	/**
	 * @param valorOriginalBien the valorOriginalBien to set
	 */
	public void setValorOriginalBien(Double valorOriginalBien) {
		this.valorOriginalBien = valorOriginalBien;
	}


	/**
	 * @return the tasaInteres
	 */
	public Double getTasaInteres() {
		return tasaInteres;
	}


	/**
	 * @param tasaInteres the tasaInteres to set
	 */
	public void setTasaInteres(Double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}


	/**
	 * @return the mecanismoPago
	 */
	public Integer getMecanismoPago() {
		return mecanismoPago;
	}


	/**
	 * @param mecanismoPago the mecanismoPago to set
	 */
	public void setMecanismoPago(Integer mecanismoPago) {
		this.mecanismoPago = mecanismoPago;
	}


	/**
	 * @return the codigoPostal
	 */
	public String getCodigoPostal() {
		return codigoPostal;
	}


	/**
	 * @param codigoPostal the codigoPostal to set
	 */
	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}


	/**
	 * @return the fechaCorte
	 */
	public String getFechaCorte() {
		return fechaCorte;
	}


	/**
	 * @param fechaCorte the fechaCorte to set
	 */
	public void setFechaCorte(String fechaCorte) {
		this.fechaCorte = fechaCorte;
	}

	/**
	 * @return the saldoCredito
	 */
	public Double getSaldoCredito() {
		return saldoCredito;
	}


	/**
	 * @param saldoCredito the saldoCredito to set
	 */
	public void setSaldoCredito(Double saldoCredito) {
		this.saldoCredito = saldoCredito;
	}


	/**
	 * @return the montoExigible
	 */
	public Double getMontoExigible() {
		return montoExigible;
	}


	/**
	 * @param montoExigible the montoExigible to set
	 */
	public void setMontoExigible(Double montoExigible) {
		this.montoExigible = montoExigible;
	}


	/**
	 * @return the pagoRealizado
	 */
	public Double getPagoRealizado() {
		return pagoRealizado;
	}


	/**
	 * @param pagoRealizado the pagoRealizado to set
	 */
	public void setPagoRealizado(Double pagoRealizado) {
		this.pagoRealizado = pagoRealizado;
	}


	/**
	 * @return the promedioPorcentajePR
	 */
	public Double getPromedioPorcentajePR() {
		return promedioPorcentajePR;
	}


	/**
	 * @param promedioPorcentajePR the promedioPorcentajePR to set
	 */
	public void setPromedioPorcentajePR(Double promedioPorcentajePR) {
		this.promedioPorcentajePR = promedioPorcentajePR;
	}


	/**
	 * @return the diasAtraso
	 */
	public Integer getDiasAtraso() {
		return diasAtraso;
	}


	/**
	 * @param diasAtraso the diasAtraso to set
	 */
	public void setDiasAtraso(Integer diasAtraso) {
		this.diasAtraso = diasAtraso;
	}


	/**
	 * @return the numeroAtrasos
	 */
	public Integer getNumeroAtrasos() {
		return numeroAtrasos;
	}


	/**
	 * @param numeroAtrasos the numeroAtrasos to set
	 */
	public void setNumeroAtrasos(Integer numeroAtrasos) {
		this.numeroAtrasos = numeroAtrasos;
	}


	/**
	 * @return the maxNumAtrasos
	 */
	public Integer getMaxNumAtrasos() {
		return maxNumAtrasos;
	}


	/**
	 * @param maxNumAtrasos the maxNumAtrasos to set
	 */
	public void setMaxNumAtrasos(Integer maxNumAtrasos) {
		this.maxNumAtrasos = maxNumAtrasos;
	}


	/**
	 * @return the indicadorAtrasos
	 */
	public Integer getIndicadorAtrasos() {
		return indicadorAtrasos;
	}


	/**
	 * @param indicadorAtrasos the indicadorAtrasos to set
	 */
	public void setIndicadorAtrasos(Integer indicadorAtrasos) {
		this.indicadorAtrasos = indicadorAtrasos;
	}


	/**
	 * @return the sumaExigiblesTC
	 */
	public Double getSumaExigiblesTC() {
		return sumaExigiblesTC;
	}


	/**
	 * @param sumaExigiblesTC the sumaExigiblesTC to set
	 */
	public void setSumaExigiblesTC(Double sumaExigiblesTC) {
		this.sumaExigiblesTC = sumaExigiblesTC;
	}


	/**
	 * @return the tipoGarantia
	 */
	public Integer getTipoGarantia() {
		return tipoGarantia;
	}


	/**
	 * @param tipoGarantia the tipoGarantia to set
	 */
	public void setTipoGarantia(Integer tipoGarantia) {
		this.tipoGarantia = tipoGarantia;
	}


	/**
	 * @return the importeGarantia
	 */
	public Double getImporteGarantia() {
		return importeGarantia;
	}


	/**
	 * @param importeGarantia the importeGarantia to set
	 */
	public void setImporteGarantia(Double importeGarantia) {
		this.importeGarantia = importeGarantia;
	}


	/**
	 * @return the registroUnicoGM
	 */
	public String getRegistroUnicoGM() {
		return registroUnicoGM;
	}


	/**
	 * @param registroUnicoGM the registroUnicoGM to set
	 */
	public void setRegistroUnicoGM(String registroUnicoGM) {
		this.registroUnicoGM = registroUnicoGM;
	}


	/**
	 * @return the pi
	 */
	public Double getPi() {
		return pi;
	}


	/**
	 * @param pi the pi to set
	 */
	public void setPi(Double pi) {
		this.pi = pi;
	}

	public Long getSpNoCubierta() {
		return spNoCubierta;
	}

	public void setSpNoCubierta(Long spNoCubierta) {
		if(spNoCubierta != null) { 
			this.spNoCubierta = spNoCubierta;
		} else {
			this.spNoCubierta = 0L;
		}
		this.spNoCubierta = spNoCubierta;
	}

	public Long getSpCubierta() {
		return spCubierta;
	}

	public void setSpCubierta(Long spCubierta) {
		if(spCubierta != null)
			this.spCubierta = spCubierta;
		else
			this.spCubierta = 0L;
	}

	public Double getExpInmNoCubierta() {
		return expInmNoCubierta;
	}


	/**
	 * @param expInmNoCubierta the expInmNoCubierta to set
	 */
	public void setExpInmNoCubierta(Double expInmNoCubierta) {
		if(expInmNoCubierta!=null)
			this.expInmNoCubierta = expInmNoCubierta;
		else
			this.expInmNoCubierta = 0.0;
	}


	/**
	 * @return the expInmCubierta
	 */
	public Double getExpInmCubierta() {
		return expInmCubierta;
	}


	/**
	 * @param expInmCubierta the expInmCubierta to set
	 */
	public void setExpInmCubierta(Double expInmCubierta) {
		this.expInmCubierta = expInmCubierta;
	}


	/**
	 * @return the montoReserva
	 */
	public Double getMontoReserva() {
		return montoReserva;
	}


	/**
	 * @param montoReserva the montoReserva to set
	 */
	public void setMontoReserva(Double montoReserva) {
		this.montoReserva = montoReserva;
	}


	/**
	 * @return the clasificacionCredito
	 */
	public Integer getClasificacionCredito() {
		return clasificacionCredito;
	}


	/**
	 * @param clasificacionCredito the clasificacionCredito to set
	 */
	public void setClasificacionCredito(Integer clasificacionCredito) {
		this.clasificacionCredito = clasificacionCredito;
	}


	/**
	 * @return the qcbd
	 */
	public Double getQcbd() {
		return qcbd;
	}


	/**
	 * @param qcbd the qcbd to set
	 */
	public void setQcbd(Double qcbd) {
		this.qcbd = qcbd;
	}


	/**
	 * @return the relAcreditado
	 */
	public Integer getRelAcreditado() {
		return relAcreditado;
	}


	/**
	 * @param relAcreditado the relAcreditado to set
	 */
	public void setRelAcreditado(Integer relAcreditado) {
		this.relAcreditado = relAcreditado;
	}


	/**
	 * @return the cveConsulta
	 */
	public Integer getCveConsulta() {
		return cveConsulta;
	}


	/**
	 * @param cveConsulta the cveConsulta to set
	 */
	public void setCveConsulta(Integer cveConsulta) {
		this.cveConsulta = cveConsulta;
	}


	/**
	 * @return the metodologia
	 */
	public Integer getMetodologia() {
		return metodologia;
	}


	/**
	 * @param metodologia the metodologia to set
	 */
	public void setMetodologia(Integer metodologia) {
		this.metodologia = metodologia;
	}
	
	/**
	 * 
	 * @return piInterna
	 */
	public Double getPiInterna() {
		return piInterna;
	}

	/**
	 * 
	 * @param piInterna
	 */
	public void setPiInterna(Double piInterna) {
		this.piInterna = piInterna;
	}

	/**
	 * 
	 * @return severidadPerdidaInterna
	 */
	public Double getSeveridadPerdidaInterna() {
		return severidadPerdidaInterna;
	}

	/**
	 * 
	 * @param severidadPerdidaInterna
	 */
	public void setSeveridadPerdidaInterna(Double severidadPerdidaInterna) {
		this.severidadPerdidaInterna = severidadPerdidaInterna;
	}

	/**
	 * 
	 * @return expIncumpInterna
	 */
	public Double getExpIncumpInterna() {
		return expIncumpInterna;
	}

	/**
	 * 
	 * @param expIncumpInterna
	 */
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

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "ReporteBIBM [PlazoRemanente=" + plazoRemanente
				+ ", clasificacionCredito=" + clasificacionCredito
				+ ", codigoPostal=" + codigoPostal + ", cveConsulta="
				+ cveConsulta + ", diasAtraso=" + diasAtraso
				+ ", escalaPeriodos=" + escalaPeriodos + ", expInmCubierta="
				+ expInmCubierta + ", expInmNoCubierta=" + expInmNoCubierta
				+ ", fechaCorte=" + fechaCorte + ", fechaInicioCredito="
				+ fechaInicioCredito + ", fechaTVencimiento="
				+ fechaTVencimiento + ", folio_cliente=" + folioCliente
				+ ", folio_credito=" + folioCredito + ", id_producto="
				+ idProducto + ", importeGarantia=" + importeGarantia
				+ ", importeOriginalCredito=" + importeOriginalCredito
				+ ", indicadorAtrasos=" + indicadorAtrasos + ", maxNumAtrasos="
				+ maxNumAtrasos + ", mecanismoPago=" + mecanismoPago
				+ ", metodologia=" + metodologia + ", montoExigible="
				+ montoExigible + ", montoReserva=" + montoReserva
				+ ", numeroAtrasos=" + numeroAtrasos + ", pagoRealizado="
				+ pagoRealizado + ", pi=" + pi + ", plazoTotal=" + plazoTotal
				+ ", promedioPorcentajePR=" + promedioPorcentajePR + ", qcbd="
				+ qcbd + ", reestructura=" + reestructura
				+ ", registroUnicoGM=" + registroUnicoGM + ", relAcreditado="
				+ relAcreditado + ", saldoCredito=" + saldoCredito
				+ ", severidadPerdida=" + spNoCubierta
				+ ", severidadPerdidaCubierta=" + spCubierta
				+ ", sumaExigiblesTC=" + sumaExigiblesTC + ", tasaInteres="
				+ tasaInteres + ", tipoGarantia=" + tipoGarantia
				+ ", valorOriginalBien=" + valorOriginalBien + ", aforo=" + aforo 
				+ ", enganche=" + enganche + ", valorTotalBienACredito=" + valorTotalBienACredito 
				+ ", cat=" + cat + ", montoExigibleSinSeguros=" + montoExigibleSinSeguros
				+ ", catalogoModCAT="+ catalogoModCAT + ", primaSeguroObligatorio=" + primaSeguroObligatorio
				+ ", primaSeguroDanios="+ primaSeguroDanios + "]";
	}


	public String toStringPlain() {
		DecimalFormat twoDForm = new DecimalFormat("#######0.00");
		StringBuilder cadena = new StringBuilder();
		
		cadena.append(idProducto);				// (1) - Identificador del producto	
		cadena.append(";");
		cadena.append(folioCredito);			// (2) - Folio de credito 				
		cadena.append(";");
		cadena.append(folioCliente);			// (3) - Folio del Cliente
		cadena.append(";");
		cadena.append(reestructura);			// (4) - Reestructura
		cadena.append(";");
		cadena.append(fechaInicioCredito);		// (5) - Fecha de Inicio del Credito
		cadena.append(";");
		cadena.append(fechaTVencimiento);		// (6) - Fecha Teorica de Vencimiento del Credito
		cadena.append(";");
		cadena.append(escalaPeriodos );			// (7) - Escala de los Periodos de Facturacion del Credito - default value 50
		cadena.append(";");
		cadena.append(plazoTotal);				// (8) - Plazo Total
		cadena.append(";");
		cadena.append(twoDForm.format(importeOriginalCredito));	// (9) - Importe Original del Credito
		cadena.append(";");
		cadena.append(twoDForm.format(valorOriginalBien));		// (10) - Valor Original del Bien
		cadena.append(";");
		cadena.append(twoDForm.format(tasaInteres) );			// (11) - Tasa de interes
		cadena.append(";");
		cadena.append(mecanismoPago);			// (12) - Mecanismo de Pago
		cadena.append(";");
		cadena.append(codigoPostal);			// (13) - Código Postal
		cadena.append(";");
		cadena.append(fechaCorte );				// (14) - Fecha de Corte
		cadena.append(";");
		cadena.append(plazoRemanente);			// (15) - Plazo Remanente - campo vacio
		cadena.append(";");
		cadena.append(twoDForm.format(saldoCredito));			// (16) - Saldo del Credito
		cadena.append(";");
		cadena.append(twoDForm.format(montoExigible));			// (17) - Monto Exigible
		cadena.append(";");
		cadena.append(twoDForm.format(pagoRealizado));			// (18) - Pago Realizado
		cadena.append(";");
		cadena.append(twoDForm.format(promedioPorcentajePR)); 	// (19) - Promedio de porcentaje de pagos realizados
		cadena.append(";");
		cadena.append(diasAtraso);				// (20) - Dias de atraso
		cadena.append(";");
		cadena.append(numeroAtrasos);			// (21) - Numero de atrasos
		cadena.append(";");
		cadena.append(maxNumAtrasos );			// (22) - Max. numero de atrasos - reportar en 0
		cadena.append(";");
		cadena.append(indicadorAtrasos); 		// (23) - Indicador de atraso - reportar en 0
		cadena.append(";");
		cadena.append(twoDForm.format(sumaExigiblesTC));		// (24) - Suma de Exigibles Teóricos del Credito
		cadena.append(";");
		cadena.append(tipoGarantia);			// (25) - Tipo garantia - 90 default value
		cadena.append(";");
		if (importeGarantia != null) {
			cadena.append(twoDForm.format(importeGarantia));		// (26) - Importe de garantia
		}
		cadena.append(";");
		if (registroUnicoGM != null) {
			cadena.append(registroUnicoGM); 		// (27) - Registro Único de Garantías Mobiliarias - NA
		}
		cadena.append(";");
		cadena.append(twoDForm.format(pi));		// (28) - probabilidad del incumplimiento
		cadena.append(";");
		cadena.append(spNoCubierta );			// (29) - severidad Perdida - 65% valor aprox 
		cadena.append(";");
		cadena.append(spCubierta );				// (30) - severidad Perdida Cubierta - 0 default value
		cadena.append(";");
		cadena.append(twoDForm.format(expInmNoCubierta));		// (31) - exposicion Incumplimiento de la parte No Cubierta
		cadena.append(";");
		cadena.append(twoDForm.format(expInmCubierta)); 		// (32) - exposicion Incumplimiento de la parte Cubierta - 0 default value
		cadena.append(";");
		cadena.append(twoDForm.format(montoReserva));			// (33) - monto reserva
		cadena.append(";");
		cadena.append(clasificacionCredito);	// (34) - Clasificación del Credito al Fin de Mes
		cadena.append(";");
		cadena.append(twoDForm.format(qcbd) );					// (35) - Quitas, Condonaciones , Bonificaciones y Descuentos
		cadena.append(";");
		cadena.append(relAcreditado );			// (36) - Relación del Acreditado con la Institución
		cadena.append(";");
		if (cveConsulta != null) {
			cadena.append(cveConsulta);				// (37) - Clave de Consulta a la Sociedad de Información Crediticia - 0 default value
		}
		cadena.append(";");
		cadena.append(metodologia);			// (38) - Metodologia utilizada para el cálculo de reservas - 0 default value
		cadena.append(";");
		if (piInterna != null){
			cadena.append(twoDForm.format(piInterna));				// (39) - Probabilidad de incumplimiento interna
		} 
		cadena.append(";");
		if (severidadPerdidaInterna != null) {
			cadena.append(twoDForm.format(severidadPerdidaInterna));	// (40) - severidad Perdida Interna - campo vacio
		}
		cadena.append(";");
		if (expIncumpInterna != null) {
			cadena.append(twoDForm.format(expIncumpInterna));			// (41) - exp Incumplimiento Interna - campo vacio
		}
		cadena.append(";");
		if (montoReservasConst != null) {
			cadena.append(twoDForm.format(montoReservasConst));			// (42) - MONTO DE RESERVAS A CONSTITUIR PARA EL CREDITO, INTERNO. - campo vacio
		}
		cadena.append(";");
		cadena.append(twoDForm.format(aforo));					// (45) - Aforo
		cadena.append(";");
		cadena.append(twoDForm.format(enganche));				// (46) - Enganche
		cadena.append(";");
		cadena.append(twoDForm.format(valorTotalBienACredito));	// (47) - Valor total del bien a credito
		cadena.append(";");
		cadena.append(twoDForm.format(cat));					// (48) - Cat calculado por la institucion
		cadena.append(";");
		cadena.append(twoDForm.format(montoExigibleSinSeguros));// (49) - Monto exigible sin seguros y comisiones
		cadena.append(";");
		cadena.append(catalogoModCAT);					// (50) - Catalogo de modalidad del calculo del CAT que utilice la institucion para el credito reportado. 
		cadena.append(";");
		cadena.append(twoDForm.format(primaSeguroObligatorio)); // (51) - Primas de seguros obligatorios (Excluyendo el seguro de daños)
		cadena.append(";");
		cadena.append(twoDForm.format(primaSeguroDanios));		// (52) - Prima de seguro de daños.
		
		return cadena.toString();
	}
}


