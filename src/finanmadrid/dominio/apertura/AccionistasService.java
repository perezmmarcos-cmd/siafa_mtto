package finanmadrid.dominio.apertura;

import finanmadrid.exceptions.FinanMadridException;

public interface AccionistasService {
	
	/**
	 * 
	 * @param idPersona
	 * @param rfc
	 * @throws FinanMadridException
	 */
	public void guardarRfcAccionistaFisico(Long idPersona, String rfc)throws FinanMadridException;
	
	/**
	 * 
	 * @param idPersona
	 * @param rfc
	 * @throws FinanMadridException
	 */
	public void guardarRfcAccionistaMoral(Long idPersona, String rfc)throws FinanMadridException;
	
	/**
	 * 
	 * @param idPersona
	 * @param idProsOper
	 * @param idTipoPersona
	 * @param idPersonaNuevo
	 * @throws FinanMadridException
	 */
	public void guardarVinculoEnProspectoExistente(Long idPersona, Long idProsOper,Long idTipoPersona,Long idPersonaNuevo) throws FinanMadridException;
	
}
