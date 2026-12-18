package finanmadrid.dominio.reportes.credito;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.SqlCapacidadPredictivaScore;

/**
 * 
 * @author MCHAVEZ 
 * @since 13/Dic/2017
 * @version 1.0
 * 
 */

public interface ReporteCapacidadPredictivaScoreService {

	public List<SqlCapacidadPredictivaScore> lstCapacidadPredictivaScore (Long idPeriodo) throws FinanMadridException, ValidationException;
	
}
