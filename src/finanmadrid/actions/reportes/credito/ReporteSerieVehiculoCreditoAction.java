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
import finanmadrid.forms.reportes.credito.ReporteSerieVehiculoCreditoForm;
import finanmadrid.persistencia.filters.credito.ReporteSerieVehiculoCarteraVivaSqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteSerieVehiculoCredito;
import finanmadrid.xls.procesos.reportes.ReporteSerieVehiculoCreditoXLS;

@SuppressWarnings("unchecked")
public class ReporteSerieVehiculoCreditoAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReporteSerieVehiculoCreditoAction.class);

	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException, ArchivoException {
		ReporteSerieVehiculoCreditoForm forma = (ReporteSerieVehiculoCreditoForm) form;
		getReporte(forma, request, response);
		forma.setForward(null);
	}

	private void getReporte(ReporteSerieVehiculoCreditoForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		log.debug(form.getUser().getUsuario() + ": Generando Reporte Liquidados");
		try {

			
			ReporteSerieVehiculoCarteraVivaSqlFilter  filter =new ReporteSerieVehiculoCarteraVivaSqlFilter(form.getFechaInicio(),form.getFechaFin());
			List <SqlReporteSerieVehiculoCredito> lista = (List <SqlReporteSerieVehiculoCredito>) filterService.findBySqlFilter(filter);
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteSerieVehiculoCreditoXLS reporte = new ReporteSerieVehiculoCreditoXLS(lista);
			reporte.generarExcel(request, response, "", "", "ReporteSerieVehiculoCreditoXLS");
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar  ReporteSerieVehiculoCarteraViva");
		}
	}



	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		
	}
	

}
