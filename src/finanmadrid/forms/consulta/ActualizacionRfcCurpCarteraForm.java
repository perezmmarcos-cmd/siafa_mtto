package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.consulta.ActualizacionRfcCurpCarteraBean;
import finanmadrid.forms.BaseForm;

public class ActualizacionRfcCurpCarteraForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private String rfc;
	private String curp;
	
	private String mensajeRfc;
	private String mensajeCurp;
	private String mensajeCartera;
	private String isConsumoComercial;
	private Long   idProsOper;
	private Long   idPersona;
	private List<ActualizacionRfcCurpCarteraBean> obligadoSolidarioList;
	private List<ActualizacionRfcCurpCarteraBean> beneficiarioList;
	private List<ActualizacionRfcCurpCarteraBean> representanteLegalList;
	private List<ActualizacionRfcCurpCarteraBean> avalesCurpList;
	
	private String  rfcAval;
	private String  rfcBeneficiario;
	private String  rfcRepresentanteLegal;
	private String  curpAval;
	
	private String  mensajeExitoProceso;
	private boolean enFormalizacion;
	private String txtRespuesta;
	
	private String mensajePuc;
	
	public String getMensajePuc() {
		return mensajePuc;
	}

	public void setMensajePuc(String mensajePuc) {
		this.mensajePuc = mensajePuc;
	}

	public String getMensajeExitoProceso() {
		return mensajeExitoProceso;
	}

	public void setMensajeExitoProceso(String mensajeExitoProceso) {
		this.mensajeExitoProceso = mensajeExitoProceso;
	}

	public boolean isEnFormalizacion() {
		return enFormalizacion;
	}

	public void setEnFormalizacion(boolean enFormalizacion) {
		this.enFormalizacion = enFormalizacion;
	}

	public String getTxtRespuesta() {
		return txtRespuesta;
	}

	public void setTxtRespuesta(String txtRespuesta) {
		this.txtRespuesta = txtRespuesta;
	}

	public List<ActualizacionRfcCurpCarteraBean> getRepresentanteLegalList() {
		if(representanteLegalList==null){
			representanteLegalList = new ArrayList<ActualizacionRfcCurpCarteraBean>();
		}
		return representanteLegalList;
	}

	public void setRepresentanteLegalList(
			List<ActualizacionRfcCurpCarteraBean> representanteLegalList) {
		this.representanteLegalList = representanteLegalList;
	}

	public String getRfcRepresentanteLegal() {
		return rfcRepresentanteLegal;
	}

	public void setRfcRepresentanteLegal(String rfcRepresentanteLegal) {
		this.rfcRepresentanteLegal = rfcRepresentanteLegal;
	}

	public String getRfcBeneficiario() {
		return rfcBeneficiario;
	}

	public void setRfcBeneficiario(String rfcBeneficiario) {
		this.rfcBeneficiario = rfcBeneficiario;
	}

	public String getRfcAval() {
		return rfcAval;
	}

	public void setRfcAval(String rfcAval) {
		this.rfcAval = rfcAval;
	}
	
	
	public List<ActualizacionRfcCurpCarteraBean> getBeneficiarioList() {
		if(beneficiarioList==null){
			beneficiarioList = new ArrayList<ActualizacionRfcCurpCarteraBean>();
		}
		
		return beneficiarioList;
	}

	public void setBeneficiarioList(
			List<ActualizacionRfcCurpCarteraBean> beneficiarioList) {
		this.beneficiarioList = beneficiarioList;
	}

	public List<ActualizacionRfcCurpCarteraBean> getObligadoSolidarioList() {
		if(obligadoSolidarioList==null){
			obligadoSolidarioList = new ArrayList<ActualizacionRfcCurpCarteraBean>();
		}
		return obligadoSolidarioList;
	}
	
	public void setObligadoSolidarioList(
			List<ActualizacionRfcCurpCarteraBean> obligadoSolidarioList) {
		this.obligadoSolidarioList = obligadoSolidarioList;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public String getMensajeRfc() {
		return mensajeRfc;
	}
	public void setMensajeRfc(String mensajeRfc) {
		this.mensajeRfc = mensajeRfc;
	}
	public String getMensajeCurp() {
		return mensajeCurp;
	}
	public void setMensajeCurp(String mensajeCurp) {
		this.mensajeCurp = mensajeCurp;
	}
	public String getMensajeCartera() {
		return mensajeCartera;
	}
	public void setMensajeCartera(String mensajeCartera) {
		this.mensajeCartera = mensajeCartera;
	}
	public String getIsConsumoComercial() {
		return isConsumoComercial;
	}
	public void setIsConsumoComercial(String isConsumoComercial) {
		this.isConsumoComercial = isConsumoComercial;
	}

	public List<ActualizacionRfcCurpCarteraBean> getAvalesCurpList() {
		if(avalesCurpList == null){
			avalesCurpList = new ArrayList<ActualizacionRfcCurpCarteraBean>();
		}
		return avalesCurpList;
	}

	public void setAvalesCurpList(
			List<ActualizacionRfcCurpCarteraBean> avalesCurpList) {
		this.avalesCurpList = avalesCurpList;
	}

	public String getCurpAval() {
		return curpAval;
	}

	public void setCurpAval(String curpAval) {
		this.curpAval = curpAval;
	}
	
	
	
	
}
