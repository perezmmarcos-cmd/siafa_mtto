package finanmadrid.forms.apertura.pfisicas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.beans.apertura.pfisicas.datosGenerales.ProspectoFisicoBean;
import finanmadrid.beans.apertura.pfisicas.datosGenerales.RefPersonalAccesorioBean;
import finanmadrid.beans.apertura.pfisicas.infLaboral.EmpleoBean;
import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.beans.solicitud.fisica.FisicaBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

@SuppressWarnings("unchecked")
public class InfLaboralForm extends BaseForm implements ValueObject{
	private static final long serialVersionUID = 1L;
	private CatUsuarios usr;
	
	private String action;
	private String forward = "EXITO";
	private List   listaStudy;
	
	private List listActividadEmpresarial;
	
	private String cboActividadEmpresarial;
	private String isConsumoComercial;
	
	private String nombreJefeInmediato;
	private Long comboRegimenFiscal;
	private Long comboUsoCfdi;
	private List<NombreValor> listaRegimenFiscal;
	private List<NombreValor> listaUsoCfdi;

	
	public Long getComboRegimenFiscal() {
		return comboRegimenFiscal;
	}

	public void setComboRegimenFiscal(Long comboRegimenFiscal) {
		this.comboRegimenFiscal = comboRegimenFiscal;
	}

	public Long getComboUsoCfdi() {
		return comboUsoCfdi;
	}

	public void setComboUsoCfdi(Long comboUsoCfdi) {
		this.comboUsoCfdi = comboUsoCfdi;
	}

	public List<NombreValor> getListaRegimenFiscal() {
		return listaRegimenFiscal;
	}

	public void setListaRegimenFiscal(List<NombreValor> listaRegimenFiscal) {
		this.listaRegimenFiscal = listaRegimenFiscal;
	}

	public List<NombreValor> getListaUsoCfdi() {
		return listaUsoCfdi;
	}

	public void setListaUsoCfdi(List<NombreValor> listaUsoCfdi) {
		this.listaUsoCfdi = listaUsoCfdi;
	}

	private Long cboEmpleoInegi;
	private List<NombreValor> listaClienteEmpleado;

	
	private Long cboActividadCnbv;
	private List<NombreValor> listaActividadCnbv;

	private Long cboClienteEmpleado;
	private List<NombreValor> listaEmpleoInegi;
	private List<NombreValor> listaSectorEmpresa;
	private Long              cboSectorEmpresa; 

	//private String exento = "";
	
	private List  listaCalles;
	private List  listaCallesAnt;
	private List  listaContra;
	private List  listaActs;
	
	private List  listCd;
	private List  listEdo;
	private List  listCol;
	private List  listProfe;
	
	private List  listCdOld;
	private List  listEdoOld;
	private List  listColOld;
	
	private String cboProfesion;
	private String txtContratoActual;
	private String txtInicioLaboral;
	private String cboTipoContrato;
	private String txtPuesto;
	private String txtEmpresa;
	private String cboGiroEmpresa;
	private String txtActEmpresa;
	
	//DOMICILIOS
	private String cboCalle;
	private String txtCalle;
	private String txtNoExt;
	private String txtNoInt;
	private String cboColonia;
	private String txtCP;
	private String cboEstado;
	private String cboCiudad;
	
	//TELEFONOS
	private String txtLada1;
	private String txtTelefono1;
	private String txtExtension1;
	private String txtLada2;
	private String txtTelefono2;
	private String txtExtension2;
	
	
	private String txtEmail;
	private String txtWeb;
	private String txtAntigLaboral;
	private String txtAntigLaboralAnio;
	private String txtEmpresaEmpAnt;
	private String txtPuestoEmpAnt;
	private String txtIngresosEmpAnt;
	private String cboCalleEmpAnt;
	private String txtCalleEmpAnt;
	private String txtNoExtEmpAnt;
	private String txtNoIntEmpAnt;
	private String cboColoniaEmpAnt;
	private String txtCPEmpAnt;
	private String cboEstadoEmpAnt;
	private String cboCiudadEmpAnt;
	private String txtLadaEmpAnt;
	private String txtTelefonoEmpAnt;
	private String txtExtensionEmpAnt;
	private String txtAntigLaboralEmpAnt;
	private String op;
	private String idProsOper;
	private String idPersona;
	private String idPersonaTitular;
	private String idRol;
	private String msg;
	
