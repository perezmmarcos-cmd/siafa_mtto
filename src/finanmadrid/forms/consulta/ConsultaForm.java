package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class ConsultaForm extends ValidatorForm implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String txtContrato;
    private String txtRfcCli;
    private String txtNombreCli;
    private String txtPaternoCli;
    private String txtMaternoCli;
    private String txtRfcPres;		//falta
    private String txtNombrePres;	//falta
    private String txtPaternoPres;	//falta
    private String txtMaternoPres;	//falta
    private String txtRfcProv;
    private String txtNombreProv;
    private String cboType;			//falta
    private String cboStatus;		//falta
    private String cboSConfia;		//falta
    private String cboSGene;		//falta
    private String cboEmpInv;		//falta
    private String txtFecIni;		//falta
    private String txtFecFin;		//falta
    private String hdTFecha;		//falta
	private String op;
	
	private List lsConsulta = new ArrayList();
	private List lsEdo = new ArrayList(); 
	private List lsPlan = new ArrayList();
	private List lsStatus = new ArrayList();
	
	public List getLsStatus() {
		return lsStatus;
	}
	public void setLsStatus(List lsStatus) {
		this.lsStatus = lsStatus;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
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
	public String getTxtPaternoCli() {
		return txtPaternoCli;
	}
	public void setTxtPaternoCli(String txtPaternoCli) {
		this.txtPaternoCli = txtPaternoCli;
	}
	public String getTxtMaternoCli() {
		return txtMaternoCli;
	}
	public void setTxtMaternoCli(String txtMaternoCli) {
		this.txtMaternoCli = txtMaternoCli;
	}
	public String getTxtRfcPres() {
		return txtRfcPres;
	}
	public void setTxtRfcPres(String txtRfcPres) {
		this.txtRfcPres = txtRfcPres;
	}
	public String getTxtNombrePres() {
		return txtNombrePres;
	}
	public void setTxtNombrePres(String txtNombrePres) {
		this.txtNombrePres = txtNombrePres;
	}
	public String getTxtPaternoPres() {
		return txtPaternoPres;
	}
	public void setTxtPaternoPres(String txtPaternoPres) {
		this.txtPaternoPres = txtPaternoPres;
	}
	public String getTxtMaternoPres() {
		return txtMaternoPres;
	}
	public void setTxtMaternoPres(String txtMaternoPres) {
		this.txtMaternoPres = txtMaternoPres;
	}
	public String getTxtRfcProv() {
		return txtRfcProv;
	}
	public void setTxtRfcProv(String txtRfcProv) {
		this.txtRfcProv = txtRfcProv;
	}
	public String getTxtNombreProv() {
		return txtNombreProv;
	}
	public void setTxtNombreProv(String txtNombreProv) {
		this.txtNombreProv = txtNombreProv;
	}
	public String getCboType() {
		return cboType;
	}
	public void setCboType(String cboType) {
		this.cboType = cboType;
	}
	public String getCboStatus() {
		return cboStatus;
	}
	public void setCboStatus(String cboStatus) {
		this.cboStatus = cboStatus;
	}
	public String getCboSConfia() {
		return cboSConfia;
	}
	public void setCboSConfia(String cboSConfia) {
		this.cboSConfia = cboSConfia;
	}
	public String getCboSGene() {
		return cboSGene;
	}
	public void setCboSGene(String cboSGene) {
		this.cboSGene = cboSGene;
	}
	public String getCboEmpInv() {
		return cboEmpInv;
	}
	public void setCboEmpInv(String cboEmpInv) {
		this.cboEmpInv = cboEmpInv;
	}
	public String getTxtFecIni() {
		return txtFecIni;
	}
	public void setTxtFecIni(String txtFecIni) {
		this.txtFecIni = txtFecIni;
	}
	public String getTxtFecFin() {
		return txtFecFin;
	}
	public void setTxtFecFin(String txtFecFin) {
		this.txtFecFin = txtFecFin;
	}
	public String getHdTFecha() {
		return hdTFecha;
	}
	public void setHdTFecha(String hdTFecha) {
		this.hdTFecha = hdTFecha;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	public List getLsConsulta() {
		return lsConsulta;
	}
	public void setLsConsulta(List lsConsulta) {
		this.lsConsulta = lsConsulta;
	}
	public List getLsEdo() {
		return lsEdo;
	}
	public void setLsEdo(List lsEdo) {
		this.lsEdo = lsEdo;
	}
	public List getLsPlan() {
		return lsPlan;
	}
	public void setLsPlan(List lsPlan) {
		this.lsPlan = lsPlan;
	}
}
