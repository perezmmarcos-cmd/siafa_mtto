package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.Prospecto;

/**
 * A data access object (DAO) providing persistence and search support for FmatfTProspectosAccionistas entities. Transaction control of the save(), update() and delete() operations can directly support Spring container-managed transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas
 * @author MyEclipse Persistence Tools
 */

public class FmatfTProspectosAccionistasExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(FmatfTProspectosAccionistasExtDAO.class);
	private ProspectoExtDAO prospectoDAO = new ProspectoExtDAO();
	/**
	 * 
	 * @param idProsOper
	 * @param tipoPersona
	 * @param tipoAccesorio
	 * @param idRol
	 * @return
	 */
	public List getMenuAccionistas(Long idProsOper, Long tipoPersona, Long tipoAccesorio, Long idRol) {
		log.debug("Consulatando accionistas fisicos...");
		try {

			StringBuilder stringBuilder = new StringBuilder("select f.id_persona, f.nombre, f.paterno, f.materno, f.rfc, pa.participacion_porcentaje, pa.cargo_publico, paaa.descripcion regimen");
			stringBuilder.append(" from prospecto p");
			stringBuilder.append(" inner join fmatf_t_prospectos_accionistas pa on p.id_accesorio = pa.id_pros_accionista");
			stringBuilder.append(" left join fmatf_t_regimen_accionista paaa on paaa.id_regimen_accionista = pa.id_regimen_accionista");
			
			stringBuilder.append(" inner join fisicas f on p.id_persona = f.id_persona");

			stringBuilder.append(" where");
			stringBuilder.append(" p.id_pros_oper = ?");
			stringBuilder.append(" and p.tipo_persona = ?");
			stringBuilder.append(" and p.tipo_accesorio = ?");
			stringBuilder.append(" and p.id_rol = ?");

			Query queryObject = getSession().createSQLQuery(stringBuilder.toString());
			queryObject.setLong(0, idProsOper);
			queryObject.setLong(1, tipoPersona);
			queryObject.setLong(2, tipoAccesorio);
			queryObject.setLong(3, idRol);

			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	public List getMenuAccionistasMorales(Long idProsOper, Long tipoPersona, Long tipoAccesorio, Long idRol) {
		log.debug("Consulatando accionistas morales...");
		try {

			StringBuilder stringBuilder = new StringBuilder("select f.id_persona, f.razon_social nombre, null paterno, null materno, f.rfc, pa.participacion_porcentaje, pa.cargo_publico, paaa.descripcion regimen");
			stringBuilder.append(" from prospecto p");
			stringBuilder.append(" inner join fmatf_t_prospectos_accionistas pa on p.id_accesorio = pa.id_pros_accionista");
			stringBuilder.append(" left join fmatf_t_regimen_accionista paaa on paaa.id_regimen_accionista = pa.id_regimen_accionista");
			
			stringBuilder.append(" inner join morales f on p.id_persona = f.id_persona");

			stringBuilder.append(" where");
			stringBuilder.append(" p.id_pros_oper = ?");
			stringBuilder.append(" and p.tipo_persona = ?");
			stringBuilder.append(" and p.tipo_accesorio = ?");
			stringBuilder.append(" and p.id_rol = ?");

			Query queryObject = getSession().createSQLQuery(stringBuilder.toString());
			queryObject.setLong(0, idProsOper);
			queryObject.setLong(1, tipoPersona);
			queryObject.setLong(2, tipoAccesorio);
			queryObject.setLong(3, idRol);

			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	/**
	 * 
	 * @param prospectoAccionista
	 * @throws Exception
	 */
	public void eliminaDB(Prospecto prospectoAccionista) throws Exception{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			log.debug("Iniciando eliminación de Accionista...");
			prospectoDAO.delete(prospectoAccionista,session);
			FmatfTProspectosAccionistas accionista = findById(prospectoAccionista.getId().getIdAccesorio());
			delete(accionista);	
			tx.commit();
			log.debug("Eliminación de Accionista terminada satisfactoriamente.");
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
		
	}
	
	

	@SuppressWarnings("unchecked")
	public List<FmatfTFormatoUnicoMoral> getFormatoUnico(Long idProsOper, Long idPersona) {
		log.debug("Consulatando accionistas morales...");
		try {
			String sql ="select * "+
			" from fmatf_t_formato_unico_moral p"+
			" where"+
			" p.id_pros_oper = "+idProsOper+" "+
			" and p.id_persona = "+idPersona+" ";
			List<FmatfTFormatoUnicoMoral> lista = getSession().createSQLQuery(
					sql).addEntity(FmatfTFormatoUnicoMoral.class).list();
					return lista;
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<FmatfTSoliciExtranjero> getFormatoUnicoExtranjero(Long idProsOper, Long idPersona) {
		log.debug("Consulatando accionistas morales...");
		try {
			String sql = "select * "+
						" from fmatf_t_solici_extranjero p "+
						" where "+
						" p.id_pros_oper = "+idProsOper+" "+
						" and p.id_persona = "+idPersona+" "+
						" and p.tipo_pep = "+"'ACCIONISTA'"+" ";
			List<FmatfTSoliciExtranjero> lista = getSession().createSQLQuery(
					sql).addEntity(FmatfTSoliciExtranjero.class).list();
					return lista;
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	public void eliminaDBExtranjeroRegimen(FmatfTSoliciExtranjero fmatfTSoliciExtranjero) throws Exception{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			log.debug("Iniciando eliminación de eliminaDBExtranjeroRegimen...");
			prospectoDAO.deleteDBExtranjeroRegimen(fmatfTSoliciExtranjero);
			FmatfTSoliciExtranjero accionista = findByIdFmatfTSoliciExtranjero(fmatfTSoliciExtranjero.getIdSoliciExtranjero());
			deleteExtranjero(accionista);	
			tx.commit();
			log.debug("Eliminación de eliminaDBExtranjeroRegimen terminada satisfactoriamente.");
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
		
	}
	
	public void eliminaDBFormatoMoralRegimen(FmatfTFormatoUnicoMoral fmatfTFormatoUnicoMoral) throws Exception{
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			log.debug("Iniciando eliminación de eliminaDBFormatoMoralRegimen...");
			prospectoDAO.deleteDBFormatoMoralRegimen(fmatfTFormatoUnicoMoral);
			FmatfTFormatoUnicoMoral accionista = findByIdFmatfTFormatoUnicoMoral(fmatfTFormatoUnicoMoral.getIdFormatoUnicoMoral());
			deleteFormatoUnico(accionista);	
			tx.commit();
			log.debug("Eliminación de eliminaDBFormatoMoralRegimen terminada satisfactoriamente.");
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
		
	}
	
	
	/**
	 * 
	 * @return
	 */
	public Long maxId()
	{
		log.debug("finding max idProspectoAccesorios ");
	      try {
	         String queryString = "select nvl(max(model.idProsAccionista),0) + 1 from FmatfTProspectosAccionistas as model";
	         Query queryObject = getSession().createQuery(queryString);			 
			 return (Long) queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         log.error("find by property name failed", re);
	         throw re;
	      }
	}
	
	/**
	 * 
	 */
	public void attachDirty(FmatfTProspectosAccionistas instance) {
		log.debug("attaching dirty FmatfTProspectosAccionistas instance");
		try {
			if (instance.getIdProsAccionista() == null) {
				instance.setIdProsAccionista(maxId());
			}
			attachDirty2(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public void deleteExtranjero(FmatfTSoliciExtranjero persistentInstance) {
		log.debug("deleting FmatfTSoliciExtranjero instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	public void deleteFormatoUnico(FmatfTFormatoUnicoMoral persistentInstance) {
		log.debug("deleting FmatfTFormatoUnicoMoral instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	public void delete(FmatfTProspectosAccionistas persistentInstance) {
		log.debug("deleting FmatfTProspectosAccionistas instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	
	public FmatfTProspectosAccionistas findById(java.lang.Long id) {
		log.debug("getting FmatfTProspectosAccionistas instance with id: " + id);
		try {
			FmatfTProspectosAccionistas instance = (FmatfTProspectosAccionistas) getSession().get("finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	
	public FmatfTSoliciExtranjero findByIdFmatfTSoliciExtranjero(java.lang.Long id) {
		log.debug("getting FmatfTSoliciExtranjero instance with id: " + id);
		try {
			FmatfTSoliciExtranjero instance = (FmatfTSoliciExtranjero) getSession().get("finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public FmatfTFormatoUnicoMoral findByIdFmatfTFormatoUnicoMoral(java.lang.Long id) {
		log.debug("getting FmatfTFormatoUnicoMoral instance with id: " + id);
		try {
			FmatfTFormatoUnicoMoral instance = (FmatfTFormatoUnicoMoral) getSession().get("finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty2(FmatfTProspectosAccionistas instance) {
		log.debug("attaching dirty FmatfTProspectosAccionistas instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}