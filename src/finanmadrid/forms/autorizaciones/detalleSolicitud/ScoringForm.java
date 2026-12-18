package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.buroCredito.scoring.CuentasSolicitanteVO;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosSolicitanteVO;
import finanmadrid.persistencia.pojo.NvoScoringOperacion;
import finanmadrid.persistencia.pojo.ScoringOperacion;
import finanmadrid.persistencia.pojo.ScoringPerfil;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValorMontoPagar;

/**
 * 
 * @author amarroqu
 *
 */
public class ScoringForm extends DetalleSolicitudForm {

	private static final long serialVersionUID = 1L;
	
	private ScoringOperacion scoringOperacion;
	private List<ScoringPerfil> perfilesList;
	
	private NvoScoringOperacion scoringOperacionNvo;
	private DatosSolicitanteVO titular;
	private DatosSolicitanteVO mejorAval;
	private Integer cveScoringNvo;
	private String mancomunar;
	private Long idScoringIndividual;
	private List <CuentasSolicitanteVO> cuentasEdicion;
	private String recalcular;
	private int bcscore; 
	private String attrColorOp;
	private String attrColorCP;
	private boolean revisaNivelFacultado;
	private Double montoFinanciado;
	private String avisoVisitaOcular;
	private Long idProsOper;
	
	private String dictamenCiScoreTitular;
	private String puntosScore;
	
	private String dictamenVariablesCreditoTitular;
	private String dictamenVariablesRiesgoTitular;
	private String dictamenVariablesRiesgoTitularFormaliza;
	private String semaforoPerfilTitular;
	
	private String dictamenVariablesCreditoAvales;
	private String dictamenVariablesRiesgoAvales;
	private String semaforoPerfilAval;
	
	private String engancheVariable;
	
	
	private String tipo_empleo;
	private Long tipo_empleo_puntos;
	private String arraigo_laboral;
	private Long arraigo_laboral_puntos;
	private Double enganche;
	private Long enganche_puntos;
	private Double capacidad_pago;
	private Long capacidad_pago_puntos;
	private Long bc_score;
	private Long bc_score_puntos;
	private String estado_domicilio;
	private Long estado_domicilio_puntos;
	
	private String montoFinanciar;
	private Long   montoFinanciarPuntos;
	private String clienteRepetitivo;
	private Long   clienteRepetitivoPuntos;
	private String edad;
	private Long   edadPuntos;
	
	
	private Double credito_capacidad_pago;
	private String credito_capacidad_pago_puntos;
	private String credito_arraigo_vivienda;
	private String credito_arraigo_vivienda_puntos;
	private String  credito_arraigo_empleo;
	private String credito_arraigo_empleo_puntos;
	private String credito_edad;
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
	
	private Long riesgoConsulta3UltimosMesesFormaliza;
	private String riesgoConsulta3UltimosMesesFormalizaPuntos;
	private Long riesgoConsumidorFinal60DiasFormaliza;
	private String riesgoConsumidorFinal60DiasFormalizaPuntos;
	private Double riesgoLineasRevolventesFormaliza;
	private String riesgoLineasRevolventesFormalizaPuntos;
	private Long riesgoCuentasNuevas3MesesFormaliza;
	private String riesgoCuentasNuevas3MesesFormalizaPuntos;
	
	private Double aval_credito_capacidad_pago;
	private String aval_credito_capacidad_pago_puntos;
	private String aval_credito_arraigo_vivienda;
	private String aval_credito_arraigo_vivienda_puntos;
	private String aval_credito_arraigo_empleo;
	private String aval_credito_arraigo_empleo_puntos;
	private String aval_credito_edad;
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
	
	private String encenderTripartitoVista;
	private String encenderSubPrime;
	private String encenderTripartitoNormal;
	
	private List<SqlConsultaValorMontoPagar> listaSaldosVencidos;
	private Double totalMontoPagar;
	private Double totalMontoPagarPorcentaje;
	
	private String determinaTipoCiScore;
	private Boolean determinaSofipo;
	private String fechaTripartito;
	private String buroFormalizador;
	
