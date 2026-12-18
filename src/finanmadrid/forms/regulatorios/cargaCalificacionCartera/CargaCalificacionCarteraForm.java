package finanmadrid.forms.regulatorios.cargaCalificacionCartera;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.regulatorios.RegulatoriosSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.SqlCargaArchivos;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaCobranza;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificacionCartera;

/**
 * @author MCHAVEZ
 * @version 25/07/2016 - Versión Inicial
 */

public class CargaCalificacionCarteraForm extends RegulatoriosSiafaForm {
	
	private static final long serialVersionUID = 720244178645409942L;
	
	private static String PAGINADOR_PARAM = "d-1333963-p";
	
	private Long 		cboPeriodo;
	private Long 		comboCartera;
	private Long[] 		idCalificacionArray;
	private Long 		idCalificacion;
	private FormFile	archivoCalificacion;
	private Paginador 	attPagCalificacion = new Paginador(PAGINADOR_PARAM);
	
	private Long 		propietario;
	private String 		propietarioDescripcion;

	private List<FmatfTCatTiposCartera> tipoCarteraList = new ArrayList<FmatfTCatTiposCartera>();
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();
	private List<FmatfTCalificacionCartera> calificacionList = new ArrayList<FmatfTCalificacionCartera>();
	private List<SqlCargaArchivos> cargaArchivosList = new ArrayList<SqlCargaArchivos>();
	private List<ClaveDescripcion> propietariosList = new ArrayList<ClaveDescripcion>();
	
	private List<SqlConsultaCobranza> resumenCarteraList = new ArrayList<SqlConsultaCobranza>();
	
	
	private Boolean guardarExito;

	public static String getPAGINADOR_PARAM() {
		return PAGINADOR_PARAM;
	}

	public static void setPAGINADOR_PARAM(String pAGINADORPARAM) {
		PAGINADOR_PARAM = pAGINADORPARAM;
	}

	public Long getCboPeriodo() {
		return cboPeriodo;
	}

	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}

	public Long getComboCartera() {
		return comboCartera;
	}

	public void setComboCartera(Long comboCartera) {
		this.comboCartera = comboCartera;
	}

	public List<FmatfTCatTiposCartera> getTipoCarteraList() {
		return tipoCarteraList;
	}

	public void setTipoCarteraList(List<FmatfTCatTiposCartera> tipoCarteraList) {
		this.tipoCarteraList = tipoCarteraList;
	}

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	public Long[] getIdCalificacionArray() {
		return idCalificacionArray;
	}

	public void setIdCalificacionArray(Long[] idCalificacionArray) {
		this.idCalificacionArray = idCalificacionArray;
	}

	public Long getIdCalificacion() {
		return idCalificacion;
	}

	public void setIdCalificacion(Long idCalificacion) {
		this.idCalificacion = idCalificacion;
	}

	public FormFile getArchivoCalificacion() {
		return archivoCalificacion;
	}

	public void setArchivoCalificacion(FormFile archivoCalificacion) {
		this.archivoCalificacion = archivoCalificacion;
	}

	public Paginador getAttPagCalificacion() {
		return attPagCalificacion;
	}

	public void setAttPagCalificacion(Paginador attPagCalificacion) {
		this.attPagCalificacion = attPagCalificacion;
	}

	public List<FmatfTCalificacionCartera> getCalificacionList() {
		return calificacionList;
	}

	public void setCalificacionList(List<FmatfTCalificacionCartera> calificacionList) {
		this.calificacionList = calificacionList;
	}

	public List<SqlCargaArchivos> getCargaArchivosList() {
		return cargaArchivosList;
	}

	public void setCargaArchivosList(List<SqlCargaArchivos> cargaArchivosList) {
		this.cargaArchivosList = cargaArchivosList;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<SqlConsultaCobranza> getResumenCarteraList() {
		return resumenCarteraList;
	}

	public void setResumenCarteraList(List<SqlConsultaCobranza> resumenCarteraList) {
		this.resumenCarteraList = resumenCarteraList;
	}
	public List<ClaveDescripcion> getPropietariosList() {
		return propietariosList;
	}

	public void setPropietariosList(List<ClaveDescripcion> propietariosList) {
		this.propietariosList = propietariosList;
	}

	public Long getPropietario() {
		return propietario;
	}

	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}

	public String getPropietarioDescripcion() {
		return propietarioDescripcion;
	}

	public void setPropietarioDescripcion(String propietarioDescripcion) {
		this.propietarioDescripcion = propietarioDescripcion;
	}
	
}
