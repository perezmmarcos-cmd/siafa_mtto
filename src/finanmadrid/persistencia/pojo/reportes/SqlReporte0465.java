package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @author amarroquin
 *
 */
public class SqlReporte0465 implements Serializable {
	
	private static final long serialVersionUID = 1162452503433538452L;
	
	private Integer	numeroSecuencia;		
	private Long reporte;
	private String idCreditoAsignado;	
	private Long indicadorAtrasos;
	
	private Float probabilidadIncumplimiento;
	private Long puntajeTotal;
	private Long puntajeCuantitativo;
	
	private Long creditoReportadoSic;
	private Long hitSic;
	private Long fechaConsultaSic;
	private Long fechaEstadosFinancieros;
	private Long mesesTransPI100; //Columna 13
	private Long identificadorCarteraVencida;
	private Long lugarRadica;
	
	private Long puntajeAntiguedad; //Columna 16
	private Long puntajePresenciaQuitas;
	private Long puntajePorcentajePagosTiempoNB;
	private Long puntajePorcentajePagosEntidades;
	private Long puntajeCreditosAbiertos;
	private Long puntajeMontoMaximoCredito;
	private Long puntajeNumeroMeses;
	private Long puntajePorcentajePagosInstituciones60;
	private Long puntajePorcentajePagosInstituciones29;
	private Long puntajePorcentajePagosInstituciones90; //Columna 25
	private Long puntajeDiasMoraPromedio;
	private Long puntajeNumeroPagosTiempo;		
	private Long puntajeAportacionesInfonavit;
	private Long puntajeAtrasadosInfonavit;//Columna 29	
	private Long puntajeTasaRetencionLaboral;//Columna 30	
	private Long puntajeIndicadorPersonaMoral;
	private Long puntajeProcesosOriginacion;	
	
	private Long antiguedadSociedad;
	private Float porcentajePagosTiempoNoBan;
	private Float porcentajePagosEntidadesComerciales;	
	private Long creditosAbiertosInstitucionesFinan;	
	private Double montoMaximoCreditoInstFinan;	
	private Long numeroMesesUltimoCredito;	
	private Float porcentajePagosInstituciones60;
	private Float porcentajePagosInstituciones29;
	private Float porcentajePagosInstituciones90;
	private Double numeroDiasMoraPromedio;	
	private Long numeroPagosTiempo; //Columna 43
	private Double aportacionesInfonavit;
	private Double diasAtrasadosInfonavit;
	private Long numeroEmpleados;
	private Float tasaRetencionLaboral;
	private Long indicadorPersonasMorales;
	private Double ventasNetasTotales;
	private Double ingresosBrutosAnuales;
	private Long anioIngresoBrutos;
	
	public SqlReporte0465() {
		super();
	}