	private String calificaViabilidadSubprime;
	private String calificaPlanSubprime;
	private String calificaReglasSubprime;
	private String mostrarCalculadoraSubprime;
	private String engancheMinimoSubprime;
	private String montoMaximoFinanciar;
	private String aval;
	private Long   avalPuntos;
	
	public String getCalificaReglasSubprime() {
		return calificaReglasSubprime;
	}

	public void setCalificaReglasSubprime(String calificaReglasSubprime) {
		this.calificaReglasSubprime = calificaReglasSubprime;
	}

	public String getMontoMaximoFinanciar() {
		return montoMaximoFinanciar;
	}

	public void setMontoMaximoFinanciar(String montoMaximoFinanciar) {
		this.montoMaximoFinanciar = montoMaximoFinanciar;
	}

	public String getEngancheMinimoSubprime() {
		return engancheMinimoSubprime;
	}

	public void setEngancheMinimoSubprime(String engancheMinimoSubprime) {
		this.engancheMinimoSubprime = engancheMinimoSubprime;
	}

	public String getMostrarCalculadoraSubprime() {
		return mostrarCalculadoraSubprime;
	}

	public void setMostrarCalculadoraSubprime(String mostrarCalculadoraSubprime) {
		this.mostrarCalculadoraSubprime = mostrarCalculadoraSubprime;
	}

	public String getCalificaViabilidadSubprime() {
		return calificaViabilidadSubprime;
	}

	public void setCalificaViabilidadSubprime(String calificaViabilidadSubprime) {
		this.calificaViabilidadSubprime = calificaViabilidadSubprime;
	}

	public String getCalificaPlanSubprime() {
		return calificaPlanSubprime;
	}

	public void setCalificaPlanSubprime(String calificaPlanSubprime) {
		this.calificaPlanSubprime = calificaPlanSubprime;
	}

	public String getFechaTripartito() {
		return fechaTripartito;
	}

	public void setFechaTripartito(String fechaTripartito) {
		this.fechaTripartito = fechaTripartito;
	}

	public String getDeterminaTipoCiScore() {
		return determinaTipoCiScore;
	}

	public void setDeterminaTipoCiScore(String determinaTipoCiScore) {
		this.determinaTipoCiScore = determinaTipoCiScore;
	}

	public Double getTotalMontoPagarPorcentaje() {
		return totalMontoPagarPorcentaje;
	}

	public void setTotalMontoPagarPorcentaje(Double totalMontoPagarPorcentaje) {
		this.totalMontoPagarPorcentaje = totalMontoPagarPorcentaje;
	}

	public Double getTotalMontoPagar() {
		return totalMontoPagar;
	}

	public void setTotalMontoPagar(Double totalMontoPagar) {
		this.totalMontoPagar = totalMontoPagar;
	}

	public String getEncenderTripartitoNormal() {
		return encenderTripartitoNormal;
	}

	public void setEncenderTripartitoNormal(String encenderTripartitoNormal) {
		this.encenderTripartitoNormal = encenderTripartitoNormal;
	}

	public List<SqlConsultaValorMontoPagar> getListaSaldosVencidos() {
		if(listaSaldosVencidos == null){
			listaSaldosVencidos = new ArrayList<SqlConsultaValorMontoPagar>();
		}
		return listaSaldosVencidos;
	}

	public void setListaSaldosVencidos(
			List<SqlConsultaValorMontoPagar> listaSaldosVencidos) {
		this.listaSaldosVencidos = listaSaldosVencidos;
	}

	public String getEncenderSubPrime() {
		return encenderSubPrime;
	}

	public void setEncenderSubPrime(String encenderSubPrime) {
		this.encenderSubPrime = encenderSubPrime;
	}

	public String getAval_credito_arraigo_vivienda() {
		return aval_credito_arraigo_vivienda;
	}

	public void setAval_credito_arraigo_vivienda(String avalCreditoArraigoVivienda) {
		aval_credito_arraigo_vivienda = avalCreditoArraigoVivienda;
	}

	public String getAval_credito_arraigo_empleo() {
		return aval_credito_arraigo_empleo;
	}

	public void setAval_credito_arraigo_empleo(String avalCreditoArraigoEmpleo) {
		aval_credito_arraigo_empleo = avalCreditoArraigoEmpleo;
	}

