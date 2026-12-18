package finanmadrid.forms.reportes.formatopago
;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.SqlReporteRechazos;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class RptRechazosForm extends ReportesSiafaForm {
	
	private static final long serialVersionUID = 1L;
	
	private Long mes;
	private List<SqlReporteRechazos> lstRechazos = new ArrayList<SqlReporteRechazos>();
	private List<CatPeriodosContables> periodosContables;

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

	public List<SqlReporteRechazos> getLstRechazos() {
		return lstRechazos;
	}

	public void setLstRechazos(List<SqlReporteRechazos> lstRechazos) {
		this.lstRechazos = lstRechazos;
	}


}
