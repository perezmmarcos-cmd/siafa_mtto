package finanmadrid.dominio.reportes.credito;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlProductosBaseOperativa;
import finanmadrid.persistencia.pojo.SqlProductosCreditosNoRevolventes;
import finanmadrid.persistencia.pojo.SqlProductosGeneral;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author MCHAVEZ 
 * @since 19/Ene/2018
 * @version 1.0
 * 
 */

public class ReporteCatalogoUnicoProductosManejador extends SiafaManejador implements ReporteCatalogoUnicoProductosService {

	private FilterService filterService;

	@Override
	public List<SqlProductosGeneral> lstProductosGeneral(Long idPeriodo) throws FinanMadridException {
		String fechaFin = null;
		int anio = 0;
		int mes = 0;
		int dia = 0;
		String fechaFinAct = null;
		List<SqlProductosGeneral> lstProductosGeneral = new ArrayList<SqlProductosGeneral>();
//		List<SqlCapacidadPredictivaScore> lstReporte = new ArrayList<SqlCapacidadPredictivaScore>();
		
		CatPeriodosContables cpc = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
		fechaFin = cpc.getPeriodo();
		anio = Integer.parseInt(fechaFin.substring(0, 4));
		mes = Integer.parseInt(fechaFin.substring(4, 6));
		dia = obtenerUltimoDiaMes(anio,mes);
		
		fechaFinAct = String.valueOf(dia)+String.valueOf(mes)+String.valueOf(anio);
		
		lstProductosGeneral = (List<SqlProductosGeneral>) findAll(SqlProductosGeneral.class);
		
//		ReporteCapacidadPredictivaScoreSqlFilter sqlFilter = new ReporteCapacidadPredictivaScoreSqlFilter(idPeriodo, fechaFinAct);
		
		
//		lstReporte = (List<SqlCapacidadPredictivaScore>) filterService.findBySqlFilter(sqlFilter);
		
//		return lstReporteProc;
		return lstProductosGeneral;
	}

	@Override
	public List<SqlProductosBaseOperativa> lstProductosBaseOperativa(Long idPeriodo) throws FinanMadridException {
		String fechaFin = null;
		int anio = 0;
		int mes = 0;
		int dia = 0;
		String fechaFinAct = null;
		List<SqlProductosBaseOperativa> lstProductosBaseOperativa = new ArrayList<SqlProductosBaseOperativa>();
		
		CatPeriodosContables cpc = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
		fechaFin = cpc.getPeriodo();
		anio = Integer.parseInt(fechaFin.substring(0, 4));
		mes = Integer.parseInt(fechaFin.substring(4, 6));
		dia = obtenerUltimoDiaMes(anio,mes);
		
		fechaFinAct = String.valueOf(dia)+String.valueOf(mes)+String.valueOf(anio);
		
		lstProductosBaseOperativa = (List<SqlProductosBaseOperativa>) findAll(SqlProductosBaseOperativa.class);
		
		return lstProductosBaseOperativa;
	}


	@Override
	public List<SqlProductosCreditosNoRevolventes> lstProductosCreditosNoRevolventes(Long idPeriodo) throws FinanMadridException {
		String fechaFin = null;
		int anio = 0;
		int mes = 0;
		int dia = 0;
		String fechaFinAct = null;
		List<SqlProductosCreditosNoRevolventes> lstProductosCnr = new ArrayList<SqlProductosCreditosNoRevolventes>();
		
		CatPeriodosContables cpc = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
		fechaFin = cpc.getPeriodo();
		anio = Integer.parseInt(fechaFin.substring(0, 4));
		mes = Integer.parseInt(fechaFin.substring(4, 6));
		dia = obtenerUltimoDiaMes(anio,mes);
		
		fechaFinAct = String.valueOf(dia)+String.valueOf(mes)+String.valueOf(anio);
		
		lstProductosCnr = (List<SqlProductosCreditosNoRevolventes>) findAll(SqlProductosCreditosNoRevolventes.class);
		
		return lstProductosCnr;
	}
	
	public int obtenerUltimoDiaMes (int anio, int mes) {

		Calendar calendario=Calendar.getInstance();
		calendario.set(anio, mes-1, 1);
		return calendario.getActualMaximum(Calendar.DAY_OF_MONTH);

		}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
