package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author 
 * 
 */
@SuppressWarnings("serial")
public class SqlRptScoring implements Serializable {

	String numContrato;
	Long id_pros_oper;
	Double BC_SCORE_TITULAR;
	Double BC_SCORE_AVAL;
	Double CAPACIDAD_PAGO_TITULAR;
	Double CAPACIDAD_PAGO_AVAL;
	Double CAPACIDAD_PAGO_MANCOMUNADO;
	Double mensualidad_sugerida;
	String dictamen_anterior;
	String dictamen_titular_final;
	String dictamen_titular_inicial;
	String dictamen_aval;
	String dictamen_final;
	Long id_scoring_individual;
	
	String usuario;
	String nombre_completo;
	String perfil;
	
	
	public SqlRptScoring() {
		super();
	}


	public SqlRptScoring(String numContrato, Long idProsOper,
			Double bCSCORETITULAR, Double bCSCOREAVAL,
			Double cAPACIDADPAGOTITULAR, Double cAPACIDADPAGOAVAL,
			Double cAPACIDADPAGOMANCOMUNADO, Double mensualidadSugerida,
			String dictamenAnterior, String dictamenTitularFinal,
			String dictamenTitularInicial, String dictamenAval,
			String dictamenFinal, Long idScoringIndividual, String usuario,
			String nombreCompleto, String perfil) {
		super();
		this.numContrato = numContrato;
		id_pros_oper = idProsOper;
		BC_SCORE_TITULAR = bCSCORETITULAR;
		BC_SCORE_AVAL = bCSCOREAVAL;
		CAPACIDAD_PAGO_TITULAR = cAPACIDADPAGOTITULAR;
		CAPACIDAD_PAGO_AVAL = cAPACIDADPAGOAVAL;
		CAPACIDAD_PAGO_MANCOMUNADO = cAPACIDADPAGOMANCOMUNADO;
		mensualidad_sugerida = mensualidadSugerida;
		dictamen_anterior = dictamenAnterior;
		dictamen_titular_final = dictamenTitularFinal;
		dictamen_titular_inicial = dictamenTitularInicial;
		dictamen_aval = dictamenAval;
		dictamen_final = dictamenFinal;
		id_scoring_individual = idScoringIndividual;
		this.usuario = usuario;
		nombre_completo = nombreCompleto;
		this.perfil = perfil;
	}





	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getNombre_completo() {
		return nombre_completo;
	}

	public void setNombre_completo(String nombreCompleto) {
		nombre_completo = nombreCompleto;
	}

	public String getPerfil() {
		return perfil;
	}

	public void setPerfil(String perfil) {
		this.perfil = perfil;
	}

	public String getNumContrato() {
		return numContrato;
	}

	public void setNumContrato(String numContrato) {
		this.numContrato = numContrato;
	}

	public Long getId_pros_oper() {
		return id_pros_oper;
	}

	public void setId_pros_oper(Long idProsOper) {
		id_pros_oper = idProsOper;
	}

	public Double getBC_SCORE_TITULAR() {
		return BC_SCORE_TITULAR;
	}

	public void setBC_SCORE_TITULAR(Double bCSCORETITULAR) {
		BC_SCORE_TITULAR = bCSCORETITULAR;
	}

	public Double getBC_SCORE_AVAL() {
		return BC_SCORE_AVAL;
	}

	public void setBC_SCORE_AVAL(Double bCSCOREAVAL) {
		BC_SCORE_AVAL = bCSCOREAVAL;
	}

	public Double getCAPACIDAD_PAGO_TITULAR() {
		return CAPACIDAD_PAGO_TITULAR;
	}

	public void setCAPACIDAD_PAGO_TITULAR(Double cAPACIDADPAGOTITULAR) {
		CAPACIDAD_PAGO_TITULAR = cAPACIDADPAGOTITULAR;
	}

	public Double getCAPACIDAD_PAGO_AVAL() {
		return CAPACIDAD_PAGO_AVAL;
	}

	public void setCAPACIDAD_PAGO_AVAL(Double cAPACIDADPAGOAVAL) {
		CAPACIDAD_PAGO_AVAL = cAPACIDADPAGOAVAL;
	}

	public Double getCAPACIDAD_PAGO_MANCOMUNADO() {
		return CAPACIDAD_PAGO_MANCOMUNADO;
	}

	public void setCAPACIDAD_PAGO_MANCOMUNADO(Double cAPACIDADPAGOMANCOMUNADO) {
		CAPACIDAD_PAGO_MANCOMUNADO = cAPACIDADPAGOMANCOMUNADO;
	}

	public Double getMensualidad_sugerida() {
		return mensualidad_sugerida;
	}

	public void setMensualidad_sugerida(Double mensualidadSugerida) {
		mensualidad_sugerida = mensualidadSugerida;
	}

	public String getDictamen_anterior() {
		return dictamen_anterior;
	}

	public void setDictamen_anterior(String dictamenAnterior) {
		dictamen_anterior = dictamenAnterior;
	}

	public String getDictamen_titular_final() {
		return dictamen_titular_final;
	}

	public void setDictamen_titular_final(String dictamenTitularFinal) {
		dictamen_titular_final = dictamenTitularFinal;
	}

	public String getDictamen_titular_inicial() {
		return dictamen_titular_inicial;
	}

	public void setDictamen_titular_inicial(String dictamenTitularInicial) {
		dictamen_titular_inicial = dictamenTitularInicial;
	}

	public String getDictamen_aval() {
		return dictamen_aval;
	}

	public void setDictamen_aval(String dictamenAval) {
		dictamen_aval = dictamenAval;
	}

	public String getDictamen_final() {
		return dictamen_final;
	}

	public void setDictamen_final(String dictamenFinal) {
		dictamen_final = dictamenFinal;
	}

	public Long getId_scoring_individual() {
		return id_scoring_individual;
	}

	public void setId_scoring_individual(Long idScoringIndividual) {
		id_scoring_individual = idScoringIndividual;
	}
	
	
}
