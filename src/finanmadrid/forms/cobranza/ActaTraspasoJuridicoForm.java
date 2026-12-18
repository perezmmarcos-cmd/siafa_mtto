package finanmadrid.forms.cobranza;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlGestionesAutomaticas;

public class ActaTraspasoJuridicoForm  extends BaseForm{
	
	private static final long serialVersionUID = 1L;
	private Long idProsOper;
	private List<SqlGestionesAutomaticas>lstGestAuto;
	private String txtContrato;
	private String txtActaJuridico;
	
	public String getTxtActaJuridico() {
		return txtActaJuridico;
	}
	public void setTxtActaJuridico(String txtActaJuridico) {
		this.txtActaJuridico = txtActaJuridico;
	}
	public List<SqlGestionesAutomaticas> getLstGestAuto() {
		return lstGestAuto;
	}
	public void setLstGestAuto(List<SqlGestionesAutomaticas> lstGestAuto) {
		this.lstGestAuto = lstGestAuto;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	
	
}
