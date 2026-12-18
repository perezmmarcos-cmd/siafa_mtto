package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.pld.ActividadClientePldBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTBitPld;
import finanmadrid.persistencia.pojo.SqlAccionistasPld;

public class AutorizacionPldForm extends BaseForm{
	private static final long serialVersionUID = 1L;

	private String idProsOper;
	private String numeroContrato;
	
	private String nombreTitularCompleto;
	private String nombreAvalCompleto;
	private String nombreAvalCompleto2;
	
	
	private Long comboEstatusRestringidasT;
	private Long comboEstatusValidacionT;
	
	private Long comboEstatusRestringidasA;
	private Long comboEstatusValidacionA;
	private Long comboClasificacion;

	private Long comboEstatusRestringidasA2;
	private Long comboEstatusValidacionA2;
	
	private String rolTitular;
	private String rolAval;
	private String rolAval2;
	
	private String profesionTitular;
	private String puestoTitular;
	private String tipoContratoTitular;
	private String empresaTitular;
	private String giroTitular;
	private String actividadTitular;
	
	private String profesionAval;
	private String puestoAval;
	private String tipoContratoAval;
	private String empresaAval;
	private String giroAval;
	private String actividadAval;
	private String profesionAval2;
	private String puestoAval2;
	private String tipoContratoAval2;
	private String empresaAval2;
	private String giroAval2;
	private String actividadAval2;
	
	private String dictamen;
	private String aclaracionTxt;
	private String totalWeightTxt;
	
	private List<ClaveDescripcion> listaEstatusRestringidas;
	private List<ClaveDescripcion> listaEstatusValidacion;
	private List<ClaveDescripcion> listaClasificacion;
	// con estas dos listas se re-organizan los combos de calificacion y validacio esto x cambio de regla del cliente
	private List<ClaveDescripcion> listaOrganizaComboClasi;
	private List<ClaveDescripcion> listaOrganizaComboValida;
	
	private String direccionCompleta;
	private String localidadCnbv;
	private String claveActividad;
	private String descripcionActividad;
	
	private String localidadCnbvTxt;
	private String claveActividadTxt;
	
	private Long comboPeps;
	private List<ClaveDescripcion> listaPeps;
	private String aclaracion;
	
	private List<ActividadClientePldBean> actividadEconomicaList;
	private String descripcionOrigenRecursos;
	private Long bloquea;
	private String estatusGeneral;
	
	private List<FmatfTBitPld> listaBitacora;
	
	private String proveedorRecursos = "";
	
	private List<SqlAccionistasPld> listaAccionistas;
	
	public List<SqlAccionistasPld> getListaAccionistas() {
		if(listaAccionistas == null) {
			listaAccionistas = new ArrayList<SqlAccionistasPld>();
		}
		return listaAccionistas;
	}

	public void setListaAccionistas(List<SqlAccionistasPld> listaAccionistas) {
		this.listaAccionistas = listaAccionistas;
	}
	
	
	public String getProveedorRecursos() {
		return proveedorRecursos;
	}
	public void setProveedorRecursos(String proveedorRecursos) {
		this.proveedorRecursos = proveedorRecursos;
	}
	public List<FmatfTBitPld> getListaBitacora() {
		if(listaBitacora==null){
			listaBitacora = new ArrayList<FmatfTBitPld>();
		}
		return listaBitacora;
	}
	public void setListaBitacora(List<FmatfTBitPld> listaBitacora) {
		this.listaBitacora = listaBitacora;
	}
	public String getEstatusGeneral() {
		return estatusGeneral;
	}
	public void setEstatusGeneral(String estatusGeneral) {
		this.estatusGeneral = estatusGeneral;
	}
	public String getTotalWeightTxt() {
		return totalWeightTxt;
	}
	public void setTotalWeightTxt(String totalWeightTxt) {
		this.totalWeightTxt = totalWeightTxt;
	}
	public String getAclaracionTxt() {
		return aclaracionTxt;
	}
	public void setAclaracionTxt(String aclaracionTxt) {
		this.aclaracionTxt = aclaracionTxt;
	}
	public String getAclaracion() {
		return aclaracion;
	}
	public void setAclaracion(String aclaracion) {
		this.aclaracion = aclaracion;
	}
	public Long getComboPeps() {
		return comboPeps;
	}
	public void setComboPeps(Long comboPeps) {
		this.comboPeps = comboPeps;
	}
	public List<ClaveDescripcion> getListaPeps() {
		return listaPeps;
	}
	public void setListaPeps(List<ClaveDescripcion> listaPeps) {
		this.listaPeps = listaPeps;
	}
	public String getLocalidadCnbvTxt() {
		return localidadCnbvTxt;
	}
	public void setLocalidadCnbvTxt(String localidadCnbvTxt) {
		this.localidadCnbvTxt = localidadCnbvTxt;
	}
	public String getClaveActividadTxt() {
		return claveActividadTxt;
	}
	public void setClaveActividadTxt(String claveActividadTxt) {
		this.claveActividadTxt = claveActividadTxt;
	}
	public String getClaveActividad() {
		return claveActividad;
	}
	public void setClaveActividad(String claveActividad) {
		this.claveActividad = claveActividad;
	}
	public List<ActividadClientePldBean> getActividadEconomicaList() {
		if(actividadEconomicaList==null){
			actividadEconomicaList = new ArrayList<ActividadClientePldBean>();
		}
		return actividadEconomicaList;
	}
	public void setActividadEconomicaList(
			List<ActividadClientePldBean> actividadEconomicaList) {
		this.actividadEconomicaList = actividadEconomicaList;
	}

