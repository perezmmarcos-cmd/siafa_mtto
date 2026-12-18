package finanmadrid.persistencia.filters;

import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;
import hildebrando.framework.util.hql.SqlFactory;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;


public abstract class ParamFilter extends SqlFilter 
{
	/**
	 * optional parameters: parametros adicionales en la consulta
	 */
	private List<SqlBean> optional;
	/**
	 * required parameters: parametros definidos en el query
	 */
	private List<SqlBean> defined;

	public void addOptional(SqlBean param)
	{
		if(optional == null)
			optional = new ArrayList<SqlBean>();
		optional.add(param);
	}
	
	public void addRequiredParameter(String name, Object vo)
	{
		SqlBean param = new SqlBean();
		param.setName(name);
		param.setVo(vo);
		defined.add(param);
	}
	
	public void addOptionalParameter(String name, SqlConds cond, Object vo)
	{
		SqlBean param = new SqlBean();
		param.setName(name);
		param.setCond(cond);
		param.setVo(vo);
		optional.add(param);
	}
	
	@Override
	protected void addOptionalParameters(Query query)
	{
		if(defined == null)
			return;
		for(SqlBean def : defined)
		{
			query.setParameter(def.getName(), def.getVo());
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery)
	{
		stringSqlQuery.append(SqlFactory.mkParamsWhere(optional));
	}

	public List<SqlBean> getOptional() {
		return optional;
	}

	public void setOptional(List<SqlBean> optional) {
		this.optional = optional;
	}

	public List<SqlBean> getDefined() {
		return defined;
	}

	public void setDefined(List<SqlBean> defined) {
		this.defined = defined;
	}
	
	

}