	public String getAval_credito_edad() {
		return aval_credito_edad;
	}

	public void setAval_credito_edad(String avalCreditoEdad) {
		aval_credito_edad = avalCreditoEdad;
	}

	public String getEncenderTripartitoVista() {
		return encenderTripartitoVista;
	}

	public void setEncenderTripartitoVista(String encenderTripartitoVista) {
		this.encenderTripartitoVista = encenderTripartitoVista;
	}

	public Double getAval_credito_capacidad_pago() {
		return aval_credito_capacidad_pago;
	}

	public void setAval_credito_capacidad_pago(Double avalCreditoCapacidadPago) {
		aval_credito_capacidad_pago = avalCreditoCapacidadPago;
	}

	public String getAval_credito_capacidad_pago_puntos() {
		return aval_credito_capacidad_pago_puntos;
	}

	public void setAval_credito_capacidad_pago_puntos(
			String avalCreditoCapacidadPagoPuntos) {
		aval_credito_capacidad_pago_puntos = avalCreditoCapacidadPagoPuntos;
	}


	public String getAval_credito_arraigo_vivienda_puntos() {
		return aval_credito_arraigo_vivienda_puntos;
	}

	public void setAval_credito_arraigo_vivienda_puntos(
			String avalCreditoArraigoViviendaPuntos) {
		aval_credito_arraigo_vivienda_puntos = avalCreditoArraigoViviendaPuntos;
	}

	public String getAval_credito_arraigo_empleo_puntos() {
		return aval_credito_arraigo_empleo_puntos;
	}

	public void setAval_credito_arraigo_empleo_puntos(
			String avalCreditoArraigoEmpleoPuntos) {
		aval_credito_arraigo_empleo_puntos = avalCreditoArraigoEmpleoPuntos;
	}

	public String getAval_credito_edad_puntos() {
		return aval_credito_edad_puntos;
	}

	public void setAval_credito_edad_puntos(String avalCreditoEdadPuntos) {
		aval_credito_edad_puntos = avalCreditoEdadPuntos;
	}

	public String getAval_credito_comportamiento_bc() {
		return aval_credito_comportamiento_bc;
	}

	public void setAval_credito_comportamiento_bc(String avalCreditoComportamientoBc) {
		aval_credito_comportamiento_bc = avalCreditoComportamientoBc;
	}

	public String getAval_credito_comportamiento_bc_puntos() {
		return aval_credito_comportamiento_bc_puntos;
	}

	public void setAval_credito_comportamiento_bc_puntos(
			String avalCreditoComportamientoBcPuntos) {
		aval_credito_comportamiento_bc_puntos = avalCreditoComportamientoBcPuntos;
	}

	public Long getAval_riesgo_consulta_3_ultimos_meses() {
		return aval_riesgo_consulta_3_ultimos_meses;
	}

	public void setAval_riesgo_consulta_3_ultimos_meses(
			Long avalRiesgoConsulta_3UltimosMeses) {
		aval_riesgo_consulta_3_ultimos_meses = avalRiesgoConsulta_3UltimosMeses;
	}

	public String getAval_riesgo_consulta_3_ultimos_meses_puntos() {
		return aval_riesgo_consulta_3_ultimos_meses_puntos;
	}

	public void setAval_riesgo_consulta_3_ultimos_meses_puntos(
			String avalRiesgoConsulta_3UltimosMesesPuntos) {
		aval_riesgo_consulta_3_ultimos_meses_puntos = avalRiesgoConsulta_3UltimosMesesPuntos;
	}

	public Long getAval_riesgo_consumidor_final_60_dias() {
		return aval_riesgo_consumidor_final_60_dias;
	}

	public void setAval_riesgo_consumidor_final_60_dias(
			Long avalRiesgoConsumidorFinal_60Dias) {
		aval_riesgo_consumidor_final_60_dias = avalRiesgoConsumidorFinal_60Dias;
	}

	public String getAval_riesgo_consumidor_final_60_diasc_puntos() {
		return aval_riesgo_consumidor_final_60_diasc_puntos;
	}

	public void setAval_riesgo_consumidor_final_60_diasc_puntos(
			String avalRiesgoConsumidorFinal_60DiascPuntos) {
		aval_riesgo_consumidor_final_60_diasc_puntos = avalRiesgoConsumidorFinal_60DiascPuntos;
	}

