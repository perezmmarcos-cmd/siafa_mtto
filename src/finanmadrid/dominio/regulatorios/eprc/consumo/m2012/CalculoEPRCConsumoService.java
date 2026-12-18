package finanmadrid.dominio.regulatorios.eprc.consumo.m2012;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 * 
 * @Deprecated desde 201707, reemplazar por ..m2017.CalculoEPRCConsumoService
 */
@Deprecated
public interface CalculoEPRCConsumoService {

	/**
	 * 
	 * @param fechaFinPeriodo
	 * @param idPropietario
	 * @param tipoCartera
	 * @param estatusCartera
	 * @throws FinanMadridException
	 */
	public CalculoEPRCConsumo calcularReserva(final Double saldoCapital, final Double saldoIntereses, final Double vbf, final Long atr, final Double veces, final Double volPago) throws FinanMadridException;
	
	
}
