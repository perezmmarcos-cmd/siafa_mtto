package finanmadrid.forms.reportes;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.persistencia.pojo.CatPeriodosContables;


@SuppressWarnings("serial")
public class RptFinanzasForm extends ReportesSiafaForm {

	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables;
	
	private Long[] cboCartera;
	private List<ClaveDescripcion> lstCartera;

	private Long cveTipoPersnoa;
	private List<ClaveDescripcion> tipoPersonaList;

	
	
	
	public Long getCboPeriodo() {
		return cboPeriodo;
	}

	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	public Long[] getCboCartera() {
		return cboCartera;
	}

	public void setCboCartera(Long[] cboCartera) {
		this.cboCartera = cboCartera;
	}

	public List<ClaveDescripcion> getLstCartera() {
		return lstCartera;
	}

	public void setLstCartera(List<ClaveDescripcion> lstCartera) {
		this.lstCartera = lstCartera;
	}

	public Long getCveTipoPersnoa() {
		return cveTipoPersnoa;
	}

	public void setCveTipoPersnoa(Long cveTipoPersnoa) {
		this.cveTipoPersnoa = cveTipoPersnoa;
	}

	public List<ClaveDescripcion> getTipoPersonaList() {
		return tipoPersonaList;
	}

	public void setTipoPersonaList(List<ClaveDescripcion> tipoPersonaList) {
		this.tipoPersonaList = tipoPersonaList;
	}

}
