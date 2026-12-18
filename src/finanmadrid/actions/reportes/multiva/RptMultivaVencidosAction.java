package finanmadrid.actions.reportes.multiva;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.multiva.RptMultivaVencidosForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.reportes.RptMultivaVencidosSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.SqlRptMultivaVencidos;

/**
 * Controlador de pantalla "Reporte  Multiva Vencidos"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author AMARROQUIN
 * @version 1.0 03/06/2015
 *
 */
@SuppressWarnings("unchecked")
public class RptMultivaVencidosAction extends MenuSiafaAction {
	


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptMultivaVencidosForm forma = (RptMultivaVencidosForm) form;
		
		SqlFilter sqlFilter = new  RptMultivaVencidosSqlFilter(forma.getPeriodo());
		List<SqlRptMultivaVencidos> vencidosList = (List<SqlRptMultivaVencidos>) getFilterService().findBySqlFilter(sqlFilter);

		generadorExcel.generarArchivo(Archivos.MULTIVA_VENCIDOS, response, vencidosList);
		
		forma.setForward(null);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptMultivaVencidosForm forma = (RptMultivaVencidosForm) form;
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
	}
	



}
