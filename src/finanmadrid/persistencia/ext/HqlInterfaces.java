package finanmadrid.persistencia.ext;

import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.PagerInx;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;

@SuppressWarnings("unchecked")
public class HqlInterfaces extends HqlFactory
{
	public static List<VwLayoutContables> contentPageContables(Session session, Query hql, PagerInx inx) 
	{
		return (List<VwLayoutContables>) contentPage(session, hql, inx);
	}
}
