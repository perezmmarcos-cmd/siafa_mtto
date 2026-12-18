package finanmadrid.forms.apertura.pfisicas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.beans.apertura.Nivelable;
import finanmadrid.beans.apertura.pfisicas.datosGenerales.ProspectoFisicoBean;
import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.pojo.Fisicas;

@SuppressWarnings("unchecked")
public class DatosGeneralesTitularForm extends AperturaBaseForm implements ValueObject, Nivelable {
	private static final long serialVersionUID = 1L;

	private String hdDatosNvl = null;
	private String idPersonaAval = null;
	private String idRol = null;

	//FISICA
	private String txtPaterno = null;
	private String txtNombre = null;
	private String txtMaterno = null;
	private String txtFechaNacimiento = null;
	private String txtCliRfc = null;
	
	//PROSPECTO OPERACION
	private String txtCurp = null;
	private String txtEmail = null;
	private String txtDependientes = null;
	private String txtAniosResidencia = null;
	private String txtFecha = null;
	private String txtFecha2 = null;
	private String txtCargoPublico = null;
	private String txtEntrada;
	
	//DOMICILIOS
	private String cboCalle = null;
	private String txtCalle = null;
	private String txtNoExt = null;
	private String txtNoInt = null;
	private String cboColonia = null;
	private String txtCP = null;
	private String cboEstado = null;
	private String cboCiudad = null;
	

	private String txtCalleAnt = null;
	private String txtNoExtAnt = null;
	private String txtNoIntAnt = null;
	private String txtCPAnt = null;
	
	//TELEFONOS
	private String txtLada1 = null;
	private String txtTelefono1 = null;
	private String txtLada2 = null;
	private String txtTelefono2 = null;
	private String txtLadaFax = null;
	private String txtTelefonoFax = null;
	
	//NIVELES
	private String txtDatos = null;

	//Valores ocultos
	private String hiddenUpdateFisicas;

	//Valores de cbo
	private String cboVcargoPublico = null;
	private String cboLugNacimiento = null;
	private String cboSexo = null;
	private String cboEdoCivil = null;
	private String cboNacionalidad = null;
	
	private String cboTipoTel2 = null;
	private String cboEstudios = null;
	private String cboTipoCasa = null;
	private String cboCalleAnt = null;
	private String cboEstadoAnt = null;
	private String cboCiudadAnt = null;
	private String cboColoniaAnt = null;
	private String cboNivel1 = null;
	private String cboNivel2 = null;
	private String cboNivel3 = null;
	private String cboNivel4 = null;
	private String cboNivel5 = null;
	private String cboParentesco = null;

	//Combos
	private List lstNivel1 = new ArrayList();
	private List lstNivel2 = new ArrayList();
	private List lstNivel3 = new ArrayList();
	private List lstNivel4 = new ArrayList();
	private List lstNivel5 = new ArrayList();
	
	private List listEdo = null;
	private List listCd = null;
	private List listCol = null;
	private List listEdoOld = null;
	private List listCdOld = null;
	private List listColOld = null;
	private List listEdoNac = null;
	private List listNacio = null;
	private List listEdoCiv = null;
	private List listSitViven = null;
	private List listaStudy = null;
	private List listaCalles = null;
	private List listaTeles = null;
	private List listaParentescos = new ArrayList();

	//Objetos Persistentes
	private Fisicas fisica;
	private ProspectoFisicoBean prospectoFisicoBean;
	private Map<TipoDomicilio, DomicilioBean> domiciliosMap;
	private Map<TipoTelefono, TelefonoBean> telefonosMap;
	
	private String rfcHiden = null;

	public String getRfcHiden() {
		return rfcHiden;
	}

	public void setRfcHiden(String rfcHiden) {
		this.rfcHiden = rfcHiden;
	}

