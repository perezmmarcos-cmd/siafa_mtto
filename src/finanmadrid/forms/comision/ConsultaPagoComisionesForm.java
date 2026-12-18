package finanmadrid.forms.comision;

import java.util.List;

import finanmadrid.forms.BaseForm;

@SuppressWarnings("unchecked")
public class ConsultaPagoComisionesForm extends BaseForm
{	
	private static final long serialVersionUID = 1L;
	private String txtContrato;
	private String txtCliente;
	private String txtComActual;
	private String txtComPagada;
	
	private String idOper;
	private String idComisionista;
	private String idPagoCom;
	private String msg;
	
	private List lstConsultaPago;
	
	public String getIdOper() {
		return idOper;
	}
	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}
	public String getIdComisionista() {
		return idComisionista;
	}
	public void setIdComisionista(String idComisionista) {
		this.idComisionista = idComisionista;
	}
	public List getLstConsultaPago() {
		return lstConsultaPago;
	}
	public void setLstConsultaPago(List lstConsultaPago) {
		this.lstConsultaPago = lstConsultaPago;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getTxtCliente() {
		return txtCliente;
	}
	public void setTxtCliente(String txtCliente) {
		this.txtCliente = txtCliente;
	}
	public String getTxtComActual() {
		return txtComActual;
	}
	public void setTxtComActual(String txtComActual) {
		this.txtComActual = txtComActual;
	}
	public String getTxtComPagada() {
		return txtComPagada;
	}
	public void setTxtComPagada(String txtComPagada) {
		this.txtComPagada = txtComPagada;
	}
	public String getIdPagoCom() {
		return idPagoCom;
	}
	public void setIdPagoCom(String idPagoCom) {
		this.idPagoCom = idPagoCom;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
}
