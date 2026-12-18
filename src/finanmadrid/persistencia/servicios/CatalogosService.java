package finanmadrid.persistencia.servicios;

import java.io.Serializable;
import java.util.List;

import org.hibernate.criterion.Order;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author amarroqu
 * @version 1.0.0, 19-04-2010
 */
public interface CatalogosService {
	
	/**
	 * Regresa un List<?> de un catalogo definido por el parametro "catalogo"
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<?> findCatalog(final Class<?> catalogo) throws FinanMadridException;
	
	/**
	 * Regresa un List<?> de un catalogo definido por el parametro "catalogo" y ordernado por order 
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @@param order - objeto de hibernate que ordena una consulta por el campo especificado
	 * @return
	 * @throws FinanMadridException
	 */
	public List<?> findCatalog(final Class<?> catalogo, final Order order) throws FinanMadridException;
	
	/**
	 * Regresa un List<?> de un catalogo definido por clase y filtrado por param
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param incluye - indica si los elementos de param son incluyentes o excluyentes
	 * @param nombreCampo - indica el campo por el cual se hará el filtrado
	 * @param param - indica que elmentos deberá o no incluir el catalogo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<?> findCatalog(final Class<?> catalogo, final Boolean incluye, final String nombreCampo,final Number... param) throws FinanMadridException;
	
	/**
	 * Regresa un List<?> de un catalogo definido por el parametro "catalogo", ordernador por order y filtrado por param
	 * 	
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param order - objeto de hibernate que ordena una consulta por el campo especificado
	 * @param incluye - indica si los elementos de param son incluyentes o excluyentes
	 * @param nombreCampo - indica el campo por el cual se hará el filtrado
	 * @param param - indica que elmentos deberá o no incluir el catalogo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<?> findCatalog(final Class<?> catalogo, final Order order, final Boolean incluye, final String nombreCampo,final Number... param) throws FinanMadridException;
	
	/**
	 * Regresa un List<NombreValor> de un catalogo definido por el parametro "catalogo". Internamente el catalogo del cual se sustrae la informacion es transformado al objecto NombreValor
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param campoClave - nombre del campo que será asignado al atributo "clave" del objeto NombreValor
	 * @param campoDescripcion  - nombre del campo que será asignado al atributo "descripcion" del objeto NombreValor
	 * @return
	 * @throws FinanMadridException
	 */
	public List<NombreValor> getCatalogoComoNombreValor(final Class<?> catalogo, final String campoClave, final String campoDescripcion)  throws FinanMadridException;

	/**
	 * Regresa un List<NombreValor> de un catalogo definido por el parametro "catalogo". Internamente el catalogo del cual se sustrae la informacion es transformado al objecto NombreValor
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param campoClave - nombre del campo que será asignado al atributo "clave" del objeto NombreValor
	 * @param campoDescripcion  - nombre del campo que será asignado al atributo "descripcion" del objeto NombreValor
	 * @param order - objeto de hibernate que ordena una consulta por el campo especificado
	 * @return
	 * @throws FinanMadridException
	 */
	public List<NombreValor> getCatalogoComoNombreValor(final Class<?> catalogo, final String campoClave, final String campoDescripcion, final Order order)  throws FinanMadridException;
	
