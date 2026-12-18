package finanmadrid.dominio.regulatorios.eprc.consumo.m2017;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface CalculoEPRCConsumoService {

	/**
	 * 
	 * @param saldoCredito
	 * @param atr
	 * @param volPago
	 * @param ingresos
	 * @param montoPagarSics
	 * @param meses
	 * @return
	 * @throws FinanMadridException
	 */
	public CalculoEPRCConsumo calcularReserva(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, final String fechaVencimiento, final VwFechaPeriodoConta periodo, final Integer diasAtraso, final String informacionSic) throws FinanMadridException;

	
	/**
	 * 
	 * @param saldoCredito
	 * @param atr
	 * @param volPago
	 * @param ingresos
	 * @param montoPagarSics
	 * @param meses
	 * @return
	 * @throws FinanMadridException
	 */
	public CalculoEPRCConsumo calcularReservaCi(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, final String fechaVencimiento, final VwFechaPeriodoConta periodo) throws FinanMadridException;

	/**
	 * 
	 * @param saldoCredito
	 * @param atr
	 * @param volPago
	 * @param ingresos
	 * @param montoPagarSics
	 * @param meses
	 * @return
	 * @throws FinanMadridException
	 */
	public CalculoEPRCConsumo calcularReservaBc(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, final String fechaVencimiento, final VwFechaPeriodoConta periodo, final Integer diasAtraso, final String informacionSic) throws FinanMadridException;
	
	/**
	 * 
	 * @param saldoCredito
	 * @param atr
	 * @param volPago
	 * @param ingresos
	 * @param montoPagarSics
	 * @param meses
	 * @return
	 * @throws FinanMadridException
	 */
	public CalculoEPRCConsumo calcularReservaBcci(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, final String fechaVencimiento, final VwFechaPeriodoConta periodo, final Integer diasAtraso, final String informacionSic) throws FinanMadridException;
	
	/**
	 * 
	 * @param saldoCredito
	 * @param atr
	 * @param volPago
	 * @param ingresos
	 * @param montoPagarSics
	 * @param meses
	 * @return
	 * @throws FinanMadridException
	 */
	public CalculoEPRCConsumo calcularReservaPp(final Double saldoCredito, final Long tipoCartera, final Long estatusCartera, final Integer atr, final Double volPago, final Double ingresos, final Double montoPagarSics, final Integer meses, final Integer antiguedad, final Boolean consultadoEnSics, final Double vbf, final String numRug, final Long idOper, final Long etapa, final Double tasaInteres, final String fechaVencimiento, final VwFechaPeriodoConta periodo, final Integer diasAtraso, final String informacionSic) throws FinanMadridException;	
	
}
