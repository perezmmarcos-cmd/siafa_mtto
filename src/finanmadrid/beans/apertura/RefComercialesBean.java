package finanmadrid.beans.apertura;

import finanmadrid.bo.VO.ValueObject;

public class RefComercialesBean implements ValueObject
{
	private static final long serialVersionUID = 1L;	
	private String idProsOper = null;
	private String idPersona = null;
	private String txtRazonSocial = null;
	private String cboCalle = null;
	private String txtCalle = null;
	private String txtNoExt = null;
	private String txtNoInt = null;
	private String txtCP = null;
	private String cboEstado = null;
	private String cboCiudad = null;
	private String cboColonia = null;
	private String txtLada = null;
	private String txtTelefono = null;
	private String txtExtension = null;
	private String txtRfc = null;
	private String idRefComercial = null;
	public String getCboCalle() {
		return cboCalle;
	}
	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}
	public String getCboCiudad() {
		return cboCiudad;
	}
	public void setCboCiudad(String cboCiudad) {
		this.cboCiudad = cboCiudad;
	}
	public String getCboColonia() {
		return cboColonia;
	}
	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}
	public String getCboEstado() {
		return cboEstado;
	}
	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}
	public String getTxtCalle() {
		return txtCalle;
	}
	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}
	public String getTxtCP() {
		return txtCP;
	}
	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
	}
	public String getTxtExtension() {
		return txtExtension;
	}
	public void setTxtExtension(String txtExtension) {
		this.txtExtension = txtExtension;
	}
	public String getTxtLada() {
		return txtLada;
	}
	public void setTxtLada(String txtLada) {
		this.txtLada = txtLada;
	}
	public String getTxtNoExt() {
		return txtNoExt;
	}
	public void setTxtNoExt(String txtNoExt) {
		this.txtNoExt = txtNoExt;
	}
	public String getTxtNoInt() {
		return txtNoInt;
	}
	public void setTxtNoInt(String txtNoInt) {
		this.txtNoInt = txtNoInt;
	}
	public String getTxtRazonSocial() {
		return txtRazonSocial;
	}
	public void setTxtRazonSocial(String txtRazonSocial) {
		this.txtRazonSocial = txtRazonSocial;
	}
	public String getTxtTelefono() {
		return txtTelefono;
	}
	public void setTxtTelefono(String txtTelefono) {
		this.txtTelefono = txtTelefono;
	}
	public String getTxtRfc() {
		return txtRfc;
	}
	public void setTxtRfc(String txtRfc) {
		this.txtRfc = txtRfc;
	}
	public String getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getIdRefComercial() {
		return idRefComercial;
	}
	public void setIdRefComercial(String idRefComercial) {
		this.idRefComercial = idRefComercial;
	}

}