	/**
	 * Inicializan SOLO los valores de la persona fisica y sus accesorios
	 */
	public void resetValues() {
		//Valores de cajas de texto
		txtPaterno = null;
		txtNombre = null;
		txtMaterno = null;
		txtFechaNacimiento = null;
		txtCliRfc = null;
		txtCurp = null;
		txtDatos = null;
		txtCalle = null;
		txtNoExt = null;
		txtNoInt = null;
		txtCP = null;
		txtLada1 = null;
		txtTelefono1 = null;
		txtLada2 = null;
		txtTelefono2 = null;
		txtLadaFax = null;
		txtTelefonoFax = null;
		txtEmail = null;
		txtDependientes = null;
		txtAniosResidencia = null;
		txtCalleAnt = null;
		txtNoExtAnt = null;
		txtNoIntAnt = null;
		txtCPAnt = null;
		txtFecha = null;
		txtFecha2 = null;
		txtCargoPublico = null;
		txtEntrada = null;
		//Valores ocultos
		hiddenUpdateFisicas = null;
		//Valores de cbo
		cboVcargoPublico = null;
		cboLugNacimiento = null;
		cboSexo = null;
		cboEdoCivil = null;
		cboNacionalidad = null;
		cboCalle = null;
		cboEstado = null;
		cboCiudad = null;
		cboColonia = null;
		cboTipoTel2 = null;
		cboEstudios = null;
		cboTipoCasa = null;
		cboCalleAnt = null;
		cboEstadoAnt = null;
		cboCiudadAnt = null;
		cboColoniaAnt = null;
		cboNivel1 = null;
		cboNivel2 = null;
		cboNivel3 = null;
		cboNivel4 = null;
		cboNivel5 = null;
		cboParentesco = null;
		
		lstNivel1 = new ArrayList();
		lstNivel2 = new ArrayList();
		lstNivel3 = new ArrayList();
		lstNivel4 = new ArrayList();
		lstNivel5 = new ArrayList();
		listEdo = null;
		listCd = null;
		listCol = null;
		listEdoOld = null;
		listCdOld = null;
		listColOld = null;
		listEdoNac = null;
		listNacio = null;
		listEdoCiv = null;
		listSitViven = null;
		listaStudy = null;
		listaCalles = null;
		listaTeles = null;
		listaParentescos = new ArrayList();
	}

	/**
	 * Inicializa con valor null todos los objetos persistentes
	 * 
	 */
	public void resetPersistentObjects(){
		prospectoFisicoBean = null;
		domiciliosMap = null;
		telefonosMap = null;
	}
	
	/**
	 * Inicializa con valor null todos los objetos de la forma
	 */
	public void resetAll() {
		resetValues();
		resetPersistentObjects();	
	}

	/**
	 * Reemplaza la instancia de este opjeto en la sesion
	 * 
	 * @param session
	 */
	public static DatosGeneralesTitularForm cleanUpSession(String atributo, HttpSession session) {
		session.setAttribute(atributo, new DatosGeneralesTitularForm());
		return (DatosGeneralesTitularForm) session.getAttribute(atributo);
	}