	private String txtAntigDomicilioAnio;
	private String txtAntigDomicilioMeses;
	
	
	private String cboCalleDomiFiscal;
	private String cboEstadoDomiFiscal;
	private String cboCiudadDomiFiscal;
	private String txtCalleDomiFiscal;
	private String txtNoExtDomiFiscal;
	private String txtNoIntDomiFiscal;
	private String cboColoniaDomiFiscal;
	private String txtCPDomiFiscal;
	
	private List  listaCallesFiscal;
	private List  listCdFiscal;
	private List  listColFiscal;
	private List  listEdoFiscal;

	
	private String particularActual;
	private String mensajeAutoSeteoDomicilios;
	
	
	//OBJETOS PERSISTENTES
	private FisicaBean fisicaBean;
	private ProspectoFisicoBean prospectoFisicoBean;
	private Map<Integer,Map<TipoDomicilio, DomicilioBean>> domiciliosMap;
	private Map<Integer,Map<TipoTelefono, TelefonoBean>> telefonosMap;
	private Map<Integer,EmpleoBean> empleosMap;
	
	private String pintaSeccionDomicilioFiscal;
	
	public String getPintaSeccionDomicilioFiscal() {
		return pintaSeccionDomicilioFiscal;
	}

	public void setPintaSeccionDomicilioFiscal(String pintaSeccionDomicilioFiscal) {
		this.pintaSeccionDomicilioFiscal = pintaSeccionDomicilioFiscal;
	}

	/**
	 * Inicializa con valor null todos los objetos persistentes
	 * 
	 */
	public void resetPersistentObjects(){
		fisicaBean = null;
		prospectoFisicoBean = null;
		domiciliosMap = null;
		telefonosMap = null;
	}
	
	/**
	 * Inicializa con valor null todos los atrubutos de la forma expto los objetos persistentes y id's de contexto (idProsOper,IdPersona...)
	 * 
	 */
	public void resetValores(){
		listaStudy = null;
		listaCalles = null;
		listaCallesAnt = null;
		listaContra = null;
		listaActs = null;
		listCd = null;
		listEdo = null;
		listCol = null;
		listProfe = null;
		listCdOld = null;
		listEdoOld = null;
		listColOld = null;
		
		cboProfesion = null;
		cboTipoContrato = null;
		cboEstado = null;
		cboCiudad = null;
		cboGiroEmpresa = null;
		cboCalle = null;
		cboCalleEmpAnt = null;
		cboEstadoEmpAnt = null;
		cboCiudadEmpAnt = null;
		
		txtContratoActual = null;
		txtInicioLaboral = null;
		txtPuesto = null;
		txtEmpresa = null;
		txtActEmpresa = null;
		txtCalle = null;
		txtNoExt = null;
		txtNoInt = null;
		cboColonia = null;
		txtCP = null;
		txtLada1 = null;
		txtTelefono1 = null;
		txtExtension1 = null;
		txtLada2 = null;
		txtTelefono2 = null;
		txtExtension2 = null;
		txtEmail = null;
		txtWeb = null;
		txtAntigLaboral = null;
		txtEmpresaEmpAnt = null;
		txtPuestoEmpAnt = null;
		txtIngresosEmpAnt = null;
		txtCalleEmpAnt = null;
		txtNoExtEmpAnt = null;
		txtNoIntEmpAnt = null;
		cboColoniaEmpAnt = null;
		txtCPEmpAnt = null;
		txtLadaEmpAnt = null;
		txtTelefonoEmpAnt = null;
		txtExtensionEmpAnt = null;
		txtAntigLaboralEmpAnt = null;
		
	}
	
	//GETTERS Y SETTERS

	
	
