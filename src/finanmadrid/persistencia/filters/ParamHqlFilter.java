package finanmadrid.persistencia.filters;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;

public class ParamHqlFilter extends HqlFilter {

	private Class<?> patter;
	private List<HqlBean> defined;
	private List<HqlBean> required;
	
	public void addDefined(HqlBean param)
	{
		if(defined == null)
			defined = new ArrayList<HqlBean>();
		defined.add(param);
	}
	public void addRequired(HqlBean param)
	{
		if(required == null)
			required = new ArrayList<HqlBean>();
		required.add(param);		
	}
	@Override
	protected void addOptionalParameters(Query query) {
		if(defined != null)
		{
			HqlFactory.attParams(query, defined);
		}
		if(required != null)
		{
			HqlFactory.attParams(query, required);
		}

	}
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) 
	{
		stringHqlQuery.append(HqlFactory.mkParamsWhere(defined));
	}
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {}
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from " + patter.getCanonicalName());
		
	}
	public ParamHqlFilter(Class<?> patter) {
		super();
		this.patter = patter;
	}
}
