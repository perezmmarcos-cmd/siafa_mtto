package hildebrando.framework.util.hql;

import hildebrando.framework.logging.Logger;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.comun.dominio.parser.Parser;

public class HqlFactory 
{
	public static int PAGE_SIZE = 500;

	/**
	 * condiciones comparacion
	 */
	public static enum Conds 
	{
		EQ("=:"),
		LIKE(" like '%vo%'"),
		GE(">:"),
		LE("<:"),
		IN(" in (vo)"),
		NE("!=:"),
		GEQ(">=:"),
		LEQ("<=:"),
		IS("is");
		
		private String op;
		
		private Conds(String op)
		{
			this.op = op;
		}
		
		public String getOp()
		{
			return op;
		}
		
		public String getOpVo(String vo)
		{
			return op.replace("vo", vo);
		}
	}
	public static List<?> contentPage(Session session, Query hql, PagerInx inx)
	{
		try {
			session.flush();
			session.clear();
			hql.setFirstResult(inx.getPosition());
			hql.setMaxResults(inx.getSize());
			return hql.list();
		} catch (Exception e) {
			e.printStackTrace();	
			return new ArrayList<Object>();
		}
	}
	
	public String strFactory(List<HqlBean> params, String prex, String post)
	{
		String source = "";
		if(Parser.isCad(prex))
			source = prex;
		source += mkParamsWhere(params);
		if(Parser.isCad(post))
			source += " " + post;
		return source;
	}

	public static String mkParamsWhere(List<HqlBean> params)
	{
		String source = "";
		boolean first = true;
		for(HqlBean param : params)
		{
			if(first == true)
			{
				source += " where ";
				first = false;
			}else{
				source += " and ";
			}
			switch( param.getCond())
			{
				case EQ:
				case GE: 
				case LE:
				case NE:
				case GEQ:
				case LEQ: 
					source += param.getPath() + param.getCond().getOp() + param.getName();
					break;
				case LIKE: 
				case IN:
					source += param.getPath() + param.getCond().getOpVo(param.getVo() + "");
					break;
			}
		}
		return source;
	}
	
	public Long count(String source, List<HqlBean> params, Session session)
	{
		return count(source, params, session, null);
	}
	
	public Query factoriza(String source, List<HqlBean> params, Session session)
	{
		return factoriza(source, params, session, null);
	}

	public Long count(String source, List<HqlBean> params, Session session, String post)
	{
		source = strFactory(params, "select count(*) from " + source, post);
		Query hql = session.createQuery(source);
		attParams(hql, params);
		return (Long)hql.uniqueResult();
	}
	
	public static void attParams(Query hql, List<HqlBean> params)
	{
		for(HqlBean param : params)
		{
			switch(param.getCond())
			{
				case LIKE:
				case IN:
					continue;
				default:
					hql.setParameter(param.getName(), param.getVo());
					break;
			}
		}
	}
	public Query factoriza(String source, List<HqlBean> params, Session session, String post)
	{
		source = strFactory(params, "from " + source, post);
		Query hql = session.createQuery(source);
		attParams(hql, params);
		return hql;
	}
	
	public PagerBean pager(String sql, Session session, Class<?> entity)
	{
		return pager(((BigDecimal) session.createSQLQuery("select count(*) from( " + sql + " )").
				uniqueResult()).
				longValue(), 
			session.createSQLQuery(sql).
				addEntity(entity));
	}
	public List list(String sql, Session session,Class<?> entity)
	{
		session.flush();
		session.clear();
		return session.createSQLQuery(sql).
		addEntity(entity).list();
	}
	public PagerBean pager(Long cta, Query hql)
	{
		PagerBean pager = new PagerBean();
		pager.setHql(hql);
		pager.setPages(new ArrayList<PagerInx>());
		for(int i=0; i<(cta / PAGE_SIZE) + 1; i++)
		{
			PagerInx inx = new PagerInx();
			inx.setPosition(i * PAGE_SIZE);
			inx.setSize(PAGE_SIZE);
			pager.getPages().add(inx);
		}
		Logger.log(Logger.INFO, "Pager: " + cta + "/" + pager.getPages().size());
		return pager;
	}
}
