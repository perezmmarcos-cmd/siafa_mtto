package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.apertura.Nivelable;
import finanmadrid.beans.catalogos.CatUsuarioBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;

public class CatUsuarioForm extends BaseForm implements ValueObject, Nivelable {
	
	private static final long serialVersionUID = 1L;
	private CatUsuarioBean bean;
    private FmatfTBitacoraLogeo beanBitacora;
    private String hdDatosNvl = null;
	private String idDatosPerNivel;
	private String idUsuario;
	private String txtNombreUsuario;
	private String txtStatusUsuario;
	private String cboStatusUsuario;
	private String txtFechaaltaUsuario;

	// cat_canal
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private String radCabecera = "N";
	private String cboCanal;
	private String cboPerfil;
	private String cboGrupo;
	private String txtEmail;
	private String txtRfc;
	
	private String txtLada1;
	private String txtTel1;
	private String txtLada2;
	private String txtTel2;
	private String muestraDatos;
	private String txtPassword;
	private String txtConfirmacionPassword;
	private boolean cambioPassw;
	
	//domicilio
	private String cboCalle;
	private String txtNoExt;
	private String txtNoInt;
	private String txtCalle;
	private String txtCp;
	private String cboEstado;
	private String cboCiudad;
	private String cboColonia;
	
	//estructutra organizacional
	private String cboPais;
	private String cboCompania;
	private String cboDependencia;
	private String txtDatos = null;
	private String cboNivel1 = null;
	private String cboNivel2 = null;
	private String cboNivel3 = null;
	private String cboNivel4 = null;
	private String cboNivel5 = null;
	private String radVisible = "S";
	private String radTipo = "N";
	
	private String cboTipoTel1;
	private String cboTipoTel2;
	

	private String cboTarifa;
	private String cboTarifa2;
	private String hidLstTarifas;
	
	// listas para los combos
	private List<NombreValor> lstStatusUsuario = new ArrayList<NombreValor>();
	private List<NombreValor> lstCanales = new ArrayList<NombreValor>();
	private List<NombreValor> lstPerfil = new ArrayList<NombreValor>();
	private List<NombreValor> lstGrupo = new ArrayList<NombreValor>();
	private List<NombreValor> lstCalle = new ArrayList<NombreValor>();
	private List<NombreValor> listEdo = new ArrayList<NombreValor>();
	private List<NombreValor> listCd = new ArrayList<NombreValor>();
	private List<NombreValor> listCol = new ArrayList<NombreValor>();
	private List<NombreValor> lstPais = new ArrayList<NombreValor>();
	private List<NombreValor> lstCompania = new ArrayList<NombreValor>();
	private List<NombreValor> lstDependencia = new ArrayList<NombreValor>();
	private List<NombreValor> lstTarifa = new ArrayList<NombreValor>();
	private List<NombreValor> lstTarifa2 = new ArrayList<NombreValor>();
	private List<NombreValor> lstTipoTel1 = new ArrayList<NombreValor>();
	private List<NombreValor> lstTipoTel2 = new ArrayList<NombreValor>();
	private List<NombreValor> lstDatosUsuarior = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel1 = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel2 = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel3 = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel4 = new ArrayList<NombreValor>();
	private List<NombreValor> lstNivel5 = new ArrayList<NombreValor>();
	private List<NombreValor> tipoSesionList = new ArrayList<NombreValor>();;
	
	private String hdmodif;
	private String msg;
	private Long   comboTipoSesion;
	
	private String usuarioCambioStatus;
	private String fechaCambioStatus;
	
