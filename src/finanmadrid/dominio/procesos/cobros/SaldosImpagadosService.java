package finanmadrid.dominio.procesos.cobros;

import finanmadrid.constantes.ConstantesContable.ModoSaldo;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlSaldosImpagados;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface SaldosImpagadosService {

	/**
	 * 
	 * @param status
	 * @param mode
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public abstract void ejecutarSaldos(String status, ModoSaldo mode, Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param status
	 * @param mode
	 * @throws FinanMadridException
	 */
	public abstract void ejecutarSaldos(String status, ModoSaldo mode) throws FinanMadridException;

	/**
	 * 
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void eliminar(final Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void guardar(final SqlSaldosImpagados saldosImpagados) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlSaldosImpagados consultar(final Long idOper) throws FinanMadridException;
	
}