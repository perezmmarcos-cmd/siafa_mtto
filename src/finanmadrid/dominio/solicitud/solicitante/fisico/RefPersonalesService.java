package finanmadrid.dominio.solicitud.solicitante.fisico;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.SqlRefPersonales;
/**
 * 
 * @author flagunas
 *
 */
public interface RefPersonalesService  {
	
	/**
	 * Regresa lista de referencias personales (SqlRefPersonales) filtrado por id de la solicitud
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRefPersonales> consultaRefPersonales(final Long idProsOper) throws FinanMadridException;	
	
	/**
	 * Regresa el tipo de parentesco con el titular
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarParentesco(Long idProsOper, Long idPersona) throws FinanMadridException;
	
	/**
	 *  Regresa RefPersonal (Parentesco) del aval con el titular
	 *  
	 * @param idProsOper
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public RefPersonales consultarRefPersonal(final Long idProsOper, final Long idPersona) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param cveParentesco
	 * @return
	 * @throws FinanMadridException
	 */
	public RefPersonales guardarParentesco(final Long idProsOper, final Long idPersona, final Long cveParentesco) throws FinanMadridException;
}