	public Long getComboTipoSesion() {
		return comboTipoSesion;
	}
	public void setComboTipoSesion(Long comboTipoSesion) {
		this.comboTipoSesion = comboTipoSesion;
	}
	public FmatfTBitacoraLogeo getBeanBitacora() {
		if(beanBitacora == null){
			beanBitacora = new FmatfTBitacoraLogeo(); 
		}
		return beanBitacora;
	}
	public void setBeanBitacora(FmatfTBitacoraLogeo beanBitacora) {
		this.beanBitacora = beanBitacora;
	}
	public String getCboTipoTel1() {
		return cboTipoTel1;
	}
	public void setCboTipoTel1(String cboTipoTel1) {
		this.cboTipoTel1 = cboTipoTel1;
	}
	public List<NombreValor> getLstTipoTel1() {
		return lstTipoTel1;
	}
	public void setLstTipoTel1(List<NombreValor> lstTipoTel1) {
		this.lstTipoTel1 = lstTipoTel1;
	}
	public String getHdmodif() {
		return hdmodif;
	}
	public void setHdmodif(String hdmodif) {
		this.hdmodif = hdmodif;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getTxtNombreUsuario() {
		return txtNombreUsuario;
	}
	public void setTxtNombreUsuario(String txtNombreUsuario) {
		this.txtNombreUsuario = txtNombreUsuario;
	}
	public String getTxtStatusUsuario() {
		return txtStatusUsuario;
	}
	public void setTxtStatusUsuario(String txtStatusUsuario) {
		this.txtStatusUsuario = txtStatusUsuario;
	}
	public String getTxtFechaaltaUsuario() {
		return txtFechaaltaUsuario;
	}
	public void setTxtFechaaltaUsuario(String txtFechaaltaUsuario) {
		this.txtFechaaltaUsuario = txtFechaaltaUsuario;
	}
	public String getCboCanal() {
		return cboCanal;
	}
	public void setCboCanal(String cboCanal) {
		this.cboCanal = cboCanal;
	}
	public String getCboGrupo() {
		return cboGrupo;
	}
	public void setCboGrupo(String cboGrupo) {
		this.cboGrupo = cboGrupo;
	}
	public String getTxtEmail() {
		return txtEmail;
	}
	public void setTxtEmail(String txtEmail) {
		this.txtEmail = txtEmail;
	}
	public String getTxtRfc() {
		return txtRfc;
	}
	public void setTxtRfc(String txtRfc) {
		this.txtRfc = txtRfc;
	}
	public String getTxtLada1() {
		return txtLada1;
	}
	public void setTxtLada1(String txtLada1) {
		this.txtLada1 = txtLada1;
	}
	public String getTxtTel1() {
		return txtTel1;
	}
	public void setTxtTel1(String txtTel1) {
		this.txtTel1 = txtTel1;
	}
	public String getTxtLada2() {
		return txtLada2;
	}
	public void setTxtLada2(String txtLada2) {
		this.txtLada2 = txtLada2;
	}
	public String getTxtTel2() {
		return txtTel2;
	}
	public void setTxtTel2(String txtTel2) {
		this.txtTel2 = txtTel2;
	}
	public String getCboCalle() {
		return cboCalle;
	}
	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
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
	public String getTxtCalle() {
		return txtCalle;
	}
	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}
	public String getTxtCp() {
		return txtCp;
	}
	public void setTxtCp(String txtCp) {
		this.txtCp = txtCp;
	}
	public String getCboEstado() {
		return cboEstado;
	}
	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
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
	public String getCboPais() {
		return cboPais;
	}
	public void setCboPais(String cboPais) {
		this.cboPais = cboPais;
	}
	public String getCboCompania() {
		return cboCompania;
	}
	public void setCboCompania(String cboCompania) {
		this.cboCompania = cboCompania;
	}
	public String getCboTarifa() {
		return cboTarifa;
	}
	public void setCboTarifa(String cboTarifa) {
		this.cboTarifa = cboTarifa;
	}
	public String getRadCabecera() {
		return radCabecera;
	}
	public void setRadCabecera(String radCabecera) {
		this.radCabecera = radCabecera;
	}
	public String getCboTarifa2() {
		return cboTarifa2;
	}
	public void setCboTarifa2(String cboTarifa2) {
		this.cboTarifa2 = cboTarifa2;
	}	
	public String getCboPerfil() {
		return cboPerfil;
	}
	public void setCboPerfil(String cboPerfil) {
		this.cboPerfil = cboPerfil;
	}
	public List<NombreValor> getLstPerfil() {
		return lstPerfil;
	}
	public void setLstPerfil(List<NombreValor> lstPerfil) {
		this.lstPerfil = lstPerfil;
	}
	public List<NombreValor> getLstGrupo() {
		return lstGrupo;
	}
	public void setLstGrupo(List<NombreValor> lstGrupo) {
		this.lstGrupo = lstGrupo;
	}
	public List<NombreValor> getLstCalle() {
		return lstCalle;
	}
	public void setLstCalle(List<NombreValor> lstCalle) {
		this.lstCalle = lstCalle;
	}	
	public List<NombreValor> getListEdo() {
		return listEdo;
	}
	public void setListEdo(List<NombreValor> listEdo) {
		this.listEdo = listEdo;
	}
	public List<NombreValor> getListCd() {
		return listCd;
	}
	public void setListCd(List<NombreValor> listCd) {
		this.listCd = listCd;
	}
	public List<NombreValor> getListCol() {
		return listCol;
	}
	public void setListCol(List<NombreValor> listCol) {
		this.listCol = listCol;
	}
	public List<NombreValor> getLstPais() {
		return lstPais;
	}
	public void setLstPais(List<NombreValor> lstPais) {
		this.lstPais = lstPais;
	}
	public List<NombreValor> getLstCompania() {
		return lstCompania;
	}
	public void setLstCompania(List<NombreValor> lstCompania) {
		this.lstCompania = lstCompania;
	}
	public List<NombreValor> getLstTarifa() {
		return lstTarifa;
	}
	public void setLstTarifa(List<NombreValor> lstTarifa) {
		this.lstTarifa = lstTarifa;
	}
	public List<NombreValor> getLstTarifa2() {
		return lstTarifa2;
	}
	public void setLstTarifa2(List<NombreValor> lstTarifa2) {
		this.lstTarifa2 = lstTarifa2;
	}
	public List<NombreValor> getLstCanales() {
		return lstCanales;
	}
	public void setLstCanales(List<NombreValor> lstCanales) {
		this.lstCanales = lstCanales;
	}
	public String getCboTipoTel2() {
		return cboTipoTel2;
	}
	public void setCboTipoTel2(String cboTipoTel2) {
		this.cboTipoTel2 = cboTipoTel2;
	}
	public List<NombreValor> getLstTipoTel2() {
		return lstTipoTel2;
	}
	public void setLstTipoTel2(List<NombreValor> lstTipoTel2) {
		this.lstTipoTel2 = lstTipoTel2;
	}
	public String getCboStatusUsuario() {
		return cboStatusUsuario;
	}
	public void setCboStatusUsuario(String cboStatusUsuario) {
		this.cboStatusUsuario = cboStatusUsuario;
	}
	public List<NombreValor> getLstStatusUsuario() {
		return lstStatusUsuario;
	}
	public void setLstStatusUsuario(List<NombreValor> lstStatusUsuario) {
		this.lstStatusUsuario = lstStatusUsuario;
	}
//	public List<NombreValor> getLstPaisUsuario() {
//		return lstPaisUsuario;
//	}
//	public void setLstPaisUsuario(List<NombreValor> lstPaisUsuario) {
//		this.lstPaisUsuario = lstPaisUsuario;
//	}
	public List<NombreValor> getLstDatosUsuarior() {
		return lstDatosUsuarior;
	}
	public void setLstDatosUsuarior(List<NombreValor> lstDatosUsuarior) {
		this.lstDatosUsuarior = lstDatosUsuarior;
	}
	public String getMuestraDatos() {
		return muestraDatos;
	}
	public void setMuestraDatos(String muestraDatos) {
		this.muestraDatos = muestraDatos;
	}
	public String getTxtPassword() {
		return txtPassword;
	}
	public void setTxtPassword(String txtPassword) {
		this.txtPassword = txtPassword;
	}
	public String getTxtConfirmacionPassword() {
		return txtConfirmacionPassword;
	}
	public void setTxtConfirmacionPassword(String txtConfirmacionPassword) {
		this.txtConfirmacionPassword = txtConfirmacionPassword;
	}
	