	public String getDescripcionActividad() {
		return descripcionActividad;
	}
	public void setDescripcionActividad(String descripcionActividad) {
		this.descripcionActividad = descripcionActividad;
	}
	public String getLocalidadCnbv() {
		return localidadCnbv;
	}
	public void setLocalidadCnbv(String localidadCnbv) {
		this.localidadCnbv = localidadCnbv;
	}
	public String getDireccionCompleta() {
		return direccionCompleta;
	}
	public void setDireccionCompleta(String direccionCompleta) {
		this.direccionCompleta = direccionCompleta;
	}
	public List<ClaveDescripcion> getListaOrganizaComboClasi() {
		return listaOrganizaComboClasi;
	}
	public void setListaOrganizaComboClasi(
			List<ClaveDescripcion> listaOrganizaComboClasi) {
		this.listaOrganizaComboClasi = listaOrganizaComboClasi;
	}
	public List<ClaveDescripcion> getListaOrganizaComboValida() {
		return listaOrganizaComboValida;
	}
	public void setListaOrganizaComboValida(
			List<ClaveDescripcion> listaOrganizaComboValida) {
		this.listaOrganizaComboValida = listaOrganizaComboValida;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getProfesionTitular() {
		return profesionTitular;
	}
	public void setProfesionTitular(String profesionTitular) {
		this.profesionTitular = profesionTitular;
	}
	public String getPuestoTitular() {
		return puestoTitular;
	}
	public void setPuestoTitular(String puestoTitular) {
		this.puestoTitular = puestoTitular;
	}
	public String getTipoContratoTitular() {
		return tipoContratoTitular;
	}
	public void setTipoContratoTitular(String tipoContratoTitular) {
		this.tipoContratoTitular = tipoContratoTitular;
	}
	public String getEmpresaTitular() {
		return empresaTitular;
	}
	public void setEmpresaTitular(String empresaTitular) {
		this.empresaTitular = empresaTitular;
	}
	public String getGiroTitular() {
		return giroTitular;
	}
	public void setGiroTitular(String giroTitular) {
		this.giroTitular = giroTitular;
	}
	public String getActividadTitular() {
		return actividadTitular;
	}
	public void setActividadTitular(String actividadTitular) {
		this.actividadTitular = actividadTitular;
	}
	public String getProfesionAval() {
		return profesionAval;
	}
	public void setProfesionAval(String profesionAval) {
		this.profesionAval = profesionAval;
	}
	public String getPuestoAval() {
		return puestoAval;
	}
	public void setPuestoAval(String puestoAval) {
		this.puestoAval = puestoAval;
	}
	public String getTipoContratoAval() {
		return tipoContratoAval;
	}
	public void setTipoContratoAval(String tipoContratoAval) {
		this.tipoContratoAval = tipoContratoAval;
	}
	public String getEmpresaAval() {
		return empresaAval;
	}
	public void setEmpresaAval(String empresaAval) {
		this.empresaAval = empresaAval;
	}
	public String getGiroAval() {
		return giroAval;
	}
	public void setGiroAval(String giroAval) {
		this.giroAval = giroAval;
	}
	public String getActividadAval() {
		return actividadAval;
	}
	public void setActividadAval(String actividadAval) {
		this.actividadAval = actividadAval;
	}
	public String getDictamen() {
		return dictamen;
	}
	public void setDictamen(String dictamen) {
		this.dictamen = dictamen;
	}
	public List<ClaveDescripcion> getListaEstatusRestringidas() {
		return listaEstatusRestringidas;
	}
	public void setListaEstatusRestringidas(
			List<ClaveDescripcion> listaEstatusRestringidas) {
		this.listaEstatusRestringidas = listaEstatusRestringidas;
	}
	public List<ClaveDescripcion> getListaEstatusValidacion() {
		return listaEstatusValidacion;
	}
	public void setListaEstatusValidacion(
			List<ClaveDescripcion> listaEstatusValidacion) {
		this.listaEstatusValidacion = listaEstatusValidacion;
	}
	public List<ClaveDescripcion> getListaClasificacion() {
		return listaClasificacion;
	}
	public void setListaClasificacion(List<ClaveDescripcion> listaClasificacion) {
		this.listaClasificacion = listaClasificacion;
	}
	public String getNombreTitularCompleto() {
		return nombreTitularCompleto;
	}
	public void setNombreTitularCompleto(String nombreTitularCompleto) {
		this.nombreTitularCompleto = nombreTitularCompleto;
	}
	public String getNombreAvalCompleto() {
		return nombreAvalCompleto;
	}
	public void setNombreAvalCompleto(String nombreAvalCompleto) {
		this.nombreAvalCompleto = nombreAvalCompleto;
	}
	public String getRolTitular() {
		return rolTitular;
	}
	public void setRolTitular(String rolTitular) {
		this.rolTitular = rolTitular;
	}
	public String getRolAval() {
		return rolAval;
	}
	public void setRolAval(String rolAval) {
		this.rolAval = rolAval;
	}
	public Long getComboEstatusRestringidasT() {
		return comboEstatusRestringidasT;
	}
	public void setComboEstatusRestringidasT(Long comboEstatusRestringidasT) {
		this.comboEstatusRestringidasT = comboEstatusRestringidasT;
	}
	public Long getComboEstatusValidacionT() {
		return comboEstatusValidacionT;
	}
	public void setComboEstatusValidacionT(Long comboEstatusValidacionT) {
		this.comboEstatusValidacionT = comboEstatusValidacionT;
	}
	public Long getComboEstatusRestringidasA() {
		return comboEstatusRestringidasA;
	}
	public void setComboEstatusRestringidasA(Long comboEstatusRestringidasA) {
		this.comboEstatusRestringidasA = comboEstatusRestringidasA;
	}
	public Long getComboEstatusValidacionA() {
		return comboEstatusValidacionA;
	}
	public void setComboEstatusValidacionA(Long comboEstatusValidacionA) {
		this.comboEstatusValidacionA = comboEstatusValidacionA;
	}
	public Long getComboClasificacion() {
		return comboClasificacion;
	}
	public void setComboClasificacion(Long comboClasificacion) {
		this.comboClasificacion = comboClasificacion;
	}
	public Long getComboEstatusRestringidasA2() {
		return comboEstatusRestringidasA2;
	}
	public void setComboEstatusRestringidasA2(Long comboEstatusRestringidasA2) {
		this.comboEstatusRestringidasA2 = comboEstatusRestringidasA2;
	}
	public Long getComboEstatusValidacionA2() {
		return comboEstatusValidacionA2;
	}
	public void setComboEstatusValidacionA2(Long comboEstatusValidacionA2) {
		this.comboEstatusValidacionA2 = comboEstatusValidacionA2;
	}
	public String getRolAval2() {
		return rolAval2;
	}
	public void setRolAval2(String rolAval2) {
		this.rolAval2 = rolAval2;
	}
	public String getProfesionAval2() {
		return profesionAval2;
	}
	public void setProfesionAval2(String profesionAval2) {
		this.profesionAval2 = profesionAval2;
	}
	public String getPuestoAval2() {
		return puestoAval2;
	}
	public void setPuestoAval2(String puestoAval2) {
		this.puestoAval2 = puestoAval2;
	}
	public String getTipoContratoAval2() {
		return tipoContratoAval2;
	}
	public void setTipoContratoAval2(String tipoContratoAval2) {
		this.tipoContratoAval2 = tipoContratoAval2;
	}
	public String getEmpresaAval2() {
		return empresaAval2;
	}
	public void setEmpresaAval2(String empresaAval2) {
		this.empresaAval2 = empresaAval2;
	}
	public String getGiroAval2() {
		return giroAval2;
	}
	public void setGiroAval2(String giroAval2) {
		this.giroAval2 = giroAval2;
	}
	public String getActividadAval2() {
		return actividadAval2;
	}
	public void setActividadAval2(String actividadAval2) {
		this.actividadAval2 = actividadAval2;
	}
	public String getNombreAvalCompleto2() {
		return nombreAvalCompleto2;
	}
	public void setNombreAvalCompleto2(String nombreAvalCompleto2) {
		this.nombreAvalCompleto2 = nombreAvalCompleto2;
	}
	public String getDescripcionOrigenRecursos() {
		return descripcionOrigenRecursos;
	}
	public void setDescripcionOrigenRecursos(String descripcionOrigenRecursos) {
		this.descripcionOrigenRecursos = descripcionOrigenRecursos;
	}
	public Long getBloquea() {
		return bloquea;
	}
	public void setBloquea(Long bloquea) {
		this.bloquea = bloquea;
	}

	
}