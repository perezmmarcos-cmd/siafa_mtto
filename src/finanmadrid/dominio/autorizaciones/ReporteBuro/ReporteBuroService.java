package finanmadrid.dominio.autorizaciones.ReporteBuro;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwBuroCliente;

/**
 * 
 * @author flagunas
 *
 */

public interface ReporteBuroService {
	
	/**
	 * Regresa lista de consultas al buro de credito
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwBuroCliente> consultaHistorico(Date fechaInicial, Date fechaFinal)throws FinanMadridException;
	
	/**
	 * Consulta el numero de consultas al buro de credito
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public int consultaTotal(Date fechaInicial, Date fechaFinal)throws FinanMadridException;

}
