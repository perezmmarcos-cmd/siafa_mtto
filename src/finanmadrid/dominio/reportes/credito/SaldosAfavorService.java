package finanmadrid.dominio.reportes.credito;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatfTSaldosAfavor;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;

public interface SaldosAfavorService {

	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTSaldosAfavor eliminarReversoDevoluciones(Long idOper)throws FinanMadridException;
	/**
	 * 
	 * @param fmatfTSaldosDevoluciones
	 */
	public void guardarFechaNotificacionEstatus(FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones);
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatfTSaldosDevoluciones> consultarBitacoraSaldos()throws FinanMadridException;
	/**
	 * 
	 * @param idOper
	 * @param monto
	 * @param cveTipoCuenta
	 * @param idDetCobro
	 * @param idBanco
	 * @param idTipoPago
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTSaldosAfavor guardarBitacoraSaldos(Long idOper, Double monto, Long cveTipoCuenta,Long idDetCobro,Long idBanco, Long idTipoPago,Date fechaCobro)throws FinanMadridException;
}
