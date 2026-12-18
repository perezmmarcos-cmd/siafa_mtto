package finanmadrid.forms.reportes.credito
;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlReporteAvales;

/**
 * @author MCHAVEZ
 * @since 30/07/2019
 */
public class RptAvalesForm extends ReportesSiafaForm {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2905205862910159327L;
	
	
	private Long mes;
	private Long propietario;
	private List<CatPeriodosContables> periodosContables;
	private List<FmatfTCatPropietario> propietarios;
	private List<SqlReporteAvales> lstAvales = new ArrayList<SqlReporteAvales>();

	public Long getMes() {
		return mes;
	}

	public void setMes(Long mes) {
		this.mes = mes;
	}

	public Long getPropietario() {
		return propietario;
	}

	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	public List<FmatfTCatPropietario> getPropietarios() {
		return propietarios;
	}

	public void setPropietarios(List<FmatfTCatPropietario> propietarios) {
		this.propietarios = propietarios;
	}

	public List<SqlReporteAvales> getLstAvales() {
		return lstAvales;
	}

	public void setLstAvales(List<SqlReporteAvales> lstAvales) {
		this.lstAvales = lstAvales;
	}

}
