package finanmadrid.forms.reportes.comerciales
;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class RptHistoriaSolicitudesForm extends ReportesSiafaForm {
	
	private static final long serialVersionUID = 8172937729140455209L;
	
	private Long cboPeriodoInicio;
	private Long cboPeriodoFin;
	private List<ClaveDescripcion> lstPeriodos = new ArrayList<ClaveDescripcion>();

	{
		setNombreSubPantalla("Historia Solicitudes");
	}
	
	public Long getCboPeriodoInicio() {
		return cboPeriodoInicio;
	}

	public void setCboPeriodoInicio(Long cboPeriodoInicio) {
		this.cboPeriodoInicio = cboPeriodoInicio;
	}

	public Long getCboPeriodoFin() {
		return cboPeriodoFin;
	}

	public void setCboPeriodoFin(Long cboPeriodoFin) {
		this.cboPeriodoFin = cboPeriodoFin;
	}

	public List<ClaveDescripcion> getLstPeriodos() {
		return lstPeriodos;
	}

	public void setLstPeriodos(List<ClaveDescripcion> lstPeriodos) {
		this.lstPeriodos = lstPeriodos;
	}

}
