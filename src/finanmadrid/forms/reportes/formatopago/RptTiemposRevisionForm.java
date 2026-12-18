package finanmadrid.forms.reportes.formatopago
;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.SqlReporteTiemposRevision;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class RptTiemposRevisionForm extends ReportesSiafaForm {
	
	private static final long serialVersionUID = 1L;
	
	private Long mes;
	private List<SqlReporteTiemposRevision> lstBitacora = new ArrayList<SqlReporteTiemposRevision>();
	private List<CatPeriodosContables> periodosContables;

	public Long getMes() {
		return mes;
	}

	public void setMes(Long mes) {
		this.mes = mes;
	}

	public List<SqlReporteTiemposRevision> getLstBitacora() {
		return lstBitacora;
	}

	public void setLstBitacora(List<SqlReporteTiemposRevision> lstBitacora) {
		this.lstBitacora = lstBitacora;
	}

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}
	


}
