package finanmadrid.forms.reportes.seguros;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/**
 * @author MCHAVEZ 13/10/2016
 * @version 1.0
 */
public class RptCarteraSegurosForm extends ReportesSiafaForm {

	private static final long serialVersionUID = 1L;
		
	private Long mes;
	private String excel;
	private String version;
	
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();
	
	{
		setNombreSubPantalla("Cartera Seguros");
	}
	
	public Long getMes() {
		return mes;
	}

	public void setMes(Long mes) {
		this.mes = mes;
	}

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	public String getExcel() {
		return excel;
	}

	public void setExcel(String excel) {
		this.excel = excel;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	
}
