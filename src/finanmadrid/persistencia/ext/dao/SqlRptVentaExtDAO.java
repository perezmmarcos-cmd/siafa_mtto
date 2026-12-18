package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.PagerBean;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlFactory;

import java.math.BigDecimal;
import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.SqlRptVenta;
import finanmadrid.persistencia.pojo.SqlRsmVenta;

@SuppressWarnings("unchecked")
public class SqlRptVentaExtDAO extends BaseHibernateDAO 
{
	private String getSqlRptVentaBase()
	{
		return SourceSqlParameters.sqlParameter.getMessage("rptVentas");
	}
	
	private String getRsmRptVenta(List<SqlBean> params)
	{
		return " select datos_nivel_1, sum(monto_financiado) monto_financiado, count(id_oper) operaciones , avg(tasa_base) tasa, " +
				"avg(plazo) plazo, sum(c.valor_vehiculo) valor_vehiculo, sum(c.enganche/c.valor_vehiculo)  enganche " +
				"from (" + getSqlRptVentaBase() + SqlFactory.mkParamsWhere(params) + ")rv " +
					"inner join cotizaciones c on rv.id_cotizacion = c.id_cotizacion " +
					"inner join condiciones_tarifa ct on c.id_condicion = ct.id_condicion " +
					"group by datos_nivel_1";
	}
	
	public List<SqlRsmVenta> rsmRptVenta(List<SqlBean> params)
	{
		return getSession().createSQLQuery(getRsmRptVenta(params)).addEntity(SqlRsmVenta.class).list();
	}
	
	public PagerBean rptVenta(List<SqlBean> params)
	{
		HqlFactory fsql = new HqlFactory();
		return fsql.pager(
			((BigDecimal)
				(SqlFactory.mkQuery(
					getSession()," select count(*) " + "from ( " + getSqlRptVentaBase() + SqlFactory.mkParamsWhere(params) + " )").
			uniqueResult())).
			longValue(), 
			SqlFactory.mkQuery(getSession(), getSqlRptVentaBase() + SqlFactory.mkParamsWhere(params)).addEntity(SqlRptVenta.class));
	}
	
}
