package finanmadrid.persistencia.ext.dao;

import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.SqlPendientes;

@SuppressWarnings("unchecked")
public class SqlPendientesExtDAO extends BaseHibernateDAO 
{
	public List<SqlPendientes> findPend(Long idOper)
	{
		return getSession().createSQLQuery(SourceSqlParameters.saldosImpagadosRDAO.getMessage("pendienteOper")+ " order by a.numero_recibo ").
			addEntity(SqlPendientes.class).
			setParameter("oper", idOper).
			list();
	}
}
