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
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.RptCiScoreForm;
import finanmadrid.persistencia.filters.credito.ReporteCiScoreSqlFilter;
import finanmadrid.persistencia.pojo.SqlRptCiScore;
import finanmadrid.xls.procesos.reportes.RptCiScoreXLS;

@SuppressWarnings("unchecked")
public class RptCiScoreAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(RptCiScoreAction.class);

	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException, ArchivoException {
		RptCiScoreForm forma = (RptCiScoreForm) form;
		getReporte(forma, request, response);
		forma.setForward(null);
	}

	private void getReporte(RptCiScoreForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		log.debug(form.getUser().getUsuario() + ": Generando Reporte RptCiScoreAction");
		try {

			
			ReporteCiScoreSqlFilter  filter =new ReporteCiScoreSqlFilter(form.getFechaInicio(),form.getFechaFin());
			List <SqlRptCiScore> lista = (List <SqlRptCiScore>) filterService.findBySqlFilter(filter);
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			RptCiScoreXLS reporte = new RptCiScoreXLS(lista);
			reporte.generarExcel(request, response, "", "", "RptCiScore");
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar  RptCiScore");
		}
	}



	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		
	}
	

}
