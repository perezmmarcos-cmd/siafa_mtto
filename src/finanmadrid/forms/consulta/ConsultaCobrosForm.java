package finanmadrid.forms.consulta;

import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.persistencia.pojo.VwResumenCobros;

public class ConsultaCobrosForm extends ValidatorForm implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	
	private String idPrOper=null;

	private String txtContrato;
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private String txtFechaInicio;
	private String txtFechaFin;
	private String txtBanco;
	private String txtImporte;
	private String op;
	private String cboBanco;
	private List<VwResumenCobros> lstRecibos;
	private List<ClaveDescripcion> lstBancos;
	private List<NombreValor> lstContratos;
	
	private String idUsr = null;
	private String usr = null;
	private String msg = null;
	private String muestraCobros = "N";
	private String contrato = null;
		
	
	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public List<NombreValor> getLstContratos() {
		return lstContratos;
	}

	public  void setLstContratos(List<NombreValor> lstContratos) {
		this.lstContratos = lstContratos;
	}

	public String getMuestraCobros() {
		return muestraCobros;
	}

	public void setMuestraCobros(String muestraCobros) {
		this.muestraCobros = muestraCobros;
	}

	public String getIdUsr() {
		return idUsr;
	}

	public void setIdUsr(String idUsr) {
		this.idUsr = idUsr;
	}

	public String getUsr() {
		return usr;
	}

	public void setUsr(String usr) {
		this.usr = usr;
	}

	public String getTxtContrato() {
		return txtContrato;
	}

	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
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


	public String getTxtBanco() {
		return txtBanco;
	}

	public void setTxtBanco(String txtBanco) {
		this.txtBanco = txtBanco;
	}

	public String getTxtImporte() {
		return txtImporte;
	}

	public void setTxtImporte(String txtImporte) {
		this.txtImporte = txtImporte;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}


	public  List<VwResumenCobros> getLstRecibos() {
		return lstRecibos;
	}

	public  void setLstRecibos(List<VwResumenCobros> lstRecibos) {
		this.lstRecibos = lstRecibos;
	}

	public static long getSerialVersionUID() {
		return serialVersionUID;
	}

	public String getIdPrOper() {
		return idPrOper;
	}

	public void setIdPrOper(String idPrOper) {
		this.idPrOper = idPrOper;
	}

	public String getCboBanco() {
		return cboBanco;
	}

	public void setCboBanco(String cboBanco) {
		this.cboBanco = cboBanco;
	}

	public List<ClaveDescripcion> getLstBancos() {
		return lstBancos;
	}

	public void setLstBancos(List<ClaveDescripcion> lstBancos) {
		this.lstBancos = lstBancos;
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

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
}