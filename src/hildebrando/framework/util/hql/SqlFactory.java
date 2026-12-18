package hildebrando.framework.util.hql;

import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.Session;

public class SqlFactory 
{
	/**
	 * crea sentencia where de lista de parametros
	 * @param params
	 * @return
	 * @see SqlBean 
	 */
	public static String mkParamsWhere(List<SqlBean>params)
	{
		String sql = "";
		if(params == null)
			return sql;
		boolean first = true;
		for(SqlBean param : params)
		{
			if(first){
				sql += " where ";
				first = false;
			}else{
				sql += " and ";
			}
			sql += param.getName() + " " + param.getCond().getOp() + " " + param.getVo(); 
		}
		return " " + sql + " ";
	}
	/*
	public static String mkSql(String bsql, List<SqlBean>params, boolean first)
	{
		for(SqlBean param : params)
		{
			if(first){
				bsql += " where ";
				first = false;
			}else{
				bsql += " and ";
			}
			bsql += param.getCond().getOp(); 
		}
		return " " + bsql + " ";
	}
	*/
	public static SQLQuery mkQuery(Session session, String sql)
	{	
		return session.createSQLQuery(sql);
	}
}
