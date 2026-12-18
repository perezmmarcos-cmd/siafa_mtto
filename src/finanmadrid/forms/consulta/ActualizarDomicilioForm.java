package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

public class ActualizarDomicilioForm extends BaseForm implements ValueObject{
	private static final long serialVersionUID = 1L;
	
	private String txtDir_mod;
	private String txtExt_mod;
	private String txtInt_mod;
	private String txtCp_mod;
	private String cboColonia;
	private String cboTipoTel1;
	private String cboTipoTel2;
	private String cboEdo;
	private String cboCiu;
	private String txtLada1;
	private String txtLada2;
	private String txtTel1_mod;
	private String txtTel2_mod;
	private String cboCalle;
	private String idDomicilio;
	private String idTelefono1;
	private String idTelefono2;
	private List<NombreValor> listCalle;
	private List<NombreValor> listCol;
	private List<NombreValor> listTipo;
	private List<NombreValor> listEdo;
	private List<NombreValor> listCiu;
	private Long tp;
	private String mail;
	private Long idProsOper;	
	private Long idProspecto;

	private String exento;
	private String iva;
	private String sofom;
	
	private String rfc;
	private String curp;
	
	private String mensajeRfc;
	private String mensajeCurp;
	private String mensajeCartera;
	private String isConsumoComercial;
	
	private String cboTipoTel3;
	private String txtLada3;
	private String txtTel3_mod;
	private String idTelefono3;
	
	private String  mensajeExitoProceso;
	private boolean enFormalizacion;
	private String txtRespuesta;
	private Long   comboSituacionVivienda;
	private Long   comboSituacionViviendaAval;
	private List<ClaveDescripcion> listaSituacionVivienda;
	private List<ClaveDescripcion> listaSituacionViviendaAval;
	private List<ClaveDescripcion> listaEstados;
	private String nacimientoTitular;
	private String nacimientoAval;
	
	private Long comboLugarNacimiento;
	private Long comboRegimenFiscal;
	private List<NombreValor> listaRegimenFiscal;
	private String nombreCorto;
	
	private String mensajePuc;
	private String facturado;
	
	private String cboCalleDomiFiscal;
	private String cboEstadoDomiFiscal;
	private String cboCiudadDomiFiscal;
	private String txtCalleDomiFiscal;
	private String txtNoExtDomiFiscal;
	private String txtNoIntDomiFiscal;
	private String cboColoniaDomiFiscal;
	private String txtCPDomiFiscal;
	
	private List<NombreValor>  listaCallesFiscal;
	private List<NombreValor>  listCdFiscal;
	private List<NombreValor>  listColFiscal;
	private List<NombreValor>  listEdoFiscal;
	
	private Long provRfc;
	private Long nomProv;
	private List<ClaveDescripcion> listaProveedor;
	private List<ClaveDescripcion> listaDesProveedor;
	
	private Long antiguedadViviendaAnios;
	private Long antiguedadViviendaMeses;
	private Long antiguedadViviendaAniosAval;
	private Long antiguedadViviendaMesesAval;
	
	private String cboCalleDomiAval;
	private String txtCalleDomiAval;
	private String txtNoExtDomiAval;
	private String txtNoIntDomiAval;
	private String txtCPDomiAval;
	private String cboEstadoDomiAval;
	private String cboCiudadDomiAval;
	private String cboColoniaDomiAval;
	
	private List<NombreValor>  listaCallesAval;
	private List<NombreValor>  listCdAval;
	private List<NombreValor>  listColAval;
	private List<NombreValor>  listEdoAval;
	
	private String comboGeneroTitular;
	private String comboGeneroAval;
	
	private String activaProveedores;
	private String nombreProveedor;
	
