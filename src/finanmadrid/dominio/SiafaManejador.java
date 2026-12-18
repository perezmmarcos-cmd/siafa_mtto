package finanmadrid.dominio;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

import org.fmm.dao.SiafaDAO;
import org.hibernate.Query;
import org.hibernate.criterion.Order;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.storeProcedure.SPCaller;

/**
 * Implementacion de operaciones genericas a la Base de Datos, capa de negocio.
 * 
 * @author amarroqu
 * @version 
 */
public class SiafaManejador implements SiafaService {

	private SiafaDAO siafaDAO;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#guardar(java.lang.Object)
	 */
	@Override
	public void guardar(Object instance) {
		siafaDAO.guardar(instance);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#insertar(java.lang.Object)
	 */
	@Override
	public void insertar(Object instance) throws FinanMadridException {
		siafaDAO.insertar(instance);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#eliminar(java.lang.Object)
	 */
	@Override
	public void eliminar(Object persistentInstance) {
		siafaDAO.eliminar(persistentInstance);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#eliminar(java.lang.Class, java.lang.String, java.lang.Object[])
	 */
	@Override
	public void eliminar(Class<?> clase, String properties, Object... values) {
		siafaDAO.eliminar(clase, properties, values);
	}
	
	@Override
	public void actualizar(Class<?> clase, String propertiesSet, String propertiesWhere, Object... values) {
		siafaDAO.actualizar(clase, propertiesSet, propertiesWhere, values);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#fusionar(java.lang.Object)
	 */
	@Override
	public Object fusionar(Object detachedInstance) {
		return siafaDAO.merge(detachedInstance);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#actualizar(java.lang.Object)
	 */
	@Override
	public void actualizar(Object detachedInstance) throws FinanMadridException {
		try {
			siafaDAO.actualizar(detachedInstance);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al actualizar objeto desvinculado");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#bloquear(java.lang.Object)
	 */
	@Override
	public void bloquear(Object detachedInstance) throws FinanMadridException {
		try {
			siafaDAO.bloquear(detachedInstance);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al actualizar objeto desvinculado");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#load(java.lang.Object, java.io.Serializable)
	 */
	@Override
	public Object load(Object detachedInstance, Serializable id) throws FinanMadridException {
		try {
			return siafaDAO.load(detachedInstance, id);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al actualizar objeto desvinculado");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#ejecutarSP(finanmadrid.persistencia.storeProcedure.SPCaller)
	 */
	@Override
	public void ejecutarSP(final SPCaller spCaller) throws SQLException, FinanMadridException{
		try {
			siafaDAO.ejecutarSP(spCaller);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar procedimiento almacenado");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findAll(java.lang.Class)
	 */
	@Override
	public List<?> findAll(Class<?> clase) throws FinanMadridException {
		return siafaDAO.findAll(clase);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findAll(java.lang.Class, java.lang.String)
	 */
	@Override
	public List<?> findAll(Class<?> clase, String order) throws FinanMadridException {
		return siafaDAO.findAll(clase, order);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findUniqueByProperties(java.lang.Class, java.lang.String, java.lang.Object[])
	 */
	@Override
	public Object findUniqueByProperties( Class<?> clase, String properties, Object... values) throws FinanMadridException{
		return siafaDAO.findUniqueByProperties(clase, properties, values);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findUniqueByProperties(java.lang.Class, finanmadrid.persistencia.filters.UniqueOperation, java.lang.String, java.lang.Object[])
	 */
	@Override
	public Object findUniqueByProperties( Class<?> clase, UniqueOperation uniqueOperation, String properties, Object... values) throws FinanMadridException{
		try {
			return siafaDAO.findUniqueByProperties(clase,uniqueOperation, properties, values);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar registro unico por mas de una propiedad.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findByProperties(java.lang.Class, java.lang.String, java.lang.Object[])
	 */
	@Override
	public List<?> findByProperties( Class<?> clase, String propertiesString, Object... values) {
		return siafaDAO.findByProperties(clase, propertiesString, values);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findByExample(java.lang.Object)
	 */
	@Override
	public List<?> findByExample(Object instance) {
		return siafaDAO.findByExample(instance);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findById(java.io.Serializable, java.lang.Class)
	 */
	@Override
	public Object findById(Serializable id, Class<?> clase) {
		return siafaDAO.findById(id, clase);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findByProperty(java.lang.String, java.lang.Object, java.lang.Class, org.hibernate.criterion.Order)
	 */
	@Override
	public List<?> findByProperty(String propertyName, Object value, Class<?> clase, Order order) {
		return siafaDAO.findByProperty(propertyName, value, clase, order);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findByProperty(java.lang.String, java.lang.Object, java.lang.Class)
	 */
	@Override
	public List<?> findByProperty(String propertyName, Object value, Class<?> clase) {
		return siafaDAO.findByProperty(propertyName, value, clase);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findUniqueByProperty(java.lang.String, java.lang.Object, java.lang.Class)
	 */
	@Override
	public Object findUniqueByProperty(final String propertyName, final Object value, final Class<?> clase){
		return siafaDAO.findUniqueByProperty(propertyName, value, clase);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findUniqueByProperty(finanmadrid.persistencia.filters.UniqueOperation, java.lang.String, java.lang.Object, java.lang.Class)
	 */
	@Override
	public Object findUniqueByProperty(UniqueOperation uniqueOperation, final String propertyName, final Object value, final Class<?> clase) throws FinanMadridException {
		try {
			return siafaDAO.findUniqueByProperty(uniqueOperation, propertyName, value, clase);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al consultar resultado unico por propiedad llave en " + clase.getCanonicalName());
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#getMaxID(java.lang.Class, java.lang.String)
	 */
	@Override	
	public Long getMaxID(Class<?> clase, String campoId) throws FinanMadridException {
		return new Long(siafaDAO.getMaxId(clase, campoId).toString());
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#getMax(java.lang.Class, java.lang.String, java.lang.String)
	 */
	@Override
	public Long getMax(Class<?> clase, String campoId,String where ) throws FinanMadridException {
		return Long.valueOf(siafaDAO.getMax(clase, campoId,where).toString());
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findByNamedQuery(java.lang.String)
	 */
	@Override
	public Collection<?> findByNamedQuery(final String namedQuery) throws FinanMadridException {
		try {
			Query query =  siafaDAO.getSesion().getNamedQuery(namedQuery);
			return query.list();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejecutar Named Query");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#findByWhere(java.lang.String, java.lang.Class)
	 */
	@Override
	public List<?> findByWhere(String where, Class<?> clase){
		return getSiafaDAO().findByWhere(where, clase);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#consultarConProyeccionYwhere(java.lang.String, java.lang.String, java.lang.Class)
	 */
	@Override
	public List<?> consultarConProyeccionYwhere(String proyeccion, String where, Class<?> clase){
		return getSiafaDAO().consultarConProyeccionYwhere(proyeccion,where, clase);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#get(java.lang.Class, java.io.Serializable)
	 */
	@Override
	public Object get(final Class<?> entityClass,final Serializable id) throws FinanMadridException {
		try {
			Object object =  siafaDAO.get(entityClass, id);
			return object;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al obtener objeto persistente mediante GET");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.SiafaService#flush()
	 */
	@Override
	public void flush()  throws FinanMadridException {
		try {
			siafaDAO.flush();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al ejcutar comando FLUSH");
		}
	}
	
	
	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}

	public SiafaDAO getSiafaDAO() {
		return siafaDAO; 
	}

}

