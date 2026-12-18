package finanmadrid.dominio.cobros;

import java.util.Date;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface LiquidacionService {

	/**
	 * 
	 * @param operacion
	 * @param fechaLiquidacion
	 * @return
	 * @throws FinanMadridException
	 */
	public double calculaLiquidacion(Operaciones operacion, Date fechaLiquidacion) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param at
	 * @return
	 * @throws FinanMadridException
	 */
	public double obtenImpagados(Long idOper, Date fechaLiquidacion) throws FinanMadridException;
	
	
	/**
	 * Obtener el insoluto para el pre-calculo de la liquidación y la Liquidación Total
	 * 
	 * @param operacion
	 * @param paraCalculo
	 * @return
	 * @throws FinanMadridException
	 */
	public double obtenIsoluto(Operaciones operacion, boolean paraCalculo)  throws FinanMadridException;

	/**
	 * 
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public double obtenIsoluto(Operaciones oper) throws FinanMadridException;
	
	/**
	 * 
	 * @param tasa
	 * @param saldo
	 * @param end
	 * @return
	 * @throws FinanMadridException
	 */
	public double calcularInteres(double tasa, double saldo, Date end) throws FinanMadridException;
}
