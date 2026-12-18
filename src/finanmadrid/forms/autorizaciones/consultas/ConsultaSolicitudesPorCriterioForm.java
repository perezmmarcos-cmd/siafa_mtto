package finanmadrid.forms.autorizaciones.consultas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
/**
 * 
 * @author apelaez
 * @author amarroqu
 */
public class ConsultaSolicitudesPorCriterioForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 1L;
	
	private static final String PAGE_PARAMETER = "d-3708374-p";
	
	private String fechaInicial;
	private String fechaFinal;
	
	private List<CatStatusOperacion> estatusList;
	private List<NombreValor> oficinasList;
	private SolicitudAsignadaBean solicitudAsignadaBean;
	private SqlSolicitudAsignada solicitud;
	
	private String idDatosPerNivel;	
	private List<CatPerfiles> perfilesList;
	private List<NombreValor> operadoresList;
	
	private SqlSolicitantes solicitante;
	
	private Paginador attPagCatSolicitudes;
	
	private List<SqlSolicitudAsignada> solicitudesList = new ArrayList<SqlSolicitudAsignada>();
	private String mostrarRepetitivos;
	private String mostrarRepetitivosPerfil;
	
	public void reset() {
		fechaInicial = null;
		fechaFinal = null;
		estatusList = null;
		oficinasList = null;
		perfilesList = null;
		operadoresList = null;
		idDatosPerNivel = null;	
		solicitudAsignadaBean.reset(); 
		getAttPagCatSolicitudes().init();
		solicitudesList = new ArrayList<SqlSolicitudAsignada>();
	}
	
	public String getFechaInicial() {
		return fechaInicial;
	}
	
	public void setFechaInicial(String fecha) {
		this.fechaInicial = fecha;
	}
	
	public String getFechaFinal() {
		return fechaFinal;
	}
	
	public void setFechaFinal(String fecha) {
		this.fechaFinal = fecha;
	}		

	public List<CatStatusOperacion> getEstatusList() {
		if (estatusList == null){
			estatusList = new ArrayList<CatStatusOperacion>();
		}
		return estatusList;
	}

	public void setEstatusList(List<CatStatusOperacion> estatusList) {
		this.estatusList = estatusList;
	}

	public List<NombreValor> getOperadoresList() {
		if (operadoresList == null){
			operadoresList = new ArrayList<NombreValor>();
		}
		return operadoresList;
	}
	public void setOperadoresList(List<NombreValor> lista) {
		this.operadoresList = lista;
	}
	
	public List<NombreValor> getOficinasList() {
		if (oficinasList == null){
			oficinasList = new ArrayList<NombreValor>();
		}
		return oficinasList;
	}

	public void setOficinasList(List<NombreValor> oficinasList) {
		this.oficinasList = oficinasList;
	}

	public String getIdDatosPerNivel() {
		return idDatosPerNivel;
	}
	public void setIdDatosPerNivel(String idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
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
	public SolicitudAsignadaBean getSolicitudAsignadaBean() {
		if (solicitudAsignadaBean == null){
			solicitudAsignadaBean = new SolicitudAsignadaBean();
		}
		return solicitudAsignadaBean;
	}
	public void setSolicitudAsignadaBean(SolicitudAsignadaBean solicitudAsignadaBean) {
		this.solicitudAsignadaBean = solicitudAsignadaBean;
	}

	public List<CatPerfiles> getPerfilesList() {
		if (perfilesList == null){
			perfilesList = new ArrayList<CatPerfiles>();
		}
		return perfilesList;
	}

	public void setPerfilesList(List<CatPerfiles> perfilesList) {
		this.perfilesList = perfilesList;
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

	public List<SqlSolicitudAsignada> getSolicitudesList() {
		return solicitudesList;
	}

	public void setSolicitudesList(List<SqlSolicitudAsignada> solicitudesList) {
		this.solicitudesList = solicitudesList;
	}

	public String getMostrarRepetitivos() {
		return mostrarRepetitivos;
	}

	public void setMostrarRepetitivos(String mostrarRepetitivos) {
		this.mostrarRepetitivos = mostrarRepetitivos;
	}

	public String getMostrarRepetitivosPerfil() {
		return mostrarRepetitivosPerfil;
	}

	public void setMostrarRepetitivosPerfil(String mostrarRepetitivosPerfil) {
		this.mostrarRepetitivosPerfil = mostrarRepetitivosPerfil;
	}
	

}
