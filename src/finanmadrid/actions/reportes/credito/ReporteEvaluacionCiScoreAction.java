package finanmadrid.actions.reportes.credito;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.ReporteEvaluacionCiScoreForm;
import finanmadrid.persistencia.filters.credito.ReporteEvaluacionCiScoreSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.reportes.ReporteEvaluacionCiScore;
import finanmadrid.xls.procesos.reportes.ReporteEvaluacionCiScoreXLS;

@SuppressWarnings("unchecked")
public class ReporteEvaluacionCiScoreAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReporteEvaluacionCiScoreAction.class);

	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException, ArchivoException {
		ReporteEvaluacionCiScoreForm forma = (ReporteEvaluacionCiScoreForm) form;
		getReporte(forma, request, response);
		forma.setForward(null);
	}

	private void getReporte(ReporteEvaluacionCiScoreForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		log.debug(form.getUser().getUsuario() + ": Generando ReporteEvaluacionCiScoreAction");
		try {

			CatParametros catParametrosRepetitivos = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);

			ReporteEvaluacionCiScoreSqlFilter  filter =new ReporteEvaluacionCiScoreSqlFilter(form.getFechaInicio(),form.getFechaFin(),catParametrosRepetitivos.getValor());
			List <ReporteEvaluacionCiScore> lista = (List <ReporteEvaluacionCiScore>) filterService.findBySqlFilter(filter);
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteEvaluacionCiScoreXLS reporte = new ReporteEvaluacionCiScoreXLS(lista,catParametrosRepetitivos.getValor());
			reporte.generarExcel(request, response, "", "", "ReporteEvaluacionCiScoreXLS");
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar ReporteEvaluacionCiScoreXLS");
		}
	}



	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		
	}
	

}
