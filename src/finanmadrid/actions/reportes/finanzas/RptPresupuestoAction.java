package finanmadrid.actions.reportes.finanzas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.criterion.Order;

import finanmadrid.actions.reportes.ReportesSiafaAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.reportes.RptFinanzasForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author amarroqu
 * 
 *
 */
@SuppressWarnings("unchecked")
public class RptPresupuestoAction extends ReportesSiafaAction {
	private static Log log = LogFactory.getLog(RptPresupuestoAction.class);
	
	private CatalogosService catalogosManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		RptFinanzasForm forma = (RptFinanzasForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(obtenerNombreUsuario(request.getSession())+": Ingresando a pantalla Reporte Presupuesto");
			forma.setForward(SiafaConstantes.EXITO);
		} catch (Exception e) {
			log.error("Al  ingresar a la  pantalla Reporte Presupuesto, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} finally {
			actualizarMenu(forma,request.getSession());
			llenaCombos(forma, request);
		}
		return mapping.findForward(forma.getForward());
	}


	public ActionForward generador(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		RptFinanzasForm forma = (RptFinanzasForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUser().getUsuario()+": Generando reporte Presupuesto ");
			forma.setForward(null);
			
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
			
//			RptGravadosExentosSqlFilter filter = new RptGravadosExentosSqlFilter(FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo()), forma.getCboCartera(), forma.getCveTipoPersnoa());
//			filter.setSort(" ope.fecha_activacion, ope.id_oper ", SortDirection.DESCENDENTE);
//			List<SqlReporteEPRC> contratosList = (List<SqlReporteEPRC>) getFilterService().findBySqlFilter(filter);
//
//			RptGravadosExentosXLS xls = new RptGravadosExentosXLS(contratosList);
//			FmatfTCatTiposCartera tipoPersona = (FmatfTCatTiposCartera) getSiafaManejador().findById(forma.getCveTipoPersnoa(), FmatfTCatTiposCartera.class);				
//			xls.generarExcel(request, response, "", "", "GravadosExentos_"+tipoPersona.getDescripcion()+"_"+catPeriodosContables.getPeriodo());
//			
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} finally {
			actualizarMenu(forma,request.getSession());
			llenaCombos(forma, request);
		}
		
		if (forma.getForward() != null) {
			return mapping.findForward(forma.getForward());	
		} else {
			return null;
		}
	}

	private void llenaCombos(RptFinanzasForm forma,HttpServletRequest request) {
		try {
			List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
			forma.setPeriodosContables(periodosContables);
			forma.setLstCartera(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));
			forma.setTipoPersonaList(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion"));
			
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
	}
	
	
	public void setCatalogosManejador(CatalogosService catalogosManejador) {
		this.catalogosManejador = catalogosManejador;
	}

}
