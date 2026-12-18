package finanmadrid.forms.reportes.regulatorios;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

@SuppressWarnings("serial")
public class ReporteCnbvForm extends ReportesSiafaForm {

	private Long cboPeriodo;
	private String cboSeries;
	private Long cboReportes;
	private String cboFormato;
	
	private List<ClaveDescripcion> catCnbvReportes = new ArrayList<ClaveDescripcion>();
	private List<CatPeriodosContables>  periodosContables = new ArrayList<CatPeriodosContables>();
	
	
	private String indice;
	
	public String getIndice() {
		return indice;
	}

	public void setIndice(String indice) {
		this.indice = indice;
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

	public Long getCboReportes() {
		return cboReportes;
	}

	public void setCboReportes(Long cboReportes) {
		this.cboReportes = cboReportes;
	}

	public List<ClaveDescripcion> getCatCnbvReportes() {
		return catCnbvReportes;
	}

	public void setCatCnbvReportes(List<ClaveDescripcion> catCnbvReportes) {
		this.catCnbvReportes = catCnbvReportes;
	}

	public String getCboSeries() {
		return cboSeries;
	}

	public void setCboSeries(String cboSeries) {
		this.cboSeries = cboSeries;
	}

	public String getCboFormato() {
		return cboFormato;
	}

	public void setCboFormato(String cboFormato) {
		this.cboFormato = cboFormato;
	}
	
	
}
