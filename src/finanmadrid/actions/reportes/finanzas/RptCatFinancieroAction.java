package finanmadrid.actions.reportes.finanzas;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.finanzas.RptCatFinancieroForm;
import finanmadrid.persistencia.filters.reportes.contabilidad.RptCatFinancieroSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlRptCatFinanciero;

@SuppressWarnings("unchecked")
public class RptCatFinancieroAction extends MenuSiafaAction {
	
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptCatFinancieroForm forma = (RptCatFinancieroForm) form;
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findUniqueByProperties(CatPeriodosContables.class , "abierto = ? ",AperturaConstantes.ACTIVO);
		List<SqlRptCatFinanciero> list = new ArrayList<SqlRptCatFinanciero>();
		
		if(forma.getCboPropietario() != null){
			RptCatFinancieroSqlFilter filter = new RptCatFinancieroSqlFilter(catPeriodosContables.getIdPeriodo(),forma.getCboPropietario());
			list = (List<SqlRptCatFinanciero>) getFilterService().findBySqlFilter(filter);
		}else{
			RptCatFinancieroSqlFilter filter = new RptCatFinancieroSqlFilter(catPeriodosContables.getIdPeriodo());
			list = (List<SqlRptCatFinanciero>) getFilterService().findBySqlFilter(filter);
		}
		
		generadorExcel.generarArchivo(Archivos.CAT_FINANCIERO, response, list);
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptCatFinancieroForm forma = (RptCatFinancieroForm) form;
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		forma.setLstPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));
	}

	
}
