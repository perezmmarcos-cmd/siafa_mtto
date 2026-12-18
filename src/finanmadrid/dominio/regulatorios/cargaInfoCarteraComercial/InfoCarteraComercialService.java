package finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial;

import finanmadrid.beans.regulatorios.CalificaBuroBean;
import finanmadrid.beans.regulatorios.EstadosFinancierosBean;
import finanmadrid.beans.regulatorios.InformacionCualitativaBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * @author MCHAVEZ
 * @version 1.0 28/07/2016 
 */


public interface InfoCarteraComercialService {

	/**
	 * 
	 * @param idOper
	 * @param idPeriodo
	 * @param capitalValor
	 * @param interesesDevengados
	 * @param calificacionCartera
	 * @param importeReserva
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarCalificacionCartera(Long idOper, Long idPeriodo, Double capitalValor, Double interesesDevengados, String calificacionCartera, Double importeReserva, Long idUsuario) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idUsuario
	 * @param calificaBuroBean
	 * @throws FinanMadridException
	 */
	public void guardarCalificaBuro(Long idPeriodo, Long idUsuario, CalificaBuroBean calificaBuroBean) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idUsuario
	 * @param informacionCualitativaBean
	 * @throws FinanMadridException
	 */
	public void guardarInfoCualitativa(Long idPeriodo, Long idUsuario, InformacionCualitativaBean informacionCualitativaBean) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idUsuario
	 * @param estadosFinancierosBean
	 * @throws FinanMadridException
	 */
	public void guardarEstadosFinancieros(Long idPeriodo, Long idUsuario, EstadosFinancierosBean estadosFinancierosBean) throws FinanMadridException;
}
