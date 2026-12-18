package finanmadrid.forms.procesos.cierre.comisiones.apertura;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

public class ProvisionComisionAperturaForm extends BaseForm {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<CatPeriodosContables> periodosContables;
	private long periodoSelected;

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	public long getPeriodoSelected() {
		return periodoSelected;
	}

	public void setPeriodoSelected(long periodoSelected) {
		this.periodoSelected = periodoSelected;
	}

}
