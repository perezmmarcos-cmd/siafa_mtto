package org.fmm.dao;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.PersistenciaException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.storeProcedure.SPCaller;
/**
 * Definición de operaciones genericas a la Base de Datos
 * 
 * @author amarroqu
 * @version 1.0.0 28-06-2010
 */
public interface SiafaDAO {

	/**
	 * Consulta un conjunto de registros de acuerdo a una o mas propiedades de la tabla mapeada con Hibernate.
	 * 
	 * @param clase
	 * @param propertyName
	 * @param value
	 * @return
	 * @throws HibernateException
	 */
	public List<?> findByProperties(Class<?> clase, String propertyName, Object... values) throws HibernateException;
	
	/**
	 * 
	 * @param clase
	 * @param uniqueOperation
	 * @param propertiesString
	 * @param values
	 * @return
	 * @throws PersistenciaException
	 */
	public Object findUniqueByProperties(Class<?> clase, UniqueOperation uniqueOperation, String propertiesString, Object... values)  throws PersistenciaException;
	
	/**
	 * Consulta registro único de acuerdo a una o mas propiedades de la tabla mapeada con Hibernate.
	 * 
	 * @param clase
	 * @param properties
	 * @param values
	 * @return
	 * @throws HibernateException
	 */
	public Object findUniqueByProperties(Class<?> clase, String properties, Object... values) throws HibernateException;
	/**
	 * Consulta los datos de la clase DatosPerNiveles por medio del usuario
	 * 
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public DatosPerNiveles getDatosPerNivelFromUser(final CatUsuarios usuario) throws FinanMadridException;
		
	/**
	 * Elimina un registro de cualquier tabla de la base de datos. El parámetro Object tiene que ser una tabla mapeada con Hibernate
	 * 
	 * @param persistentInstance
	 */
	public void eliminar(final Object persistentInstance);
	
	/**
	 * 
	 * @param clase
	 * @param properties
	 * @param values
	 */
	public void eliminar(Class<?> clase, String properties, Object... values);

	/**
	 * Consulta un registro de una tabla de la base de datos mediante su ID o llave primaria
	 * 
	 * @param id
	 * @param clase
	 * @return
	 */
	public Object findById(final Serializable id, final Class<?> clase);

	/**
	 * Consulta un conjunto de registros de acuerdo a un objeto de una tabla mapeada con Hibernate
	 * 
	 * @param instance
	 * @param clase
	 * @return
	 */
	public List<?> findByExample(final Object instance);

	/**
	 * Consulta un conjunto de registros de acuerdo a un objeto de una tabla mapeada con Hibernate
	 * 
	 * @param propertyName
	 * @param value
	 * @param clase
	 * @param order
	 * @return
	 * @throws HibernateException
	 */
	public List<?> findByProperty(String propertyName, Object value, Class<?> clase, Order order) throws HibernateException;
	
	/**
	 * Consulta un conjunto de registros de acuerdo a un objeto de una tabla mapeada con Hibernate
	 * 
	 * Regresa una coleccion de objectos tipo "clase" filtrada por el parametro "value" que inside en la propiedad "propertyName"
	 * 
	 * @param propertyName
	 * @param value
	 * @param clase
	 * @return
	 */
	public List<?> findByProperty(final String propertyName, final Object value, final Class<?> clase);
	
	
	/**
	 * Consulta registro único de acuerdo a una o mas propiedades de la tabla mapeada con Hibernate.
	 * 
	 * La propiedad por la cual será buscada la entidad deberá tener un "unique constraint" en la base de datos, de lo contrario el riesgo de que encuentre más de un valor y lance una excepción será alto. 
	 * Ejemplo: La propiedad rfc de los objetos Fisicas y Morales.
	 * 
	 * @param propertyName
	 * @param value
	 * @return
	 */
	public Object findUniqueByProperty(final String propertyName, final Object value, final Class<?> clase);
	
	
	/**
	 * Consulta registro único de acuerdo a una o mas propiedades de la tabla mapeada con Hibernate. La proyeccion del query debera ser especificada mediante UniqueOperation
	 * 
	 * La propiedad por la cual será buscada la entidad deberá tener un "unique constraint" en la base de datos, de lo contrario el riesgo de que encuentre más de un valor y lance una excepción será alto. 
	 * Ejemplo: La propiedad rfc de los objetos Fisicas y Morales.
	 * 
	 * @param propertyName
	 * @param value
	 * @param clase
	 * @param uniqueOperation
	 * @return
	 * @throws PersistenciaException
	 */
	public Object findUniqueByProperty(UniqueOperation uniqueOperation, String propertyName, Object value, Class<?> clase)  throws PersistenciaException;
	
	
	/**
	 * Inserta o actualiza información en tablas de la base de datos, ligando sesiones para objetos detached(separados)
	 * 
	 * @param detachedInstance
	 * @return
	 */
	public Object merge(final Object detachedInstance);

