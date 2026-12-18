package finanmadrid.forms.reportes.credito;

import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
/**
 * 
 * @author MCHAVEZ
 * @since 19/Ene/2018
 * @version 1.0
 *
 */
@SuppressWarnings("serial")
public class ReporteCatalogoUnicoProductosForm extends ReportesSiafaForm {

	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables;
	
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
