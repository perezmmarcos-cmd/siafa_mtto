package finanmadrid.actions.reportes.finanzas;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.finanzas.CuentasVencidoImpagadoForm;
import finanmadrid.persistencia.filters.procesos.cierre.RptProvisionVencidosCuentasOrdenSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlRptCatFinanciero;

@SuppressWarnings("unchecked")
public class RptCuentasVencidoImpAction extends MenuSiafaAction {
	
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		CuentasVencidoImpagadoForm forma = (CuentasVencidoImpagadoForm) form;
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findUniqueByProperties(CatPeriodosContables.class , "idPeriodo = ? ",forma.getCboPeriodo());
		List<SqlRptCatFinanciero> list = new ArrayList<SqlRptCatFinanciero>();
		
		if(forma.getCboPropietario() != null){
			RptProvisionVencidosCuentasOrdenSqlFilter filter = new RptProvisionVencidosCuentasOrdenSqlFilter(catPeriodosContables.getIdPeriodo(),forma.getCboPropietario());
			RegistroTiempos tiempo = new RegistroTiempos("INTERESES_VENCIDOS_CUENTAS_ORDEN","CONSULTAR");
			tiempo.start();
				list = (List<SqlRptCatFinanciero>) getFilterService().findBySqlFilter(filter);
			tiempo.detener();
			tiempo.imprimir();			
		}else{
			RptProvisionVencidosCuentasOrdenSqlFilter filter = new RptProvisionVencidosCuentasOrdenSqlFilter(catPeriodosContables.getIdPeriodo());
			RegistroTiempos tiempo = new RegistroTiempos("INTERESES_VENCIDOS_CUENTAS_ORDEN","CONSULTAR");
			tiempo.start();
				list = (List<SqlRptCatFinanciero>) getFilterService().findBySqlFilter(filter);
			tiempo.detener();
			tiempo.imprimir();			
		}
		
		generadorExcel.generarArchivo(Archivos.CUENTAS_VENCIDO_IMPAGADO, response, list);
		forma.setForward(null);
	}
	

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CuentasVencidoImpagadoForm forma = (CuentasVencidoImpagadoForm) form;
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		forma.setLstPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));

	}
	
}
