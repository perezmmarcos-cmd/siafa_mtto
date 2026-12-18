package finanmadrid.dominio.domicilios;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.catalogos.SqlColonias;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ColoniasService {

	/**
	 *  Regresa lista de domicilios (Domicilios) filtrado por datos de la solicitud
	 * 
	 * @param prospectoOperaciones
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlColonias> consultarColonias(final Long idEstado, final Long idCiudad, final String codigoPostal, final String asentamiento, final String tipoAsentamiento, final String municipio, final int index, final int tamanioPagina) throws FinanMadridException;
	
	/**
	 * 
	 * @param idEstado
	 * @param idCiudad
	 * @param codigoPostal
	 * @param asentamiento
	 * @param tipoAsentamiento
	 * @param municipio
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlColonias> consultarColonias(final Long idEstado, final Long idCiudad, final String codigoPostal, final String asentamiento, final String tipoAsentamiento, final String municipio) throws FinanMadridException;
	
	/**
	 * 
	 * @param idEstado
	 * @param idCiudad
	 * @param codigoPostal
	 * @param asentamiento
	 * @param tipoAsentamiento
	 * @param municipio
	 * @return
	 * @throws FinanMadridException
	 */
	public int contarColonias(final Long idEstado, final Long idCiudad, final String codigoPostal, final String asentamiento, final String tipoAsentamiento, final String municipio) throws FinanMadridException;
	
	
	/**
	 * Persiste en base de datos una colonia
	 * 
	 * @param idCp
	 * @param idEstado
	 * @param idCiudad
	 * @param codigoPostal
	 * @param asentamiento
	 * @param tipoAsentamiento
	 * @param municipio
	 * @throws FinanMadridException
	 */
	public void guardarColonia(final Long idCp, final Long idEstado, final Long idCiudad, final String codigoPostal, final String asentamiento, final String tipoAsentamiento, final String municipio, final String idAsentaCpcons) throws FinanMadridException,ValidationException;
	
	/**
	 * Elimina fisicamente una colonia de CP
	 * 
	 * @param idCp
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void eliminarColonia(final Long idCp) throws FinanMadridException,ValidationException;
	/**
	 * 
	 * @param idCiudad
	 * @param municipioCnbv
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarCiudad(final Long idCiudad, final String municipioCnbv) throws FinanMadridException,ValidationException;
}
