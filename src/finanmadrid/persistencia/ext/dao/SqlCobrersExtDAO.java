package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlFactory;

import java.util.List;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.LockMode;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.SqlCobrers;
import finanmadrid.util.singleton.SingleCatParametros;

@SuppressWarnings("unchecked")
public class SqlCobrersExtDAO extends BaseHibernateDAO 
{
	public void attachClean(SqlCobrers instance) 
	{
		try {
			getSession().lock(instance, LockMode.NONE);
		} catch (RuntimeException re) {
			
		}
	}
	
	/**
	 * vive en sesion anidada, hay que cambiar arquitectura
	 * @return
	 */
	private String sqlBase()
	{
		try
		{
			getSession().flush();
			getSession().clear();
		}catch(Exception e){
			Logger.log(Logger.ERROR, SqlCobrersExtDAO.class + " error:sqlBase " + e.getMessage());
		}
		String consulta =
		" select up.id_usuario, dpn.id_datos_per_nivel, id_cobrador " +
			"from cat_usuarios cu " +
				"inner join ( " +
					"select rup.id_usuario, max(rup.cve_perfil) " +
					"from REL_USUARIO_PERFILES rup " +
//					"where rup.cve_perfil in ("+SingleCatParametros.getInstance().getGrupoCobranza() +") " +
					"where rup.cve_perfil in ("+ParametrosSistema.obtenerValor(IndiceParametros.GRUPO_COBRANZA) +") " +
					"group by rup.id_usuario " +
				")up on cu.id_usuario = up.id_usuario and cve_status_usuario = 1 " +
				"inner join rel_usuario_nivel run on up.id_usuario = run.id_usuario " +
				"inner join datos_per_niveles dpn on run.id_datos_per_nivel = dpn.id_datos_per_nivel " +
				"left join COBRADORES c on c.id_usuario = up.id_usuario ";
		return consulta;
	}
	
	public SqlCobrers findById(Long id)
	{
		return (SqlCobrers) getSession().createSQLQuery(sqlBase() +" where up.id_usuario =:id ").
			addEntity(SqlCobrers.class).
			setParameter("id", id).
			uniqueResult();
	}
	
	public List<SqlCobrers> cobrers(List<SqlBean> params)
	{
		return getSession().createSQLQuery(sqlBase() + SqlFactory.mkParamsWhere(params)).addEntity(SqlCobrers.class).list();
	}
}
