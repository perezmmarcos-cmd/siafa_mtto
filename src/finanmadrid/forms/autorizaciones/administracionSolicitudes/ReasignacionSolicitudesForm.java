package finanmadrid.forms.autorizaciones.administracionSolicitudes;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.OperadorBean;
import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;

public class ReasignacionSolicitudesForm extends AutorizacionBaseForm {

	private static final long serialVersionUID = 1L;

	private static final String PAGE_PARAMETER = "d-3708374-p";
	
	// Propiedades de Entrada y Salida
	private SolicitudAsignadaBean solicitudAsignadaBean;
	private OperadorBean operadorBean;
	private OperadorBean analistaReasignacionBean;
	private List<NombreValor> analistasList;
	private List<NombreValor> analistasReasingacionList;	
	private Paginador attPagCatSolicitudes;
	private Long idProOper;
	
	private SqlSolicitudAsignada solicitud;
	private SqlSolicitantes solicitante;
	
	public Long getIdProOper() {
		return idProOper;
	}

	public void setIdProOper(Long idProOper) {
		this.idProOper = idProOper;
	}
	// Propiedades de solo Entrada
	private String[] solicitudesAReasignarArray;
	
	public void reset(){
		this.getOperadorBean().reset();
		this.getAnalistaReasignacionBean().reset();
		this.attPagCatSolicitudes.reset();
		this.analistasList = null;
		this.analistasReasingacionList = null;
		this.solicitudAsignadaBean.reset();
		this.solicitudesAReasignarArray = null;
	}
	
	public OperadorBean getOperadorBean() {
		if (operadorBean == null){
			operadorBean = new OperadorBean();
		}
		return operadorBean;
	}
	public void setAnalistaBean(OperadorBean analista) {
		this.operadorBean = analista;
	}
	
	public OperadorBean getAnalistaReasignacionBean() {
		if (analistaReasignacionBean == null){
			analistaReasignacionBean = new OperadorBean();
		}
		return analistaReasignacionBean;
	}
	public void setAnalistaReasignacionBean(OperadorBean analista) {
		this.analistaReasignacionBean = analista;
	}
	
	public List<NombreValor> getAnalistasList() {
		if (analistasList == null){
			analistasList = new ArrayList<NombreValor>();
		}
		return analistasList;
	}
	public void setAnalistasList(List<NombreValor> lista) {
		this.analistasList = lista;
	}
	
	public List<NombreValor> getAnalistasReasingacionList() {
		if (analistasReasingacionList == null){
			analistasReasingacionList = new ArrayList<NombreValor>();
		}
		return analistasReasingacionList;
	}
	public void setAnalistasReasingacionList(List<NombreValor> lista) {
		this.analistasReasingacionList = lista;
	}

	public Paginador getAttPagCatSolicitudes() {
		if (attPagCatSolicitudes == null){
			attPagCatSolicitudes = new Paginador(PAGE_PARAMETER);
		}
		return attPagCatSolicitudes;
	}
	
	public void setAttPagCatSolicitudes(Paginador attPagCatSolicitudes) {
		this.attPagCatSolicitudes = attPagCatSolicitudes;
	}
	
	public String[] getSolicitudesAReasignarArray() {		
		return solicitudesAReasignarArray;
	}
	public void setSolicitudesAReasignarArray(String[] arreglo) {
		this.solicitudesAReasignarArray = arreglo;
	}
	public SolicitudAsignadaBean getSolicitudAsignadaBean() {
		if (solicitudAsignadaBean == null){
			solicitudAsignadaBean = new SolicitudAsignadaBean();
		}
		return solicitudAsignadaBean;
	}
	public void setSolicitudAsignadaBean(SolicitudAsignadaBean solicitudAsignadaBean) {
		this.solicitudAsignadaBean = solicitudAsignadaBean;
	}
	public SqlSolicitudAsignada getSolicitud() {
		if (solicitud == null){
			solicitud = new SqlSolicitudAsignada();
		}
		return solicitud;
	}

	public void setSolicitud(SqlSolicitudAsignada solicitud) {
		this.solicitud = solicitud;
	}

	public SqlSolicitantes getSolicitante() {
		if (solicitante == null){
			solicitante = new SqlSolicitantes();
		}
		return solicitante;
	}

	public void setSolicitante(SqlSolicitantes solicitante) {
		this.solicitante = solicitante;
	}
}
