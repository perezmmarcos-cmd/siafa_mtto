package finanmadrid.forms.reportes.credito;

import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
/**
 * 
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class ReporteExcepcionesForm extends ReportesSiafaForm {

	
	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables;
	
	{
		setNombreSubPantalla("Causas de Excepción");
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

}
