package finanmadrid.dominio.comercial;

import java.util.List;

import finanmadrid.beans.autorizaciones.PrescriptorBean;
import finanmadrid.beans.solicitud.PersonaVentasBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.estructuraVentas.PersonaVentasHF.ObjetoFiltro;

/**
 * 
 * @author amarroqu
 *
 */
public interface EstructuraVentasService {

	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public PrescriptorBean consultarPrescriptor(final Long idProsOper) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param id
	 * @param objetoFiltro
	 * @return
	 * @throws FinanMadridException
	 */
	public PersonaVentasBean consultarPersonaVentas(final Long id, final ObjetoFiltro objetoFiltro) throws FinanMadridException;

	/**
	 * Regresa catalogo de personas de determinado nivel, el ingreso de los parametros debe ser en orden. Por ejemplo:
	 * 
	 * Si se desea el catalogo de todas las personas de nivel 1 (Oficinas) se llama el metodo sin argumentos
	 * Si se desea el catalogo de todas las personas de nivel 2 (Asesores) se llama el metodo con un Long, el metodo lo interpretará como un idCatNivel1
	 * Si se desea el catalogo de todas las personas de nivel 3 (Prescriptores) se llama el metodo con dos Long, el metodo lo interpretará como un idCatNivel1 y idCatNivel2. En ese orden y asi sucesivamente. 
	 * 
	 * @param nivelesVentas
	 * @param idNivel
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarCatalogoNivel(final NivelesVentas nivelesVentas, final Long... idNivel) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idNivel1
	 * @param idNivel2
	 * @param idNivel3
	 * @param idNivel4
	 * @param idNivel5
	 * @return
	 * @throws FinanMadridException
	 */
	public PersonaVentasBean consultarPersonaVentas(final Long idNivel1, final Long idNivel2, final Long idNivel3, final Long idNivel4, final Long idNivel5) throws FinanMadridException;
}
