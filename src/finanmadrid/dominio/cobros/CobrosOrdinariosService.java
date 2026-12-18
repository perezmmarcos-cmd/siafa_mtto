package finanmadrid.dominio.cobros;

import java.math.BigDecimal;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;

public interface CobrosOrdinariosService {

	/**
	 * Aplica cobro a recibos devengados y moratorios
	 * 
	 * @param operacion
	 * @param detCobros
	 * @param importePago
	 * @param contabilidad
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public BigDecimal guardarCobrosDeImpagadosYMoratorios(Long idOper,Long cveEstatusOperativo, Long idEstatusCartera, DetCobros detCobros, BigDecimal importePago, Contabilidad contabilidad) throws FinanMadridException, ValidationException;
	
	/**
	 * Cobros ordinarios genera pago de la amortizacion corriente
	 * 
	 * @param operacion
	 * @param detCobros
	 * @param importePago
	 * @param numAdelantos
	 * @param contabilidad
	 * @return
	 * @throws FinanMadridException
	 */
	public BigDecimal guardarCobrosAdelantados(Long idOper,Long cveEstatusOperativo, Long idEstatusCartera, DetCobros detCobros, BigDecimal importePago, Integer numAdelantos, Contabilidad contabilidad) throws FinanMadridException;
}
