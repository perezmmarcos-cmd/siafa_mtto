package finanmadrid.forms.reportes.regulatorios;

import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/**
 * 
 * @author mpm
 *
 */

@SuppressWarnings("serial")
public class Reporte442Form extends ReportesSiafaForm {

	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables;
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

}
