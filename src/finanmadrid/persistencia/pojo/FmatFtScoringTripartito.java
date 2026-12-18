package finanmadrid.persistencia.pojo;

import java.util.Date;


public class FmatFtScoringTripartito implements java.io.Serializable {
	private static final long serialVersionUID = 8946222993963593247L;
	
	private Long idTripartito;
	private ProspectoOperaciones prospectoOperaciones;
	private Long puntosScore;
	private String dictamenCiScoreTitular;
	private String scoringVariablesCreditoTitular;
	private String scoringVariablesRiesgoTitular;
	private String scoringVariablesRiesgoTitularFormaliza;
	private FmatfCatDictamenTripartito FmatftCatDictamenTripartito;
	private String scoringVariablesCreditoAval;
	private String scoringVariablesRiesgoAval;
	private FmatfCatDictamenTripartito fmatftCatDictamenTripartitoAval;
	private Date fecha;

	private String tipo_empleo;
	private Long tipo_empleo_puntos;
	private Long arraigo_laboral;
	private Long arraigo_laboral_puntos;
	private Double enganche;
	private Long enganche_puntos;
	private Double capacidad_pago;
	private Long capacidad_pago_puntos;
	private Long bc_score;
	private Long bc_score_puntos;
	private String estado_domicilio;
	private Long estado_domicilio_puntos;
	
	private Double credito_capacidad_pago;
	private String credito_capacidad_pago_puntos;
	private Long credito_arraigo_vivienda;
	private String credito_arraigo_vivienda_puntos;
	private Long credito_arraigo_empleo;
	private String credito_arraigo_empleo_puntos;
	private Long credito_edad;
	private String credito_edad_puntos;
	private String credito_comportamiento_bc;
	private String credito_comportamiento_bc_puntos;
	
	
	private Long riesgo_consulta_3_ultimos_meses;
	private String riesgo_consulta_3_ultimos_meses_puntos;
	private Long riesgo_consumidor_final_60_dias;
	private String riesgo_consumidor_final_60_diasc_puntos;
	private Double riesgo_lineas_revolventes;
	private String riesgo_lineas_revolventes_puntos;
	private Long riesgo_cuentas_nuevas_3_meses;
	private String riesgo_cuentas_nuevas_3_meses_puntos;
	
	
	private Double aval_credito_capacidad_pago;
	private String aval_credito_capacidad_pago_puntos;
	private Long aval_credito_arraigo_vivienda;
	private String aval_credito_arraigo_vivienda_puntos;
	private Long aval_credito_arraigo_empleo;
	private String aval_credito_arraigo_empleo_puntos;
	private Long aval_credito_edad;
	private String aval_credito_edad_puntos;
	private String aval_credito_comportamiento_bc;
	private String aval_credito_comportamiento_bc_puntos;
	
	
	private Long aval_riesgo_consulta_3_ultimos_meses;
	private String aval_riesgo_consulta_3_ultimos_meses_puntos;
	private Long aval_riesgo_consumidor_final_60_dias;
	private String aval_riesgo_consumidor_final_60_diasc_puntos;
	private Double aval_riesgo_lineas_revolventes;
	private String aval_riesgo_lineas_revolventes_puntos;
	private Long aval_riesgo_cuentas_nuevas_3_meses;
	private String aval_riesgo_cuentas_nuevas_3_meses_puntos;
	
	private Double importeFinanciado;
	private Long   importeFinanciadoPuntos;
	private String clienteRepetitivo;
	private Long   clienteRepetitivoPuntos;
	private Long   edad;
	private Long   edadPuntos;
	private Long riesgoConsulta3UltimosMesesFormaliza;
	private String riesgoConsulta3UltimosMesesFormalizaPuntos;
	private Long riesgoConsumidorFinal60DiasFormaliza;
	private String riesgoConsumidorFinal60DiasFormalizaPuntos;
	private Double riesgoLineasRevolventesFormaliza;
	private String riesgoLineasRevolventesFormalizaPuntos;
	private Long riesgoCuentasNuevas3MesesFormaliza;
	private String riesgoCuentasNuevas3MesesFormalizaPuntos;
	private String voBoNivelFacultado;
	private FmatftCatTipoAprobacion fmatftCatTipoAprobacion;
	
	private String aval;
	private Long avalPuntos;
	
