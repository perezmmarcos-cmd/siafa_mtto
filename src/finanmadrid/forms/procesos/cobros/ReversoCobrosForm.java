package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.procesos.cobros.ReversoCobrosBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlOperacionCliente;

public class ReversoCobrosForm extends BaseForm implements ValueObject 
{	
	private static final long serialVersionUID = 1L;
	private Long idOper;
	private String txtContrato = "";
	private String txtNombre = "";
	private String txtPaterno = "";
	private String txtMaterno = "";
	private String txtCliente = "";
	private String txtEstatus = "";
	private String txtFechaActivacion = "";
	private String txtImpFinanciado = "";
	private String radTemporal = "S";
	private String opReverso = "";
	private String idReverso = "";
	private List<SqlOperacionCliente> lstContratos;
	private List<ReversoCobrosBean> lstDatosRever = new ArrayList<ReversoCobrosBean>();
	private String muestraConsultar = "S";
	private String muestraPagos = "N";
	private String msg = "";
	private String importe = "";

	public Long getAudUser()
	{
		if(getUser() == null)
			return null;
		return getUser().getIdUsuario();
	}

	public Long getIdOper() {
		return idOper;
	}
	
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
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

	public String getTxtCliente() {
		return txtCliente;
	}

	public void setTxtCliente(String txtCliente) {
		this.txtCliente = txtCliente;
	}

	public String getTxtEstatus() {
		return txtEstatus;
	}

	public void setTxtEstatus(String txtEstatus) {
		this.txtEstatus = txtEstatus;
	}

	public String getTxtFechaActivacion() {
		return txtFechaActivacion;
	}

	public void setTxtFechaActivacion(String txtFechaActivacion) {
		this.txtFechaActivacion = txtFechaActivacion;
	}

	public String getTxtImpFinanciado() {
		return txtImpFinanciado;
	}

	public void setTxtImpFinanciado(String txtImpFinanciado) {
		this.txtImpFinanciado = txtImpFinanciado;
	}

	public List<SqlOperacionCliente> getLstContratos() {
		return lstContratos;
	}

	public void setLstContratos(List<SqlOperacionCliente> lstContratos) {
		this.lstContratos = lstContratos;
	}

	public String getMuestraConsultar() {
		return muestraConsultar;
	}

	public void setMuestraConsultar(String muestraConsultar) {
		this.muestraConsultar = muestraConsultar;
	}

	public String getMuestraPagos() {
		return muestraPagos;
	}

	public void setMuestraPagos(String muestraPagos) {
		this.muestraPagos = muestraPagos;
	}

	public String getRadTemporal() {
		return radTemporal;
	}

	public void setRadTemporal(String radTemporal) {
		this.radTemporal = radTemporal;
	}

	public List<ReversoCobrosBean> getLstDatosRever() {
		return lstDatosRever;
	}

	public void setLstDatosRever(List<ReversoCobrosBean> lstDatosRever) {
		this.lstDatosRever = lstDatosRever;
	}

	public String getOpReverso() {
		return opReverso;
	}

	public void setOpReverso(String opReverso) {
		this.opReverso = opReverso;
	}

	public String getIdReverso() {
		return idReverso;
	}

	public void setIdReverso(String idReverso) {
		this.idReverso = idReverso;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getImporte() {
		return importe;
	}

	public void setImporte(String importe) {
		this.importe = importe;
	}
}
