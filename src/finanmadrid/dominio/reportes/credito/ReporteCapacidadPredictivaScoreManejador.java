package finanmadrid.dominio.reportes.credito;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import finanmadrid.comun.dominio.buroCredito.ParserRespuesta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.RespuestaReporteVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ScoreVO;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.credito.ReporteCapacidadPredictivaScoreSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlCapacidadPredictivaScore;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author MCHAVEZ 
 * @since 13/Dic/2017
 * @version 1.0
 * 
 */

public class ReporteCapacidadPredictivaScoreManejador extends SiafaManejador implements ReporteCapacidadPredictivaScoreService {

	private FilterService filterService;

	@Override
	public List<SqlCapacidadPredictivaScore> lstCapacidadPredictivaScore(Long idPeriodo) throws FinanMadridException, ValidationException {
		String bcscore = null;
		String fechaFin = null;
		int anio = 0;
		int mes = 0;
		int dia = 0;
		String fechaFinAct = null;
		List<SqlCapacidadPredictivaScore> lstReporteProc = new ArrayList<SqlCapacidadPredictivaScore>();
		List<SqlCapacidadPredictivaScore> lstReporte = new ArrayList<SqlCapacidadPredictivaScore>();
		
		CatPeriodosContables cpc = (CatPeriodosContables) findById(idPeriodo, CatPeriodosContables.class);
		fechaFin = cpc.getPeriodo();
		anio = Integer.parseInt(fechaFin.substring(0, 4));
		mes = Integer.parseInt(fechaFin.substring(4, 6));
		dia = obtenerUltimoDiaMes(anio,mes);
		
		fechaFinAct = String.valueOf(dia)+fechaFin.substring(4, 6)+fechaFin.substring(0, 4);
		
		ReporteCapacidadPredictivaScoreSqlFilter sqlFilter = new ReporteCapacidadPredictivaScoreSqlFilter(idPeriodo, fechaFinAct, "01"+fechaFin.substring(4, 6)+fechaFin.substring(0, 4));
		
		lstReporte = (List<SqlCapacidadPredictivaScore>) filterService.findBySqlFilter(sqlFilter);
		
		if(lstReporte.size() != 0){
			for (SqlCapacidadPredictivaScore sqlCapacidadPredictivaScore : lstReporte) {
				if(sqlCapacidadPredictivaScore.getCadRecibida() != null){
					RespuestaReporteVO respuestaReporteVO = ParserRespuesta.parsea(sqlCapacidadPredictivaScore.getCadRecibida());
					for (ScoreVO score : respuestaReporteVO.getScores()){
						if(score.getValordeScore() != null){
							bcscore = new Integer(score.getValordeScore()).toString();
							sqlCapacidadPredictivaScore.setBcscore(bcscore);							
						}
					}
				}
				lstReporteProc.add(sqlCapacidadPredictivaScore);
			}
		}
		
		return lstReporteProc;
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
