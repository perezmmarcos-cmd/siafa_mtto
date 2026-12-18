package finanmadrid.actions.reportes.finanzas;

import hildebrando.framework.util.FechaUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.finanzas.RptGravadosExentosForm;
import finanmadrid.persistencia.filters.reportes.contabilidad.RptGravadosExentosSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlRptGravadosExentos;

/**
 * Controlador de pantalla "Reporte IVA Gravadp y Exento"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class RptImpGravadosExentosAction extends MenuSiafaAction {
	
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptGravadosExentosForm forma = (RptGravadosExentosForm) form;
		
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodoIni(), CatPeriodosContables.class);
		Date fechafinPeriodoIni = FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo());
		
		catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
		Date fechafinPeriodo = FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo());
		
		int meses = FechaUtil.diferenciaMeses(fechafinPeriodoIni, fechafinPeriodo)+1;
		
		Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
		RptGravadosExentosSqlFilter filter = null;
		List<SqlRptGravadosExentos> contenidoList = new ArrayList<SqlRptGravadosExentos>();			
	
		filter = new RptGravadosExentosSqlFilter(fechafinPeriodo,meses, forma.getCboPropietario(), ArchivosExcelHoja.GE_INTERESES);
		contenidoList = (List<SqlRptGravadosExentos>) getFilterService().findBySqlFilter(filter);
		contenidoMap.put(ArchivosExcelHoja.GE_INTERESES.getTitulo(),contenidoList);
		
		filter = new RptGravadosExentosSqlFilter(fechafinPeriodo,meses, forma.getCboPropietario(), ArchivosExcelHoja.GE_COM_APERTURA);
		contenidoList = (List<SqlRptGravadosExentos>) getFilterService().findBySqlFilter(filter);
		contenidoMap.put(ArchivosExcelHoja.GE_COM_APERTURA.getTitulo(),contenidoList);

		filter = new RptGravadosExentosSqlFilter(fechafinPeriodo,meses, forma.getCboPropietario(), ArchivosExcelHoja.GE_MORATORIOS);
		contenidoList = (List<SqlRptGravadosExentos>) getFilterService().findBySqlFilter(filter);
		contenidoMap.put(ArchivosExcelHoja.GE_MORATORIOS.getTitulo(),contenidoList);
		
		if (contenidoMap.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.GRAVADOS_EXENTOS, response, contenidoMap,fechafinPeriodo,meses);
		
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptGravadosExentosForm forma = (RptGravadosExentosForm) form;
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		forma.setLstPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));
		
		forma.getConceptosList().add(new NombreValor(ArchivosExcelHoja.GE_COM_APERTURA.getTitulo(), "COM_APERTURA"));
		forma.getConceptosList().add(new NombreValor(ArchivosExcelHoja.GE_MORATORIOS.getTitulo(), "MORATORIOS"));
		forma.getConceptosList().add(new NombreValor(ArchivosExcelHoja.GE_INTERESES.getTitulo(), "INTERESES"));
		
	}


	
}