	/**
	 * (non-Javadoc)
	 * @see org.apache.struts.validator.ValidatorForm#validate(org.apache.struts.action.ActionMapping, javax.servlet.http.HttpServletRequest)
	 */
	public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);

		return errores;
	}

	/*
	 * Gettes and Setters 
	 * 
	 * Nota: los objetos que en su metodo get crea una sintancia de sí, son utilizados en DatosGeneralesAction para generar un nuevo registro en BD los demas objetos solo son actualizados
	 */

	public static long getSerialVersionUID() {
		return serialVersionUID;
	}

	public List getListaParentescos() {
		return listaParentescos;
	}

	public void setListaParentescos(List listaParentescos) {
		this.listaParentescos = listaParentescos;
	}

	public List getListaStudy() {
		return listaStudy;
	}

	public void setListaStudy(List listaStudy) {
		this.listaStudy = listaStudy;
	}

	/**
	 * @return the cboColoniaAnt
	 */
	public String getCboColoniaAnt() {
		return cboColoniaAnt;
	}

	/**
	 * @param cboColoniaAnt the cboColoniaAnt to set
	 */
	public void setCboColoniaAnt(String cboColoniaAnt) {
		this.cboColoniaAnt = cboColoniaAnt;
	}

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

	public List getListCd() {
		if (listCd == null) {
			listCd = new ArrayList();
		}
		return listCd;
	}

	public void setListCd(List listCd) {
		this.listCd = listCd;
	}

	public List getListCdOld() {
		if (listCdOld == null) {
			listCdOld = new ArrayList();
		}
		return listCdOld;
	}

	public void setListCdOld(List listCdOld) {
		this.listCdOld = listCdOld;
	}

	public List getListCol() {
		if (listCol == null) {
			listCol = new ArrayList();
		}
		return listCol;
	}

	public void setListCol(List listCol) {
		this.listCol = listCol;
	}

	public List getListColOld() {
		if (listColOld == null) {
			listColOld = new ArrayList();
		}
		return listColOld;
	}

	public void setListColOld(List listColOld) {
		this.listColOld = listColOld;
	}

	public List getListEdo() {
		if (listEdo == null) {
			listEdo = new ArrayList();
		}
		return listEdo;
	}

	public void setListEdo(List listEdo) {
		this.listEdo = listEdo;
	}

	public List getListEdoOld() {
		if (listEdoOld == null) {
			listEdoOld = new ArrayList();
		}
		return listEdoOld;
	}

	public void setListEdoOld(List listEdoOld) {
		this.listEdoOld = listEdoOld;
	}

	public List getListEdoNac() {
		if (listEdoNac == null) {
			listEdoNac = new ArrayList();
		}
		return listEdoNac;
	}

	public void setListEdoNac(List listEdoNac) {
		this.listEdoNac = listEdoNac;
	}

	public List getListNacio() {
		if (listNacio == null) {
			listNacio = new ArrayList();
		}
		return listNacio;
	}

	public void setListNacio(List listNacio) {
		this.listNacio = listNacio;
	}

	public List getListEdoCiv() {
		if (listEdoCiv == null) {
			listEdoCiv = new ArrayList();
		}
		return listEdoCiv;
	}

	public void setListEdoCiv(List listEdoCiv) {
		this.listEdoCiv = listEdoCiv;
	}

	public List getListSitViven() {
		if (listSitViven == null) {
			listSitViven = new ArrayList();
		}
		return listSitViven;
	}

	public void setListSitViven(List listSitViven) {
		this.listSitViven = listSitViven;
	}

	public String getIdRol() {
		return idRol;
	}

	public void setIdRol(String idRol) {
		this.idRol = idRol;
	}

	public List getListaCalles() {
		return listaCalles;
	}

	public void setListaCalles(List listaCalles) {
		this.listaCalles = listaCalles;
	}

	public List getListaTeles() {
		return listaTeles;
	}

	public void setListaTeles(List listaTeles) {
		this.listaTeles = listaTeles;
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

	public List getLstNivel1() {
		return lstNivel1;
	}

	public void setLstNivel1(List lstNivel1) {
		this.lstNivel1 = lstNivel1;
	}

	public List getLstNivel2() {
		return lstNivel2;
	}

	public void setLstNivel2(List lstNivel2) {
		this.lstNivel2 = lstNivel2;
	}

	public List getLstNivel3() {
		return lstNivel3;
	}

	public void setLstNivel3(List lstNivel3) {
		this.lstNivel3 = lstNivel3;
	}

	public List getLstNivel4() {
		return lstNivel4;
	}

	public void setLstNivel4(List lstNivel4) {
		this.lstNivel4 = lstNivel4;
	}

	public List getLstNivel5() {
		return lstNivel5;
	}

	public void setLstNivel5(List lstNivel5) {
		this.lstNivel5 = lstNivel5;
	}

	public String getTxtDatos() {
		return txtDatos;
	}

	public void setTxtDatos(String txtDatos) {
		this.txtDatos = txtDatos;
	}

	public String getHdDatosNvl() {
		return hdDatosNvl;
	}

	public void setHdDatosNvl(String hdDatosNvl) {
		this.hdDatosNvl = hdDatosNvl;
	}

	public String getTxtCargoPublico() {
		return txtCargoPublico;
	}

	public void setTxtCargoPublico(String txtCargoPublico) {
		this.txtCargoPublico = txtCargoPublico;
	}

	public String getTxtEntrada() {
		return txtEntrada;
	}

	public void setTxtEntrada(String txtEntrada) {
		this.txtEntrada = txtEntrada;
	}

	public String getCboVcargoPublico() {
		return cboVcargoPublico;
	}

	public void setCboVcargoPublico(String cboVcargoPublico) {
		this.cboVcargoPublico = cboVcargoPublico;
	}

	public String getCboParentesco() {
		return cboParentesco;
	}

	public void setCboParentesco(String cveParentesco) {
		this.cboParentesco = cveParentesco;
	}

	public String getIdPersonaAval() {
		return idPersonaAval;
	}

	public void setIdPersonaAval(String idPersonaAval) {
		this.idPersonaAval = idPersonaAval;
	}

	public String getHiddenUpdateFisicas() {
		return hiddenUpdateFisicas;
	}

	public void setHiddenUpdateFisicas(String hiddenUpdateFisicas) {
		this.hiddenUpdateFisicas = hiddenUpdateFisicas;
	}

	public Map<TipoTelefono, TelefonoBean> getTelefonosMap() {
		if (telefonosMap == null) {
			telefonosMap = new HashMap<TipoTelefono, TelefonoBean>();
		}
		return telefonosMap;
	}

	public void setTelefonosMap(Map<TipoTelefono, TelefonoBean> telefonosMap) {
		this.telefonosMap = telefonosMap;
	}

	public Map<TipoDomicilio, DomicilioBean> getDomiciliosMap() {
		if (domiciliosMap == null) {
			domiciliosMap = new HashMap<TipoDomicilio, DomicilioBean>();
		}
		return domiciliosMap;
	}

	public void setDomiciliosMap(Map<TipoDomicilio, DomicilioBean> domiciliosMap) {
		this.domiciliosMap = domiciliosMap;
	}

	public Fisicas getFisica() {
		if (fisica == null){
			fisica = new Fisicas();
		}
		return fisica;
	}

	public void setFisica(Fisicas fisica) {
		this.fisica = fisica;
	}

	public ProspectoFisicoBean getProspectoFisicoBean() {
		if (prospectoFisicoBean == null){
			prospectoFisicoBean = new ProspectoFisicoBean();
		}
		return prospectoFisicoBean;
	}

	public void setProspectoFisicoBean(ProspectoFisicoBean prospectoFisicoBean) {
		this.prospectoFisicoBean = prospectoFisicoBean;
	}

	
}