	/**
	 * Vincula el detached object no modificado a la nueva sesion con tipo de bloqueo escritura como default, sin forzar a una actualizacion
	 * 
	 * @param detachedInstance
	 */
	public void bloquear(Object detachedInstance);
	
	/**
	 * Vincula un detached object modificado a la nueva sesion, cuando la transaccion hace flush el objeto es actualizado. 
	 * 
	 * @param detachedInstance
	 */
	public void actualizar(Object detachedInstance);
	
	/**
	 * Inserta o actualiza información en tablas de la base de datos. El parámetro Object tiene que ser una tabla mapeada con Hibernate.
	 * 
	 * @param instance
	 */
	public Object guardar(final Object objecto) throws HibernateException;

	/**
	 * Inserta información en tablas de la base de datos. El parámetro Object tiene que ser una tabla mapeada con Hibernate.
	 * 
	 * Si el registro existe lanzará error unique constraint
	 * 
	 * @param objecto
	 * @return
	 */
	public Object insertar(final Object objecto);
	
	/**
	 * Obtiene el valor maximo del atributo ID de la tabla mapeada con Hibernate.
	 * 
	 * @param clase
	 * @param campoId
	 * @param string 
	 * @return
	 */
	public Long getMax(final Class<?> clase, final String campoId, String where);
	
	/**
	 *  Obtiene el valor maximo del atributo ID de la tabla mapeada con Hibernate +1.
	 *  
	 * siguiente no asignado 
	 * @param clase
	 * @param campoId
	 * @return
	 */

	public Long getMaxId(final Class<?> clase, final String campoId);
	/**
	 * Consulta un conjunto de registros de acuerdo a una tabla mapeada con Hibernate por medio de Criteria
	 * 
	 * ultimo asignado
	 * @param criteria
	 * @return
	 * @throws HibernateException
	 */
	public List<?> findByCriteria(DetachedCriteria criteria) throws HibernateException;
	
	/**
	 * Consulta un conjunto de registros de acuerdo a una o mas propiedades de la tabla mapeada con Hibernate por medio de Criteria
	 * 
	 * @param criteria
	 * @param index
	 * @param maxRow
	 * @return
	 * @throws HibernateException
	 */
	public List<?> findByCriteria(DetachedCriteria criteria, final int index, final int maxRow) throws HibernateException;
	
	
	/**
	 *  Consulta un conjunto de registros de acuerdo a una propiedad de la tabla mapeada con Hibernate
	 * 
	 * @param where
	 * @param clase
	 * @return
	 */
	public List<?> findByWhere(String where, Class<?> clase);
	
	/**
	 * Consulta un registro de una tabla de la base de datos mediante su ID
	 * 
	 * @param entityClass
	 * @param id
	 * @return
	 * @throws HibernateException
	 */
	public Object get(final Class<?> entityClass,final Serializable id) throws HibernateException;
	

	/**
	 * Ejecuta procediminto
	 * 
	 * @param spCaller
	 * @throws SQLException
	 * @throws FinanMadridException
	 */
	public void ejecutarSP(final SPCaller spCaller) throws SQLException, FinanMadridException;

	/**
	 * obtiene sesion proporcionada por la fabrica de sesiones de spring
	 * 
	 * @return
	 */
	public Session getSesion();
	
	/**
	 * Consulta el total de registros de acuerdo a la tabla mapeada con Hibernate
	 * 
	 * @param clase
	 * @return
	 */
	public List<?> findAll(Class<?> clase);  
	
	/**
	 * Consulta el total de registros de acuerdo a la tabla ordenada mapeada con Hibernate
	 * 
	 * @param clase
	 * @return
	 */
	public List<?> findAll(Class<?> clase, String order); 
	
/**
	 * Consulta que incluye como parametro el where y la proyección para determinar 
	 * el numero de atributos que se obtedran (para realizar la consulta es necesario contar con el
	 * mismos atributos que se solicitan en la proyección que se encuentren en constructor de la clase a consultar )
	 * @param proyeccion
	 * @param where
	 * @param clase
	 * @return
	 */
	public List<?> consultarConProyeccionYwhere(String proyeccion, String where, Class<?> clase);	

	/**
	 * Soncroniza contexto persistente de hibernate con base de datos
	 */
	public void flush();

	Long getMinId(Class<?> clase, String campoId);
	
	public Object load(final Object objecto, final Serializable id);
	
	/**
	 * 
	 * @param clase
	 * @param propertiesSet
	 * @param propertiesWhere
	 * @param values
	 */
	public void actualizar(Class<?> clase, String propertiesSet, String propertiesWhere, Object... values);
}
