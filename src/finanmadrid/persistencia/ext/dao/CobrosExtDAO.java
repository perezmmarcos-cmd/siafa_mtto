package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

import finanmadrid.persistencia.DAO.CobrosDAO;
import finanmadrid.persistencia.pojo.Cobros;


public class CobrosExtDAO extends CobrosDAO 
{	
	public Long findMax(){
		Session session = getSession();
		try {
			Criteria crite = getSession().createCriteria(Cobros.class);
			ProjectionList projList = Projections.projectionList();
	        projList.add(Projections.max("idCobro"));
			crite.setProjection(projList);
			List ret = crite.list(); 
			Long id = new Long("1");
			if (ret != null){					
				if (ret.get(0) != null)
					id = (Long) ret.get(0) + 1;
			}		
			return id;
		} finally {
			session.close();
		}
	}

}
