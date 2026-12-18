package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ
 * @author amarroquin
 *
 */
public class SqlReporte0470 implements Serializable {
	
	private static final long serialVersionUID = -9166411313314431109L;
	
	//Reporte 0470
	private Integer	numeroSecuencia;
	private Long reporte;
	private String idCreditoAsignado;	
	private Long clasificacionTamanioVentas;

	
	private Float probabilidadIncumplimiento;
	private Long puntajeTotal;
	private Long puntajeCuantitativo;
	private Long puntajeCualitativo;
	
	private Long creditoReportadoSic;
	private Long alfa;	
	private Long hitSic;
	private Long fechaConsulta;
	private Long fechaEstadosFinancieros;
	private Long numeroMeses;
	private Long identificadorCarteraVencida;
	private Long lugarRadica;

	private Long puntajeDiasMoraPromedio;
	private Long puntajePorcentajePagosTiempoB;
	private Long puntajeNumeroInsitucionesReportadas;
	private Long puntajePorcentajePagosTiempo;
	private Long puntajeTotalPagosInfonavit;
	private Long puntajeDiasAtrasadosInfonavit;
	private Long puntajeTasaRetencionLaboral;
	private Long puntajeRotacionActivosTotales;
	private Long puntajeRotacionCapitalTrabajo;
	private Long puntajeRoe;
	
	private Double numeroDiasMoraPromedio;
	private Float porcentajePagosTiempoInstB;	
	private Long numeroInstitucionesReportadas;
	private Float porcentajePagosTiempoNB;
	private Double totalPagosInfonaUltBim;
	private Double diasAtrasadosInfonavit;
	private Long numeroEmpleados;
	private Float tasaRetencionLaboral;	
	
	private Double pasivoCirculante;
	private Double utilidadNeta;
	private Double capitalContable;
	private Double activoTotalAnual;
	private Double ventasNetasTotales;
	private Double ingresosBrutosAnuales;
	private Long anioIngresoBrutos;

	private Double rotacionActivosTotales;
	private Double activoCirculante;
	private Double rotacionCapitalTrabajo;
	private Double rendimientoSobreCapital;
	
	private Long puntajeEstabilidadEconomica;
	private Long puntajeIntensidad;
	private Long puntajeProveedores;
	private Long puntajeClientes;
	private Long puntajeEstadosFinancieros;
	private Long puntajeNumeroAgencias;
	private Long puntajeIndependencia;
	private Long puntajeEstructuraOrganizacional;
	private Long puntajeComposicion;
	private Long puntajeLiquidez;
	private Long puntajeRazonUafir;
	
	public SqlReporte0470() {
		super();
	}