	public String getNombreProveedor() {
		return nombreProveedor;
	}
	public void setNombreProveedor(String nombreProveedor) {
		this.nombreProveedor = nombreProveedor;
	}
	public String getActivaProveedores() {
		return activaProveedores;
	}
	public void setActivaProveedores(String activaProveedores) {
		this.activaProveedores = activaProveedores;
	}
	public String getComboGeneroTitular() {
		return comboGeneroTitular;
	}
	public void setComboGeneroTitular(String comboGeneroTitular) {
		this.comboGeneroTitular = comboGeneroTitular;
	}
	public String getComboGeneroAval() {
		return comboGeneroAval;
	}
	public void setComboGeneroAval(String comboGeneroAval) {
		this.comboGeneroAval = comboGeneroAval;
	}
	public Long getAntiguedadViviendaAniosAval() {
		return antiguedadViviendaAniosAval;
	}
	public void setAntiguedadViviendaAniosAval(Long antiguedadViviendaAniosAval) {
		this.antiguedadViviendaAniosAval = antiguedadViviendaAniosAval;
	}
	public Long getAntiguedadViviendaMesesAval() {
		return antiguedadViviendaMesesAval;
	}
	public void setAntiguedadViviendaMesesAval(Long antiguedadViviendaMesesAval) {
		this.antiguedadViviendaMesesAval = antiguedadViviendaMesesAval;
	}
	public Long getComboSituacionViviendaAval() {
		return comboSituacionViviendaAval;
	}
	public void setComboSituacionViviendaAval(Long comboSituacionViviendaAval) {
		this.comboSituacionViviendaAval = comboSituacionViviendaAval;
	}
	public List<NombreValor> getListaCallesAval() {
		return listaCallesAval;
	}
	public void setListaCallesAval(List<NombreValor> listaCallesAval) {
		this.listaCallesAval = listaCallesAval;
	}
	public List<NombreValor> getListCdAval() {
		return listCdAval;
	}
	public void setListCdAval(List<NombreValor> listCdAval) {
		this.listCdAval = listCdAval;
	}
	public List<NombreValor> getListColAval() {
		return listColAval;
	}
	public void setListColAval(List<NombreValor> listColAval) {
		this.listColAval = listColAval;
	}
	public List<NombreValor> getListEdoAval() {
		return listEdoAval;
	}
	public void setListEdoAval(List<NombreValor> listEdoAval) {
		this.listEdoAval = listEdoAval;
	}
	public String getCboCalleDomiAval() {
		return cboCalleDomiAval;
	}
	public void setCboCalleDomiAval(String cboCalleDomiAval) {
		this.cboCalleDomiAval = cboCalleDomiAval;
	}
	public String getTxtCalleDomiAval() {
		return txtCalleDomiAval;
	}
	public void setTxtCalleDomiAval(String txtCalleDomiAval) {
		this.txtCalleDomiAval = txtCalleDomiAval;
	}
	public String getTxtNoExtDomiAval() {
		return txtNoExtDomiAval;
	}
	public void setTxtNoExtDomiAval(String txtNoExtDomiAval) {
		this.txtNoExtDomiAval = txtNoExtDomiAval;
	}
	public String getTxtNoIntDomiAval() {
		return txtNoIntDomiAval;
	}
	public void setTxtNoIntDomiAval(String txtNoIntDomiAval) {
		this.txtNoIntDomiAval = txtNoIntDomiAval;
	}
	public String getTxtCPDomiAval() {
		return txtCPDomiAval;
	}
	public void setTxtCPDomiAval(String txtCPDomiAval) {
		this.txtCPDomiAval = txtCPDomiAval;
	}
	public String getCboEstadoDomiAval() {
		return cboEstadoDomiAval;
	}
	public void setCboEstadoDomiAval(String cboEstadoDomiAval) {
		this.cboEstadoDomiAval = cboEstadoDomiAval;
	}
	public String getCboCiudadDomiAval() {
		return cboCiudadDomiAval;
	}
	public void setCboCiudadDomiAval(String cboCiudadDomiAval) {
		this.cboCiudadDomiAval = cboCiudadDomiAval;
	}
	public String getCboColoniaDomiAval() {
		return cboColoniaDomiAval;
	}
	public void setCboColoniaDomiAval(String cboColoniaDomiAval) {
		this.cboColoniaDomiAval = cboColoniaDomiAval;
	}
	public Long getAntiguedadViviendaAnios() {
		return antiguedadViviendaAnios;
	}
	public void setAntiguedadViviendaAnios(Long antiguedadViviendaAnios) {
		this.antiguedadViviendaAnios = antiguedadViviendaAnios;
	}
	public Long getAntiguedadViviendaMeses() {
		return antiguedadViviendaMeses;
	}
	public void setAntiguedadViviendaMeses(Long antiguedadViviendaMeses) {
		this.antiguedadViviendaMeses = antiguedadViviendaMeses;
	}
	public Long getProvRfc() {
		return provRfc;
	}
	public void setProvRfc(Long provRfc) {
		this.provRfc = provRfc;
	}
	public Long getNomProv() {
		return nomProv;
	}
	public void setNomProv(Long nomProv) {
		this.nomProv = nomProv;
	}
	public List<ClaveDescripcion> getListaProveedor() {
		if(listaProveedor == null){
			listaProveedor = new ArrayList<ClaveDescripcion>();
		}
		return listaProveedor;
	}
	public void setListaProveedor(List<ClaveDescripcion> listaProveedor) {
		this.listaProveedor = listaProveedor;
	}
	public List<ClaveDescripcion> getListaDesProveedor() {
		if(listaDesProveedor==null){
			listaDesProveedor = new ArrayList<ClaveDescripcion>();
		}
		return listaDesProveedor;
	}
	public void setListaDesProveedor(List<ClaveDescripcion> listaDesProveedor) {
		this.listaDesProveedor = listaDesProveedor;
	}
	public String getFacturado() {
		return facturado;
	}
	public void setFacturado(String facturado) {
		this.facturado = facturado;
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
	public List<NombreValor> getListaCallesFiscal() {
		return listaCallesFiscal;
	}
	public void setListaCallesFiscal(List<NombreValor> listaCallesFiscal) {
		this.listaCallesFiscal = listaCallesFiscal;
	}
	public List<NombreValor> getListCdFiscal() {
		return listCdFiscal;
	}
	public void setListCdFiscal(List<NombreValor> listCdFiscal) {
		this.listCdFiscal = listCdFiscal;
	}
	public List<NombreValor> getListColFiscal() {
		return listColFiscal;
	}
	public void setListColFiscal(List<NombreValor> listColFiscal) {
		this.listColFiscal = listColFiscal;
	}
	public List<NombreValor> getListEdoFiscal() {
		return listEdoFiscal;
	}
	public void setListEdoFiscal(List<NombreValor> listEdoFiscal) {
		this.listEdoFiscal = listEdoFiscal;
	}
	public List<NombreValor> getListaRegimenFiscal() {
		return listaRegimenFiscal;
	}
	public void setListaRegimenFiscal(List<NombreValor> listaRegimenFiscal) {
		this.listaRegimenFiscal = listaRegimenFiscal;
	}
	public String getNombreCorto() {
		return nombreCorto;
	}
	public void setNombreCorto(String nombreCorto) {
		this.nombreCorto = nombreCorto;
	}
	public Long getComboRegimenFiscal() {
		return comboRegimenFiscal;
	}
	public void setComboRegimenFiscal(Long comboRegimenFiscal) {
		this.comboRegimenFiscal = comboRegimenFiscal;
	}
	public String getMensajePuc() {
		return mensajePuc;
	}
	public void setMensajePuc(String mensajePuc) {
		this.mensajePuc = mensajePuc;
	}
	public Long getComboSituacionVivienda() {
		return comboSituacionVivienda;
	}
	public void setComboSituacionVivienda(Long comboSituacionVivienda) {
		this.comboSituacionVivienda = comboSituacionVivienda;
	}
	public List<ClaveDescripcion> getListaSituacionVivienda() {
		return listaSituacionVivienda;
	}
	public void setListaSituacionVivienda(
			List<ClaveDescripcion> listaSituacionVivienda) {
		this.listaSituacionVivienda = listaSituacionVivienda;
	}
	public List<ClaveDescripcion> getListaSituacionViviendaAval() {
		return listaSituacionViviendaAval;
	}
	public void setListaSituacionViviendaAval(List<ClaveDescripcion> listaSituacionViviendaAval) {
		this.listaSituacionViviendaAval = listaSituacionViviendaAval;
	}
	public String getMensajeExitoProceso() {
		return mensajeExitoProceso;
	}
	public void setMensajeExitoProceso(String mensajeExitoProceso) {
		this.mensajeExitoProceso = mensajeExitoProceso;
	}
	public boolean isEnFormalizacion() {
		return enFormalizacion;
	}
	public void setEnFormalizacion(boolean enFormalizacion) {
		this.enFormalizacion = enFormalizacion;
	}
	
	public String getTxtRespuesta() {
		return txtRespuesta;
	}
	public void setTxtRespuesta(String txtRespuesta) {
		this.txtRespuesta = txtRespuesta;
	}
	public String getIdTelefono3() {
		return idTelefono3;
	}
	public void setIdTelefono3(String idTelefono3) {
		this.idTelefono3 = idTelefono3;
	}
	public String getCboTipoTel3() {
		return cboTipoTel3;
	}
	public void setCboTipoTel3(String cboTipoTel3) {
		this.cboTipoTel3 = cboTipoTel3;
	}
	public String getTxtLada3() {
		return txtLada3;
	}
	public void setTxtLada3(String txtLada3) {
		this.txtLada3 = txtLada3;
	}
	public String getTxtTel3_mod() {
		return txtTel3_mod;
	}
	public void setTxtTel3_mod(String txtTel3Mod) {
		txtTel3_mod = txtTel3Mod;
	}
	public String getIsConsumoComercial() {
		return isConsumoComercial;
	}
	public void setIsConsumoComercial(String isConsumoComercial) {
		this.isConsumoComercial = isConsumoComercial;
	}
	public String getMensajeCartera() {
		return mensajeCartera;
	}
	public void setMensajeCartera(String mensajeCartera) {
		this.mensajeCartera = mensajeCartera;
	}
	public String getMensajeRfc() {
		return mensajeRfc;
	}
	public void setMensajeRfc(String mensajeRfc) {
		this.mensajeRfc = mensajeRfc;
	}
	public String getMensajeCurp() {
		return mensajeCurp;
	}
	public void setMensajeCurp(String mensajeCurp) {
		this.mensajeCurp = mensajeCurp;
	}
	
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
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
	public String getTxtDir_mod() {
		return txtDir_mod;
	}
	public void setTxtDir_mod(String txtDir_mod) {
		this.txtDir_mod = txtDir_mod;
	}
	public String getTxtExt_mod() {
		return txtExt_mod;
	}
	public void setTxtExt_mod(String txtExt_mod) {
		this.txtExt_mod = txtExt_mod;
	}
	public String getTxtInt_mod() {
		return txtInt_mod;
	}
	public void setTxtInt_mod(String txtInt_mod) {
		this.txtInt_mod = txtInt_mod;
	}
	public String getTxtCp_mod() {
		return txtCp_mod;
	}
	public void setTxtCp_mod(String txtCp_mod) {
		this.txtCp_mod = txtCp_mod;
	}
	public String getCboColonia() {
		return cboColonia;
	}
	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}
	public String getTxtTel1_mod() {
		return txtTel1_mod;
	}
	public void setTxtTel1_mod(String txtTel1_mod) {
		this.txtTel1_mod = txtTel1_mod;
	}
	public String getTxtTel2_mod() {
		return txtTel2_mod;
	}
	public void setTxtTel2_mod(String txtTel2_mod) {
		this.txtTel2_mod = txtTel2_mod;
	}
	public String getCboEdo() {
		return cboEdo;
	}
	public void setCboEdo(String cboEdo) {
		this.cboEdo = cboEdo;
	}
	public String getCboCiu() {
		return cboCiu;
	}
	public void setCboCiu(String cboCiu) {
		this.cboCiu = cboCiu;
	}
	public List<NombreValor> getListCalle() {
		if(listCalle== null)
			listCalle= new ArrayList<NombreValor>();
		return listCalle;
	}
	public void setListCalle(List<NombreValor> listCalle) {
		this.listCalle = listCalle;
	}
	public List<NombreValor> getListCol() {
		if(listCol== null)
			listCol= new ArrayList<NombreValor>();
		return listCol;
	}
	public void setListCol(List<NombreValor> listCol) {
		this.listCol = listCol;
	}
	public List<NombreValor> getListTipo() {
		if(listTipo== null)
			listTipo= new ArrayList<NombreValor>();
		return listTipo;
	}
	public void setListTipo(List<NombreValor> listTipo) {
		this.listTipo = listTipo;
	}
	public List<NombreValor> getListEdo() {
		if(listEdo== null)
			listEdo= new ArrayList<NombreValor>();
		return listEdo;
	}
	public void setListEdo(List<NombreValor> listEdo) {
		this.listEdo = listEdo;
	}
	public List<NombreValor> getListCiu() {
		if(listCiu== null)
			listCiu= new ArrayList<NombreValor>();
		return listCiu;
	}
	public void setListCiu(List<NombreValor> listCiu) {
		this.listCiu = listCiu;
	}
	
