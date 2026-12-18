package finanmadrid.forms.credito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.regulatorios.RegulatoriosSiafaForm;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaCobranza;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SeparacionCobranzaForm extends RegulatoriosSiafaForm {
	
	private static final long serialVersionUID = -8621634430986858920L;

	private String msj = "";
	
	
	private Long periodo;
	private Long idPropietario;
	private Long tipoCartera;
	
	private String periodoDescripcion;
	private String propietarioDescripcion;
	private String carteraDescripcion;
	private String chkCompleto;
	
	private List<ClaveDescripcion> periodosList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> propietariosList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> carterasList = new ArrayList<ClaveDescripcion>();
	private List<SqlConsultaCobranza> resumenCobranzaList = new ArrayList<SqlConsultaCobranza>();
	
	public SeparacionCobranzaForm() {
		super();
	}

	public String getMsj() {
		return msj;
	}

	public void setMsj(String msj) {
		this.msj = msj;
	}

	public Long getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(Long tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public String getPeriodoDescripcion() {
		return periodoDescripcion;
	}

	public void setPeriodoDescripcion(String periodoDescripcion) {
		this.periodoDescripcion = periodoDescripcion;
	}

	public String getCarteraDescripcion() {
		return carteraDescripcion;
	}

	public void setCarteraDescripcion(String carteraDescripcion) {
		this.carteraDescripcion = carteraDescripcion;
	}

	public List<ClaveDescripcion> getPeriodosList() {
		return periodosList;
	}

	public void setPeriodosList(List<ClaveDescripcion> periodosList) {
		this.periodosList = periodosList;
	}

	public List<ClaveDescripcion> getCarterasList() {
		return carterasList;
	}

	public void setCarterasList(List<ClaveDescripcion> carterasList) {
		this.carterasList = carterasList;
	}

	public List<SqlConsultaCobranza> getResumenCobranzaList() {
		return resumenCobranzaList;
	}

	public void setResumenCobranzaList(List<SqlConsultaCobranza> resumenCobranzaList) {
		this.resumenCobranzaList = resumenCobranzaList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public String getPropietarioDescripcion() {
		return propietarioDescripcion;
	}

	public void setPropietarioDescripcion(String propietarioDescripcion) {
		this.propietarioDescripcion = propietarioDescripcion;
	}

	public List<ClaveDescripcion> getPropietariosList() {
		return propietariosList;
	}

	public void setPropietariosList(List<ClaveDescripcion> propietariosList) {
		this.propietariosList = propietariosList;
	}

	public String getChkCompleto() {
		return chkCompleto;
	}

	public void setChkCompleto(String chkCompleto) {
		this.chkCompleto = chkCompleto;
	}

}