	public SqlReporte0470(Integer numeroSecuencia, Long reporte, String idCreditoAsignado, Long clasificacionTamanioVentas, Float probabilidadIncumplimiento, Long puntajeTotal,
			Long puntajeCuantitativo, Long puntajeCualitativo, Long creditoReportadoSic, Long alfa, Long hitSic, Long fechaConsulta, Long fechaEstadosFinancieros, Long numeroMeses,
			Long identificadorCarteraVencida, Long lugarRadica, Long puntajeDiasMoraPromedio, Long puntajePorcentajePagosTiempoB, Long puntajeNumeroInsitucionesReportadas,
			Long puntajePorcentajePagosTiempo, Long puntajeTotalPagosInfonavit, Long puntajeDiasAtrasadosInfonavit, Long puntajeTasaRetencionLaboral, Long puntajeRotacionActivosTotales,
			Long puntajeRotacionCapitalTrabajo, Long puntajeRoe, Double numeroDiasMoraPromedio, Float porcentajePagosTiempoInstB, Long numeroInstitucionesReportadas, Float porcentajePagosTiempoNB,
			Double totalPagosInfonaUltBim, Double diasAtrasadosInfonavit, Long numeroEmpleados, Float tasaRetencionLaboral, Double pasivoCirculante, Double utilidadNeta, Double capitalContable,
			Double activoTotalAnual, Double ventasNetasTotales, Double ingresosBrutosAnuales, Long anioIngresoBrutos, Double rotacionActivosTotales, Double activoCirculante,
			Double rotacionCapitalTrabajo, Double rendimientoSobreCapital, Long puntajeEstabilidadEconomica, Long puntajeIntensidad, Long puntajeProveedores, Long puntajeClientes,
			Long puntajeEstadosFinancieros, Long puntajeNumeroAgencias, Long puntajeIndependencia, Long puntajeEstructuraOrganizacional, Long puntajeComposicion, Long puntajeLiquidez,
			Long puntajeRazonUafir) {
		super();
		this.numeroSecuencia = numeroSecuencia;
		this.reporte = reporte;
		this.idCreditoAsignado = idCreditoAsignado;
		this.clasificacionTamanioVentas = clasificacionTamanioVentas;
		this.probabilidadIncumplimiento = probabilidadIncumplimiento;
		this.puntajeTotal = puntajeTotal;
		this.puntajeCuantitativo = puntajeCuantitativo;
		this.puntajeCualitativo = puntajeCualitativo;
		this.creditoReportadoSic = creditoReportadoSic;
		this.alfa = alfa;
		this.hitSic = hitSic;
		this.fechaConsulta = fechaConsulta;
		this.fechaEstadosFinancieros = fechaEstadosFinancieros;
		this.numeroMeses = numeroMeses;
		this.identificadorCarteraVencida = identificadorCarteraVencida;
		this.lugarRadica = lugarRadica;
		this.puntajeDiasMoraPromedio = puntajeDiasMoraPromedio;
		this.puntajePorcentajePagosTiempoB = puntajePorcentajePagosTiempoB;
		this.puntajeNumeroInsitucionesReportadas = puntajeNumeroInsitucionesReportadas;
		this.puntajePorcentajePagosTiempo = puntajePorcentajePagosTiempo;
		this.puntajeTotalPagosInfonavit = puntajeTotalPagosInfonavit;
		this.puntajeDiasAtrasadosInfonavit = puntajeDiasAtrasadosInfonavit;
		this.puntajeTasaRetencionLaboral = puntajeTasaRetencionLaboral;
		this.puntajeRotacionActivosTotales = puntajeRotacionActivosTotales;
		this.puntajeRotacionCapitalTrabajo = puntajeRotacionCapitalTrabajo;
		this.puntajeRoe = puntajeRoe;
		this.numeroDiasMoraPromedio = numeroDiasMoraPromedio;
		this.porcentajePagosTiempoInstB = porcentajePagosTiempoInstB;
		this.numeroInstitucionesReportadas = numeroInstitucionesReportadas;
		this.porcentajePagosTiempoNB = porcentajePagosTiempoNB;
		this.totalPagosInfonaUltBim = totalPagosInfonaUltBim;
		this.diasAtrasadosInfonavit = diasAtrasadosInfonavit;
		this.numeroEmpleados = numeroEmpleados;
		this.tasaRetencionLaboral = tasaRetencionLaboral;
		this.pasivoCirculante = pasivoCirculante;
		this.utilidadNeta = utilidadNeta;
		this.capitalContable = capitalContable;
		this.activoTotalAnual = activoTotalAnual;
		this.ventasNetasTotales = ventasNetasTotales;
		this.ingresosBrutosAnuales = ingresosBrutosAnuales;
		this.anioIngresoBrutos = anioIngresoBrutos;
		this.rotacionActivosTotales = rotacionActivosTotales;
		this.activoCirculante = activoCirculante;
		this.rotacionCapitalTrabajo = rotacionCapitalTrabajo;
		this.rendimientoSobreCapital = rendimientoSobreCapital;
		this.puntajeEstabilidadEconomica = puntajeEstabilidadEconomica;
		this.puntajeIntensidad = puntajeIntensidad;
		this.puntajeProveedores = puntajeProveedores;
		this.puntajeClientes = puntajeClientes;
		this.puntajeEstadosFinancieros = puntajeEstadosFinancieros;
		this.puntajeNumeroAgencias = puntajeNumeroAgencias;
		this.puntajeIndependencia = puntajeIndependencia;
		this.puntajeEstructuraOrganizacional = puntajeEstructuraOrganizacional;
		this.puntajeComposicion = puntajeComposicion;
		this.puntajeLiquidez = puntajeLiquidez;
		this.puntajeRazonUafir = puntajeRazonUafir;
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

	public Long getClasificacionTamanioVentas() {
		return clasificacionTamanioVentas;
	}

	public void setClasificacionTamanioVentas(Long clasificacionTamanioVentas) {
		this.clasificacionTamanioVentas = clasificacionTamanioVentas;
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

	public Long getPuntajeCualitativo() {
		return puntajeCualitativo;
	}

	public void setPuntajeCualitativo(Long puntajeCualitativo) {
		this.puntajeCualitativo = puntajeCualitativo;
	}

	public Long getCreditoReportadoSic() {
		return creditoReportadoSic;
	}

	public void setCreditoReportadoSic(Long creditoReportadoSic) {
		this.creditoReportadoSic = creditoReportadoSic;
	}

	public Long getAlfa() {
		return alfa;
	}

	public void setAlfa(Long alfa) {
		this.alfa = alfa;
	}

	public Long getHitSic() {
		return hitSic;
	}

	public void setHitSic(Long hitSic) {
		this.hitSic = hitSic;
	}

	public Long getFechaConsulta() {
		return fechaConsulta;
	}

	public void setFechaConsulta(Long fechaConsulta) {
		this.fechaConsulta = fechaConsulta;
	}

	public Long getFechaEstadosFinancieros() {
		return fechaEstadosFinancieros;
	}

	public void setFechaEstadosFinancieros(Long fechaEstadosFinancieros) {
		this.fechaEstadosFinancieros = fechaEstadosFinancieros;
	}

	public Long getNumeroMeses() {
		return numeroMeses;
	}

	public void setNumeroMeses(Long numeroMeses) {
		this.numeroMeses = numeroMeses;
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

	public Long getPuntajeDiasMoraPromedio() {
		return puntajeDiasMoraPromedio;
	}

	public void setPuntajeDiasMoraPromedio(Long puntajeDiasMoraPromedio) {
		this.puntajeDiasMoraPromedio = puntajeDiasMoraPromedio;
	}

	public Long getPuntajePorcentajePagosTiempoB() {
		return puntajePorcentajePagosTiempoB;
	}

	public void setPuntajePorcentajePagosTiempoB(Long puntajePorcentajePagosTiempoB) {
		this.puntajePorcentajePagosTiempoB = puntajePorcentajePagosTiempoB;
	}

	public Long getPuntajeNumeroInsitucionesReportadas() {
		return puntajeNumeroInsitucionesReportadas;
	}

	public void setPuntajeNumeroInsitucionesReportadas(Long puntajeNumeroInsitucionesReportadas) {
		this.puntajeNumeroInsitucionesReportadas = puntajeNumeroInsitucionesReportadas;
	}

	public Long getPuntajePorcentajePagosTiempo() {
		return puntajePorcentajePagosTiempo;
	}

	public void setPuntajePorcentajePagosTiempo(Long puntajePorcentajePagosTiempo) {
		this.puntajePorcentajePagosTiempo = puntajePorcentajePagosTiempo;
	}

	public Long getPuntajeTotalPagosInfonavit() {
		return puntajeTotalPagosInfonavit;
	}

	public void setPuntajeTotalPagosInfonavit(Long puntajeTotalPagosInfonavit) {
		this.puntajeTotalPagosInfonavit = puntajeTotalPagosInfonavit;
	}

	public Long getPuntajeDiasAtrasadosInfonavit() {
		return puntajeDiasAtrasadosInfonavit;
	}

	public void setPuntajeDiasAtrasadosInfonavit(Long puntajeDiasAtrasadosInfonavit) {
		this.puntajeDiasAtrasadosInfonavit = puntajeDiasAtrasadosInfonavit;
	}

	public Long getPuntajeTasaRetencionLaboral() {
		return puntajeTasaRetencionLaboral;
	}

	public void setPuntajeTasaRetencionLaboral(Long puntajeTasaRetencionLaboral) {
		this.puntajeTasaRetencionLaboral = puntajeTasaRetencionLaboral;
	}

	public Long getPuntajeRotacionActivosTotales() {
		return puntajeRotacionActivosTotales;
	}

	public void setPuntajeRotacionActivosTotales(Long puntajeRotacionActivosTotales) {
		this.puntajeRotacionActivosTotales = puntajeRotacionActivosTotales;
	}

	public Long getPuntajeRotacionCapitalTrabajo() {
		return puntajeRotacionCapitalTrabajo;
	}

	public void setPuntajeRotacionCapitalTrabajo(Long puntajeRotacionCapitalTrabajo) {
		this.puntajeRotacionCapitalTrabajo = puntajeRotacionCapitalTrabajo;
	}

	public Long getPuntajeRoe() {
		return puntajeRoe;
	}

	public void setPuntajeRoe(Long puntajeRoe) {
		this.puntajeRoe = puntajeRoe;
	}

	public Double getNumeroDiasMoraPromedio() {
		return numeroDiasMoraPromedio;
	}

	public void setNumeroDiasMoraPromedio(Double numeroDiasMoraPromedio) {
		this.numeroDiasMoraPromedio = numeroDiasMoraPromedio;
	}

	public Float getPorcentajePagosTiempoInstB() {
		return porcentajePagosTiempoInstB;
	}

	public void setPorcentajePagosTiempoInstB(Float porcentajePagosTiempoInstB) {
		this.porcentajePagosTiempoInstB = porcentajePagosTiempoInstB;
	}

	public Long getNumeroInstitucionesReportadas() {
		return numeroInstitucionesReportadas;
	}

	public void setNumeroInstitucionesReportadas(Long numeroInstitucionesReportadas) {
		this.numeroInstitucionesReportadas = numeroInstitucionesReportadas;
	}

	public Float getPorcentajePagosTiempoNB() {
		return porcentajePagosTiempoNB;
	}

	public void setPorcentajePagosTiempoNB(Float porcentajePagosTiempoNB) {
		this.porcentajePagosTiempoNB = porcentajePagosTiempoNB;
	}

	public Double getTotalPagosInfonaUltBim() {
		return totalPagosInfonaUltBim;
	}

	public void setTotalPagosInfonaUltBim(Double totalPagosInfonaUltBim) {
		this.totalPagosInfonaUltBim = totalPagosInfonaUltBim;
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

	public Double getPasivoCirculante() {
		return pasivoCirculante;
	}

	public void setPasivoCirculante(Double pasivoCirculante) {
		this.pasivoCirculante = pasivoCirculante;
	}

	public Double getUtilidadNeta() {
		return utilidadNeta;
	}

	public void setUtilidadNeta(Double utilidadNeta) {
		this.utilidadNeta = utilidadNeta;
	}

	public Double getCapitalContable() {
		return capitalContable;
	}

	public void setCapitalContable(Double capitalContable) {
		this.capitalContable = capitalContable;
	}

	public Double getActivoTotalAnual() {
		return activoTotalAnual;
	}

	public void setActivoTotalAnual(Double activoTotalAnual) {
		this.activoTotalAnual = activoTotalAnual;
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

	public Double getRotacionActivosTotales() {
		return rotacionActivosTotales;
	}

	public void setRotacionActivosTotales(Double rotacionActivosTotales) {
		this.rotacionActivosTotales = rotacionActivosTotales;
	}

	public Double getActivoCirculante() {
		return activoCirculante;
	}

	public void setActivoCirculante(Double activoCirculante) {
		this.activoCirculante = activoCirculante;
	}

	public Double getRotacionCapitalTrabajo() {
		return rotacionCapitalTrabajo;
	}

	public void setRotacionCapitalTrabajo(Double rotacionCapitalTrabajo) {
		this.rotacionCapitalTrabajo = rotacionCapitalTrabajo;
	}

	public Double getRendimientoSobreCapital() {
		return rendimientoSobreCapital;
	}

	public void setRendimientoSobreCapital(Double rendimientoSobreCapital) {
		this.rendimientoSobreCapital = rendimientoSobreCapital;
	}

	public Long getPuntajeEstabilidadEconomica() {
		return puntajeEstabilidadEconomica;
	}

	public void setPuntajeEstabilidadEconomica(Long puntajeEstabilidadEconomica) {
		this.puntajeEstabilidadEconomica = puntajeEstabilidadEconomica;
	}

	public Long getPuntajeIntensidad() {
		return puntajeIntensidad;
	}

	public void setPuntajeIntensidad(Long puntajeIntensidad) {
		this.puntajeIntensidad = puntajeIntensidad;
	}

	public Long getPuntajeProveedores() {
		return puntajeProveedores;
	}

	public void setPuntajeProveedores(Long puntajeProveedores) {
		this.puntajeProveedores = puntajeProveedores;
	}

	public Long getPuntajeClientes() {
		return puntajeClientes;
	}

	public void setPuntajeClientes(Long puntajeClientes) {
		this.puntajeClientes = puntajeClientes;
	}

	public Long getPuntajeEstadosFinancieros() {
		return puntajeEstadosFinancieros;
	}

	public void setPuntajeEstadosFinancieros(Long puntajeEstadosFinancieros) {
		this.puntajeEstadosFinancieros = puntajeEstadosFinancieros;
	}

	public Long getPuntajeNumeroAgencias() {
		return puntajeNumeroAgencias;
	}

	public void setPuntajeNumeroAgencias(Long puntajeNumeroAgencias) {
		this.puntajeNumeroAgencias = puntajeNumeroAgencias;
	}

	public Long getPuntajeIndependencia() {
		return puntajeIndependencia;
	}

	public void setPuntajeIndependencia(Long puntajeIndependencia) {
		this.puntajeIndependencia = puntajeIndependencia;
	}

	public Long getPuntajeEstructuraOrganizacional() {
		return puntajeEstructuraOrganizacional;
	}

	public void setPuntajeEstructuraOrganizacional(Long puntajeEstructuraOrganizacional) {
		this.puntajeEstructuraOrganizacional = puntajeEstructuraOrganizacional;
	}

	public Long getPuntajeComposicion() {
		return puntajeComposicion;
	}

	public void setPuntajeComposicion(Long puntajeComposicion) {
		this.puntajeComposicion = puntajeComposicion;
	}

	public Long getPuntajeLiquidez() {
		return puntajeLiquidez;
	}

	public void setPuntajeLiquidez(Long puntajeLiquidez) {
		this.puntajeLiquidez = puntajeLiquidez;
	}

	public Long getPuntajeRazonUafir() {
		return puntajeRazonUafir;
	}

	public void setPuntajeRazonUafir(Long puntajeRazonUafir) {
		this.puntajeRazonUafir = puntajeRazonUafir;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