	public Double getAval_riesgo_lineas_revolventes() {
		return aval_riesgo_lineas_revolventes;
	}

	public void setAval_riesgo_lineas_revolventes(Double avalRiesgoLineasRevolventes) {
		aval_riesgo_lineas_revolventes = avalRiesgoLineasRevolventes;
	}

	public String getAval_riesgo_lineas_revolventes_puntos() {
		return aval_riesgo_lineas_revolventes_puntos;
	}

	public void setAval_riesgo_lineas_revolventes_puntos(
			String avalRiesgoLineasRevolventesPuntos) {
		aval_riesgo_lineas_revolventes_puntos = avalRiesgoLineasRevolventesPuntos;
	}

	public Long getAval_riesgo_cuentas_nuevas_3_meses() {
		return aval_riesgo_cuentas_nuevas_3_meses;
	}

	public void setAval_riesgo_cuentas_nuevas_3_meses(
			Long avalRiesgoCuentasNuevas_3Meses) {
		aval_riesgo_cuentas_nuevas_3_meses = avalRiesgoCuentasNuevas_3Meses;
	}

	public String getAval_riesgo_cuentas_nuevas_3_meses_puntos() {
		return aval_riesgo_cuentas_nuevas_3_meses_puntos;
	}

	public void setAval_riesgo_cuentas_nuevas_3_meses_puntos(
			String avalRiesgoCuentasNuevas_3MesesPuntos) {
		aval_riesgo_cuentas_nuevas_3_meses_puntos = avalRiesgoCuentasNuevas_3MesesPuntos;
	}

	public String getTipo_empleo() {
		return tipo_empleo;
	}

	public void setTipo_empleo(String tipoEmpleo) {
		tipo_empleo = tipoEmpleo;
	}

	public Long getTipo_empleo_puntos() {
		return tipo_empleo_puntos;
	}

	public void setTipo_empleo_puntos(Long tipoEmpleoPuntos) {
		tipo_empleo_puntos = tipoEmpleoPuntos;
	}

	public String getArraigo_laboral() {
		return arraigo_laboral;
	}

	public void setArraigo_laboral(String arraigoLaboral) {
		arraigo_laboral = arraigoLaboral;
	}

	public Long getArraigo_laboral_puntos() {
		return arraigo_laboral_puntos;
	}

