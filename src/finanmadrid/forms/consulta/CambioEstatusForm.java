package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.procesos.ProcesosSiafaForm;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;
import finanmadrid.persistencia.pojo.SqlUsuarioNavegaCriteriosConsulta;

public class CambioEstatusForm extends ProcesosSiafaForm {
	private static final long serialVersionUID = 1L;
	
	private String txtMaternoCli;
	private String txtRfcCli;
	private String txtNombreCli;
	private String txtFecIni;
	private String txtPaternoCli;
	private String cboStatus;
	private String idProsOper;
	private String txtContrato;
	private String txtFolioCancelacionPoliza;
	
	private List<CatStatusOperacion> tipoEstatusLista;
	private List<SqlUsuarioCriteriosConsulta> consultaLista;
	
	private DatosPerNiveles datosPerNiveles;
	private SqlUsuarioNavegaCriteriosConsulta consulta;
	
	public SqlUsuarioNavegaCriteriosConsulta getConsulta() {
		return consulta;
	}
	public void setConsulta(SqlUsuarioNavegaCriteriosConsulta consulta) {
		this.consulta = consulta;
	}
	public DatosPerNiveles getDatosPerNiveles() {
		return datosPerNiveles;
	}
	public void setDatosPerNiveles(DatosPerNiveles datosPerNiveles) {
		this.datosPerNiveles = datosPerNiveles;
	}
	public String getTxtMaternoCli() {
		return txtMaternoCli;
	}
	public void setTxtMaternoCli(String txtMaternoCli) {
		this.txtMaternoCli = txtMaternoCli;
	}
	public String getTxtRfcCli() {
		return txtRfcCli;
	}
	public void setTxtRfcCli(String txtRfcCli) {
		this.txtRfcCli = txtRfcCli;
	}
	public String getTxtNombreCli() {
		return txtNombreCli;
	}
	public void setTxtNombreCli(String txtNombreCli) {
		this.txtNombreCli = txtNombreCli;
	}
	public String getTxtFecIni() {
		return txtFecIni;
	}
	public void setTxtFecIni(String txtFecIni) {
		this.txtFecIni = txtFecIni;
	}
	public String getTxtPaternoCli() {
		return txtPaternoCli;
	}
	public void setTxtPaternoCli(String txtPaternoCli) {
		this.txtPaternoCli = txtPaternoCli;
	}
	public String getCboStatus() {
		return cboStatus;
	}
	public void setCboStatus(String cboStatus) {
		this.cboStatus = cboStatus;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	
	public List<CatStatusOperacion> getTipoEstatusLista() {
		if (tipoEstatusLista == null){
			tipoEstatusLista = new ArrayList<CatStatusOperacion>();
		}
		return tipoEstatusLista;
	}
	public void setTipoEstatusLista(List<CatStatusOperacion> tipoEstatusLista) {
		this.tipoEstatusLista = tipoEstatusLista;
	}
	
	public List<SqlUsuarioCriteriosConsulta> getConsultaLista() {
//		if (consultaLista == null){
//			consultaLista = new ArrayList<SqlUsuarioCriteriosConsulta>();
//		}
		return consultaLista;
	}
	public void setConsultaLista(List<SqlUsuarioCriteriosConsulta> consultaLista) {
		this.consultaLista = consultaLista;
	}
	public String getTxtFolioCancelacionPoliza() {
		return txtFolioCancelacionPoliza;
	}
	public void setTxtFolioCancelacionPoliza(String txtFolioCancelacionPoliza) {
		this.txtFolioCancelacionPoliza = txtFolioCancelacionPoliza;
	}

}