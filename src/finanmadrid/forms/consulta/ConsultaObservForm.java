package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SQLObserv;

@SuppressWarnings("unchecked")
public class ConsultaObservForm extends BaseForm
{
	private static final long serialVersionUID = 1L;
	
	private String txtContrato;
	private String txtReferencia;
	private String txtNombreCliente;
	
	private String txtIdObserv;	
	private String txtFechaObserv;	
	private String txtObserv;
	private String txtUsuaObserv;
	
	private List lstTablaObserv;	
	private String idProsOper = null;
	private String usr;
	private String idUser;
	
	private List<SQLObserv> observacionesNormalesList;
	private List<SQLObserv> observacionesPendientesList;
	
	
	public List<SQLObserv> getObservacionesNormalesList() {
		if(observacionesNormalesList == null){
			observacionesNormalesList = new ArrayList<SQLObserv>();
		}
		return observacionesNormalesList;
	}
	public void setObservacionesNormalesList(
			List<SQLObserv> observacionesNormalesList) {
		this.observacionesNormalesList = observacionesNormalesList;
	}
	public List<SQLObserv> getObservacionesPendientesList() {
		if(observacionesPendientesList == null){
			observacionesPendientesList = new ArrayList<SQLObserv>();
		}
		return observacionesPendientesList;
	}
	public void setObservacionesPendientesList(
			List<SQLObserv> observacionesPendientesList) {
		this.observacionesPendientesList = observacionesPendientesList;
	}
	public String getIdUser() {
		return idUser;
	}
	public void setIdUser(String idUser) {
		this.idUser = idUser;
	}
	
	
	public List getLstTablaObserv() {
		return lstTablaObserv;
	}
	public void setLstTablaObserv(List lstTablaObserv) {
		this.lstTablaObserv = lstTablaObserv;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getUsr() {
		return usr;
	}
	public void setUsr(String usr) {
		this.usr = usr;
	}
	public String getTxtIdObserv() {
		return txtIdObserv;
	}
	public void setTxtIdObserv(String txtIdObserv) {
		this.txtIdObserv = txtIdObserv;
	}
	public String getTxtFechaObserv() {
		return txtFechaObserv;
	}
	public void setTxtFechaObserv(String txtFechaObserv) {
		this.txtFechaObserv = txtFechaObserv;
	}
	public String getTxtObserv() {
		return txtObserv;
	}
	public void setTxtObserv(String txtObserv) {
		this.txtObserv = txtObserv;
	}
	public String getTxtUsuaObserv() {
		return txtUsuaObserv;
	}
	public void setTxtUsuaObserv(String txtUsuaObserv) {
		this.txtUsuaObserv = txtUsuaObserv;
	}
	public static long getSerialVersionUID() {
		return serialVersionUID;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getTxtReferencia() {
		return txtReferencia;
	}
	public void setTxtReferencia(String txtReferencia) {
		this.txtReferencia = txtReferencia;
	}
	public String getTxtNombreCliente() {
		return txtNombreCliente;
	}
	public void setTxtNombreCliente(String txtNombreCliente) {
		this.txtNombreCliente = txtNombreCliente;
	}
	
	

}
