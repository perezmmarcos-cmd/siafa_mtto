package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTBitacoraTxns;

public class FmatfTBitacoraTxnsExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(FmatfTBitacoraTxnsExtDAO.class);
    
    /**
     * 
     * @param fmatfTBitacoraTxnsList
     */
    public void guardarBatch(final List<FmatfTBitacoraTxns> fmatfTBitacoraTxnsList){
    	log.debug("Guardar Batch FmatfTBitacoraTxns ");
    	try {
			for(FmatfTBitacoraTxns btx : fmatfTBitacoraTxnsList) {
				attachDirty(btx);
			}
    	}
    	catch (Exception e) {
			e.printStackTrace();
		}
    }
    
    public void attachDirty(FmatfTBitacoraTxns instance) {
		log.debug("attaching dirty FmatfTBitacoraTxns instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
    
    public void save(FmatfTBitacoraTxns transientInstance) {
		log.debug("saving FmatfTBitacoraTxns instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
}
