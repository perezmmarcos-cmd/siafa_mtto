package finanmadrid.actions.reportes.comerciales;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.comerciales.ReporteSegurosForm;
import finanmadrid.persistencia.filters.reportes.ReporteSegurosSqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteSeguros;
import finanmadrid.xls.procesos.reportes.ReporteSegurosXLS;

@SuppressWarnings("unchecked")
public class ReporteSegurosAction extends MenuSiafaAction {

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReporteSegurosForm forma = (ReporteSegurosForm) form;
		
		ReporteSegurosSqlFilter filter = new ReporteSegurosSqlFilter(forma.getFechaInicial(),forma.getFechaFinal());
		List <SqlReporteSeguros> contenidoList= (List <SqlReporteSeguros>) getFilterService().findBySqlFilter(filter);

		if (contenidoList == null || contenidoList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		ReporteSegurosXLS xls = new ReporteSegurosXLS(contenidoList);
		xls.generarExcel(request, response, "", "", "ReportesDiario");
			
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) {
	}
}
