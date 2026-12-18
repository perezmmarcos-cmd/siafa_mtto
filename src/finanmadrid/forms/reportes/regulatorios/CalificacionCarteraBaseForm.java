package finanmadrid.forms.reportes.regulatorios;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;

@SuppressWarnings("serial")
public class CalificacionCarteraBaseForm extends ReportesSiafaForm {

	
	private Long cboPeriodo;
	private Long comboCartera;
	private List<FmatfTCatTiposCartera> tipoCarteraList = new ArrayList<FmatfTCatTiposCartera>();
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();
	
	{
		setNombreSubPantalla("Calificación de Cartera Base");
	}
	
	public Long getComboCartera() {
		return comboCartera;
	}
	public void setComboCartera(Long comboCartera) {
		this.comboCartera = comboCartera;
	}
	
	public List<FmatfTCatTiposCartera> getTipoCarteraList() {
		if(tipoCarteraList ==null){
			tipoCarteraList = new ArrayList<FmatfTCatTiposCartera>();
		}
		return tipoCarteraList;
	}
	public void setTipoCarteraList(List<FmatfTCatTiposCartera> tipoCarteraList) {
		this.tipoCarteraList = tipoCarteraList;
	}
	public Long getCboPeriodo() {
		return cboPeriodo;
	}
	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}
	public List<CatPeriodosContables> getPeriodosContables() {
		if(periodosContables==null){
			periodosContables = new ArrayList<CatPeriodosContables>();
		}
		return periodosContables;
	}
	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	
}
