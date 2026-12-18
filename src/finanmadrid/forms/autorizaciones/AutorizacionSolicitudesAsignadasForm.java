package finanmadrid.forms.autorizaciones;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.OperadorBean;
import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;

public class AutorizacionSolicitudesAsignadasForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 1L;

	private static final String PAGE_PARAMETER = "d-3708374-p";
	
	// Propiedades de Entrada y Salida
	private SolicitudAsignadaBean solicitudAsignadaBean;
	private OperadorBean analistaReasignacionBean;
	private List<NombreValor> analistasReasingacionList;	
	private Paginador attPagCatSolicitudes;
	
	private SqlSolicitudAsignada solicitud;
	private SqlSolicitantes solicitante;
	
	// Propiedades de solo Entrada
	private String[] solicitudesAReasignarArray;
	
	public void reset(){
		this.getAnalistaReasignacionBean().reset();
		this.attPagCatSolicitudes.reset();
		this.analistasReasingacionList = null;
		this.solicitudAsignadaBean.reset();
		this.solicitudesAReasignarArray = null;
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
