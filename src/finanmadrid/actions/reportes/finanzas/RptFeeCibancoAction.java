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
import org.fmm.logger.RegistroTiempos;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.logger.impl.ProcesosLog;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.finanzas.RptFeeCIBancoForm;
import finanmadrid.persistencia.filters.reportes.contabilidad.RptFeeConsolidadoSqlFilter;
import finanmadrid.persistencia.filters.reportes.contabilidad.RptFeeDetalleSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlRptFeeConsolidado;
import finanmadrid.persistencia.pojo.reportes.SqlRptFeeDetalle;

/**
 * Controlador de pantalla "Reporte FEE CI Banco"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author MPEREZ
 *
 */
@SuppressWarnings("unchecked")
public class RptFeeCibancoAction extends MenuSiafaAction {
	
	private Log log = LogFactory.getInstance(RptFeeCibancoAction.class);

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptFeeCIBancoForm forma = (RptFeeCIBancoForm) form;
			
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
		/*El requerimeinto pide que se cree el rango como periodo inicial al periodo seleccionado menos 14 y como periodo final al periodo seleccionado mas 1 
		 * 
		 * Sin embargo en el reporte el rango se muestra como periodo inicial al periodo seleccionado menos 15 y como periodo final al periodo seleccionado
		*/
		
		List <FmatfTCatPropietario> listProp = new ArrayList<FmatfTCatPropietario>();
		catPeriodosContables.getIdPeriodo();
		Long periodoSel = catPeriodosContables.getIdPeriodo();
		Long periodoIni  = catPeriodosContables.getIdPeriodo() - 15;
		if(periodoIni <= 0L)
			periodoIni=1L;
		
		CatPeriodosContables catPeriodoIni = (CatPeriodosContables) getSiafaManejador().findById(periodoIni+1, CatPeriodosContables.class);
		
//		String cad = "";
//				for (Long propietario : forma.getCboPropietario()) {
//			cad += propietario.toString()+",";
//		}
//		cad = cad.substring(0, cad.length() - 1);
//		String condicion = "idPropietario in ("+ cad +")";
//		List <FmatfTCatPropietario> listProp =  (List<FmatfTCatPropietario>) getSiafaManejador().findByWhere(condicion, FmatfTCatPropietario.class);
		
		if(forma.getCboPropietario().equals(0L)){
			listProp =  (List<FmatfTCatPropietario>) getSiafaManejador().findAll(FmatfTCatPropietario.class, "idPropietario");
			listProp.remove(0);			
		}else{
			listProp =  (List<FmatfTCatPropietario>) getSiafaManejador().findByProperty("idPropietario", forma.getCboPropietario(), FmatfTCatPropietario.class);
		}
		
		//List <FmatfTCatPropietario> listProp =  (List<FmatfTCatPropietario>) getSiafaManejador().findAll(FmatfTCatPropietario.class, "idPropietario");
		//listProp.remove(0);
		
		
		List<SqlRptFeeDetalle> contenidoListDet = new ArrayList<SqlRptFeeDetalle>();
		RptFeeConsolidadoSqlFilter filterConsolidado = null;
		RptFeeDetalleSqlFilter filterDetalle = null;
 
		//filterDetalle = new RptFeeDetalleSqlFilter(periodoSel.intValue(), forma.getCboPropietario());
		filterDetalle = new RptFeeDetalleSqlFilter(periodoSel.intValue(),forma.getCboPropietario());
		
		RegistroTiempos tiempo = new RegistroTiempos("CONSULTA DETALLE","REPORTE FEE");
		contenidoListDet = (List<SqlRptFeeDetalle>) getFilterService().findBySqlFilter(filterDetalle); 
		tiempo.imprimirConTiempos();
		
		
		System.out.println("Total detalle:"+ contenidoListDet.size());
		
		Map<String,List<?>> contenidoFeeMap = new HashMap<String, List<?>>();
		contenidoFeeMap.put(ArchivosExcelHoja.FEE_CIBANCO_DETALLE.getTitulo(),contenidoListDet);
		
		log.info("TERMINA CONSULTA DETALLE: ",ProcesosLog.INICIALIZAR_PANTALLA);
		
		
		log.info("INICIO CONSULTA CONSOLIDADO: ",ProcesosLog.INICIALIZAR_PANTALLA);
		
		List<SqlRptFeeConsolidado> contenidoListNew = new ArrayList<SqlRptFeeConsolidado>();
		List<SqlRptFeeConsolidado> contenidoListComp = new ArrayList<SqlRptFeeConsolidado>();
		Date fechaPeriodo = FechaUtil.obtenerFechaPeriodo(catPeriodoIni.getPeriodo());
		int mesesRango =16;
		
		
		tiempo = new RegistroTiempos("CONSULTA CONSOLIDADO","REPORTE FEE");
		for(FmatfTCatPropietario propietario: listProp){
			
			filterConsolidado = new RptFeeConsolidadoSqlFilter(propietario.getIdPropietario(), periodoIni.intValue(),periodoSel.intValue() );
			contenidoListNew = (List<SqlRptFeeConsolidado>) getFilterService().findBySqlFilter(filterConsolidado);
			contenidoListComp.addAll(contenidoListNew);
		}
		contenidoFeeMap.put(ArchivosExcelHoja.FEE_CIBANCO.getTitulo(),contenidoListComp);
		tiempo.imprimirConTiempos();

		log.info("TERMINA CONSULTA CONSOLIDADO: ",ProcesosLog.INICIALIZAR_PANTALLA);
		
		System.out.println("Total consolidado:"+ contenidoListComp.size());
		
		log.info("INICIO GENERA REPORTE FEE: ",ProcesosLog.INICIALIZAR_PANTALLA);
		
		tiempo = new RegistroTiempos("GENERA REPORTE","REPORTE FEE");
		generadorExcel.generarArchivo(Archivos.FEE_CIBANCO, response, contenidoFeeMap,fechaPeriodo,mesesRango,listProp); 
		tiempo.imprimirConTiempos();
		
		
		log.info("TERMINA GENERA REPORTE FEE: ",ProcesosLog.INICIALIZAR_PANTALLA);
		
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptFeeCIBancoForm forma = (RptFeeCIBancoForm) form;
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		forma.setLstPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));
		forma.getLstPropietario().remove(0);
		ClaveDescripcion cveDesc = new ClaveDescripcion(0L, "TODOS");
		forma.getLstPropietario().add(cveDesc);
		
		forma.getConceptosList().add(new NombreValor(ArchivosExcelHoja.GE_COM_APERTURA.getTitulo(), "COM_APERTURA"));
		forma.getConceptosList().add(new NombreValor(ArchivosExcelHoja.GE_MORATORIOS.getTitulo(), "MORATORIOS"));
		forma.getConceptosList().add(new NombreValor(ArchivosExcelHoja.GE_INTERESES.getTitulo(), "INTERESES"));
		
	}


	
}
