package finanmadrid.actions.reportes.cobranza;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.reportes.credito.ReporteCobranzaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.contabilidad.ReporteCobranzaSemForm;
import finanmadrid.persistencia.filters.reportes.ReporteCobranzaResumenSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranzaResumen;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranzaSem;
import finanmadrid.xls.procesos.reportes.ReporteCobranzaSemXLS;

/**
 * Controlador de pantalla "Reporte Cobranza Semanal"
 * 
 * Responsable: Tesoreria 
 * 
 * @author jeanvega
 *
 */
@SuppressWarnings("unchecked")
public class RptCobranzaSemAction extends MenuSiafaAction {
	
	private ReporteCobranzaService reporteCobranzaManejador;
	
	/***
	 * Metodo para generar reporte de Cobranza Semanal formato xls.
	 * 
	 */
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		ReporteCobranzaSemForm forma = (ReporteCobranzaSemForm) form;
			

		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findUniqueByProperty("abierto", "S", CatPeriodosContables.class);
		String periodo =  catPeriodosContables.getPeriodo();
		Integer anio = Integer.parseInt(periodo.substring(0, 4));
		Integer mes = Integer.parseInt(periodo.substring(4, 6)); 
		
		Calendar calInicio = Calendar.getInstance();		
		calInicio.set(anio, mes-1 , (1 - 1) );
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String fechaInicio = sdf.format(calInicio.getTime());
		calInicio.set(anio, mes-1 , 1);
		int ultDia = calInicio.getActualMaximum(Calendar.DAY_OF_MONTH);
		
		Calendar calFin = Calendar.getInstance(); 
		calFin.set(anio, mes-1, ultDia-1);
		String fechaFin = sdf.format(calFin.getTime());		
		
		List <ReporteCobranzaSem> lista = reporteCobranzaManejador.cobranzaSemanal(fechaInicio, fechaFin);
		
		if (lista == null || lista.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		String nameArchivo = "COBRANZA SEMANAL";
		ReporteCobranzaSemXLS xls = new ReporteCobranzaSemXLS(lista);
		xls.setSubirRespons(true);
		xls.setContCol(6);
		xls.generarExcel(request, response, "", "",nameArchivo);
		
		forma.setForward(null);
	}
	
	/**
	 * Consulta para visualizar el cuadro resumen de cobranza
	 *  
	 */
	private void muestraResumen(ActionForm form) throws FinanMadridException {
		ReporteCobranzaSemForm forma = (ReporteCobranzaSemForm) form;
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findUniqueByProperty("abierto", "S", CatPeriodosContables.class);
		String periodo =  catPeriodosContables.getPeriodo();
		Integer anio = Integer.parseInt(periodo.substring(0, 4));
		Integer mes = Integer.parseInt(periodo.substring(4, 6)); 
		
		Calendar calInicio = Calendar.getInstance();		
		calInicio.set(anio, mes-1 , (1 - 1) );
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String fechaInicio = sdf.format(calInicio.getTime());
		calInicio.set(anio, mes-1 , 1);
		int ultDia = calInicio.getActualMaximum(Calendar.DAY_OF_MONTH);
		
		Calendar calFin = Calendar.getInstance(); 
		calFin.set(anio, mes-1, ultDia-1);
		String fechaFin = sdf.format(calFin.getTime());	
		
		ReporteCobranzaResumenSqlFilter filterNR = new ReporteCobranzaResumenSqlFilter(fechaInicio, fechaFin); 
		List <ReporteCobranzaResumen> lista = (List<ReporteCobranzaResumen>) getFilterService().findBySqlFilter(filterNR);
		forma.setElementList(lista);
			
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException  {
		ReporteCobranzaSemForm forma = (ReporteCobranzaSemForm) form;
		muestraResumen(forma);
	}

	public void setReporteCobranzaManejador(ReporteCobranzaService reporteCobranzaManejador) {
		this.reporteCobranzaManejador = reporteCobranzaManejador;
	}

}