	public String getCboCalle() {
		return cboCalle;
	}
	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}
	public String getIdDomicilio() {
		return idDomicilio;
	}
	public void setIdDomicilio(String idDomicilio) {
		this.idDomicilio = idDomicilio;
	}
	public String getCboTipoTel1() {
		return cboTipoTel1;
	}
	public void setCboTipoTel1(String cboTipoTel1) {
		this.cboTipoTel1 = cboTipoTel1;
	}
	public String getCboTipoTel2() {
		return cboTipoTel2;
	}
	public void setCboTipoTel2(String cboTipoTel2) {
		this.cboTipoTel2 = cboTipoTel2;
	}
	public String getIdTelefono1() {
		return idTelefono1;
	}
	public void setIdTelefono1(String idTelefono1) {
		this.idTelefono1 = idTelefono1;
	}
	public String getIdTelefono2() {
		return idTelefono2;
	}
	public void setIdTelefono2(String idTelefono2) {
		this.idTelefono2 = idTelefono2;
	}
	public Long getTp() {
		return tp;
	}
	public void setTp(Long tp) {
		this.tp = tp;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdProspecto() {
		return idProspecto;
	}
	public void setIdProspecto(Long idProspecto) {
		this.idProspecto = idProspecto;
	}
	public String getIva() {
		return iva;
	}
	public void setIva(String iva) {
		this.iva = iva;
	}
	public String getExento() {
		return exento;
	}
	public void setExento(String exento) {
		this.exento = exento;
	}
	public String getSofom() {
		return sofom;
	}
	public void setSofom(String sofom) {
		this.sofom = sofom;
	}
	public List<ClaveDescripcion> getListaEstados() {
		if(listaEstados==null){
			listaEstados = new ArrayList<ClaveDescripcion>();
		}
		return listaEstados;
	}
	public void setListaEstados(List<ClaveDescripcion> listaEstados) {
		this.listaEstados = listaEstados;
	}
	public Long getComboLugarNacimiento() {
		return comboLugarNacimiento;
	}
	public void setComboLugarNacimiento(Long comboLugarNacimiento) {
		this.comboLugarNacimiento = comboLugarNacimiento;
	}
	public String getNacimientoTitular() {
		return nacimientoTitular;
	}
	public void setNacimientoTitular(String nacimientoTitular) {
		this.nacimientoTitular = nacimientoTitular;
	}
	public String getNacimientoAval() {
		return nacimientoAval;
	}
	public void setNacimientoAval(String nacimientoAval) {
		this.nacimientoAval = nacimientoAval;
	}
	
}
