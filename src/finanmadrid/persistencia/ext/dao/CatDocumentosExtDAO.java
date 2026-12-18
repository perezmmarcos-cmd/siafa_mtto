package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatDocumentos;

@SuppressWarnings("unchecked")
public class CatDocumentosExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(CatDocumentosExtDAO.class);
	
	/**
	 * Codigo: memoria rota
	 * 
	 * @param doc
	 * @return
	 */
	
    public List<CatDocumentos> findByPT(CatDocumentos doc)
    {
    	log.debug("finding CatDocumentos instance type value: " + doc);
    	Session session = getSession();
          try {
             String queryString = "from CatDocumentos as model where " +
             		"model.id.catTipoDocumentos.tipoDocumento =:doc and model.id.catPersonas.tipoPersona =:per order by model.id.idDocumento asc";
             Query queryObject = session.createQuery(queryString);
    		 queryObject.setParameter("doc", doc.getId().getCatTipoDocumentos().getTipoDocumento());
    		 queryObject.setParameter("per", doc.getId().getCatPersonas().getTipoPersona());
    		 return queryObject.list();
          } catch (RuntimeException re) {
             log.error("find by type name failed", re);
             throw re;
          } finally {
  			session.close();
  		}
    }
    
    /**
     * Usado en DocumentosManejador.insertaDocumentosFis
     * con transaccion que cierra session de forma explicita
     * 
     * @param doc
     * @return
     */
    public List<CatDocumentos> findTpDcDesc(CatDocumentos doc)
    {
    	log.debug("finding CatDocumentos description instance value: " + doc);
          try {
             String queryString = "from CatDocumentos as model where " +
             	"model.id.catTipoDocumentos.tipoDocumento =:doc and model.id.catPersonas.tipoPersona =:per and " +
             	"model.descripcion =:desc";
             Query queryObject = getSession().createQuery(queryString);
    		 queryObject.setParameter("doc", doc.getId().getCatTipoDocumentos().getTipoDocumento());
    		 queryObject.setParameter("per", doc.getId().getCatPersonas().getTipoPersona());
    		 queryObject.setParameter("desc", doc.getDescripcion());
    		 return queryObject.list();
          } catch (RuntimeException re) {
             log.error("find by description name failed", re);
             throw re;
          }
    }
    
    public Long maxId()
    {
    	log.debug("max id CatDocumentos");
        try {
           String queryString = "select max(model.id.idDocumento) + 1 from CatDocumentos as model";
           Query queryObject = getSession().createQuery(queryString);
  		 return (Long) queryObject.uniqueResult();
        } catch (RuntimeException re) {
           log.error("find by description name failed", re);
           throw re;
        }
    }
    
    public CatDocumentos findByIdDoc(CatDocumentos doc)
    {
    	log.debug("finding CatDocumentos description instance value: " + doc);
          try {
             String queryString = "from CatDocumentos as model where model.id.idDocumento =:doc order by id.idDocumento asc  ";
             Query queryObject = getSession().createQuery(queryString);
    		 queryObject.setParameter("doc", doc.getId().getIdDocumento());
    		 return (CatDocumentos) queryObject.uniqueResult();
          } catch (RuntimeException re) {
             log.error("find by description name failed", re);
             throw re;
          }
    }

    
    public void attachDirty(CatDocumentos instance) {
		log.debug("attaching dirty CatDocumentos instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