	public Map<Integer, EmpleoBean> getEmpleosMap() {
		if (empleosMap == null) {
			empleosMap = new HashMap<Integer, EmpleoBean>();
		}
		return empleosMap;
	}

	public Long getCboClienteEmpleado() {
		return cboClienteEmpleado;
	}

	public void setCboClienteEmpleado(Long cboClienteEmpleado) {
		this.cboClienteEmpleado = cboClienteEmpleado;
	}

	public List<NombreValor> getListaClienteEmpleado() {
		return listaClienteEmpleado;
	}

	public void setListaClienteEmpleado(List<NombreValor> listaClienteEmpleado) {
		this.listaClienteEmpleado = listaClienteEmpleado;
	}

	public void setEmpleosMap(Map<Integer, EmpleoBean> empleosMap) {
		this.empleosMap = empleosMap;
	}
	
	public Map<Integer, Map<TipoDomicilio, DomicilioBean>> getDomiciliosMap() {
		if (domiciliosMap == null){
			domiciliosMap =  new HashMap<Integer, Map<TipoDomicilio,DomicilioBean>>();
		}
		return domiciliosMap;
	}

	public void setDomiciliosMap(Map<Integer, Map<TipoDomicilio, DomicilioBean>> domiciliosMap) {
		if (domiciliosMap == null){
			domiciliosMap =  new HashMap<Integer, Map<TipoDomicilio,DomicilioBean>>();
		}
		this.domiciliosMap = domiciliosMap;
	}


	public Map<Integer, Map<TipoTelefono, TelefonoBean>> getTelefonosMap() {
		if (telefonosMap == null){
			telefonosMap =  new HashMap<Integer, Map<TipoTelefono,TelefonoBean>>();
		}
		return telefonosMap;
	}


	public void setTelefonosMap(Map<Integer, Map<TipoTelefono, TelefonoBean>> telefonosMap) {
		this.telefonosMap = telefonosMap;
	}


	public FisicaBean getFisicaBean() {
		if (fisicaBean == null) {
			fisicaBean = new FisicaBean();
			fisicaBean.setFisica(new Fisicas());
		}
		return fisicaBean;
	}

	public void setFisicaBean(FisicaBean fisicaBean) {
		this.fisicaBean = fisicaBean;
	}

	public ProspectoFisicoBean getProspectoFisicoBean() {
		if (prospectoFisicoBean == null) {
			prospectoFisicoBean = new ProspectoFisicoBean();
			prospectoFisicoBean.setPFisica(new ProspectosFisicos());
			prospectoFisicoBean.setDoms(new ArrayList<DomicilioBean>());
			prospectoFisicoBean.setTels(new ArrayList<TelefonoBean>());
			prospectoFisicoBean.setReferenciaPersonalAccesorio(new RefPersonalAccesorioBean());
		}
		return prospectoFisicoBean;
	}