	public SqlReporte0465(Integer numeroSecuencia, Long reporte, String idCreditoAsignado, Long indicadorAtrasos, Float probabilidadIncumplimiento, Long puntajeTotal, Long puntajeCuantitativo,
			Long creditoReportadoSic, Long hitSic, Long fechaConsultaSic, Long fechaEstadosFinancieros, Long mesesTransPI100, Long identificadorCarteraVencida, Long lugarRadica,
			Long puntajeAntiguedad, Long puntajePresenciaQuitas, Long puntajePorcentajePagosTiempoNB, Long puntajePorcentajePagosEntidades, Long puntajeCreditosAbiertos,
			Long puntajeMontoMaximoCredito, Long puntajeNumeroMeses, Long puntajePorcentajePagosInstituciones60, Long puntajePorcentajePagosInstituciones29,
			Long puntajePorcentajePagosInstituciones90, Long puntajeDiasMoraPromedio, Long puntajeNumeroPagosTiempo, Long puntajeAportacionesInfonavit, Long puntajeAtrasadosInfonavit,
			Long puntajeTasaRetencionLaboral, Long puntajeIndicadorPersonaMoral, Long puntajeProcesosOriginacion, Long antiguedadSociedad, Float porcentajePagosTiempoNoBan,
			Float porcentajePagosEntidadesComerciales, Long creditosAbiertosInstitucionesFinan, Double montoMaximoCreditoInstFinan, Long numeroMesesUltimoCredito,
			Float porcentajePagosInstituciones60, Float porcentajePagosInstituciones29, Float porcentajePagosInstituciones90, Double numeroDiasMoraPromedio, Long numeroPagosTiempo,
			Double aportacionesInfonavit, Double diasAtrasadosInfonavit, Long numeroEmpleados, Float tasaRetencionLaboral, Long indicadorPersonasMorales, Double ventasNetasTotales,
			Double ingresosBrutosAnuales, Long anioIngresoBrutos) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idCreditoAsignado = idCreditoAsignado;
		this.indicadorAtrasos = indicadorAtrasos;
		this.probabilidadIncumplimiento = probabilidadIncumplimiento;
		this.puntajeTotal = puntajeTotal;
		this.puntajeCuantitativo = puntajeCuantitativo;
		this.creditoReportadoSic = creditoReportadoSic;
		this.hitSic = hitSic;
		this.fechaConsultaSic = fechaConsultaSic;
		this.fechaEstadosFinancieros = fechaEstadosFinancieros;
		this.mesesTransPI100 = mesesTransPI100;
		this.identificadorCarteraVencida = identificadorCarteraVencida;
		this.lugarRadica = lugarRadica;
		this.puntajeAntiguedad = puntajeAntiguedad;
		this.puntajePresenciaQuitas = puntajePresenciaQuitas;
		this.puntajePorcentajePagosTiempoNB = puntajePorcentajePagosTiempoNB;
		this.puntajePorcentajePagosEntidades = puntajePorcentajePagosEntidades;
		this.puntajeCreditosAbiertos = puntajeCreditosAbiertos;
		this.puntajeMontoMaximoCredito = puntajeMontoMaximoCredito;
		this.puntajeNumeroMeses = puntajeNumeroMeses;
		this.puntajePorcentajePagosInstituciones60 = puntajePorcentajePagosInstituciones60;
		this.puntajePorcentajePagosInstituciones29 = puntajePorcentajePagosInstituciones29;
		this.puntajePorcentajePagosInstituciones90 = puntajePorcentajePagosInstituciones90;
		this.puntajeDiasMoraPromedio = puntajeDiasMoraPromedio;
		this.puntajeNumeroPagosTiempo = puntajeNumeroPagosTiempo;
		this.puntajeAportacionesInfonavit = puntajeAportacionesInfonavit;
		this.puntajeAtrasadosInfonavit = puntajeAtrasadosInfonavit;
		this.puntajeTasaRetencionLaboral = puntajeTasaRetencionLaboral;
		this.puntajeIndicadorPersonaMoral = puntajeIndicadorPersonaMoral;
		this.puntajeProcesosOriginacion = puntajeProcesosOriginacion;
		this.antiguedadSociedad = antiguedadSociedad;
		this.porcentajePagosTiempoNoBan = porcentajePagosTiempoNoBan;
		this.porcentajePagosEntidadesComerciales = porcentajePagosEntidadesComerciales;
		this.creditosAbiertosInstitucionesFinan = creditosAbiertosInstitucionesFinan;
		this.montoMaximoCreditoInstFinan = montoMaximoCreditoInstFinan;
		this.numeroMesesUltimoCredito = numeroMesesUltimoCredito;
		this.porcentajePagosInstituciones60 = porcentajePagosInstituciones60;
		this.porcentajePagosInstituciones29 = porcentajePagosInstituciones29;
		this.porcentajePagosInstituciones90 = porcentajePagosInstituciones90;
		this.numeroDiasMoraPromedio = numeroDiasMoraPromedio;
		this.numeroPagosTiempo = numeroPagosTiempo;
		this.aportacionesInfonavit = aportacionesInfonavit;
		this.diasAtrasadosInfonavit = diasAtrasadosInfonavit;
		this.numeroEmpleados = numeroEmpleados;
		this.tasaRetencionLaboral = tasaRetencionLaboral;
		this.indicadorPersonasMorales = indicadorPersonasMorales;
		this.ventasNetasTotales = ventasNetasTotales;
		this.ingresosBrutosAnuales = ingresosBrutosAnuales;
		this.anioIngresoBrutos = anioIngresoBrutos;
	}

	public Integer getNumeroSecuencia() {
		return numeroSecuencia;
	}

	public void setNumeroSecuencia(Integer numeroSecuencia) {
		this.numeroSecuencia = numeroSecuencia;
	}

	public Long getReporte() {
		return reporte;
	}

	public void setReporte(Long reporte) {
		this.reporte = reporte;
	}

	public String getIdCreditoAsignado() {
		return idCreditoAsignado;
	}

	public void setIdCreditoAsignado(String idCreditoAsignado) {
		this.idCreditoAsignado = idCreditoAsignado;
	}

	public Long getIndicadorAtrasos() {
		return indicadorAtrasos;
	}

	public void setIndicadorAtrasos(Long indicadorAtrasos) {
		this.indicadorAtrasos = indicadorAtrasos;
	}

	public Float getProbabilidadIncumplimiento() {
		return probabilidadIncumplimiento;
	}

	public void setProbabilidadIncumplimiento(Float probabilidadIncumplimiento) {
		this.probabilidadIncumplimiento = probabilidadIncumplimiento;
	}

	public Long getPuntajeTotal() {
		return puntajeTotal;
	}

	public void setPuntajeTotal(Long puntajeTotal) {
		this.puntajeTotal = puntajeTotal;
	}

	public Long getPuntajeCuantitativo() {
		return puntajeCuantitativo;
	}

	public void setPuntajeCuantitativo(Long puntajeCuantitativo) {
		this.puntajeCuantitativo = puntajeCuantitativo;
	}

	public Long getCreditoReportadoSic() {
		return creditoReportadoSic;
	}

	public void setCreditoReportadoSic(Long creditoReportadoSic) {
		this.creditoReportadoSic = creditoReportadoSic;
	}

	public Long getHitSic() {
		return hitSic;
	}

	public void setHitSic(Long hitSic) {
		this.hitSic = hitSic;
	}

	public Long getFechaConsultaSic() {
		return fechaConsultaSic;
	}

	public void setFechaConsultaSic(Long fechaConsultaSic) {
		this.fechaConsultaSic = fechaConsultaSic;
	}

	public Long getFechaEstadosFinancieros() {
		return fechaEstadosFinancieros;
	}

	public void setFechaEstadosFinancieros(Long fechaEstadosFinancieros) {
		this.fechaEstadosFinancieros = fechaEstadosFinancieros;
	}

	public Long getMesesTransPI100() {
		return mesesTransPI100;
	}

	public void setMesesTransPI100(Long mesesTransPI100) {
		this.mesesTransPI100 = mesesTransPI100;
	}

	public Long getIdentificadorCarteraVencida() {
		return identificadorCarteraVencida;
	}

	public void setIdentificadorCarteraVencida(Long identificadorCarteraVencida) {
		this.identificadorCarteraVencida = identificadorCarteraVencida;
	}

	public Long getLugarRadica() {
		return lugarRadica;
	}

	public void setLugarRadica(Long lugarRadica) {
		this.lugarRadica = lugarRadica;
	}

	public Long getPuntajeAntiguedad() {
		return puntajeAntiguedad;
	}

	public void setPuntajeAntiguedad(Long puntajeAntiguedad) {
		this.puntajeAntiguedad = puntajeAntiguedad;
	}

	public Long getPuntajePresenciaQuitas() {
		return puntajePresenciaQuitas;
	}

	public void setPuntajePresenciaQuitas(Long puntajePresenciaQuitas) {
		this.puntajePresenciaQuitas = puntajePresenciaQuitas;
	}

	public Long getPuntajePorcentajePagosTiempoNB() {
		return puntajePorcentajePagosTiempoNB;
	}

	public void setPuntajePorcentajePagosTiempoNB(Long puntajePorcentajePagosTiempoNB) {
		this.puntajePorcentajePagosTiempoNB = puntajePorcentajePagosTiempoNB;
	}

	public Long getPuntajePorcentajePagosEntidades() {
		return puntajePorcentajePagosEntidades;
	}

	public void setPuntajePorcentajePagosEntidades(Long puntajePorcentajePagosEntidades) {
		this.puntajePorcentajePagosEntidades = puntajePorcentajePagosEntidades;
	}

	public Long getPuntajeCreditosAbiertos() {
		return puntajeCreditosAbiertos;
	}

	public void setPuntajeCreditosAbiertos(Long puntajeCreditosAbiertos) {
		this.puntajeCreditosAbiertos = puntajeCreditosAbiertos;
	}

	public Long getPuntajeMontoMaximoCredito() {
		return puntajeMontoMaximoCredito;
	}

	public void setPuntajeMontoMaximoCredito(Long puntajeMontoMaximoCredito) {
		this.puntajeMontoMaximoCredito = puntajeMontoMaximoCredito;
	}

	public Long getPuntajeNumeroMeses() {
		return puntajeNumeroMeses;
	}

	public void setPuntajeNumeroMeses(Long puntajeNumeroMeses) {
		this.puntajeNumeroMeses = puntajeNumeroMeses;
	}

	public Long getPuntajePorcentajePagosInstituciones60() {
		return puntajePorcentajePagosInstituciones60;
	}

	public void setPuntajePorcentajePagosInstituciones60(Long puntajePorcentajePagosInstituciones60) {
		this.puntajePorcentajePagosInstituciones60 = puntajePorcentajePagosInstituciones60;
	}

	public Long getPuntajePorcentajePagosInstituciones29() {
		return puntajePorcentajePagosInstituciones29;
	}

	public void setPuntajePorcentajePagosInstituciones29(Long puntajePorcentajePagosInstituciones29) {
		this.puntajePorcentajePagosInstituciones29 = puntajePorcentajePagosInstituciones29;
	}

	public Long getPuntajePorcentajePagosInstituciones90() {
		return puntajePorcentajePagosInstituciones90;
	}

	public void setPuntajePorcentajePagosInstituciones90(Long puntajePorcentajePagosInstituciones90) {
		this.puntajePorcentajePagosInstituciones90 = puntajePorcentajePagosInstituciones90;
	}

	public Long getPuntajeDiasMoraPromedio() {
		return puntajeDiasMoraPromedio;
	}

	public void setPuntajeDiasMoraPromedio(Long puntajeDiasMoraPromedio) {
		this.puntajeDiasMoraPromedio = puntajeDiasMoraPromedio;
	}

	public Long getPuntajeNumeroPagosTiempo() {
		return puntajeNumeroPagosTiempo;
	}

	public void setPuntajeNumeroPagosTiempo(Long puntajeNumeroPagosTiempo) {
		this.puntajeNumeroPagosTiempo = puntajeNumeroPagosTiempo;
	}

	public Long getPuntajeAportacionesInfonavit() {
		return puntajeAportacionesInfonavit;
	}

	public void setPuntajeAportacionesInfonavit(Long puntajeAportacionesInfonavit) {
		this.puntajeAportacionesInfonavit = puntajeAportacionesInfonavit;
	}

	public Long getPuntajeAtrasadosInfonavit() {
		return puntajeAtrasadosInfonavit;
	}

	public void setPuntajeAtrasadosInfonavit(Long puntajeAtrasadosInfonavit) {
		this.puntajeAtrasadosInfonavit = puntajeAtrasadosInfonavit;
	}

	public Long getPuntajeTasaRetencionLaboral() {
		return puntajeTasaRetencionLaboral;
	}

	public void setPuntajeTasaRetencionLaboral(Long puntajeTasaRetencionLaboral) {
		this.puntajeTasaRetencionLaboral = puntajeTasaRetencionLaboral;
	}

	public Long getPuntajeIndicadorPersonaMoral() {
		return puntajeIndicadorPersonaMoral;
	}

	public void setPuntajeIndicadorPersonaMoral(Long puntajeIndicadorPersonaMoral) {
		this.puntajeIndicadorPersonaMoral = puntajeIndicadorPersonaMoral;
	}

	public Long getPuntajeProcesosOriginacion() {
		return puntajeProcesosOriginacion;
	}

	public void setPuntajeProcesosOriginacion(Long puntajeProcesosOriginacion) {
		this.puntajeProcesosOriginacion = puntajeProcesosOriginacion;
	}

	public Long getAntiguedadSociedad() {
		return antiguedadSociedad;
	}

	public void setAntiguedadSociedad(Long antiguedadSociedad) {
		this.antiguedadSociedad = antiguedadSociedad;
	}

	public Float getPorcentajePagosTiempoNoBan() {
		return porcentajePagosTiempoNoBan;
	}

	public void setPorcentajePagosTiempoNoBan(Float porcentajePagosTiempoNoBan) {
		this.porcentajePagosTiempoNoBan = porcentajePagosTiempoNoBan;
	}

	public Float getPorcentajePagosEntidadesComerciales() {
		return porcentajePagosEntidadesComerciales;
	}

	public void setPorcentajePagosEntidadesComerciales(Float porcentajePagosEntidadesComerciales) {
		this.porcentajePagosEntidadesComerciales = porcentajePagosEntidadesComerciales;
	}

	public Long getCreditosAbiertosInstitucionesFinan() {
		return creditosAbiertosInstitucionesFinan;
	}

	public void setCreditosAbiertosInstitucionesFinan(Long creditosAbiertosInstitucionesFinan) {
		this.creditosAbiertosInstitucionesFinan = creditosAbiertosInstitucionesFinan;
	}

	public Double getMontoMaximoCreditoInstFinan() {
		return montoMaximoCreditoInstFinan;
	}

	public void setMontoMaximoCreditoInstFinan(Double montoMaximoCreditoInstFinan) {
		this.montoMaximoCreditoInstFinan = montoMaximoCreditoInstFinan;
	}

	public Long getNumeroMesesUltimoCredito() {
		return numeroMesesUltimoCredito;
	}

	public void setNumeroMesesUltimoCredito(Long numeroMesesUltimoCredito) {
		this.numeroMesesUltimoCredito = numeroMesesUltimoCredito;
	}

	public Float getPorcentajePagosInstituciones60() {
		return porcentajePagosInstituciones60;
	}

	public void setPorcentajePagosInstituciones60(Float porcentajePagosInstituciones60) {
		this.porcentajePagosInstituciones60 = porcentajePagosInstituciones60;
	}

	public Float getPorcentajePagosInstituciones29() {
		return porcentajePagosInstituciones29;
	}

	public void setPorcentajePagosInstituciones29(Float porcentajePagosInstituciones29) {
		this.porcentajePagosInstituciones29 = porcentajePagosInstituciones29;
	}

	public Float getPorcentajePagosInstituciones90() {
		return porcentajePagosInstituciones90;
	}

	public void setPorcentajePagosInstituciones90(Float porcentajePagosInstituciones90) {
		this.porcentajePagosInstituciones90 = porcentajePagosInstituciones90;
	}

	public Double getNumeroDiasMoraPromedio() {
		return numeroDiasMoraPromedio;
	}

	public void setNumeroDiasMoraPromedio(Double numeroDiasMoraPromedio) {
		this.numeroDiasMoraPromedio = numeroDiasMoraPromedio;
	}

	public Long getNumeroPagosTiempo() {
		return numeroPagosTiempo;
	}

	public void setNumeroPagosTiempo(Long numeroPagosTiempo) {
		this.numeroPagosTiempo = numeroPagosTiempo;
	}

	public Double getAportacionesInfonavit() {
		return aportacionesInfonavit;
	}

	public void setAportacionesInfonavit(Double aportacionesInfonavit) {
		this.aportacionesInfonavit = aportacionesInfonavit;
	}

	public Double getDiasAtrasadosInfonavit() {
		return diasAtrasadosInfonavit;
	}

	public void setDiasAtrasadosInfonavit(Double diasAtrasadosInfonavit) {
		this.diasAtrasadosInfonavit = diasAtrasadosInfonavit;
	}

	public Long getNumeroEmpleados() {
		return numeroEmpleados;
	}

	public void setNumeroEmpleados(Long numeroEmpleados) {
		this.numeroEmpleados = numeroEmpleados;
	}

	public Float getTasaRetencionLaboral() {
		return tasaRetencionLaboral;
	}

	public void setTasaRetencionLaboral(Float tasaRetencionLaboral) {
		this.tasaRetencionLaboral = tasaRetencionLaboral;
	}

	public Long getIndicadorPersonasMorales() {
		return indicadorPersonasMorales;
	}

	public void setIndicadorPersonasMorales(Long indicadorPersonasMorales) {
		this.indicadorPersonasMorales = indicadorPersonasMorales;
	}

	public Double getVentasNetasTotales() {
		return ventasNetasTotales;
	}

	public void setVentasNetasTotales(Double ventasNetasTotales) {
		this.ventasNetasTotales = ventasNetasTotales;
	}

	public Double getIngresosBrutosAnuales() {
		return ingresosBrutosAnuales;
	}

	public void setIngresosBrutosAnuales(Double ingresosBrutosAnuales) {
		this.ingresosBrutosAnuales = ingresosBrutosAnuales;
	}

	public Long getAnioIngresoBrutos() {
		return anioIngresoBrutos;
	}

	public void setAnioIngresoBrutos(Long anioIngresoBrutos) {
		this.anioIngresoBrutos = anioIngresoBrutos;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}