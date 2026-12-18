package finanmadrid.forms.regulatorios;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCResumen;

/**
 * @author jevega
 * @author AMARROQUIN
 *
 */
public class EPRCForm extends RegulatoriosSiafaForm {
	
	private static final long serialVersionUID = -8621634430986858920L;

	private String msj = "";
	
	
	private Long tipoCartera;
	private Long periodo;
	private Long propietario;
	
	private String periodoDescripcion;
	private String carteraDescripcion;
	private String propietarioDescripcion;
	
	private List<ClaveDescripcion> periodosList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> carterasList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> propietariosList = new ArrayList<ClaveDescripcion>();
	private List<SqlEPRCResumen> resumenReservasList = new ArrayList<SqlEPRCResumen>();
	
	public EPRCForm() {
		super();
	}

	public EPRCForm(String msj, Long tipoCartera, Long periodo, Long propietario, String periodoDescripcion, String carteraDescripcion, String propietarioDescripcion, List<ClaveDescripcion> periodosList, List<ClaveDescripcion> carterasList, List<ClaveDescripcion> propietariosList,
			List<SqlEPRCResumen> resumenReservasList) {
		super();
		this.msj = msj;
		this.tipoCartera = tipoCartera;
		this.periodo = periodo;
		this.propietario = propietario;
		this.periodoDescripcion = periodoDescripcion;
		this.carteraDescripcion = carteraDescripcion;
		this.propietarioDescripcion = propietarioDescripcion;
		this.periodosList = periodosList;
		this.carterasList = carterasList;
		this.propietariosList = propietariosList;
		this.resumenReservasList = resumenReservasList;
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

	public List<SqlEPRCResumen> getResumenReservasList() {
		return resumenReservasList;
	}

	public void setResumenReservasList(List<SqlEPRCResumen> resumenReservasList) {
		this.resumenReservasList = resumenReservasList;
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

	public List<ClaveDescripcion> getPropietariosList() {
		return propietariosList;
	}

	public void setPropietariosList(List<ClaveDescripcion> propietariosList) {
		this.propietariosList = propietariosList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
