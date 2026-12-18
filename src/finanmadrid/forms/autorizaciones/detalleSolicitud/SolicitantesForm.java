package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.documentos.FisicaDocBean;
import finanmadrid.beans.autorizaciones.AccionistaBean;
import finanmadrid.beans.solicitud.fisica.FisicaBean;
import finanmadrid.beans.solicitud.moral.MoralBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.persistencia.pojo.SqlConsultaIne;
import finanmadrid.persistencia.pojo.SqlSolicitantes;

/**
 * 
 * @author apelaez
 * @author cchora
 * @author amarroqu
 */
public class SolicitantesForm extends DetalleSolicitudForm {

	private static final long serialVersionUID = 1L;
	
//	private DatosGeneralesTitularForm bean;
	private MoralBean moralBean;
	private FisicaBean personaFisica;
	private AccionistaBean accionista;	
	private SqlSolicitantes solicitante;
	private Long idProsOper;
	private Double brutosTxt;
	private Double netoTxt;
	private Double variableTxt;
	private Double otrosIngresosTxt;

	private String ingresoOtroConceptoTxt;
	private String ingresoBienRaizOtroConceptoTxt;
	
	private List<ClaveDescripcion> listaDocumentos;
	private Long comboDocumentos;
	private String numeroIdentificacionF;
	private boolean banderaColorCoincidenciasIdenti;
	private String attrColorCP;
	private Double capacidadPago;
	private String alertaEdadFacultada;
	
	public String getAlertaEdadFacultada() {
		return alertaEdadFacultada;
	}

	public void setAlertaEdadFacultada(String alertaEdadFacultada) {
		this.alertaEdadFacultada = alertaEdadFacultada;
	}

	public boolean isBanderaColorCoincidenciasIdenti() {
		return banderaColorCoincidenciasIdenti;
	}

	public void setBanderaColorCoincidenciasIdenti(
			boolean banderaColorCoincidenciasIdenti) {
		this.banderaColorCoincidenciasIdenti = banderaColorCoincidenciasIdenti;
	}


	private List<SqlConsultaIne> listaIne;
	
	
	public List<SqlConsultaIne> getListaIne() {
		if(listaIne  == null){
			listaIne = new ArrayList<SqlConsultaIne>();
		}
		return listaIne;
	}

	public void setListaIne(List<SqlConsultaIne> listaIne) {
		this.listaIne = listaIne;
	}

	public String getNumeroIdentificacionF() {
		return numeroIdentificacionF;
	}

	public void setNumeroIdentificacionF(String numeroIdentificacionF) {
		this.numeroIdentificacionF = numeroIdentificacionF;
	}

	public Long getComboDocumentos() {
		return comboDocumentos;
	}

	public void setComboDocumentos(Long comboDocumentos) {
		this.comboDocumentos = comboDocumentos;
	}

	public List<ClaveDescripcion> getListaDocumentos() {
		if(listaDocumentos == null){
			listaDocumentos = new ArrayList<ClaveDescripcion>();
		}
		return listaDocumentos;
	}

	public void setListaDocumentos(List<ClaveDescripcion> listaDocumentos) {
		this.listaDocumentos = listaDocumentos;
	}


	private ArrayList fisDoc = null;
	public ArrayList getFisDoc() {
		return fisDoc;
	}
	
		public void setFisDoc(ArrayList fisDoc) {
		this.fisDoc = fisDoc;
	}

		public FisicaDocBean getDataFisDoc(int index)
	{
		if(fisDoc == null)
			fisDoc = new ArrayList();
		if(fisDoc.size() <= index)
		{	
			for(int i = fisDoc.size(); i <= index; i++)
				fisDoc.add(i, new FisicaDocBean());	
		}			
		return (FisicaDocBean)fisDoc.get(index);
	}
	
	
	public void reset(){
//		bean.resetAll();
		moralBean = new MoralBean();
		personaFisica = new FisicaBean();
		accionista =new AccionistaBean();
		solicitante = new SqlSolicitantes();
	}
	
	
	
	


	public String getIngresoOtroConceptoTxt() {
		return ingresoOtroConceptoTxt;
	}






	public void setIngresoOtroConceptoTxt(String ingresoOtroConceptoTxt) {
		this.ingresoOtroConceptoTxt = ingresoOtroConceptoTxt;
	}






	public String getIngresoBienRaizOtroConceptoTxt() {
		return ingresoBienRaizOtroConceptoTxt;
	}






	public void setIngresoBienRaizOtroConceptoTxt(
			String ingresoBienRaizOtroConceptoTxt) {
		this.ingresoBienRaizOtroConceptoTxt = ingresoBienRaizOtroConceptoTxt;
	}






	public Double getNetoTxt() {
		return netoTxt;
	}

	public void setNetoTxt(Double netoTxt) {
		this.netoTxt = netoTxt;
	}

	public Double getVariableTxt() {
		return variableTxt;
	}

	public void setVariableTxt(Double variableTxt) {
		this.variableTxt = variableTxt;
	}

	public Double getOtrosIngresosTxt() {
		return otrosIngresosTxt;
	}

	public void setOtrosIngresosTxt(Double otrosIngresosTxt) {
		this.otrosIngresosTxt = otrosIngresosTxt;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}


	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}


//	public DatosGeneralesTitularForm getBean() {
//		if (bean == null){
//			bean = new DatosGeneralesTitularForm();
//		}
//		return bean;
//	}
//
//	public void setBean(DatosGeneralesTitularForm bean) {
//		this.bean = bean;
//	}

	public MoralBean getMoralBean() {
		if (moralBean == null){
			moralBean = new MoralBean();
		}
		return moralBean;
	}

	public void setMoralBean(MoralBean moralBean) {
		this.moralBean = moralBean;
	}

	public FisicaBean getPersonaFisica() {
		if (personaFisica == null){
			personaFisica = new FisicaBean();
		}
		return personaFisica;
	}

	public void setPersonaFisica(FisicaBean personaFisica) {
		this.personaFisica = personaFisica;
	}

	public AccionistaBean getAccionista() {
		if (accionista == null){
			accionista = new AccionistaBean();
		}
		return accionista;
	}

	public void setAccionista(AccionistaBean accionista) {
		this.accionista = accionista;
	}


	public SqlSolicitantes getSolicitante() {
		if (solicitante == null){
			solicitante = new SqlSolicitantes();
		}
		return solicitante;
	}


	public void setSolicitante(SqlSolicitantes solicitanteTemp) {
		this.solicitante = solicitanteTemp;
	}


	public Double getBrutosTxt() {
		return brutosTxt;
	}


	public void setBrutosTxt(Double brutosTxt) {
		this.brutosTxt = brutosTxt;
	}

	public String getAttrColorCP() {
		return attrColorCP;
	}

	public void setAttrColorCP(String attrColorCP) {
		this.attrColorCP = attrColorCP;
	}

	public Double getCapacidadPago() {
		return capacidadPago;
	}

	public void setCapacidadPago(Double capacidadPago) {
		this.capacidadPago = capacidadPago;
	}
	
}
