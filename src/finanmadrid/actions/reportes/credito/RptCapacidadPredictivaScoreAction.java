package finanmadrid.actions.reportes.credito;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.credito.ReporteCapacidadPredictivaScoreService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.ReporteCapacidadPredictivaScoreForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlCapacidadPredictivaScore;

/**
 * Controlador de pantalla "Reporte Capacidad Predictiva Score"
 * 
 * Responsable: Riesgos 
 * 
 * @author MCHAVEZ
 *
 */

public class RptCapacidadPredictivaScoreAction extends MenuSiafaAction {

	private ReporteCapacidadPredictivaScoreService reporteCapacidadPredictivaScoreManejador; 
	
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteCapacidadPredictivaScoreForm forma = (ReporteCapacidadPredictivaScoreForm) form;
		
		List<SqlCapacidadPredictivaScore> capacidadPredictivaScore = reporteCapacidadPredictivaScoreManejador.lstCapacidadPredictivaScore(forma.getCboPeriodo());

		generadorExcel.generarArchivo(Archivos.CAPACIDAD_PREDICTIVA_SCORE, response, capacidadPredictivaScore);
		
		forma.setForward(null);
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteCapacidadPredictivaScoreForm forma = (ReporteCapacidadPredictivaScoreForm) form;
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
	}

	public void setReporteCapacidadPredictivaScoreManejador(ReporteCapacidadPredictivaScoreService reporteCapacidadPredictivaScoreManejador) {
		this.reporteCapacidadPredictivaScoreManejador = reporteCapacidadPredictivaScoreManejador;
	}

	
	
}
