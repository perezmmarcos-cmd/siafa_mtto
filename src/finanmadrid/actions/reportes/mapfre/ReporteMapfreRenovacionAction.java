package finanmadrid.actions.reportes.mapfre;

import java.util.ArrayList;
import java.util.Date;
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
import finanmadrid.forms.reportes.mapfre.ReporteMapfreRenovacionForm;
import finanmadrid.persistencia.filters.reportes.ReporteMapfreRenovacionFisicasSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteMapfreRenovacionMoralesSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteProxLiquidarSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.ReporteMapfreRenovaciones;
import finanmadrid.persistencia.pojo.reportes.ReporteProxLiquidar;
import finanmadrid.xls.procesos.reportes.ReporteMapfreRenovacionXLS;
/**
 * Reporte Mapfre Renovaciones
 * @version 1.0 05/01/2015
 * @author MCHAVEZ
 *
 */
public class ReporteMapfreRenovacionAction extends MenuSiafaAction {
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteMapfreRenovacionForm forma = (ReporteMapfreRenovacionForm) form;
		
		if ("MapfreRenovaciones".equals(forma.getSubOp())) {	
			String fecha =forma.getFechaInicio(); 
				
			ReporteMapfreRenovacionFisicasSqlFilter filterFisicas = new ReporteMapfreRenovacionFisicasSqlFilter(fecha);
			List <ReporteMapfreRenovaciones> listaFis = (List<ReporteMapfreRenovaciones>) getFilterService().findBySqlFilter(filterFisicas);
	
			ReporteMapfreRenovacionMoralesSqlFilter filterMorales = new ReporteMapfreRenovacionMoralesSqlFilter(fecha);
			List <ReporteMapfreRenovaciones> listaMor = (List<ReporteMapfreRenovaciones>) getFilterService().findBySqlFilter(filterMorales);
			
			List <ReporteMapfreRenovaciones> listaFinal = new ArrayList<ReporteMapfreRenovaciones>();
			listaFinal.addAll(listaFis);
			listaFinal.addAll(listaMor);
			
			if (listaFinal == null || listaFinal.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			String nameArchivo = "CIFRAS MAPFRE RENOVACION "+new Date();
			ReporteMapfreRenovacionXLS xls = new ReporteMapfreRenovacionXLS(listaFinal);
			xls.setSubirRespons(true);
			xls.setContCol(42);
			xls.generarExcel(request, response, "", "",nameArchivo);
		} else if ("CreditosPreautorizados".equals(forma.getSubOp())) {	
			ReporteProxLiquidarSqlFilter filter = new ReporteProxLiquidarSqlFilter("");

			List <ReporteProxLiquidar> listaContratos = (List <ReporteProxLiquidar>) getFilterService().findBySqlFilter(filter);
			
			if (listaContratos == null || listaContratos.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			generadorExcel.generarArchivo(Archivos.PREAUTORIZADOS, response, listaContratos);
		}
	
		forma.setForward(null);
	}
	
	@Override
	public void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteMapfreRenovacionForm forma = (ReporteMapfreRenovacionForm) form;
				
		
		
		 
		forma.setForward(null);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteMapfreRenovacionForm forma = (ReporteMapfreRenovacionForm) form;
		
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setCmbPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.desc("idPropietario")));
	}

}