	public void setProspectoFisicoBean(ProspectoFisicoBean prospectoFisicoBean) {
		this.prospectoFisicoBean = prospectoFisicoBean;
	}


	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) 
	{
		ActionErrors errores = super.validate(mapping, request);
		return errores;
	}

	public String getCboCalle() {
		return cboCalle;
	}

	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}

	public String getCboCalleEmpAnt() {
		return cboCalleEmpAnt;
	}

	public void setCboCalleEmpAnt(String cboCalleEmpAnt) {
		this.cboCalleEmpAnt = cboCalleEmpAnt;
	}

	public String getCboCiudad() {
		return cboCiudad;
	}

	public void setCboCiudad(String cboCiudad) {
		this.cboCiudad = cboCiudad;
	}

	public String getCboCiudadEmpAnt() {
		return cboCiudadEmpAnt;
	}

	public void setCboCiudadEmpAnt(String cboCiudadEmpAnt) {
		this.cboCiudadEmpAnt = cboCiudadEmpAnt;
	}

	public String getCboEstado() {
		return cboEstado;
	}

	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}

	public String getCboEstadoEmpAnt() {
		return cboEstadoEmpAnt;
	}

	public void setCboEstadoEmpAnt(String cboEstadoEmpAnt) {
		this.cboEstadoEmpAnt = cboEstadoEmpAnt;
	}

	public String getCboGiroEmpresa() {
		return cboGiroEmpresa;
	}

	public void setCboGiroEmpresa(String cboGiroEmpresa) {
		this.cboGiroEmpresa = cboGiroEmpresa;
	}

	public String getCboProfesion() {
		return cboProfesion;
	}

	public void setCboProfesion(String cboProfesion) {
		this.cboProfesion = cboProfesion;
	}

	public String getCboTipoContrato() {
		return cboTipoContrato;
	}

	public void setCboTipoContrato(String cboTipoContrato) {
		this.cboTipoContrato = cboTipoContrato;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getTxtActEmpresa() {
		return txtActEmpresa;
	}

	public void setTxtActEmpresa(String txtActEmpresa) {
		this.txtActEmpresa = txtActEmpresa;
	}

	public String getTxtAntigLaboral() {
		return txtAntigLaboral;
	}

	public void setTxtAntigLaboral(String txtAntigLaboral) {
		this.txtAntigLaboral = txtAntigLaboral;
	}

	public String getTxtAntigLaboralEmpAnt() {
		return txtAntigLaboralEmpAnt;
	}

	public void setTxtAntigLaboralEmpAnt(String txtAntigLaboralEmpAnt) {
		this.txtAntigLaboralEmpAnt = txtAntigLaboralEmpAnt;
	}

	public String getTxtCalle() {
		return txtCalle;
	}

	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}

	public String getTxtCalleEmpAnt() {
		return txtCalleEmpAnt;
	}

	public void setTxtCalleEmpAnt(String txtCalleEmpAnt) {
		this.txtCalleEmpAnt = txtCalleEmpAnt;
	}

	public String getTxtCP() {
		return txtCP;
	}

	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
	}

	public String getTxtCPEmpAnt() {
		return txtCPEmpAnt;
	}

	public void setTxtCPEmpAnt(String txtCPEmpAnt) {
		this.txtCPEmpAnt = txtCPEmpAnt;
	}

	public String getTxtEmail() {
		return txtEmail;
	}

	public void setTxtEmail(String txtEmail) {
		this.txtEmail = txtEmail;
	}

	public String getTxtEmpresa() {
		return txtEmpresa;
	}

	public void setTxtEmpresa(String txtEmpresa) {
		this.txtEmpresa = txtEmpresa;
	}

	public String getTxtEmpresaEmpAnt() {
		return txtEmpresaEmpAnt;
	}

	public void setTxtEmpresaEmpAnt(String txtEmpresaEmpAnt) {
		this.txtEmpresaEmpAnt = txtEmpresaEmpAnt;
	}

	public String getTxtExtension1() {
		return txtExtension1;
	}

	public void setTxtExtension1(String txtExtension1) {
		this.txtExtension1 = txtExtension1;
	}

	public String getTxtExtension2() {
		return txtExtension2;
	}

	public void setTxtExtension2(String txtExtension2) {
		this.txtExtension2 = txtExtension2;
	}

	public String getTxtExtensionEmpAnt() {
		return txtExtensionEmpAnt;
	}

	public void setTxtExtensionEmpAnt(String txtExtensionEmpAnt) {
		this.txtExtensionEmpAnt = txtExtensionEmpAnt;
	}

	public String getTxtIngresosEmpAnt() {
		return txtIngresosEmpAnt;
	}

	public void setTxtIngresosEmpAnt(String txtIngresosEmpAnt) {
		this.txtIngresosEmpAnt = txtIngresosEmpAnt;
	}

	public String getTxtInicioLaboral() {
		return txtInicioLaboral;
	}

	public void setTxtInicioLaboral(String txtInicioLaboral) {
		this.txtInicioLaboral = txtInicioLaboral;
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

	public String getTxtLadaEmpAnt() {
		return txtLadaEmpAnt;
	}

	public void setTxtLadaEmpAnt(String txtLadaEmpAnt) {
		this.txtLadaEmpAnt = txtLadaEmpAnt;
	}

	public String getTxtNoExt() {
		return txtNoExt;
	}

	public void setTxtNoExt(String txtNoExt) {
		this.txtNoExt = txtNoExt;
	}

	public String getTxtNoExtEmpAnt() {
		return txtNoExtEmpAnt;
	}

	public void setTxtNoExtEmpAnt(String txtNoExtEmpAnt) {
		this.txtNoExtEmpAnt = txtNoExtEmpAnt;
	}

	public String getTxtNoInt() {
		return txtNoInt;
	}

	public void setTxtNoInt(String txtNoInt) {
		this.txtNoInt = txtNoInt;
	}

	public String getTxtNoIntEmpAnt() {
		return txtNoIntEmpAnt;
	}

	public void setTxtNoIntEmpAnt(String txtNoIntEmpAnt) {
		this.txtNoIntEmpAnt = txtNoIntEmpAnt;
	}

	public String getTxtPuesto() {
		return txtPuesto;
	}

	public void setTxtPuesto(String txtPuesto) {
		this.txtPuesto = txtPuesto;
	}

	public String getTxtPuestoEmpAnt() {
		return txtPuestoEmpAnt;
	}

	public void setTxtPuestoEmpAnt(String txtPuestoEmpAnt) {
		this.txtPuestoEmpAnt = txtPuestoEmpAnt;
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

	public String getTxtTelefonoEmpAnt() {
		return txtTelefonoEmpAnt;
	}

	public void setTxtTelefonoEmpAnt(String txtTelefonoEmpAnt) {
		this.txtTelefonoEmpAnt = txtTelefonoEmpAnt;
	}

	public String getTxtWeb() {
		return txtWeb;
	}

	public void setTxtWeb(String txtWeb) {
		this.txtWeb = txtWeb;
	}

	public String getTxtContratoActual() {
		return txtContratoActual;
	}

	public void setTxtContratoActual(String txtContratoActual) {
		this.txtContratoActual = txtContratoActual;
	}

	public List getListaActs() {
		return listaActs;
	}

	public void setListaActs(List listaActs) {
		this.listaActs = listaActs;
	}

	public List getListaCalles() {
		return listaCalles;
	}

	public void setListaCalles(List listaCalles) {
		this.listaCalles = listaCalles;
	}

	public List getListaCallesAnt() {
		return listaCallesAnt;
	}

	public void setListaCallesAnt(List listaCallesAnt) {
		this.listaCallesAnt = listaCallesAnt;
	}

	public List getListaContra() {
		return listaContra;
	}

	public void setListaContra(List listaContra) {
		this.listaContra = listaContra;
	}

	public List getListaStudy() {
		return listaStudy;
	}

	public void setListaStudy(List listaStudy) {
		this.listaStudy = listaStudy;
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

	public List getListCd() {
		if(listCd == null)
			listCd = new ArrayList();
		return listCd;
	}

	public void setListCd(List listCd) {
		this.listCd = listCd;
	}

	public List getListCol() {
		if(listCol == null)
			listCol = new ArrayList();
		return listCol;
	}

	public void setListCol(List listCol) {
		this.listCol = listCol;
	}

	public List getListEdo() {
		if(listEdo == null)
			listEdo = new ArrayList();
		return listEdo;
	}

	public void setListEdo(List listEdo) {
		this.listEdo = listEdo;
	}

	public List getListCdOld() {
		if(listCdOld == null)
			listCdOld = new ArrayList();
		return listCdOld;
	}

	public void setListCdOld(List listCdOld) {
		this.listCdOld = listCdOld;
	}

	public List getListColOld() {
		if(listColOld == null)
			listColOld = new ArrayList();
		return listColOld;
	}

	public void setListColOld(List listColOld) {
		this.listColOld = listColOld;
	}

	public List getListEdoOld() {
		if(listEdoOld == null)
			listEdoOld = new ArrayList();
		return listEdoOld;
	}

	public void setListEdoOld(List listEdoOld) {
		this.listEdoOld = listEdoOld;
	}

	public List getListProfe() {
		return listProfe;
	}

	public void setListProfe(List listProfe) {
		this.listProfe = listProfe;
	}

	public String getIdRol() {
		return idRol;
	}

	public void setIdRol(String idRol) {
		this.idRol = idRol;
	}


	public String getIdPersonaTitular() {
		return idPersonaTitular;
	}

	public void setIdPersonaTitular(String idPersonaTitular) {
		this.idPersonaTitular = idPersonaTitular;
	}

	public String getForward() {
		return forward;
	}

	public void setForward(String forward) {
		this.forward = forward;
	}

	public String getCboColonia() {
		return cboColonia;
	}

	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}

	public String getCboColoniaEmpAnt() {
		return cboColoniaEmpAnt;
	}

	public void setCboColoniaEmpAnt(String cboColoniaEmpAnt) {
		this.cboColoniaEmpAnt = cboColoniaEmpAnt;
	}

//	public CatUsuarios getUsr() {
//		return usr;
//	}

	public void setUsr(CatUsuarios usr) {
		this.usr = usr;
	}
	public Long getAudUsr()
	{
		return usr.getIdUsuario();
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

//	public String getExento() {
//		return exento;
//	}
//
//	public void setExento(String exento) {
//		this.exento = exento;
//	}
	
	public String getCboActividadEmpresarial() {
		return cboActividadEmpresarial;
	}

	public void setCboActividadEmpresarial(String cboActividadEmpresarial) {
		this.cboActividadEmpresarial = cboActividadEmpresarial;
	}

	public List getListActividadEmpresarial() {
		return listActividadEmpresarial;
	}

	public void setListActividadEmpresarial(List listActividadEmpresarial) {
		this.listActividadEmpresarial = listActividadEmpresarial;
	}

	public String getIsConsumoComercial() {
		return isConsumoComercial;
	}

	public void setIsConsumoComercial(String isConsumoComercial) {
		this.isConsumoComercial = isConsumoComercial;
	}

	public List<NombreValor> getListaSectorEmpresa() {
		return listaSectorEmpresa;
	}

	public void setListaSectorEmpresa(List<NombreValor> listaSectorEmpresa) {
		this.listaSectorEmpresa = listaSectorEmpresa;
	}

	public Long getCboSectorEmpresa() {
		return cboSectorEmpresa;
	}

	public void setCboSectorEmpresa(Long cboSectorEmpresa) {
		this.cboSectorEmpresa = cboSectorEmpresa;
	}

	public String getTxtAntigLaboralAnio() {
		return txtAntigLaboralAnio;
	}

	public void setTxtAntigLaboralAnio(String txtAntigLaboralAnio) {
		this.txtAntigLaboralAnio = txtAntigLaboralAnio;
	}

	public String getTxtAntigDomicilioAnio() {
		return txtAntigDomicilioAnio;
	}

	public void setTxtAntigDomicilioAnio(String txtAntigDomicilioAnio) {
		this.txtAntigDomicilioAnio = txtAntigDomicilioAnio;
	}

	public String getTxtAntigDomicilioMeses() {
		return txtAntigDomicilioMeses;
	}

	public void setTxtAntigDomicilioMeses(String txtAntigDomicilioMeses) {
		this.txtAntigDomicilioMeses = txtAntigDomicilioMeses;
	}

	public String getCboCalleDomiFiscal() {
		return cboCalleDomiFiscal;
	}

	public void setCboCalleDomiFiscal(String cboCalleDomiFiscal) {
		this.cboCalleDomiFiscal = cboCalleDomiFiscal;
	}

	public String getCboEstadoDomiFiscal() {
		return cboEstadoDomiFiscal;
	}

	public void setCboEstadoDomiFiscal(String cboEstadoDomiFiscal) {
		this.cboEstadoDomiFiscal = cboEstadoDomiFiscal;
	}

	public String getCboCiudadDomiFiscal() {
		return cboCiudadDomiFiscal;
	}

	public void setCboCiudadDomiFiscal(String cboCiudadDomiFiscal) {
		this.cboCiudadDomiFiscal = cboCiudadDomiFiscal;
	}

	public String getTxtCalleDomiFiscal() {
		return txtCalleDomiFiscal;
	}

	public void setTxtCalleDomiFiscal(String txtCalleDomiFiscal) {
		this.txtCalleDomiFiscal = txtCalleDomiFiscal;
	}

	public String getTxtNoExtDomiFiscal() {
		return txtNoExtDomiFiscal;
	}

	public void setTxtNoExtDomiFiscal(String txtNoExtDomiFiscal) {
		this.txtNoExtDomiFiscal = txtNoExtDomiFiscal;
	}

	public String getTxtNoIntDomiFiscal() {
		return txtNoIntDomiFiscal;
	}

	public void setTxtNoIntDomiFiscal(String txtNoIntDomiFiscal) {
		this.txtNoIntDomiFiscal = txtNoIntDomiFiscal;
	}

	public String getCboColoniaDomiFiscal() {
		return cboColoniaDomiFiscal;
	}

	public void setCboColoniaDomiFiscal(String cboColoniaDomiFiscal) {
		this.cboColoniaDomiFiscal = cboColoniaDomiFiscal;
	}

	public String getTxtCPDomiFiscal() {
		return txtCPDomiFiscal;
	}

	public void setTxtCPDomiFiscal(String txtCPDomiFiscal) {
		this.txtCPDomiFiscal = txtCPDomiFiscal;
	}

	public List getListaCallesFiscal() {
		return listaCallesFiscal;
	}

	public void setListaCallesFiscal(List listaCallesFiscal) {
		this.listaCallesFiscal = listaCallesFiscal;
	}

	public List getListCdFiscal() {
		return listCdFiscal;
	}

	public void setListCdFiscal(List listCdFiscal) {
		this.listCdFiscal = listCdFiscal;
	}

	public List getListColFiscal() {
		return listColFiscal;
	}

	public void setListColFiscal(List listColFiscal) {
		this.listColFiscal = listColFiscal;
	}

	public List getListEdoFiscal() {
		return listEdoFiscal;
	}

	public void setListEdoFiscal(List listEdoFiscal) {
		this.listEdoFiscal = listEdoFiscal;
	}

	public String getParticularActual() {
		return particularActual;
	}

	public void setParticularActual(String particularActual) {
		this.particularActual = particularActual;
	}

	public String getMensajeAutoSeteoDomicilios() {
		return mensajeAutoSeteoDomicilios;
	}

	public void setMensajeAutoSeteoDomicilios(String mensajeAutoSeteoDomicilios) {
		this.mensajeAutoSeteoDomicilios = mensajeAutoSeteoDomicilios;
	}

	public String getNombreJefeInmediato() {
		return nombreJefeInmediato;
	}

	public void setNombreJefeInmediato(String nombreJefeInmediato) {
		this.nombreJefeInmediato = nombreJefeInmediato;
	}

	public Long getCboEmpleoInegi() {
		return cboEmpleoInegi;
	}

	public void setCboEmpleoInegi(Long cboEmpleoInegi) {
		this.cboEmpleoInegi = cboEmpleoInegi;
	}

	public List<NombreValor> getListaEmpleoInegi() {
		return listaEmpleoInegi;
	}

	public void setListaEmpleoInegi(List<NombreValor> listaEmpleoInegi) {
		this.listaEmpleoInegi = listaEmpleoInegi;
	}

	public Long getCboActividadCnbv() {
		return cboActividadCnbv;
	}

	public void setCboActividadCnbv(Long cboActividadCnbv) {
		this.cboActividadCnbv = cboActividadCnbv;
	}

	public List<NombreValor> getListaActividadCnbv() {
		return listaActividadCnbv;
	}

	public void setListaActividadCnbv(List<NombreValor> listaActividadCnbv) {
		this.listaActividadCnbv = listaActividadCnbv;
	}
	
}