/**
 * 
 */
package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.DAO.CatPerfilesDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;

/**
 * @author hilde
 * 
 */
@SuppressWarnings("unchecked")
public class CatPerfilesExDAO extends CatPerfilesDAO {

	/**
	 * Codigo: memoria rota
	 * @param param
	 * @return
	 */
	public List<CatPerfiles> perfsParam(String param) {
		Session session = getSession();
		try {
			return session.createSQLQuery(" select * from cat_perfiles where cve_perfil in (" + param + ") ").addEntity(CatPerfiles.class).list();
		} finally {
			session.close();
		}
	}

	public List<CatPerfiles> perfsParamUser(String param, Object idUser) {
		return getSession().createSQLQuery(" select cp.* " + "from REL_USUARIO_PERFILES rup " + "inner join cat_perfiles cp on cp.cve_perfil = rup.cve_perfil " + "where rup.cve_perfil in (" + param + ") and id_usuario =:idUser ").addEntity(CatPerfiles.class).setParameter("idUser", idUser).list();
	}

	/**
	 * Se usa en transaccion con cierre de sesion explicito
	 * @return
	 */
	public Long maxId() {
		try {
			String queryString = "select nvl(max(cvePerfil),0) +1 from CatPerfiles as model";
			return (Long) getSession().createQuery(queryString).uniqueResult();
		} catch (RuntimeException re) {
			throw re;
		} 
	}

	/**
	 * Codigo: memoria rota
	 * @param find
	 * @return
	 */
	public List<CatPerfiles> find(CatPerfiles find) {
		Session session = getSession();
		try {
			Criteria crite = session.createCriteria(CatPerfiles.class);
			if (find.getCvePerfil() != null)
				crite.add(Expression.eq("cvePerfil", find.getCvePerfil()));
			if (Parser.isCad(find.getNombre()))
				crite.add(Expression.like("nombre", find.getNombre(), MatchMode.ANYWHERE));
			if (Parser.isCad(find.getDescripcion()))
				crite.add(Expression.like("descripcion", find.getDescripcion(), MatchMode.ANYWHERE));
			return crite.list();
		} finally {
			session.close();
		}
	}
}
