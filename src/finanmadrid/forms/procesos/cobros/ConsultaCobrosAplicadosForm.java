package finanmadrid.forms.procesos.cobros;

import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlCobrosAplicados;

public class ConsultaCobrosAplicadosForm extends BaseForm {
	
	private static final long serialVersionUID = 1L;
	private String txtContrato;
	private String txtFechaInicio;
	private String txtFechaFin;
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private String cboBancos;
	
	private List<SqlCobrosAplicados> lstCobrosAplicados;
	private List<NombreValor> lstBancos;
	
	private String msg;
	private String op;
	
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getTxtFechaInicio() {
		return txtFechaInicio;
	}
	public void setTxtFechaInicio(String txtFechaInicio) {
		this.txtFechaInicio = txtFechaInicio;
	}
	public String getTxtFechaFin() {
		return txtFechaFin;
	}
	public void setTxtFechaFin(String txtFechaFin) {
		this.txtFechaFin = txtFechaFin;
	}
	public String getTxtNombre() {
		return txtNombre;
	}
	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}
	public String getTxtPaterno() {
		return txtPaterno;
	}
	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}
	public String getTxtMaterno() {
		return txtMaterno;
	}
	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}
	
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	
	public String getCboBancos() {
		return cboBancos;
	}
	public void setCboBancos(String cboBancos) {
		this.cboBancos = cboBancos;
	}
	public List<NombreValor> getLstBancos() {
		return lstBancos;
	}
	public void setLstBancos(List<NombreValor> lstBancos) {
		this.lstBancos = lstBancos;
	}

	public List<SqlCobrosAplicados> getLstCobrosAplicados() {
		return lstCobrosAplicados;
	}

	public void setLstCobrosAplicados(List<SqlCobrosAplicados> lstCobrosAplicados) {
		this.lstCobrosAplicados = lstCobrosAplicados;
	}
	
	
	
	
}
