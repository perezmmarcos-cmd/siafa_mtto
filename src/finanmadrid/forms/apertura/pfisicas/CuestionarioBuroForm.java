package finanmadrid.forms.apertura.pfisicas;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.beans.autorizaciones.temp.BuroSolicitudesAnteriores;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosSolicitanteVO;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.Fisicas;

public class CuestionarioBuroForm extends AperturaBaseForm {
	private static final long serialVersionUID = 1L;

	private BurosAutenticados buroAutenticado = new BurosAutenticados();
	private Fisicas personaFisica= null;	

	private String radTarjCredito = null;
	private String txtTarjCredito = null;
	private String radCreditoHipo = null;
	private String radCreditoAuto = null;
	private String idRol = "";
	private boolean intentoAutenticacion;
	private Long isFisico;
	private String message = "";
	private Long   titularOaval;
	private boolean revisaNivelFacultado;
	private Double montoFinanciado;
	private boolean autenticado;
	
	
	private DatosSolicitanteVO mejorAval =null;
	private DatosSolicitanteVO titular = null;
	
	private List<BuroSolicitudesAnteriores> buroSolicitudesAnteriores;

	public boolean isScoringTit(){
		return ((titular != null) );
	}
	public boolean isScoringMAval(){
		return ((mejorAval != null) );
	}
	
	public void resetValues() {
		radTarjCredito = "NS";
		txtTarjCredito = "";
		radCreditoHipo = "NS";
		radCreditoAuto = "NS";
	}

	
	private String dictamenCiScoreTitular;
	private String dictamenVariablesCreditoTitular;
	private String dictamenVariablesRiesgoTitular;
	private String semaforoPerfilTitular;
	private String dictamenVariablesCreditoAvales;
	private String dictamenVariablesRiesgoAvales;
	private String semaforoPerfilAval;
	private String puntosScore;
	
	private String encenderTripartitoVista;
	private String calificaViabilidadSubprime;
	private String calificaPlanSubprime;
	private String calificaReglasSubprime;
	private String mostrarCalculadoraSubprime;
	private String engancheMinimoSubprime;
	private String montoMaximoFinanciar;
	
	public String getCalificaReglasSubprime() {
		return calificaReglasSubprime;
	}
	public void setCalificaReglasSubprime(String calificaReglasSubprime) {
		this.calificaReglasSubprime = calificaReglasSubprime;
	}
	public String getEngancheMinimoSubprime() {
		return engancheMinimoSubprime;
	}
	public void setEngancheMinimoSubprime(String engancheMinimoSubprime) {
		this.engancheMinimoSubprime = engancheMinimoSubprime;
	}
	public String getMontoMaximoFinanciar() {
		return montoMaximoFinanciar;
	}
	public void setMontoMaximoFinanciar(String montoMaximoFinanciar) {
		this.montoMaximoFinanciar = montoMaximoFinanciar;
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
	public String getEncenderTripartitoVista() {
		return encenderTripartitoVista;
	}
	public void setEncenderTripartitoVista(String encenderTripartitoVista) {
		this.encenderTripartitoVista = encenderTripartitoVista;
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
	public String getSemaforoPerfilAval() {
		return semaforoPerfilAval;
	}
	public void setSemaforoPerfilAval(String semaforoPerfilAval) {
		this.semaforoPerfilAval = semaforoPerfilAval;
	}
	public String getPuntosScore() {
		return puntosScore;
	}
	public void setPuntosScore(String puntosScore) {
		this.puntosScore = puntosScore;
	}
	public void setIntentoAutenticacion(boolean intentoAutenticacion) {
		this.intentoAutenticacion = intentoAutenticacion;
	}
	public Long getTitularOaval() {
		return titularOaval;
	}

	public void setTitularOaval(Long titularOaval) {
		this.titularOaval = titularOaval;
	}


	public Long getIsFisico() {
		return isFisico;
	}

	public void setIsFisico(Long isFisico) {
		this.isFisico = isFisico;
	}

	public String getRadCreditoAuto() {
		return radCreditoAuto;
	}

	public void setRadCreditoAuto(String radCreditoAuto) {
		this.radCreditoAuto = radCreditoAuto;
	}

	public String getRadCreditoHipo() {
		return radCreditoHipo;
	}

	public void setRadCreditoHipo(String radCreditoHipo) {
		this.radCreditoHipo = radCreditoHipo;
	}

	public String getRadTarjCredito() {
		return radTarjCredito;
	}

	public void setRadTarjCredito(String radTarjCredito) {
		this.radTarjCredito = radTarjCredito;
	}

	public String getTxtTarjCredito() {
		return txtTarjCredito;
	}

	public void setTxtTarjCredito(String txtTarjCredito) {
		this.txtTarjCredito = txtTarjCredito;
	}

	public ActionErrors validate(ActionMapping mapping,
			HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);

		return errores;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getIdRol() {
		return idRol;
	}

	public void setIdRol(String idRol) {
		this.idRol = idRol;
	}

	public BurosAutenticados getBuroAutenticado() {
		return buroAutenticado;
	}

	public void setBuroAutenticado(BurosAutenticados buroAutenticado) {
		this.buroAutenticado = buroAutenticado;
	}
	
	public Fisicas getPersonaFisica() {
		return personaFisica;
	}

	public void setPersonaFisica(Fisicas personaFisica) {
		this.personaFisica = personaFisica;
	}

	public boolean getIntentoAutenticacion() {
		intentoAutenticacion=false;
		if(buroAutenticado!=null && buroAutenticado.getCatEstatusAutenticacion()!=null){
			if(buroAutenticado.getCatEstatusAutenticacion().getIdEstatusAutenticacion()!=4//){
					&&	buroAutenticado.getCatEstatusAutenticacion().getIdEstatusAutenticacion()!=2){
				intentoAutenticacion= true;
			}
		}
		return intentoAutenticacion;
	}

	public DatosSolicitanteVO getMejorAval() {
		return mejorAval;
	}

	public void setMejorAval(DatosSolicitanteVO mejorAval) {
		this.mejorAval = mejorAval;
	}

	public DatosSolicitanteVO getTitular() {
		return titular;
	}

	public void setTitular(DatosSolicitanteVO titular) {
		this.titular = titular;
	}
	public List<BuroSolicitudesAnteriores> getBuroSolicitudesAnteriores() {
		if (buroSolicitudesAnteriores == null) {
			buroSolicitudesAnteriores = new ArrayList<BuroSolicitudesAnteriores>();
		}
		return buroSolicitudesAnteriores;
	}

	public void setBuroSolicitudesAnteriores(List<BuroSolicitudesAnteriores> buroSolicitudesAnteriores) {
		this.buroSolicitudesAnteriores = buroSolicitudesAnteriores;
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
	public boolean isAutenticado() {
		return autenticado;
	}
	public void setAutenticado(boolean autenticado) {
		this.autenticado = autenticado;
	}
	
}
