package finanmadrid.dominio;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

import org.fmm.dao.SiafaDAO;
import org.hibernate.criterion.Order;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.storeProcedure.SPCaller;

/**
 * Definición de operaciones genericas a la Base de Datos, capa de negocio.
 * 
 * @author amarroqu
 */
public interface SiafaService {

	/**
	 * 
	 * @param clase
	 * @return
	 * @throws FinanMadridException
	 */
	public List<?> findAll(Class<?> clase) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param clase
	 * @param properties
	 * @param values
	 * @return
	 */
	public Object findUniqueByProperties( Class<?> clase, String properties, Object... values) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param clase
	 * @param uniqueOperation
	 * @param properties
	 * @param values
	 * @return
	 * @throws FinanMadridException
	 */
	public Object findUniqueByProperties( Class<?> clase, UniqueOperation uniqueOperation, String properties, Object... values) throws FinanMadridException;
	/**
	 * 
	 * @param clase
	 * @param propertiesString
	 * @param values
	 * @return
	 */
	public List<?> findByProperties( Class<?> clase, String propertiesString, Object... values); 

	/**
	 * 
	 * @param persistentInstance
	 */
	public void eliminar(Object persistentInstance);

	/**
	 * 
	 * @param clase
	 * @param properties
	 * @param values
	 */
	public void eliminar(Class<?> clase, String properties, Object... values);
	/**
	 * 
	 * @param id
	 * @param clase
	 * @return
	 */
	public Object findById(Serializable id, Class<?> clase);

	/**
	 * 
	 * @param instance
	 * @param clase
	 * @return
	 */
	public List<?> findByExample(Object instance);

	/**
	 * 
	 * @param propertyName
	 * @param value
	 * @return
	 */
	public List<?> findByProperty(String propertyName, Object value, Class<?> clase, Order order);
	
	/**
	 * La propiedad por la cual será buscada la entidad deberá tener un "unique constraint" en la base de datos, de lo contrario el riesgo de que encuentre más de un valor y lance una excepción será alto. 
	 * Ejemplo: La propiedad rfc de los objetos Fisicas y Morales.
	 * 
	 * @param propertyName
	 * @param value
	 * @return
	 */
	public Object findUniqueByProperty(final String propertyName, final Object value, final Class<?> clase);

	/**
	 * Regresa una coleccion de objectos tipo "clase" filtrada por el parametro "value" que inside en la propiedad "propertyName"
	 * 
	 * @param propertyName
	 * @param value
	 * @param clase
	 * @return
	 */
	public List<?> findByProperty(final String propertyName, final Object value, final Class<?> clase);
	
	/**
	 * 
	 * @param detachedInstance
	 * @return
	 */
	public Object fusionar(Object detachedInstance);

	/**
	 * Vincula un detached object modificado a la nueva sesion, cuando la transaccion hace flush el objeto es actualizado.
	 * 
	 * @param detachedInstance
	 * @throws FinanMadridException
	 */
	public void actualizar(Object detachedInstance) throws FinanMadridException;
	
	/**
	 * 
	 * @param detachedInstance
	 * @throws FinanMadridException
	 */
	public void bloquear(Object detachedInstance) throws FinanMadridException;
	
	/**
	 * 
	 * @param instance
	 */
	public void guardar(Object instance);
	
	/**
	 * 
	 * @param instance
	 * @throws FinanMadridException
	 */
	public void insertar(Object instance) throws FinanMadridException;
	

	/**
	 * 
	 * @param clase
	 * @param campoId
	 * @return
	 * @throws FinanMadridException
	 */
	public Long getMaxID(Class<?> clase, String campoId) throws FinanMadridException;

	/**
	 * 
	 * @param clase
	 * @param campoId
	 * @return
	 * @throws FinanMadridException
	 */
	
	public Long getMax(Class<?> clase, String campoId,String where ) throws FinanMadridException;
	/**
	 * 
	 * @param spCaller
	 * @throws SQLException
	 * @throws FinanMadridException
	 */
	public void ejecutarSP(final SPCaller spCaller) throws SQLException, FinanMadridException;
	
	/**
	 * 
	 * @param namedQuery
	 * @return
	 * @throws FinanMadridException
	 */
	public Collection<?> findByNamedQuery(final String namedQuery) throws FinanMadridException;
	
	public SiafaDAO getSiafaDAO();
	
/**
	 * obtiene consulta con cadena contenedora del parametro where
	 * @param where
	 * @param clase
	 * @return
	 */
	public List<?> findByWhere(String where, Class<?> clase);
	/**
	 * obtiene consulta con proyeccion especifica y where como parametros
	 * @param proyeccion
	 * @param where
	 * @param clase
	 * @return
	 */
	public List<?> consultarConProyeccionYwhere(String proyeccion, String where, Class<?> clase);
	
	/**
	 * 
	 * @param uniqueOperation
	 * @param propertyName
	 * @param value
	 * @param clase
	 * @return
	 * @throws FinanMadridException
	 */
	public Object findUniqueByProperty(UniqueOperation uniqueOperation, final String propertyName, final Object value, final Class<?> clase) throws FinanMadridException;
	
/**
 * 
 * @throws FinanMadridException
 */
	public void flush()  throws FinanMadridException;

	/**
	 * 
	 * @param clase
	 * @param order
	 * @return
	 * @throws FinanMadridException
	 */
	public List<?> findAll(Class<?> clase, String order) throws FinanMadridException;
	
	/**
	 * 
	 * @param entityClass
	 * @param id
	 * @return
	 * @throws FinanMadridException
	 */
	public Object get(final Class<?> entityClass,final Serializable id) throws FinanMadridException;

	/**
	 * 
	 * @param detachedInstance
	 * @param id
	 * @throws FinanMadridException
	 */
	public Object load(Object detachedInstance, Serializable id) throws FinanMadridException;

	/**
	 * 
	 * @param clase
	 * @param propertiesSet
	 * @param propertiesWhere
	 * @param values
	 */
	public void actualizar(Class<?> clase, String propertiesSet, String propertiesWhere, Object... values);
}