	/**
	 * Regresa un List<NombreValor> de un catalogo definido por el parametro "catalogo" y filtrado por param. Internamente el catalogo del cual se sustrae la informacion es transformado al objecto NombreValor
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param campoClave - nombre del campo que será asignado al atributo "clave" del objeto NombreValor
	 * @param campoDescripcion  - nombre del campo que será asignado al atributo "descripcion" del objeto NombreValor
	 * @param incluye - indica si los elementos de param son incluyentes o excluyentes
	 * @param nombreCampo - indica el campo por el cual se hará el filtrado
	 * @param param - indica que elmentos deberá o no incluir el catalogo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<NombreValor> getCatalogoComoNombreValor(final Class<?> catalogo, final String campoClave, final String campoDescripcion, final Boolean incluye, final String nombreCampo,Serializable... param)  throws FinanMadridException;
	
	/**
	 * Regresa un List<NombreValor> de un catalogo definido por el parametro "catalogo", ordernador por order y filtrado por param. Internamente el catalogo del cual se sustrae la informacion es transformado al objecto NombreValor
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param campoClave - nombre del campo que será asignado al atributo "clave" del objeto NombreValor
	 * @param campoDescripcion  - nombre del campo que será asignado al atributo "descripcion" del objeto NombreValor
	 * @param order - objeto de hibernate que ordena una consulta por el campo especificado
	 * @param incluye - indica si los elementos de param son incluyentes o excluyentes
	 * @param nombreCampo - indica el campo por el cual se hará el filtrado
	 * @param param - indica que elmentos deberá o no incluir el catalogo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<NombreValor> getCatalogoComoNombreValor(final Class<?> catalogo, final String campoClave, final String campoDescripcion, final Order order, final Boolean incluye, final String nombreCampo,Serializable... param)  throws FinanMadridException;
	
	
	/**
	 * Regresa un List<ClaveDescripcion> de un catalogo definido por el parametro "catalogo". Internamente el catalogo del cual se sustrae la informacion es transformado al objecto ClaveDescripcion
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param campoClave - nombre del campo que será asignado al atributo "clave" del objeto ClaveDescripcion
	 * @param campoDescripcion  - nombre del campo que será asignado al atributo "descripcion" del objeto ClaveDescripcion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(final Class<?> catalogo, final String campoClave, final String campoDescripcion)  throws FinanMadridException;

	/**
	 * Regresa un List<ClaveDescripcion> de un catalogo definido por el parametro "catalogo". Internamente el catalogo del cual se sustrae la informacion es transformado al objecto ClaveDescripcion
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param campoClave - nombre del campo que será asignado al atributo "clave" del objeto ClaveDescripcion
	 * @param campoDescripcion  - nombre del campo que será asignado al atributo "descripcion" del objeto ClaveDescripcion
	 * @param order - objeto de hibernate que ordena una consulta por el campo especificado
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(final Class<?> catalogo, final String campoClave, final String campoDescripcion, final Order order)  throws FinanMadridException;
	
	/**
	 * Regresa un List<ClaveDescripcion> de un catalogo definido por el parametro "catalogo" y filtrado por param. Internamente el catalogo del cual se sustrae la informacion es transformado al objecto ClaveDescripcion
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param campoClave - nombre del campo que será asignado al atributo "clave" del objeto ClaveDescripcion
	 * @param campoDescripcion  - nombre del campo que será asignado al atributo "descripcion" del objeto ClaveDescripcion
	 * @param incluye - indica si los elementos de param son incluyentes o excluyentes
	 * @param nombreCampo - indica el campo por el cual se hará el filtrado
	 * @param param - indica que elmentos deberá o no incluir el catalogo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(final Class<?> catalogo, final String campoClave, final String campoDescripcion, final Boolean incluye, final String nombreCampo,Number... param)  throws FinanMadridException;
	
	/**
	 * Regresa un List<ClaveDescripcion> de un catalogo definido por el parametro "catalogo", ordernador por order y filtrado por param. Internamente el catalogo del cual se sustrae la informacion es transformado al objecto ClaveDescripcion
	 * 
	 * @param catalogo - nombre del la clase que define al catalogo
	 * @param campoClave - nombre del campo que será asignado al atributo "clave" del objeto ClaveDescripcion
	 * @param campoDescripcion  - nombre del campo que será asignado al atributo "descripcion" del objeto ClaveDescripcion
	 * @param order - objeto de hibernate que ordena una consulta por el campo especificado
	 * @param incluye - indica si los elementos de param son incluyentes o excluyentes
	 * @param nombreCampo - indica el campo por el cual se hará el filtrado
	 * @param param - indica que elmentos deberá o no incluir el catalogo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(final Class<?> catalogo, final String campoClave, final String campoDescripcion, final Order order, final Boolean incluye, final String nombreCampo,Number... param)  throws FinanMadridException;
	/**
	 * Regresa un objeto de un catalogo definido por el parametro catalogo y su ID
	 * 
	 * @param catalogo
	 * @param id
	 * @return
	 * @throws FinanMadridException
	 */
	public Object findUniqueFromCatalog(Class<?> catalogo, Number id) throws FinanMadridException;
}
