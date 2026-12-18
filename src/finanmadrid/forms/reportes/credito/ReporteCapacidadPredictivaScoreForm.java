package finanmadrid.forms.reportes.credito;

import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
/**
 * 
 * @author MCHAVEZ
 * @since 13/Dic/2017
 * @version 1.0
 *
 */
@SuppressWarnings("serial")
public class ReporteCapacidadPredictivaScoreForm extends ReportesSiafaForm {

	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables;
	
	{
		setNombreSubPantalla("Capacidad Predictiva Score");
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
