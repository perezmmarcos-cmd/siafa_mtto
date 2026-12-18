package finanmadrid.actions.reportes.regulatorios;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.regulatorios.CalificacionCarteraBaseForm;
import finanmadrid.persistencia.filters.regulatorios.eprc.CalificacionCarteraBaseSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlCalificacionCarteraBase;
import finanmadrid.xls.procesos.reportes.CalificacionCarteraBaseXLS;

/**
 * Controlador de pantalla "Reporte Calificacion de Cartera"
 * 
 * Responsable: Crédito 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class CalificacionCarteraBaseAction extends MenuSiafaAction {

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		CalificacionCarteraBaseForm forma = (CalificacionCarteraBaseForm) form;
				
		CalificacionCarteraBaseSqlFilter filter = new CalificacionCarteraBaseSqlFilter(forma.getCboPeriodo(),forma.getComboCartera());
		List<SqlCalificacionCarteraBase> eprcList = (List<SqlCalificacionCarteraBase>) getFilterService().findBySqlFilter(filter);
		if (eprcList == null || eprcList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		CalificacionCarteraBaseXLS xls = new CalificacionCarteraBaseXLS(eprcList);
		xls.generarExcel(request, response, "", "", "CalificacionCarteraBase");
		
		forma.setForward(null);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CalificacionCarteraBaseForm forma = (CalificacionCarteraBaseForm) form;
		
		List<FmatfTCatTiposCartera> catTiposCartera = (List<FmatfTCatTiposCartera>) getCatalogosService().findCatalog(FmatfTCatTiposCartera.class, Order.desc("descripcion"));
		forma.setTipoCarteraList(catTiposCartera);
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
	}
	

}
