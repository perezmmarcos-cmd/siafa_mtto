package finanmadrid.persistencia.autorizaciones;

import java.util.HashSet;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;


/**
 * 
 * @version 1.0.0 17-02-2010 
 * @author amarroqu
 */
public class AutorizacionesDAOImpl extends HibernateDaoSupport implements AutorizacionesDAO {
	
	private static final Log log = LogFactory.getLog(AutorizacionesDAOImpl.class);
	
	@Override
	public Set<CatPerfiles> getPerfilesFromUser(CatUsuarios usuario) throws FinanMadridException{
		log.debug("Obteniendo los perfiles del usuario...");
		usuario = (CatUsuarios) getHibernateTemplate().load(CatUsuarios.class,usuario.getIdUsuario());
		Set<CatPerfiles> perfilesSet = new HashSet<CatPerfiles>();
		for (Object rel : usuario.getRelUsuarioPerfileses()) {
			RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) rel;
			perfilesSet.add(relUsuarioPerfiles.getId().getCatPerfiles());
		}
		return perfilesSet;
	}
	
}
