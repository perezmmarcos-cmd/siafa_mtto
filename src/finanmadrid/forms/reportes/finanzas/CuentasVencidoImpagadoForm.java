package finanmadrid.forms.reportes.finanzas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;


@SuppressWarnings("serial")
public class CuentasVencidoImpagadoForm extends ReportesSiafaForm {

	private Long cboPeriodoIni;

	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();

	private Long[] cboPropietario;
	private List<ClaveDescripcion> lstPropietario = new ArrayList<ClaveDescripcion>();

	private String cboConcepto;
	private List<NombreValor> conceptosList = new ArrayList<NombreValor>();
	
	
	public Long getCboPeriodoIni() {
		return cboPeriodoIni;
	}
	public void setCboPeriodoIni(Long cboPeriodoIni) {
		this.cboPeriodoIni = cboPeriodoIni;
	}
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
	public Long[] getCboPropietario() {
		return cboPropietario;
	}
	public void setCboPropietario(Long[] cboPropietario) {
		this.cboPropietario = cboPropietario;
	}
	public List<ClaveDescripcion> getLstPropietario() {
		return lstPropietario;
	}
	public void setLstPropietario(List<ClaveDescripcion> lstPropietario) {
		this.lstPropietario = lstPropietario;
	}
	public String getCboConcepto() {
		return cboConcepto;
	}
	public void setCboConcepto(String cboConcepto) {
		this.cboConcepto = cboConcepto;
	}
	public List<NombreValor> getConceptosList() {
		return conceptosList;
	}
	public void setConceptosList(List<NombreValor> conceptosList) {
		this.conceptosList = conceptosList;
	}

	
}
