package finanmadrid.forms.reportes.finanzas;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;


@SuppressWarnings("serial")
public class RptInteresesDiferidosForm extends BaseForm {
	
	private FormFile archivoRechazados;
	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();

	
	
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

	public FormFile getArchivoRechazados() {
		return archivoRechazados;
	}

	public void setArchivoRechazados(FormFile archivoRechazados) {
		this.archivoRechazados = archivoRechazados;
	}
	
	

	
}
