package finanmadrid.actions.reportes.multiva;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.multiva.RptMovimientosDiariosForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.reportes.RptMultivaMovimientosDiariosSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.SqlRptMultivaMovimientosDiarios;


/**
 * Controlador de pantalla "Reportes Multiva Movimientos Diarios "
 * 
 * Responsable: Administracion y Finanzas
 * 
 * @author AMARROQUIN
 * @version 1.0 03/06/2015 - Version inicial
 * 
 */
@SuppressWarnings("unchecked")
public class RptMultivaMovimientosDiariosAction extends MenuSiafaAction {
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptMovimientosDiariosForm forma = (RptMovimientosDiariosForm) form;
			
		SqlFilter sqlFilter = new  RptMultivaMovimientosDiariosSqlFilter(forma.getPeriodo(), Parser.mkDate(forma.getFechaInicio()), Parser.mkDate(forma.getFechaFin()));
		List<SqlRptMultivaMovimientosDiarios> movimientosList = (List<SqlRptMultivaMovimientosDiarios>) getFilterService().findBySqlFilter(sqlFilter);
		
		if (movimientosList == null || movimientosList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.MULTIVA_MOVIMIENTOS_DIARIOS, response, movimientosList);
		
		forma.setForward(null);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptMovimientosDiariosForm forma = (RptMovimientosDiariosForm) form;
		try {
			forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		
	}
	
}