	public FmatFtScoringTripartito() {
		super();
	}
	public FmatFtScoringTripartito(Long idTripartito, ProspectoOperaciones prospectoOperaciones, Long puntosScore,
			String dictamenCiScoreTitular, String scoringVariablesCreditoTitular, String scoringVariablesRiesgoTitular,
			String scoringVariablesRiesgoTitularFormaliza, FmatfCatDictamenTripartito fmatftCatDictamenTripartito,
			String scoringVariablesCreditoAval, String scoringVariablesRiesgoAval,
			FmatfCatDictamenTripartito fmatftCatDictamenTripartitoAval, Date fecha, String tipo_empleo,
			Long tipo_empleo_puntos, Long arraigo_laboral, Long arraigo_laboral_puntos, Double enganche,
			Long enganche_puntos, Double capacidad_pago, Long capacidad_pago_puntos, Long bc_score,
			Long bc_score_puntos, String estado_domicilio, Long estado_domicilio_puntos, Double credito_capacidad_pago,
			String credito_capacidad_pago_puntos, Long credito_arraigo_vivienda, String credito_arraigo_vivienda_puntos,
			Long credito_arraigo_empleo, String credito_arraigo_empleo_puntos, Long credito_edad,
			String credito_edad_puntos, String credito_comportamiento_bc, String credito_comportamiento_bc_puntos,
			Long riesgo_consulta_3_ultimos_meses, String riesgo_consulta_3_ultimos_meses_puntos,
			Long riesgo_consumidor_final_60_dias, String riesgo_consumidor_final_60_diasc_puntos,
			Double riesgo_lineas_revolventes, String riesgo_lineas_revolventes_puntos,
			Long riesgo_cuentas_nuevas_3_meses, String riesgo_cuentas_nuevas_3_meses_puntos,
			Double aval_credito_capacidad_pago, String aval_credito_capacidad_pago_puntos,
			Long aval_credito_arraigo_vivienda, String aval_credito_arraigo_vivienda_puntos,
			Long aval_credito_arraigo_empleo, String aval_credito_arraigo_empleo_puntos, Long aval_credito_edad,
			String aval_credito_edad_puntos, String aval_credito_comportamiento_bc,
			String aval_credito_comportamiento_bc_puntos, Long aval_riesgo_consulta_3_ultimos_meses,
			String aval_riesgo_consulta_3_ultimos_meses_puntos, Long aval_riesgo_consumidor_final_60_dias,
			String aval_riesgo_consumidor_final_60_diasc_puntos, Double aval_riesgo_lineas_revolventes,
			String aval_riesgo_lineas_revolventes_puntos, Long aval_riesgo_cuentas_nuevas_3_meses,
			String aval_riesgo_cuentas_nuevas_3_meses_puntos, Double importeFinanciado, Long importeFinanciadoPuntos,
			String clienteRepetitivo, Long clienteRepetitivoPuntos, Long edad, Long edadPuntos,
			Long riesgoConsulta3UltimosMesesFormaliza, String riesgoConsulta3UltimosMesesFormalizaPuntos,
			Long riesgoConsumidorFinal60DiasFormaliza, String riesgoConsumidorFinal60DiasFormalizaPuntos,
			Double riesgoLineasRevolventesFormaliza, String riesgoLineasRevolventesFormalizaPuntos,
			Long riesgoCuentasNuevas3MesesFormaliza, String riesgoCuentasNuevas3MesesFormalizaPuntos,
			String voBoNivelFacultado, FmatftCatTipoAprobacion fmatftCatTipoAprobacion) {
		super();
		this.idTripartito = idTripartito;
		this.prospectoOperaciones = prospectoOperaciones;
		this.puntosScore = puntosScore;
		this.dictamenCiScoreTitular = dictamenCiScoreTitular;
		this.scoringVariablesCreditoTitular = scoringVariablesCreditoTitular;
		this.scoringVariablesRiesgoTitular = scoringVariablesRiesgoTitular;
		this.scoringVariablesRiesgoTitularFormaliza = scoringVariablesRiesgoTitularFormaliza;
		FmatftCatDictamenTripartito = fmatftCatDictamenTripartito;
		this.scoringVariablesCreditoAval = scoringVariablesCreditoAval;
		this.scoringVariablesRiesgoAval = scoringVariablesRiesgoAval;
		this.fmatftCatDictamenTripartitoAval = fmatftCatDictamenTripartitoAval;
		this.fecha = fecha;
		this.tipo_empleo = tipo_empleo;
		this.tipo_empleo_puntos = tipo_empleo_puntos;
		this.arraigo_laboral = arraigo_laboral;
		this.arraigo_laboral_puntos = arraigo_laboral_puntos;
		this.enganche = enganche;
		this.enganche_puntos = enganche_puntos;
		this.capacidad_pago = capacidad_pago;
		this.capacidad_pago_puntos = capacidad_pago_puntos;
		this.bc_score = bc_score;
		this.bc_score_puntos = bc_score_puntos;
		this.estado_domicilio = estado_domicilio;
		this.estado_domicilio_puntos = estado_domicilio_puntos;
		this.credito_capacidad_pago = credito_capacidad_pago;
		this.credito_capacidad_pago_puntos = credito_capacidad_pago_puntos;
		this.credito_arraigo_vivienda = credito_arraigo_vivienda;
		this.credito_arraigo_vivienda_puntos = credito_arraigo_vivienda_puntos;
		this.credito_arraigo_empleo = credito_arraigo_empleo;
		this.credito_arraigo_empleo_puntos = credito_arraigo_empleo_puntos;
		this.credito_edad = credito_edad;
		this.credito_edad_puntos = credito_edad_puntos;
		this.credito_comportamiento_bc = credito_comportamiento_bc;
		this.credito_comportamiento_bc_puntos = credito_comportamiento_bc_puntos;
		this.riesgo_consulta_3_ultimos_meses = riesgo_consulta_3_ultimos_meses;
		this.riesgo_consulta_3_ultimos_meses_puntos = riesgo_consulta_3_ultimos_meses_puntos;
		this.riesgo_consumidor_final_60_dias = riesgo_consumidor_final_60_dias;
		this.riesgo_consumidor_final_60_diasc_puntos = riesgo_consumidor_final_60_diasc_puntos;
		this.riesgo_lineas_revolventes = riesgo_lineas_revolventes;
		this.riesgo_lineas_revolventes_puntos = riesgo_lineas_revolventes_puntos;
		this.riesgo_cuentas_nuevas_3_meses = riesgo_cuentas_nuevas_3_meses;
		this.riesgo_cuentas_nuevas_3_meses_puntos = riesgo_cuentas_nuevas_3_meses_puntos;
		this.aval_credito_capacidad_pago = aval_credito_capacidad_pago;
		this.aval_credito_capacidad_pago_puntos = aval_credito_capacidad_pago_puntos;
		this.aval_credito_arraigo_vivienda = aval_credito_arraigo_vivienda;
		this.aval_credito_arraigo_vivienda_puntos = aval_credito_arraigo_vivienda_puntos;
		this.aval_credito_arraigo_empleo = aval_credito_arraigo_empleo;
		this.aval_credito_arraigo_empleo_puntos = aval_credito_arraigo_empleo_puntos;
		this.aval_credito_edad = aval_credito_edad;
		this.aval_credito_edad_puntos = aval_credito_edad_puntos;
		this.aval_credito_comportamiento_bc = aval_credito_comportamiento_bc;
		this.aval_credito_comportamiento_bc_puntos = aval_credito_comportamiento_bc_puntos;
		this.aval_riesgo_consulta_3_ultimos_meses = aval_riesgo_consulta_3_ultimos_meses;
		this.aval_riesgo_consulta_3_ultimos_meses_puntos = aval_riesgo_consulta_3_ultimos_meses_puntos;
		this.aval_riesgo_consumidor_final_60_dias = aval_riesgo_consumidor_final_60_dias;
		this.aval_riesgo_consumidor_final_60_diasc_puntos = aval_riesgo_consumidor_final_60_diasc_puntos;
		this.aval_riesgo_lineas_revolventes = aval_riesgo_lineas_revolventes;
		this.aval_riesgo_lineas_revolventes_puntos = aval_riesgo_lineas_revolventes_puntos;
		this.aval_riesgo_cuentas_nuevas_3_meses = aval_riesgo_cuentas_nuevas_3_meses;
		this.aval_riesgo_cuentas_nuevas_3_meses_puntos = aval_riesgo_cuentas_nuevas_3_meses_puntos;
		this.importeFinanciado = importeFinanciado;
		this.importeFinanciadoPuntos = importeFinanciadoPuntos;
		this.clienteRepetitivo = clienteRepetitivo;
		this.clienteRepetitivoPuntos = clienteRepetitivoPuntos;
		this.edad = edad;
		this.edadPuntos = edadPuntos;
		this.riesgoConsulta3UltimosMesesFormaliza = riesgoConsulta3UltimosMesesFormaliza;
		this.riesgoConsulta3UltimosMesesFormalizaPuntos = riesgoConsulta3UltimosMesesFormalizaPuntos;
		this.riesgoConsumidorFinal60DiasFormaliza = riesgoConsumidorFinal60DiasFormaliza;
		this.riesgoConsumidorFinal60DiasFormalizaPuntos = riesgoConsumidorFinal60DiasFormalizaPuntos;
		this.riesgoLineasRevolventesFormaliza = riesgoLineasRevolventesFormaliza;
		this.riesgoLineasRevolventesFormalizaPuntos = riesgoLineasRevolventesFormalizaPuntos;
		this.riesgoCuentasNuevas3MesesFormaliza = riesgoCuentasNuevas3MesesFormaliza;
		this.riesgoCuentasNuevas3MesesFormalizaPuntos = riesgoCuentasNuevas3MesesFormalizaPuntos;
		this.voBoNivelFacultado = voBoNivelFacultado;
		this.fmatftCatTipoAprobacion = fmatftCatTipoAprobacion;
	}
	public Long getIdTripartito() {
		return idTripartito;
	}
	public void setIdTripartito(Long idTripartito) {
		this.idTripartito = idTripartito;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public Long getPuntosScore() {
		return puntosScore;
	}
	public void setPuntosScore(Long puntosScore) {
		this.puntosScore = puntosScore;
	}
	public String getDictamenCiScoreTitular() {
		return dictamenCiScoreTitular;
	}
	public void setDictamenCiScoreTitular(String dictamenCiScoreTitular) {
		this.dictamenCiScoreTitular = dictamenCiScoreTitular;
	}
	public String getScoringVariablesCreditoTitular() {
		return scoringVariablesCreditoTitular;
	}
	public void setScoringVariablesCreditoTitular(String scoringVariablesCreditoTitular) {
		this.scoringVariablesCreditoTitular = scoringVariablesCreditoTitular;
	}
	public String getScoringVariablesRiesgoTitular() {
		return scoringVariablesRiesgoTitular;
	}
	public void setScoringVariablesRiesgoTitular(String scoringVariablesRiesgoTitular) {
		this.scoringVariablesRiesgoTitular = scoringVariablesRiesgoTitular;
	}
	public String getScoringVariablesRiesgoTitularFormaliza() {
		return scoringVariablesRiesgoTitularFormaliza;
	}
	public void setScoringVariablesRiesgoTitularFormaliza(String scoringVariablesRiesgoTitularFormaliza) {
		this.scoringVariablesRiesgoTitularFormaliza = scoringVariablesRiesgoTitularFormaliza;
	}
	public FmatfCatDictamenTripartito getFmatftCatDictamenTripartito() {
		return FmatftCatDictamenTripartito;
	}
	public void setFmatftCatDictamenTripartito(FmatfCatDictamenTripartito fmatftCatDictamenTripartito) {
		FmatftCatDictamenTripartito = fmatftCatDictamenTripartito;
	}
	public String getScoringVariablesCreditoAval() {
		return scoringVariablesCreditoAval;
	}
	public void setScoringVariablesCreditoAval(String scoringVariablesCreditoAval) {
		this.scoringVariablesCreditoAval = scoringVariablesCreditoAval;
	}
	public String getScoringVariablesRiesgoAval() {
		return scoringVariablesRiesgoAval;
	}
	public void setScoringVariablesRiesgoAval(String scoringVariablesRiesgoAval) {
		this.scoringVariablesRiesgoAval = scoringVariablesRiesgoAval;
	}
	public FmatfCatDictamenTripartito getFmatftCatDictamenTripartitoAval() {
		return fmatftCatDictamenTripartitoAval;
	}
	public void setFmatftCatDictamenTripartitoAval(FmatfCatDictamenTripartito fmatftCatDictamenTripartitoAval) {
		this.fmatftCatDictamenTripartitoAval = fmatftCatDictamenTripartitoAval;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public String getTipo_empleo() {
		return tipo_empleo;
	}
	public void setTipo_empleo(String tipo_empleo) {
		this.tipo_empleo = tipo_empleo;
	}
	public Long getTipo_empleo_puntos() {
		return tipo_empleo_puntos;
	}
	public void setTipo_empleo_puntos(Long tipo_empleo_puntos) {
		this.tipo_empleo_puntos = tipo_empleo_puntos;
	}
	public Long getArraigo_laboral() {
		return arraigo_laboral;
	}
	public void setArraigo_laboral(Long arraigo_laboral) {
		this.arraigo_laboral = arraigo_laboral;
	}
	public Long getArraigo_laboral_puntos() {
		return arraigo_laboral_puntos;
	}
	public void setArraigo_laboral_puntos(Long arraigo_laboral_puntos) {
		this.arraigo_laboral_puntos = arraigo_laboral_puntos;
	}
	public Double getEnganche() {
		return enganche;
	}
	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}
	public Long getEnganche_puntos() {
		return enganche_puntos;
	}
	public void setEnganche_puntos(Long enganche_puntos) {
		this.enganche_puntos = enganche_puntos;
	}
	public Double getCapacidad_pago() {
		return capacidad_pago;
	}
	public void setCapacidad_pago(Double capacidad_pago) {
		this.capacidad_pago = capacidad_pago;
	}
	public Long getCapacidad_pago_puntos() {
		return capacidad_pago_puntos;
	}
	public void setCapacidad_pago_puntos(Long capacidad_pago_puntos) {
		this.capacidad_pago_puntos = capacidad_pago_puntos;
	}
	public Long getBc_score() {
		return bc_score;
	}
	public void setBc_score(Long bc_score) {
		this.bc_score = bc_score;
	}
	public Long getBc_score_puntos() {
		return bc_score_puntos;
	}
	public void setBc_score_puntos(Long bc_score_puntos) {
		this.bc_score_puntos = bc_score_puntos;
	}
	public String getEstado_domicilio() {
		return estado_domicilio;
	}
	public void setEstado_domicilio(String estado_domicilio) {
		this.estado_domicilio = estado_domicilio;
	}
	public Long getEstado_domicilio_puntos() {
		return estado_domicilio_puntos;
	}
	public void setEstado_domicilio_puntos(Long estado_domicilio_puntos) {
		this.estado_domicilio_puntos = estado_domicilio_puntos;
	}
	public Double getCredito_capacidad_pago() {
		return credito_capacidad_pago;
	}
	public void setCredito_capacidad_pago(Double credito_capacidad_pago) {
		this.credito_capacidad_pago = credito_capacidad_pago;
	}
	public String getCredito_capacidad_pago_puntos() {
		return credito_capacidad_pago_puntos;
	}
	public void setCredito_capacidad_pago_puntos(String credito_capacidad_pago_puntos) {
		this.credito_capacidad_pago_puntos = credito_capacidad_pago_puntos;
	}
	public Long getCredito_arraigo_vivienda() {
		return credito_arraigo_vivienda;
	}
	public void setCredito_arraigo_vivienda(Long credito_arraigo_vivienda) {
		this.credito_arraigo_vivienda = credito_arraigo_vivienda;
	}
	public String getCredito_arraigo_vivienda_puntos() {
		return credito_arraigo_vivienda_puntos;
	}
	public void setCredito_arraigo_vivienda_puntos(String credito_arraigo_vivienda_puntos) {
		this.credito_arraigo_vivienda_puntos = credito_arraigo_vivienda_puntos;
	}
	public Long getCredito_arraigo_empleo() {
		return credito_arraigo_empleo;
	}
	public void setCredito_arraigo_empleo(Long credito_arraigo_empleo) {
		this.credito_arraigo_empleo = credito_arraigo_empleo;
	}
	public String getCredito_arraigo_empleo_puntos() {
		return credito_arraigo_empleo_puntos;
	}
	public void setCredito_arraigo_empleo_puntos(String credito_arraigo_empleo_puntos) {
		this.credito_arraigo_empleo_puntos = credito_arraigo_empleo_puntos;
	}
	public Long getCredito_edad() {
		return credito_edad;
	}
	public void setCredito_edad(Long credito_edad) {
		this.credito_edad = credito_edad;
	}
	public String getCredito_edad_puntos() {
		return credito_edad_puntos;
	}
	public void setCredito_edad_puntos(String credito_edad_puntos) {
		this.credito_edad_puntos = credito_edad_puntos;
	}
	public String getCredito_comportamiento_bc() {
		return credito_comportamiento_bc;
	}
	public void setCredito_comportamiento_bc(String credito_comportamiento_bc) {
		this.credito_comportamiento_bc = credito_comportamiento_bc;
	}
	public String getCredito_comportamiento_bc_puntos() {
		return credito_comportamiento_bc_puntos;
	}
	public void setCredito_comportamiento_bc_puntos(String credito_comportamiento_bc_puntos) {
		this.credito_comportamiento_bc_puntos = credito_comportamiento_bc_puntos;
	}
	public Long getRiesgo_consulta_3_ultimos_meses() {
		return riesgo_consulta_3_ultimos_meses;
	}
	public void setRiesgo_consulta_3_ultimos_meses(Long riesgo_consulta_3_ultimos_meses) {
		this.riesgo_consulta_3_ultimos_meses = riesgo_consulta_3_ultimos_meses;
	}
	public String getRiesgo_consulta_3_ultimos_meses_puntos() {
		return riesgo_consulta_3_ultimos_meses_puntos;
	}
	public void setRiesgo_consulta_3_ultimos_meses_puntos(String riesgo_consulta_3_ultimos_meses_puntos) {
		this.riesgo_consulta_3_ultimos_meses_puntos = riesgo_consulta_3_ultimos_meses_puntos;
	}
	public Long getRiesgo_consumidor_final_60_dias() {
		return riesgo_consumidor_final_60_dias;
	}
	public void setRiesgo_consumidor_final_60_dias(Long riesgo_consumidor_final_60_dias) {
		this.riesgo_consumidor_final_60_dias = riesgo_consumidor_final_60_dias;
	}
	public String getRiesgo_consumidor_final_60_diasc_puntos() {
		return riesgo_consumidor_final_60_diasc_puntos;
	}
	public void setRiesgo_consumidor_final_60_diasc_puntos(String riesgo_consumidor_final_60_diasc_puntos) {
		this.riesgo_consumidor_final_60_diasc_puntos = riesgo_consumidor_final_60_diasc_puntos;
	}
	public Double getRiesgo_lineas_revolventes() {
		return riesgo_lineas_revolventes;
	}
	public void setRiesgo_lineas_revolventes(Double riesgo_lineas_revolventes) {
		this.riesgo_lineas_revolventes = riesgo_lineas_revolventes;
	}
	public String getRiesgo_lineas_revolventes_puntos() {
		return riesgo_lineas_revolventes_puntos;
	}
	public void setRiesgo_lineas_revolventes_puntos(String riesgo_lineas_revolventes_puntos) {
		this.riesgo_lineas_revolventes_puntos = riesgo_lineas_revolventes_puntos;
	}
	public Long getRiesgo_cuentas_nuevas_3_meses() {
		return riesgo_cuentas_nuevas_3_meses;
	}
	public void setRiesgo_cuentas_nuevas_3_meses(Long riesgo_cuentas_nuevas_3_meses) {
		this.riesgo_cuentas_nuevas_3_meses = riesgo_cuentas_nuevas_3_meses;
	}
	public String getRiesgo_cuentas_nuevas_3_meses_puntos() {
		return riesgo_cuentas_nuevas_3_meses_puntos;
	}
	public void setRiesgo_cuentas_nuevas_3_meses_puntos(String riesgo_cuentas_nuevas_3_meses_puntos) {
		this.riesgo_cuentas_nuevas_3_meses_puntos = riesgo_cuentas_nuevas_3_meses_puntos;
	}
	public Double getAval_credito_capacidad_pago() {
		return aval_credito_capacidad_pago;
	}
	public void setAval_credito_capacidad_pago(Double aval_credito_capacidad_pago) {
		this.aval_credito_capacidad_pago = aval_credito_capacidad_pago;
	}
	public String getAval_credito_capacidad_pago_puntos() {
		return aval_credito_capacidad_pago_puntos;
	}
	public void setAval_credito_capacidad_pago_puntos(String aval_credito_capacidad_pago_puntos) {
		this.aval_credito_capacidad_pago_puntos = aval_credito_capacidad_pago_puntos;
	}
	public Long getAval_credito_arraigo_vivienda() {
		return aval_credito_arraigo_vivienda;
	}
	public void setAval_credito_arraigo_vivienda(Long aval_credito_arraigo_vivienda) {
		this.aval_credito_arraigo_vivienda = aval_credito_arraigo_vivienda;
	}
	public String getAval_credito_arraigo_vivienda_puntos() {
		return aval_credito_arraigo_vivienda_puntos;
	}
	public void setAval_credito_arraigo_vivienda_puntos(String aval_credito_arraigo_vivienda_puntos) {
		this.aval_credito_arraigo_vivienda_puntos = aval_credito_arraigo_vivienda_puntos;
	}
	public Long getAval_credito_arraigo_empleo() {
		return aval_credito_arraigo_empleo;
	}
	public void setAval_credito_arraigo_empleo(Long aval_credito_arraigo_empleo) {
		this.aval_credito_arraigo_empleo = aval_credito_arraigo_empleo;
	}
	public String getAval_credito_arraigo_empleo_puntos() {
		return aval_credito_arraigo_empleo_puntos;
	}
	public void setAval_credito_arraigo_empleo_puntos(String aval_credito_arraigo_empleo_puntos) {
		this.aval_credito_arraigo_empleo_puntos = aval_credito_arraigo_empleo_puntos;
	}
	public Long getAval_credito_edad() {
		return aval_credito_edad;
	}
	public void setAval_credito_edad(Long aval_credito_edad) {
		this.aval_credito_edad = aval_credito_edad;
	}
	public String getAval_credito_edad_puntos() {
		return aval_credito_edad_puntos;
	}
	public void setAval_credito_edad_puntos(String aval_credito_edad_puntos) {
		this.aval_credito_edad_puntos = aval_credito_edad_puntos;
	}
	public String getAval_credito_comportamiento_bc() {
		return aval_credito_comportamiento_bc;
	}
	public void setAval_credito_comportamiento_bc(String aval_credito_comportamiento_bc) {
		this.aval_credito_comportamiento_bc = aval_credito_comportamiento_bc;
	}
	public String getAval_credito_comportamiento_bc_puntos() {
		return aval_credito_comportamiento_bc_puntos;
	}
	public void setAval_credito_comportamiento_bc_puntos(String aval_credito_comportamiento_bc_puntos) {
		this.aval_credito_comportamiento_bc_puntos = aval_credito_comportamiento_bc_puntos;
	}
	public Long getAval_riesgo_consulta_3_ultimos_meses() {
		return aval_riesgo_consulta_3_ultimos_meses;
	}
	public void setAval_riesgo_consulta_3_ultimos_meses(Long aval_riesgo_consulta_3_ultimos_meses) {
		this.aval_riesgo_consulta_3_ultimos_meses = aval_riesgo_consulta_3_ultimos_meses;
	}
	public String getAval_riesgo_consulta_3_ultimos_meses_puntos() {
		return aval_riesgo_consulta_3_ultimos_meses_puntos;
	}
	public void setAval_riesgo_consulta_3_ultimos_meses_puntos(String aval_riesgo_consulta_3_ultimos_meses_puntos) {
		this.aval_riesgo_consulta_3_ultimos_meses_puntos = aval_riesgo_consulta_3_ultimos_meses_puntos;
	}
	public Long getAval_riesgo_consumidor_final_60_dias() {
		return aval_riesgo_consumidor_final_60_dias;
	}
	public void setAval_riesgo_consumidor_final_60_dias(Long aval_riesgo_consumidor_final_60_dias) {
		this.aval_riesgo_consumidor_final_60_dias = aval_riesgo_consumidor_final_60_dias;
	}
	public String getAval_riesgo_consumidor_final_60_diasc_puntos() {
		return aval_riesgo_consumidor_final_60_diasc_puntos;
	}
	public void setAval_riesgo_consumidor_final_60_diasc_puntos(String aval_riesgo_consumidor_final_60_diasc_puntos) {
		this.aval_riesgo_consumidor_final_60_diasc_puntos = aval_riesgo_consumidor_final_60_diasc_puntos;
	}
	public Double getAval_riesgo_lineas_revolventes() {
		return aval_riesgo_lineas_revolventes;
	}
	public void setAval_riesgo_lineas_revolventes(Double aval_riesgo_lineas_revolventes) {
		this.aval_riesgo_lineas_revolventes = aval_riesgo_lineas_revolventes;
	}
	public String getAval_riesgo_lineas_revolventes_puntos() {
		return aval_riesgo_lineas_revolventes_puntos;
	}
	public void setAval_riesgo_lineas_revolventes_puntos(String aval_riesgo_lineas_revolventes_puntos) {
		this.aval_riesgo_lineas_revolventes_puntos = aval_riesgo_lineas_revolventes_puntos;
	}
	public Long getAval_riesgo_cuentas_nuevas_3_meses() {
		return aval_riesgo_cuentas_nuevas_3_meses;
	}
	public void setAval_riesgo_cuentas_nuevas_3_meses(Long aval_riesgo_cuentas_nuevas_3_meses) {
		this.aval_riesgo_cuentas_nuevas_3_meses = aval_riesgo_cuentas_nuevas_3_meses;
	}
	public String getAval_riesgo_cuentas_nuevas_3_meses_puntos() {
		return aval_riesgo_cuentas_nuevas_3_meses_puntos;
	}
	public void setAval_riesgo_cuentas_nuevas_3_meses_puntos(String aval_riesgo_cuentas_nuevas_3_meses_puntos) {
		this.aval_riesgo_cuentas_nuevas_3_meses_puntos = aval_riesgo_cuentas_nuevas_3_meses_puntos;
	}
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}
	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}
	public Long getImporteFinanciadoPuntos() {
		return importeFinanciadoPuntos;
	}
	public void setImporteFinanciadoPuntos(Long importeFinanciadoPuntos) {
		this.importeFinanciadoPuntos = importeFinanciadoPuntos;
	}
	public String getClienteRepetitivo() {
		return clienteRepetitivo;
	}
	public void setClienteRepetitivo(String clienteRepetitivo) {
		this.clienteRepetitivo = clienteRepetitivo;
	}
	public Long getClienteRepetitivoPuntos() {
		return clienteRepetitivoPuntos;
	}
	public void setClienteRepetitivoPuntos(Long clienteRepetitivoPuntos) {
		this.clienteRepetitivoPuntos = clienteRepetitivoPuntos;
	}
	public Long getEdad() {
		return edad;
	}
	public void setEdad(Long edad) {
		this.edad = edad;
	}
	public Long getEdadPuntos() {
		return edadPuntos;
	}
	public void setEdadPuntos(Long edadPuntos) {
		this.edadPuntos = edadPuntos;
	}
	public Long getRiesgoConsulta3UltimosMesesFormaliza() {
		return riesgoConsulta3UltimosMesesFormaliza;
	}
	public void setRiesgoConsulta3UltimosMesesFormaliza(Long riesgoConsulta3UltimosMesesFormaliza) {
		this.riesgoConsulta3UltimosMesesFormaliza = riesgoConsulta3UltimosMesesFormaliza;
	}
	public String getRiesgoConsulta3UltimosMesesFormalizaPuntos() {
		return riesgoConsulta3UltimosMesesFormalizaPuntos;
	}
	public void setRiesgoConsulta3UltimosMesesFormalizaPuntos(String riesgoConsulta3UltimosMesesFormalizaPuntos) {
		this.riesgoConsulta3UltimosMesesFormalizaPuntos = riesgoConsulta3UltimosMesesFormalizaPuntos;
	}
	public Long getRiesgoConsumidorFinal60DiasFormaliza() {
		return riesgoConsumidorFinal60DiasFormaliza;
	}
	public void setRiesgoConsumidorFinal60DiasFormaliza(Long riesgoConsumidorFinal60DiasFormaliza) {
		this.riesgoConsumidorFinal60DiasFormaliza = riesgoConsumidorFinal60DiasFormaliza;
	}
	public String getRiesgoConsumidorFinal60DiasFormalizaPuntos() {
		return riesgoConsumidorFinal60DiasFormalizaPuntos;
	}
	public void setRiesgoConsumidorFinal60DiasFormalizaPuntos(String riesgoConsumidorFinal60DiasFormalizaPuntos) {
		this.riesgoConsumidorFinal60DiasFormalizaPuntos = riesgoConsumidorFinal60DiasFormalizaPuntos;
	}
	public Double getRiesgoLineasRevolventesFormaliza() {
		return riesgoLineasRevolventesFormaliza;
	}
	public void setRiesgoLineasRevolventesFormaliza(Double riesgoLineasRevolventesFormaliza) {
		this.riesgoLineasRevolventesFormaliza = riesgoLineasRevolventesFormaliza;
	}
	public String getRiesgoLineasRevolventesFormalizaPuntos() {
		return riesgoLineasRevolventesFormalizaPuntos;
	}
	public void setRiesgoLineasRevolventesFormalizaPuntos(String riesgoLineasRevolventesFormalizaPuntos) {
		this.riesgoLineasRevolventesFormalizaPuntos = riesgoLineasRevolventesFormalizaPuntos;
	}
	public Long getRiesgoCuentasNuevas3MesesFormaliza() {
		return riesgoCuentasNuevas3MesesFormaliza;
	}
	public void setRiesgoCuentasNuevas3MesesFormaliza(Long riesgoCuentasNuevas3MesesFormaliza) {
		this.riesgoCuentasNuevas3MesesFormaliza = riesgoCuentasNuevas3MesesFormaliza;
	}
	public String getRiesgoCuentasNuevas3MesesFormalizaPuntos() {
		return riesgoCuentasNuevas3MesesFormalizaPuntos;
	}
	public void setRiesgoCuentasNuevas3MesesFormalizaPuntos(String riesgoCuentasNuevas3MesesFormalizaPuntos) {
		this.riesgoCuentasNuevas3MesesFormalizaPuntos = riesgoCuentasNuevas3MesesFormalizaPuntos;
	}
	public String getVoBoNivelFacultado() {
		return voBoNivelFacultado;
	}
	public void setVoBoNivelFacultado(String voBoNivelFacultado) {
		this.voBoNivelFacultado = voBoNivelFacultado;
	}
	public FmatftCatTipoAprobacion getFmatftCatTipoAprobacion() {
		return fmatftCatTipoAprobacion;
	}
	public void setFmatftCatTipoAprobacion(FmatftCatTipoAprobacion fmatftCatTipoAprobacion) {
		this.fmatftCatTipoAprobacion = fmatftCatTipoAprobacion;
	}
	public String getAval() {
		return aval;
	}
	public void setAval(String aval) {
		this.aval = aval;
	}
	public Long getAvalPuntos() {
		return avalPuntos;
	}
	public void setAvalPuntos(Long avalPuntos) {
		this.avalPuntos = avalPuntos;
	}
	
}