	public void setArraigo_laboral_puntos(Long arraigoLaboralPuntos) {
		arraigo_laboral_puntos = arraigoLaboralPuntos;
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

	public void setEnganche_puntos(Long enganchePuntos) {
		enganche_puntos = enganchePuntos;
	}

	public Double getCapacidad_pago() {
		return capacidad_pago;
	}

	public void setCapacidad_pago(Double capacidadPago) {
		capacidad_pago = capacidadPago;
	}

	public Long getCapacidad_pago_puntos() {
		return capacidad_pago_puntos;
	}

	public void setCapacidad_pago_puntos(Long capacidadPagoPuntos) {
		capacidad_pago_puntos = capacidadPagoPuntos;
	}

	public Long getBc_score() {
		return bc_score;
	}

	public void setBc_score(Long bcScore) {
		bc_score = bcScore;
	}

	public Long getBc_score_puntos() {
		return bc_score_puntos;
	}

	public void setBc_score_puntos(Long bcScorePuntos) {
		bc_score_puntos = bcScorePuntos;
	}

	public String getEstado_domicilio() {
		return estado_domicilio;
	}

	public void setEstado_domicilio(String estadoDomicilio) {
		estado_domicilio = estadoDomicilio;
	}

	public Long getEstado_domicilio_puntos() {
		return estado_domicilio_puntos;
	}

	public void setEstado_domicilio_puntos(Long estadoDomicilioPuntos) {
		estado_domicilio_puntos = estadoDomicilioPuntos;
	}

	public Double getCredito_capacidad_pago() {
		return credito_capacidad_pago;
	}

	public void setCredito_capacidad_pago(Double creditoCapacidadPago) {
		credito_capacidad_pago = creditoCapacidadPago;
	}

	
	
	
	public String getCredito_capacidad_pago_puntos() {
		return credito_capacidad_pago_puntos;
	}

	public void setCredito_capacidad_pago_puntos(String creditoCapacidadPagoPuntos) {
		credito_capacidad_pago_puntos = creditoCapacidadPagoPuntos;
	}

	
	public String getCredito_arraigo_vivienda_puntos() {
		return credito_arraigo_vivienda_puntos;
	}

	public void setCredito_arraigo_vivienda_puntos(
			String creditoArraigoViviendaPuntos) {
		credito_arraigo_vivienda_puntos = creditoArraigoViviendaPuntos;
	}

	

	public String getCredito_arraigo_vivienda() {
		return credito_arraigo_vivienda;
	}

	public void setCredito_arraigo_vivienda(String creditoArraigoVivienda) {
		credito_arraigo_vivienda = creditoArraigoVivienda;
	}

	public String getCredito_arraigo_empleo() {
		return credito_arraigo_empleo;
	}

	public void setCredito_arraigo_empleo(String creditoArraigoEmpleo) {
		credito_arraigo_empleo = creditoArraigoEmpleo;
	}

	public String getCredito_arraigo_empleo_puntos() {
		return credito_arraigo_empleo_puntos;
	}

	public void setCredito_arraigo_empleo_puntos(String creditoArraigoEmpleoPuntos) {
		credito_arraigo_empleo_puntos = creditoArraigoEmpleoPuntos;
	}

	

	public String getCredito_edad() {
		return credito_edad;
	}

	public void setCredito_edad(String creditoEdad) {
		credito_edad = creditoEdad;
	}

	public String getCredito_edad_puntos() {
		return credito_edad_puntos;
	}

	public void setCredito_edad_puntos(String creditoEdadPuntos) {
		credito_edad_puntos = creditoEdadPuntos;
	}

	public String getCredito_comportamiento_bc() {
		return credito_comportamiento_bc;
	}

	public void setCredito_comportamiento_bc(String creditoComportamientoBc) {
		credito_comportamiento_bc = creditoComportamientoBc;
	}

	public String getCredito_comportamiento_bc_puntos() {
		return credito_comportamiento_bc_puntos;
	}

	public void setCredito_comportamiento_bc_puntos(
			String creditoComportamientoBcPuntos) {
		credito_comportamiento_bc_puntos = creditoComportamientoBcPuntos;
	}

	public Long getRiesgo_consulta_3_ultimos_meses() {
		return riesgo_consulta_3_ultimos_meses;
	}

	public void setRiesgo_consulta_3_ultimos_meses(Long riesgoConsulta_3UltimosMeses) {
		riesgo_consulta_3_ultimos_meses = riesgoConsulta_3UltimosMeses;
	}

	public String getRiesgo_consulta_3_ultimos_meses_puntos() {
		return riesgo_consulta_3_ultimos_meses_puntos;
	}

	public void setRiesgo_consulta_3_ultimos_meses_puntos(
			String riesgoConsulta_3UltimosMesesPuntos) {
		riesgo_consulta_3_ultimos_meses_puntos = riesgoConsulta_3UltimosMesesPuntos;
	}

	public Long getRiesgo_consumidor_final_60_dias() {
		return riesgo_consumidor_final_60_dias;
	}

	public void setRiesgo_consumidor_final_60_dias(Long riesgoConsumidorFinal_60Dias) {
		riesgo_consumidor_final_60_dias = riesgoConsumidorFinal_60Dias;
	}

	public String getRiesgo_consumidor_final_60_diasc_puntos() {
		return riesgo_consumidor_final_60_diasc_puntos;
	}

	public void setRiesgo_consumidor_final_60_diasc_puntos(
			String riesgoConsumidorFinal_60DiascPuntos) {
		riesgo_consumidor_final_60_diasc_puntos = riesgoConsumidorFinal_60DiascPuntos;
	}

	public Double getRiesgo_lineas_revolventes() {
		return riesgo_lineas_revolventes;
	}

	public void setRiesgo_lineas_revolventes(Double riesgoLineasRevolventes) {
		riesgo_lineas_revolventes = riesgoLineasRevolventes;
	}

	public String getRiesgo_lineas_revolventes_puntos() {
		return riesgo_lineas_revolventes_puntos;
	}

	public void setRiesgo_lineas_revolventes_puntos(
			String riesgoLineasRevolventesPuntos) {
		riesgo_lineas_revolventes_puntos = riesgoLineasRevolventesPuntos;
	}

	public Long getRiesgo_cuentas_nuevas_3_meses() {
		return riesgo_cuentas_nuevas_3_meses;
	}

	public void setRiesgo_cuentas_nuevas_3_meses(Long riesgoCuentasNuevas_3Meses) {
		riesgo_cuentas_nuevas_3_meses = riesgoCuentasNuevas_3Meses;
	}

	public String getRiesgo_cuentas_nuevas_3_meses_puntos() {
		return riesgo_cuentas_nuevas_3_meses_puntos;
	}

	public void setRiesgo_cuentas_nuevas_3_meses_puntos(
			String riesgoCuentasNuevas_3MesesPuntos) {
		riesgo_cuentas_nuevas_3_meses_puntos = riesgoCuentasNuevas_3MesesPuntos;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getPuntosScore() {
		return puntosScore;
	}

	public void setPuntosScore(String puntosScore) {
		this.puntosScore = puntosScore;
	}

	public String getEngancheVariable() {
		return engancheVariable;
	}

	public void setEngancheVariable(String engancheVariable) {
		this.engancheVariable = engancheVariable;
	}

	public String getSemaforoPerfilAval() {
		return semaforoPerfilAval;
	}

	public void setSemaforoPerfilAval(String semaforoPerfilAval) {
		this.semaforoPerfilAval = semaforoPerfilAval;
	}

	public String getDictamenCiScoreTitular() {
		return dictamenCiScoreTitular;
	}

	public void setDictamenCiScoreTitular(String dictamenCiScoreTitular) {
		this.dictamenCiScoreTitular = dictamenCiScoreTitular;
	}

	public String getDictamenVariablesCreditoTitular() {
		return dictamenVariablesCreditoTitular;
	}

	public void setDictamenVariablesCreditoTitular(
			String dictamenVariablesCreditoTitular) {
		this.dictamenVariablesCreditoTitular = dictamenVariablesCreditoTitular;
	}

	public String getDictamenVariablesRiesgoTitular() {
		return dictamenVariablesRiesgoTitular;
	}

	public void setDictamenVariablesRiesgoTitular(
			String dictamenVariablesRiesgoTitular) {
		this.dictamenVariablesRiesgoTitular = dictamenVariablesRiesgoTitular;
	}

	public String getSemaforoPerfilTitular() {
		return semaforoPerfilTitular;
	}

	public void setSemaforoPerfilTitular(String semaforoPerfilTitular) {
		this.semaforoPerfilTitular = semaforoPerfilTitular;
	}

	public String getDictamenVariablesCreditoAvales() {
		return dictamenVariablesCreditoAvales;
	}

	public void setDictamenVariablesCreditoAvales(
			String dictamenVariablesCreditoAvales) {
		this.dictamenVariablesCreditoAvales = dictamenVariablesCreditoAvales;
	}

	public String getDictamenVariablesRiesgoAvales() {
		return dictamenVariablesRiesgoAvales;
	}

	public void setDictamenVariablesRiesgoAvales(
			String dictamenVariablesRiesgoAvales) {
		this.dictamenVariablesRiesgoAvales = dictamenVariablesRiesgoAvales;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public void reset(){
		scoringOperacion = new ScoringOperacion();
	}

	/**
	 * Evalua si algun solicitatante ha sido evaluado por el calculo del Scoring 
	 * 
	 * @return
	 */
	
	
	public boolean isScoringTit(){
		return ((titular != null) );
	}
	public String getAvisoVisitaOcular() {
		return avisoVisitaOcular;
	}

	public void setAvisoVisitaOcular(String avisoVisitaOcular) {
		this.avisoVisitaOcular = avisoVisitaOcular;
	}

	public boolean isScoringMAval(){
		return ((mejorAval != null) );
	}
	public ScoringOperacion getScoringOperacion() {
		if (scoringOperacion == null){
			scoringOperacion = new ScoringOperacion();
		}
		return scoringOperacion;
	}

	public void setScoringOperacion(ScoringOperacion scoringOperacion) {
		this.scoringOperacion = scoringOperacion;
	}

	public List<ScoringPerfil> getPerfilesList() {
		return perfilesList;
	}

	public void setPerfilesList(List<ScoringPerfil> perfilesList) {
		if (perfilesList == null){
			perfilesList = new ArrayList<ScoringPerfil>();
		}
		this.perfilesList = perfilesList;
	}


	public NvoScoringOperacion getScoringOperacionNvo() {
		return scoringOperacionNvo;
	}

	public void setScoringOperacionNvo(NvoScoringOperacion scoringOperacionNvo) {
		this.scoringOperacionNvo = scoringOperacionNvo;
	}

	public DatosSolicitanteVO getTitular() {
		return titular;
	}

	public void setTitular(DatosSolicitanteVO titular) {
		this.titular = titular;
	}

	public DatosSolicitanteVO getMejorAval() {
		return mejorAval;
	}

	public void setMejorAval(DatosSolicitanteVO mejorAval) {
		this.mejorAval = mejorAval;
	}

	public Integer getCveScoringNvo() {
		return cveScoringNvo;
	}

	public void setCveScoringNvo(Integer cveScoringNvo) {
		this.cveScoringNvo = cveScoringNvo;
	}

	public String getMancomunar() {
		return mancomunar;
	}

	public void setMancomunar(String mancomunar) {
		this.mancomunar = mancomunar;
	}

	public Long getIdScoringIndividual() {
		return idScoringIndividual;
	}

	public void setIdScoringIndividual(Long idScoringIndividual) {
		this.idScoringIndividual = idScoringIndividual;
	}

	public List<CuentasSolicitanteVO> getCuentasEdicion() {
		return cuentasEdicion;
	}

	public void setCuentasEdicion(List<CuentasSolicitanteVO> cuentasEdicion) {
		this.cuentasEdicion = cuentasEdicion;
	}

	public String getRecalcular() {
		return recalcular;
	}

	public void setRecalcular(String recalcular) {
		this.recalcular = recalcular;
	}

	public int getBcscore() {
		return bcscore;
	}

	public void setBcscore(int bcscore) {
		this.bcscore = bcscore;
	}

	public String getAttrColorOp() {
		return attrColorOp;
	}

	public void setAttrColorOp(String attrColorOp) {
		this.attrColorOp = attrColorOp;
	}

	public String getAttrColorCP() {
		return attrColorCP;
	}

	public void setAttrColorCP(String attrColorCP) {
		this.attrColorCP = attrColorCP;
	}

	public boolean isRevisaNivelFacultado() {
		return revisaNivelFacultado;
	}

	public void setRevisaNivelFacultado(boolean revisaNivelFacultado) {
		this.revisaNivelFacultado = revisaNivelFacultado;
	}

	public Double getMontoFinanciado() {
		return montoFinanciado;
	}

	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

	public String getMontoFinanciar() {
		return montoFinanciar;
	}

	public void setMontoFinanciar(String montoFinanciar) {
		this.montoFinanciar = montoFinanciar;
	}

	public Long getMontoFinanciarPuntos() {
		return montoFinanciarPuntos;
	}

	public void setMontoFinanciarPuntos(Long montoFinanciarPuntos) {
		this.montoFinanciarPuntos = montoFinanciarPuntos;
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

	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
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

	public String getDictamenVariablesRiesgoTitularFormaliza() {
		return dictamenVariablesRiesgoTitularFormaliza;
	}

	public void setDictamenVariablesRiesgoTitularFormaliza(String dictamenVariablesRiesgoTitularFormaliza) {
		this.dictamenVariablesRiesgoTitularFormaliza = dictamenVariablesRiesgoTitularFormaliza;
	}

	public String getBuroFormalizador() {
		return buroFormalizador;
	}

	public void setBuroFormalizador(String buroFormalizador) {
		this.buroFormalizador = buroFormalizador;
	}

	public Boolean getDeterminaSofipo() {
		return determinaSofipo;
	}

	public void setDeterminaSofipo(Boolean determinaSofipo) {
		this.determinaSofipo = determinaSofipo;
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
