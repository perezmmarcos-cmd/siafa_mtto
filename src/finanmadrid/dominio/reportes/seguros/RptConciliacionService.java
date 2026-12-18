package finanmadrid.dominio.reportes.seguros;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.RptConciliacionSeguros;


/**
 * 
 * @author MCHAVEZ
 * @since 11/09/2017
 *
 */
public interface RptConciliacionService {

	/**
	 * 
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RptConciliacionSeguros>  consultarConciliacionSeguros(final Date fechaInicio, final Date fechaFinal) throws FinanMadridException;	

}
