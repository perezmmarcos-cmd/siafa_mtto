package finanmadrid.dominio.procesos.cierre;

import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Contabilidad;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public interface TraspasosACarteraService  {
	
	/**
	 * Traspasa el saldo de los recibos exigibles antiguos (todos los exigibles impagados menos el mas reciente), segun transaccion.
	 * 
	 * @param idOper
	 * @param contabilidad
	 * @param transaccion
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoRecibosExigiblesAntiguos(final Long idOper, final Contabilidad contabilidad, final Transaccion transaccion) throws FinanMadridException;

	
	/**
	 * Traspasa el saldo del recibo exigible mas reciente de la operacion, según transaccion.
	 * 
	 * @param idOper
	 * @param contabilidad
	 * @param transaccion
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoUltimoReciboExigible(final Long idOper, final Contabilidad contabilidad, final Transaccion transaccion) throws FinanMadridException;

	
	/**
	 * Traspasa el saldo del recibo NO exigible mas reciente de la operacion, según transaccion.
	 * 
	 * @param idOper
	 * @param contabilidad
	 * @param transaccion
	 * @throws FinanMadridException
	 */
	public void ejecutarTraspasoReciboNoExigible(final Long idOper, final Contabilidad contabilidad, final Transaccion transaccion) throws FinanMadridException;
}