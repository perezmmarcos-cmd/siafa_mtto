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
import finanmadrid.forms.reportes.credito.RptAnalisisCarteraForm;
import finanmadrid.persistencia.filters.credito.ReporteAnalisisCarteraSqlFilter;
import finanmadrid.persistencia.pojo.SqlRptAnalisisCartera;

@SuppressWarnings("unchecked")
public class RptAnalisisCarteraAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(RptAnalisisCarteraAction.class);

	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException, ArchivoException {
		RptAnalisisCarteraForm forma = (RptAnalisisCarteraForm) form;
		getReporte(forma, request, response);
		forma.setForward("EXITO");
	}

	private void getReporte(RptAnalisisCarteraForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		RptAnalisisCarteraForm forma = (RptAnalisisCarteraForm) form;
		log.debug(form.getUser().getUsuario() + ": Generando RptAnalisisCarteraAction");
		try {

			
			ReporteAnalisisCarteraSqlFilter  filter =new ReporteAnalisisCarteraSqlFilter(form.getFechaInicio(),form.getFechaFin());
			List <SqlRptAnalisisCartera> lista = (List <SqlRptAnalisisCartera>) filterService.findBySqlFilter(filter);
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			forma.setListaAnalisis(lista);
			forma.setForward("EXITO");
//			
//			RptAnalisisCarteraXLS reporte = new RptAnalisisCarteraXLS(lista);
//			reporte.generarExcel(request, response, "", "", "RptAnalisisCarter");
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar  RptAnalisisCartera");
		}
	}



	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		
	}
	

}
