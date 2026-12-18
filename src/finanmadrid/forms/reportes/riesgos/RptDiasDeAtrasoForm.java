package finanmadrid.forms.reportes.riesgos
;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.SqlReporteDiasDeAtraso;

/**
 * @author MCHAVEZ
 * @since 19/07/2017
 */
public class RptDiasDeAtrasoForm extends ReportesSiafaForm {
	
	private static final long serialVersionUID = 1L;
	
	private Long mes;
	private Long tipoCartera;
	private List<CatPeriodosContables> periodosContables;
	private List<FmatfTCatTiposCartera> tiposCartera;
	private List<SqlReporteDiasDeAtraso> lstDiasDeAtraso = new ArrayList<SqlReporteDiasDeAtraso>();

	public Long getMes() {
		return mes;
	}

	public void setMes(Long mes) {
		this.mes = mes;
	}

	public Long getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(Long tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	public List<FmatfTCatTiposCartera> getTiposCartera() {
		return tiposCartera;
	}

	public void setTiposCartera(List<FmatfTCatTiposCartera> tiposCartera) {
		this.tiposCartera = tiposCartera;
	}

	public List<SqlReporteDiasDeAtraso> getLstDiasDeAtraso() {
		return lstDiasDeAtraso;
	}

	public void setLstDiasDeAtraso(List<SqlReporteDiasDeAtraso> lstDiasDeAtraso) {
		this.lstDiasDeAtraso = lstDiasDeAtraso;
	}

}
