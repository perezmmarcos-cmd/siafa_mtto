package finanmadrid.forms.reportes.finanzas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatProcesos;


@SuppressWarnings("serial")
public class FahForm extends ReportesSiafaForm {

	private String contrato;
	
	private Long cboTransaccion;
	private List<ClaveDescripcion> lstTransaccion = new ArrayList<ClaveDescripcion>();
	
	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();

	private Long cboProceso;
	private List<CatProcesos> procesosList = new ArrayList<CatProcesos>();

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

	public Long getCboProceso() {
		return cboProceso;
	}

	public void setCboProceso(Long cboProceso) {
		this.cboProceso = cboProceso;
	}

	public List<CatProcesos> getProcesosList() {
		return procesosList;
	}

	public void setProcesosList(List<CatProcesos> procesosList) {
		this.procesosList = procesosList;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public Long getCboTransaccion() {
		return cboTransaccion;
	}

	public void setCboTransaccion(Long cboTransaccion) {
		this.cboTransaccion = cboTransaccion;
	}

	public List<ClaveDescripcion> getLstTransaccion() {
		return lstTransaccion;
	}

	public void setLstTransaccion(List<ClaveDescripcion> lstTransaccion) {
		this.lstTransaccion = lstTransaccion;
	}

}
