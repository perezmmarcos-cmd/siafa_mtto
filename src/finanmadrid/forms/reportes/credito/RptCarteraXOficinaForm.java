package finanmadrid.forms.reportes.credito;

import java.util.ArrayList;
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
public class RptCarteraXOficinaForm extends ReportesSiafaForm {

	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();
	private String txtFechaInicio;
	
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
	
	public String getTxtFechaInicio() {
		return txtFechaInicio;
	}

	public void setTxtFechaInicio(String txtFechaInicio) {
		this.txtFechaInicio = txtFechaInicio;
	}
	
}
