package finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.ScoringOperacion;

/**
 * 
 * @author amarroqu
 */
public interface ScoringService {

	
	/**
	 * Ejecuta el cálculo del scoring para la solicitud actual y posteriormente consulta el resulta para mostarlo en pantalla.
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public ScoringOperacion consultarScoring(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * Ejecuta el cálculo del scoring para la solicitud actual .
	 * 
	 * @param idProsOper
	 * @param solicitantesList
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void calificarScoring(final Long idProsOper)  throws ValidationException, FinanMadridException;
	
	/**
	 * Guarda los datos de ValorDatoBuro, en caso de que ya existan elementos
	 * con el mismo idProsOper en las tablas ValorDatoBuro, Base100Buro y
	 * ScoringBuro los elimina.
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void ejecutarExtraccionScoringBuro(Long idProsOper) throws ValidationException, FinanMadridException;
	
	public void ejecutarScoringBuro(final Long idProsOper) throws ValidationException, FinanMadridException;
	
	public void ejecutarScoringOperacional(final Long idProsOper) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public String[] obtenerCalculadoraSubprime(final Long idProsOper,final String idRol) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public String[] obtenerEngancheMinimoSubprime(final Long idProsOper, final String idRol) throws FinanMadridException;
	
}
