package org.fmm.dao;

 import java.io.Serializable;
import java.sql.SQLException;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.logger.impl.ProcesosLog;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Example;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.PersistenciaException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.storeProcedure.SPCaller;

/**
 * Implementación de operaciones genericas a la Base de Datos
 * 
 * @author amarroqu
 */
public class SiafaDAOImpl extends HibernateDaoSupport implements SiafaDAO {
	org.apache.commons.logging.Log log = org.apache.commons.logging.LogFactory.getLog(SiafaDAOImpl.class);
	
	@Override
	public List<?> findByProperties(Class<?> clase, String propertiesString, Object... values) throws HibernateException {
		log.debug("finding "+clase+" with properties: " + propertiesString + ", value: " + values);
		try {
			String queryString = "from "+ clase.getSimpleName() + " where " + propertiesString;
			Query queryObject = getSession().createQuery(queryString);
			int i = 0;
			int j = 1;
			for (Object object : values){
				if (object instanceof Collection ) {
					queryObject.setParameterList("collec"+j, (Object[])object);
					j++;
				} else if (object instanceof Object[]){
					queryObject.setParameterList("collec"+j, (Object[])object);
					j++;
				} else {
					queryObject.setParameter(i, object);	
				}
				i++;
			}
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryObject.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return queryObject.list();
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	@Override
	public Object findUniqueByProperties(Class<?> clase, UniqueOperation uniqueOperation, String propertiesString, Object... values)  throws PersistenciaException {
		log.debug("finding "+clase+" with properties: " + propertiesString + ", value: " + values);
		try {
			StringBuilder query = new StringBuilder();
			query.append(addProjectionUniqueResult(uniqueOperation));
			query.append("from ");
			query.append(clase.getSimpleName());
			if (StringUtils.isNotBlank(propertiesString)){
				query.append(" where ");
				query.append(propertiesString);
			}
			
			Query queryObject = getSession().createQuery(query.toString());
			int i = 0;
			for (Object object : values){
				queryObject.setParameter(i, object);
				i++;
			}
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryObject.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return queryObject.uniqueResult();
		} catch (Exception e) {
			e.printStackTrace();
			throw new PersistenciaException(e, "error.persistencia", "Error al consultar resultado unico por propiedad llave en "+ clase.getCanonicalName());
		}
	}
	
	
	@Override
	public Object findUniqueByProperties(Class<?> clase, String properties, Object... values) {
		log.debug("Consultando registro único "+clase+" con propiedades "+properties+" valores "+values);
		try 
		{
			String queryString = "from "+ clase.getSimpleName() + " where " + properties;
			Query queryObject = getSession().createQuery(queryString);
			int inx = 0;
			for(Object vo : values)
			{
				queryObject.setParameter(inx++, vo);
			}
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryObject.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	@Override
	public DatosPerNiveles getDatosPerNivelFromUser(CatUsuarios usuario) throws FinanMadridException {
		log.debug("Consultando datos persona nivel del usuario "+ usuario.getIdUsuario());
		getHibernateTemplate().load(usuario, usuario.getIdUsuario());
		DatosPerNiveles datosPerNiveles = null;
		Set<RelUsuarioNivel> relUsusarioNivelsSet = (Set<RelUsuarioNivel>) usuario.getRelUsuarioNivels();
		for (Object rel : relUsusarioNivelsSet) {
			RelUsuarioNivel relUsuarioPerfiles = (RelUsuarioNivel) rel;
			datosPerNiveles = relUsuarioPerfiles.getDatosPerNiveles();
		}
		return  datosPerNiveles;
	}
	
	@Override
	public List<?> findByCriteria(DetachedCriteria criteria) throws HibernateException {
		log.debug("Consultando por criterio "+ criteria);
		return getHibernateTemplate().findByCriteria(criteria);
	}
	
	@Override
	public List<?> findByCriteria(DetachedCriteria criteria, int index, int maxRow) throws HibernateException {
		log.debug("Consultando por criterio con paginacion "+ criteria);
		return getHibernateTemplate().findByCriteria(criteria,index,maxRow);
	}
	
	@Override
	public Object get(final Class<?> entityClass,final Serializable id) throws HibernateException {
		log.debug("Consultando "+ entityClass+" por id "+ id);
		return getHibernateTemplate().get(entityClass, id);
	}
	
	@Override
	public Long getMaxId(Class<?> clase, String campoId){
		String queryString = "select nvl(max(entity."+campoId+"),0) +1 from "+clase.getName()+" as entity";
		Log log = LogFactory.getInstance(SiafaDAOImpl.class);
		log.info(queryString, ProcesosLog.IMPRIMIR_HQUERY);
		return (Long) getSession().createQuery(queryString).uniqueResult();
	}
	
	@Override
	public Long getMinId(Class<?> clase, String campoId){
		String queryString = "select nvl(min(entity."+campoId+"),0) -1 from "+clase.getName()+" as entity";
		Log log = LogFactory.getInstance(SiafaDAOImpl.class);
		log.info(queryString, ProcesosLog.IMPRIMIR_HQUERY);
		return (Long) getSession().createQuery(queryString).uniqueResult();
	}
	
	@Override
	public Long getMax(Class<?> clase, String campoId,String where ){
		String queryString = "select nvl(max(entity."+campoId+"),0) from "+clase.getName()+" as entity where "+where ;
		Log log = LogFactory.getInstance(SiafaDAOImpl.class);
		log.info(queryString, ProcesosLog.IMPRIMIR_HQUERY);
		return Long.valueOf(getSession().createQuery(queryString).uniqueResult().toString());
	}
	
	@Override
	public void eliminar(Object persistentInstance) {
		log.debug("deleting  instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	@Override
	public void eliminar(Class<?> clase, String properties, Object... values) {
		log.debug("deleting  instance");
		try {
			StringBuilder query = new StringBuilder();
			query.append("delete ");
			query.append("from ");
			query.append(clase.getSimpleName());
			
			if (StringUtils.isNotBlank(properties)) {
				query.append(" where ");
				query.append(properties);
			} else {
				throw new RuntimeException("Se debe especificar al menos un filtro, NO es posible borrar una entidad completa");
			}
			
			Query queryObject = getSession().createQuery(query.toString());
			int i = 0;
			for (Object object : values){
				queryObject.setParameter(i, object);
				i++;
			}
			queryObject.executeUpdate();
			
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.dao.SiafaDAO#actualizar(java.lang.Class, java.lang.String, java.lang.String, java.lang.Object[])
	 */
	@Override
	public void actualizar(Class<?> clase, String propertiesSet, String propertiesWhere, Object... values) {
		log.debug("deleting  instance");
		try {
			StringBuilder query = new StringBuilder();
			query.append(" update ");
			query.append(clase.getSimpleName());
			
			
			if (StringUtils.isNotBlank(propertiesSet)) {
				query.append(" set ");
				query.append(propertiesSet);
			} else {
				throw new RuntimeException("Se debe especificar al menos una propiedad a modificar");
			}
		
			
			if (StringUtils.isNotBlank(propertiesWhere)) {
				query.append(" where ");
				query.append(propertiesWhere);
			} else {
				throw new RuntimeException("Se debe especificar al menos un filtro, NO es posible actualizar una entidad completa");
			}
			
			Query queryObject = getSession().createQuery(query.toString());
			int i = 0;
			for (Object object : values){
				queryObject.setParameter(i, object);
				i++;
			}
			queryObject.executeUpdate();
			
		} catch (RuntimeException re) {
			throw re;
		}
	}

	@Override
	public Object findById(Serializable id, Class<?> clase) {
		log.debug("getting  instance with id: " + id);
		try {
			return getSession().get(clase, id);
		} catch (RuntimeException re) {
//			log.error("get failed", re);
			throw re;
		}
	}

	@Override
	public List<?> findByExample(Object instance) {
		log.debug("finding instance by example");
		try {
			List<?> results = getSession().createCriteria(instance.getClass().getCanonicalName()).add(Example.create(instance)).list();
			log.debug("find by example successful, result size: "+ results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.DAO.SiafaDAO#findByProperty(java.lang.String, java.lang.Object, java.lang.Class)
	 */
	@Override
	public List<?> findByProperty(String propertyName, Object value, Class<?> clase) throws HibernateException {
		log.debug("finding instance with property: " + propertyName + ", value: " + value);
		try {
			String queryString = "from "+ clase.getSimpleName() + " as model where model." + propertyName ;
			
			if (value instanceof String) {
				queryString += " like :param";
			} else {
				queryString += " = :param";
			}
			
			Query queryObject = getSession().createQuery(queryString);
			
			if (value instanceof String) {
				queryObject.setParameter("param", "%"+value+"%");
			} else {
				queryObject.setParameter("param", value);
			}
			
			
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.DAO.SiafaDAO#findByProperty(java.lang.String, java.lang.Object, java.lang.Class, org.hibernate.criterion.Order)
	 */
	@Override
	public List<?> findByProperty(String propertyName, Object value, Class<?> clase, Order order) throws HibernateException {
		DetachedCriteria criteria = DetachedCriteria.forClass(clase);

		if (value.getClass().isArray() ) {
			criteria.add(Expression.in(propertyName, (Long[])value));
		} else if (value instanceof String) {
			String param = (String) value;
			criteria.add(Expression.ilike(propertyName, param, MatchMode.ANYWHERE));
		} else {
			criteria.add(Expression.eq(propertyName, value));
		}
		if (order != null) {
			criteria.addOrder(order);
		}
		return getHibernateTemplate().findByCriteria(criteria);
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.DAO.SiafaDAO#findUniqueByProperty(java.lang.String, java.lang.Object, java.lang.Class)
	 */
	@Override
	public Object findUniqueByProperty(String propertyName, Object value, Class<?> clase) {
		log.debug("finding instance with property: " + propertyName + ", value: " + value);
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("from "+ clase.getSimpleName() + " as model where model." + propertyName);
			
			if (value instanceof String) {
				queryBuilder.append(" like :param");	
			} else {
				queryBuilder.append(" = :param");
			}
			Query queryObject = getSession().createQuery(queryBuilder.toString());
			queryObject.setParameter("param", value);
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryObject.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return queryObject.uniqueResult();
		} catch (RuntimeException re) {
			re.printStackTrace();
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.DAO.SiafaDAO#findUniqueByProperty(finanmadrid.persistencia.filters.UniqueOperation, java.lang.String, java.lang.Object, java.lang.Class)
	 */
	@Override
	public Object findUniqueByProperty(UniqueOperation uniqueOperation, String propertyName, Object value, Class<?> clase)  throws PersistenciaException {
		log.debug("finding instance with property: " + propertyName + ", value: " + value);
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(addProjectionUniqueResult(uniqueOperation)+ " from "+ clase.getSimpleName() + " as model where model." + propertyName);
			
			if (value instanceof String) {
				queryBuilder.append(" like :param");	
			} else {
				queryBuilder.append(" = :param");
			}
			
			Query queryObject = getSession().createQuery(queryBuilder.toString());			
			queryObject.setParameter("param", value);
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryObject.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return queryObject.uniqueResult();
		} catch (Exception e) {
			e.printStackTrace();
			throw new PersistenciaException(e, "error.persistencia", "Error al consultar resultado unico por propiedad llave en "+ clase.getCanonicalName());
		}
	}
	
	
	
	private String addProjectionUniqueResult(UniqueOperation uniqueOperation) {
		StringBuilder proyeccion = new StringBuilder("select ");
		switch (uniqueOperation.getOperacion()) {
		case SUM:
			proyeccion.append("sum("+uniqueOperation.getProperty()+") ");
			break;
		case COUNT:
			if (!StringUtils.isEmpty(uniqueOperation.getProperty())){
				proyeccion.append("count("+uniqueOperation.getProperty()+") ");
			}else{
				proyeccion.append("count(*) ");
			}
			break;	
		case AVERAGE:
			proyeccion.append("avg(" + uniqueOperation.getProperty() + ")  ");
			break;	
		case MIN:
			proyeccion.append("min(" + uniqueOperation.getProperty() + ")  ");
			break;
		case MAX:
			proyeccion.append("max(" + uniqueOperation.getProperty() + ")  ");
			break;	
		case SINGLE_PROJECTION:
		case SINGLE:	
			proyeccion = new StringBuilder("");
			break;	
		}
		return proyeccion.toString();
	}
	
	

	@Override
	public Object merge(Object detachedInstance) {
		log.debug("merging  instance");
		try {
			Object result = getSession().merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.DAO.SiafaDAO#bloquear(java.lang.Object)
	 */
	@Override
	public void bloquear(Object detachedInstance) {
		log.debug("locking instance");
		try {
			 getSession().lock(detachedInstance,LockMode.WRITE);
		} catch (RuntimeException re) {
			log.error("locking failed", re);
			throw re;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.DAO.SiafaDAO#actualizar(java.lang.Object)
	 */
	@Override
	public void actualizar(Object detachedInstance) {
		log.debug("locking instance");
		try {
			 getSession().update(detachedInstance);
		} catch (RuntimeException re) {
			log.error("locking failed", re);
			throw re;
		}
	}
	
	
	
	
	public void flush() {
		log.debug("Sincronizando sesion");
		try {
			getSession().flush();
		} catch (RuntimeException re) {
			log.error("flush failed", re);
			throw re;
		}
	}
	
	public Object load(final Object objecto, final Serializable id) {
		log.debug("attaching dirty  instance");
		try {
			getSession().load(objecto, id);
			return objecto;
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	
	@Override
	public Object guardar(final Object objecto) {
		log.debug("attaching dirty  instance");
		try {
			getSession().saveOrUpdate(objecto);
			return objecto;
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	@Override
	public Object insertar(final Object objecto) {
		log.debug("attaching dirty  instance");
		try {
			getSession().persist(objecto);
			return objecto;
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	
		@Override
	public List<?> findByWhere(String where ,  Class<?> clase) {
		
		try {
			String queryString = "from "+ clase.getSimpleName() + " as model where model." + where ;
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryString, ProcesosLog.IMPRIMIR_HQUERY);
			Query queryObject = getSesion().createQuery(queryString);						
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	@Override
	public void ejecutarSP(final SPCaller spCaller) throws SQLException, FinanMadridException{
		spCaller.construirSPCaller(getSesion());		
	}
	
	@Override
	public Session getSesion(){
		return getSession();
	}
	
	public List<?> findAll(Class<?> clase) {
		log.debug("finding all "+clase.getName()+" instances");
		try {
			String queryString = "from "+clase.getName();
			Query queryObject = getSesion().createQuery(queryString);
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryObject.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return queryObject.list();
		} catch (RuntimeException re) {
//			log.error("find all failed", re);
			throw re;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.fmm.dao.SiafaDAO#findAll(java.lang.Class, java.lang.String)
	 */
	@Override
	public List<?> findAll(Class<?> clase, String order) {
		log.debug("finding all "+clase.getName()+" instances");
		try {
			String queryString = "from "+clase.getName()+" order by "+order;
			Query queryObject = getSesion().createQuery(queryString);
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryObject.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return queryObject.list();
		} catch (RuntimeException re) {
//			log.error("find all failed", re);
			throw re;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.dao.SiafaDAO#consultarConProyeccionYwhere(java.lang.String, java.lang.String, java.lang.Class)
	 */
	@Override
	public List<?> consultarConProyeccionYwhere(String proyeccion, String where , Class<?> clase) {
		try {
			
			String queryString = "select new "+clase.getCanonicalName()+"( "+proyeccion+" ) from "+ clase.getName() + " as model where model."+where ;
			Query queryObject = getSesion().createQuery(queryString);		
			Log log = LogFactory.getInstance(SiafaDAOImpl.class);
			log.info(queryObject.getQueryString(), ProcesosLog.IMPRIMIR_HQUERY);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}


}
