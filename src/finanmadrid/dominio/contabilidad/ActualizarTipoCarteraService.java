package finanmadrid.dominio.contabilidad;

import finanmadrid.exceptions.FinanMadridException;

public interface ActualizarTipoCarteraService {
	/**
	 * 
	 * @param idProsOper
	 * @param tipoCartera
	 * @throws FinanMadridException
	 */
	public void guardarTipoCarteraMoral(Long idProsOper, Long tipoCartera)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param tipoCartera
	 * @throws FinanMadridException
	 */
	public void guardarTipoCarteraFisica(Long idProsOper, Long tipoCartera)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarTipoCartera(Long idProsOper)throws FinanMadridException;
}
