package finanmadrid.beans.apertura;

import finanmadrid.bo.VO.ValueObject;

public class DatosGeneralesBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	/**
	 * Combo de RFC
	 */
	private String cboPresRfc = null;
	
	/**
	 * Id del prospecto
	 */
	private String idProsOper = null;
	
	/**
	 * Id de la persona
	 */
	private String idPersona = null;
	private String idDireccion = null;
	private String idDireccionAnterior = null;
	private String cboColoniaAnt = null;
	
	/**
	 * Apellido Paterno
	 * 
	 */
	private String txtPaterno = null;
	private String txtNombre = null;
	private String txtMaterno = null;
	private String txtFechaNacimiento = null;
	private String txtCliRfc = null;
	private String txtCurp = null;
	private String cboLugNacimiento = null;
	private String cboSexo = null;
	private String cboEdoCivil = null;
	private String cboNacionalidad = null;
	private String cboCalle = null;
	private String txtCalle = null;
	
	private String txtNoExt = null;
	
	private String txtNoInt = null;
	
	private String txtCP = null;
	
	private String cboEstado = null;
	
	private String cboCiudad = null;
	
	private String cboColonia = null;
	
	private String txtLada1 = null;
	
	private String txtTelefono1 = null;
	
	private String cboTipoTel2 = null;
	
	private String txtLada2 = null;
	
	private String txtTelefono2 = null;
	
	private String txtLadaFax = null;
	
	private String txtTelefonoFax = null;
	
	private String txtEmail = null;
	
	private String cboEstudios = null;
	
	private String txtDependientes = null;
	
	private String cboTipoCasa = null;
	
	private String txtAniosResidencia = null;
	
	private String cboCalleAnt = null;
	
	private String txtCalleAnt = null;
	
	private String txtNoExtAnt = null;
	
	private String txtNoIntAnt = null;
	
	private String txtCPAnt = null;
	
	private String cboEstadoAnt = null;
	
	private String cboCiudadAnt = null;
	
	private String txtFecha = null;
	
	private String txtFecha2 = null;

	public String getCboCalle() {
		return cboCalle;
	}

	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}

	public String getCboCalleAnt() {
		return cboCalleAnt;
	}

	public void setCboCalleAnt(String cboCalleAnt) {
		this.cboCalleAnt = cboCalleAnt;
	}

	public String getCboCiudad() {
		return cboCiudad;
	}

	public void setCboCiudad(String cboCiudad) {
		this.cboCiudad = cboCiudad;
	}

	public String getCboCiudadAnt() {
		return cboCiudadAnt;
	}

	public void setCboCiudadAnt(String cboCiudadAnt) {
		this.cboCiudadAnt = cboCiudadAnt;
	}

	public String getCboColonia() {
		return cboColonia;
	}

	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}

	public String getCboEdoCivil() {
		return cboEdoCivil;
	}

	public void setCboEdoCivil(String cboEdoCivil) {
		this.cboEdoCivil = cboEdoCivil;
	}

	public String getCboEstado() {
		return cboEstado;
	}

	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}

	public String getCboEstadoAnt() {
		return cboEstadoAnt;
	}

	public void setCboEstadoAnt(String cboEstadoAnt) {
		this.cboEstadoAnt = cboEstadoAnt;
	}

	public String getCboEstudios() {
		return cboEstudios;
	}

	public void setCboEstudios(String cboEstudios) {
		this.cboEstudios = cboEstudios;
	}

	public String getCboLugNacimiento() {
		return cboLugNacimiento;
	}

	public void setCboLugNacimiento(String cboLugNacimiento) {
		this.cboLugNacimiento = cboLugNacimiento;
	}

	public String getCboNacionalidad() {
		return cboNacionalidad;
	}

	public void setCboNacionalidad(String cboNacionalidad) {
		this.cboNacionalidad = cboNacionalidad;
	}

	public String getCboPresRfc() {
		return cboPresRfc;
	}

	public void setCboPresRfc(String cboPresRfc) {
		this.cboPresRfc = cboPresRfc;
	}

	public String getCboSexo() {
		return cboSexo;
	}

	public void setCboSexo(String cboSexo) {
		this.cboSexo = cboSexo;
	}

	public String getCboTipoCasa() {
		return cboTipoCasa;
	}

	public void setCboTipoCasa(String cboTipoCasa) {
		this.cboTipoCasa = cboTipoCasa;
	}

	public String getCboTipoTel2() {
		return cboTipoTel2;
	}

	public void setCboTipoTel2(String cboTipoTel2) {
		this.cboTipoTel2 = cboTipoTel2;
	}

	public String getTxtAniosResidencia() {
		return txtAniosResidencia;
	}

	public void setTxtAniosResidencia(String txtAniosResidencia) {
		this.txtAniosResidencia = txtAniosResidencia;
	}

	public String getTxtCalle() {
		return txtCalle;
	}

	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}

	public String getTxtCalleAnt() {
		return txtCalleAnt;
	}

	public void setTxtCalleAnt(String txtCalleAnt) {
		this.txtCalleAnt = txtCalleAnt;
	}

	public String getTxtCliRfc() {
		return txtCliRfc;
	}

	public void setTxtCliRfc(String txtCliRfc) {
		this.txtCliRfc = txtCliRfc;
	}

	public String getTxtCP() {
		return txtCP;
	}

	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
	}

	public String getTxtCPAnt() {
		return txtCPAnt;
	}

	public void setTxtCPAnt(String txtCPAnt) {
		this.txtCPAnt = txtCPAnt;
	}

	public String getTxtCurp() {
		return txtCurp;
	}

	public void setTxtCurp(String txtCurp) {
		this.txtCurp = txtCurp;
	}

	public String getTxtDependientes() {
		return txtDependientes;
	}

	public void setTxtDependientes(String txtDependientes) {
		this.txtDependientes = txtDependientes;
	}

	public String getTxtEmail() {
		return txtEmail;
	}

	public void setTxtEmail(String txtEmail) {
		this.txtEmail = txtEmail;
	}

	public String getTxtFecha() {
		return txtFecha;
	}

	public void setTxtFecha(String txtFecha) {
		this.txtFecha = txtFecha;
	}

	public String getTxtFecha2() {
		return txtFecha2;
	}

	public void setTxtFecha2(String txtFecha2) {
		this.txtFecha2 = txtFecha2;
	}

	public String getTxtFechaNacimiento() {
		return txtFechaNacimiento;
	}

	public void setTxtFechaNacimiento(String txtFechaNacimiento) {
		this.txtFechaNacimiento = txtFechaNacimiento;
	}

	public String getTxtLada1() {
		return txtLada1;
	}

	public void setTxtLada1(String txtLada1) {
		this.txtLada1 = txtLada1;
	}

	public String getTxtLada2() {
		return txtLada2;
	}

	public void setTxtLada2(String txtLada2) {
		this.txtLada2 = txtLada2;
	}

	public String getTxtLadaFax() {
		return txtLadaFax;
	}

	public void setTxtLadaFax(String txtLadaFax) {
		this.txtLadaFax = txtLadaFax;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}

	public String getTxtNoExt() {
		return txtNoExt;
	}

	public void setTxtNoExt(String txtNoExt) {
		this.txtNoExt = txtNoExt;
	}

	public String getTxtNoExtAnt() {
		return txtNoExtAnt;
	}

	public void setTxtNoExtAnt(String txtNoExtAnt) {
		this.txtNoExtAnt = txtNoExtAnt;
	}

	public String getTxtNoInt() {
		return txtNoInt;
	}

	public void setTxtNoInt(String txtNoInt) {
		this.txtNoInt = txtNoInt;
	}

	public String getTxtNoIntAnt() {
		return txtNoIntAnt;
	}

	public void setTxtNoIntAnt(String txtNoIntAnt) {
		this.txtNoIntAnt = txtNoIntAnt;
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

	public String getTxtTelefono1() {
		return txtTelefono1;
	}

	public void setTxtTelefono1(String txtTelefono1) {
		this.txtTelefono1 = txtTelefono1;
	}

	public String getTxtTelefono2() {
		return txtTelefono2;
	}

	public void setTxtTelefono2(String txtTelefono2) {
		this.txtTelefono2 = txtTelefono2;
	}

	public String getTxtTelefonoFax() {
		return txtTelefonoFax;
	}

	public void setTxtTelefonoFax(String txtTelefonoFax) {
		this.txtTelefonoFax = txtTelefonoFax;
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

	public String getIdDireccion() {
		return idDireccion;
	}

	public void setIdDireccion(String idDireccion) {
		this.idDireccion = idDireccion;
	}

	public String getIdDireccionAnterior() {
		return idDireccionAnterior;
	}

	public void setIdDireccionAnterior(String idDireccionAnterior) {
		this.idDireccionAnterior = idDireccionAnterior;
	}

	public String getCboColoniaAnt() {
		return cboColoniaAnt;
	}

	public void setCboColoniaAnt(String cboColoniaAnt) {
		this.cboColoniaAnt = cboColoniaAnt;
	}

		
}
