package finanmadrid.forms.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
/**
 * 
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class ReportesCarteraForm extends ReportesSiafaForm {

	
	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables;
	
	private Long cboPropietario;
	private List<ClaveDescripcion> propietariosList  = new ArrayList<ClaveDescripcion>();
	
	private Long cboFuenteDatos;
	private List<ClaveDescripcion> fuenteDatosList;
	
	private Long cboEstatusGrupo;
	private List<ClaveDescripcion> estatusGruposList = new ArrayList<ClaveDescripcion>();

	{
		setNombreReporte("Cartera de Datos");
	}
	
	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	public Long getCboPeriodo() {
		return cboPeriodo;
	}

	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}

	public Long getCboFuenteDatos() {
		return cboFuenteDatos;
	}

	public void setCboFuenteDatos(Long cboFuenteDatos) {
		this.cboFuenteDatos = cboFuenteDatos;
	}

	public List<ClaveDescripcion> getFuenteDatosList() {
		return fuenteDatosList;
	}

	public void setFuenteDatosList(List<ClaveDescripcion> fuenteDatosList) {
		this.fuenteDatosList = fuenteDatosList;
	}

	public Long getCboPropietario() {
		return cboPropietario;
	}

	public void setCboPropietario(Long cboPropietario) {
		this.cboPropietario = cboPropietario;
	}

	public List<ClaveDescripcion> getPropietariosList() {
		return propietariosList;
	}

	public void setPropietariosList(List<ClaveDescripcion> propietariosList) {
		this.propietariosList = propietariosList;
	}

	public Long getCboEstatusGrupo() {
		return cboEstatusGrupo;
	}

	public void setCboEstatusGrupo(Long cboEstatusGrupo) {
		this.cboEstatusGrupo = cboEstatusGrupo;
	}

	public List<ClaveDescripcion> getEstatusGruposList() {
		return estatusGruposList;
	}

	public void setEstatusGruposList(List<ClaveDescripcion> estatusGruposList) {
		this.estatusGruposList = estatusGruposList;
	}


}