	public String getCboNivel1() {
		return cboNivel1;
	}

	public void setCboNivel1(String cboNivel1) {
		this.cboNivel1 = cboNivel1;
	}

	public String getCboNivel2() {
		return cboNivel2;
	}

	public void setCboNivel2(String cboNivel2) {
		this.cboNivel2 = cboNivel2;
	}

	public String getCboNivel3() {
		return cboNivel3;
	}

	public void setCboNivel3(String cboNivel3) {
		this.cboNivel3 = cboNivel3;
	}

	public String getCboNivel4() {
		return cboNivel4;
	}

	public void setCboNivel4(String cboNivel4) {
		this.cboNivel4 = cboNivel4;
	}

	public String getCboNivel5() {
		return cboNivel5;
	}

	public void setCboNivel5(String cboNivel5) {
		this.cboNivel5 = cboNivel5;
	}
	public String getHdDatosNvl() {
		return hdDatosNvl;
	}
	public void setHdDatosNvl(String hdDatosNvl) {
		this.hdDatosNvl = hdDatosNvl;
	}
	public List<NombreValor> getLstNivel1() {
		return lstNivel1;
	}
	public void setLstNivel1(List<NombreValor> lstNivel1) {
		this.lstNivel1 = lstNivel1;
	}
	public List<NombreValor> getLstNivel2() {
		return lstNivel2;
	}
	public void setLstNivel2(List<NombreValor> lstNivel2) {
		this.lstNivel2 = lstNivel2;
	}
	public List<NombreValor> getLstNivel3() {
		return lstNivel3;
	}
	public void setLstNivel3(List<NombreValor> lstNivel3) {
		this.lstNivel3 = lstNivel3;
	}
	public List<NombreValor> getLstNivel4() {
		return lstNivel4;
	}
	public void setLstNivel4(List<NombreValor> lstNivel4) {
		this.lstNivel4 = lstNivel4;
	}
	public List<NombreValor> getLstNivel5() {
		return lstNivel5;
	}
	public void setLstNivel5(List<NombreValor> lstNivel5) {
		this.lstNivel5 = lstNivel5;
	}
	public String getTxtDatos() {
		return txtDatos;
	}
	public void setTxtDatos(String txtDatos) {
		this.txtDatos = txtDatos;
	}
/*	public String getTxtUsr() {
		return txtUsr;
	}
	public void setTxtUsr(String txtUsr) {
		this.txtUsr = txtUsr;
	}*/
	public String getIdDatosPerNivel() {
		return idDatosPerNivel;
	}
	public void setIdDatosPerNivel(String idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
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
	public String getRadVisible() {
		return radVisible;
	}
	public void setRadVisible(String radVisible) {
		this.radVisible = radVisible;
	}
	public String getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
	}
	public List<NombreValor> getLstDependencia() {
		return lstDependencia;
	}
	public void setLstDependencia(List<NombreValor> lstDependencia) {
		this.lstDependencia = lstDependencia;
	}
	public String getCboDependencia() {
		return cboDependencia;
	}
	public void setCboDependencia(String cboDependencia) {
		this.cboDependencia = cboDependencia;
	}
	public String getHidLstTarifas() {
		return hidLstTarifas;
	}
	public void setHidLstTarifas(String hidLstTarifas) {
		this.hidLstTarifas = hidLstTarifas;
	}
	public String getRadTipo() {
		return radTipo;
	}
	public void setRadTipo(String radTipo) {
		this.radTipo = radTipo;
	}
	public CatUsuarioBean getBean() {
		return bean;
	}
	public void setBean(CatUsuarioBean bean) {
		this.bean = bean;
	}
	public boolean isCambioPassw() {
		return cambioPassw;
	}
	public void setCambioPassw(boolean cambioPassw) {
		this.cambioPassw = cambioPassw;
	}
	public List<NombreValor> getTipoSesionList() {
		return tipoSesionList;
	}
	public void setTipoSesionList(List<NombreValor> tipoSesionList) {
		this.tipoSesionList = tipoSesionList;
	}
	public String getUsuarioCambioStatus() {
		return usuarioCambioStatus;
	}
	public void setUsuarioCambioStatus(String usuarioCambioStatus) {
		this.usuarioCambioStatus = usuarioCambioStatus;
	}
	public String getFechaCambioStatus() {
		return fechaCambioStatus;
	}
	public void setFechaCambioStatus(String fechaCambioStatus) {
		this.fechaCambioStatus = fechaCambioStatus;
	}
	
}
