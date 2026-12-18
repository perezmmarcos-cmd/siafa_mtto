package finanmadrid.forms.regulatorios;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.SqlCargaArchivos;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlInfoCarteraComercial;

/**
 * @author MCHAVEZ
 * @version 1.0 29/07/2016 
 *
 */
public class InfoCarteraComercialForm extends RegulatoriosSiafaForm {
	
	private static final long serialVersionUID = 5889042664147810629L;
	
	private static String PAGINADOR_PARAM = "d-1333963-p";
	
	private Long 		cboPeriodo;
	private Long 		comboCartera;
	private Long 		comboArchivos;
	private Long[] 		idCalificacionArray;
	private Long 		idCalificacion;
	private FormFile	archivoCarteraComercial;
	private Paginador 	attPagCalificacion = new Paginador(PAGINADOR_PARAM);
	private String 		periodo;
	private String 		archivo;
	private String 		cartera;

	private List<FmatfTCatTiposCartera> tipoCarteraList = new ArrayList<FmatfTCatTiposCartera>();
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();
	private List<SqlInfoCarteraComercial> infoCarteraComercialList = new ArrayList<SqlInfoCarteraComercial>();
	private List<SqlCargaArchivos> cargaArchivosList = new ArrayList<SqlCargaArchivos>();
	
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

	public FormFile getArchivoCarteraComercial() {
		return archivoCarteraComercial;
	}

	public void setArchivoCarteraComercial(FormFile archivoCarteraComercial) {
		this.archivoCarteraComercial = archivoCarteraComercial;
	}

	public Paginador getAttPagCalificacion() {
		return attPagCalificacion;
	}

	public void setAttPagCalificacion(Paginador attPagCalificacion) {
		this.attPagCalificacion = attPagCalificacion;
	}

	public List<SqlInfoCarteraComercial> getInfoCarteraComercialList() {
		return infoCarteraComercialList;
	}

	public void setInfoCarteraComercialList(
			List<SqlInfoCarteraComercial> infoCarteraComercialList) {
		this.infoCarteraComercialList = infoCarteraComercialList;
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

	public Long getComboArchivos() {
		return comboArchivos;
	}

	public void setComboArchivos(Long comboArchivos) {
		this.comboArchivos = comboArchivos;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getArchivo() {
		return archivo;
	}

	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	
}
