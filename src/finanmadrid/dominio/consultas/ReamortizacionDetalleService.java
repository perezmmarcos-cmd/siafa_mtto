package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;

public interface ReamortizacionDetalleService {

	/**
	 * 
	 * @param idProsOper
	 * @param recibo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Amortizaciones> consultarSimuladorReversoIncrementos(Long idOper, Long numeroRecibo, Long idPolizaSeguros)throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public boolean consultarRecibosPagados(Long idOper, Long numRecibo)throws FinanMadridException;


	/**
	 * 
	 * @param idOper
	 * @param recibo
	 * @throws FinanMadridException
	 */
	public void guardarEliminacionReverso(Long idOper, Long recibo, Long idPolizaSeguros, Long idUser)throws FinanMadridException;

}
