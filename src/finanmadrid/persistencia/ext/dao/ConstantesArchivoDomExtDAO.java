package finanmadrid.persistencia.ext.dao;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.ConstantesArchivoDom;

public class ConstantesArchivoDomExtDAO extends BaseHibernateDAO {
	
	public ConstantesArchivoDom findBy(ConstantesArchivoDom constante)
	{
		Criteria crite = getSession().createCriteria(ConstantesArchivoDom.class);
		if (constante != null) 
		{
			if(constante.getCatBancos() != null)
				if(constante.getCatBancos().getIdBanco()!=null)
					crite.add(Restrictions.eq("catBancos.idBanco",constante.getCatBancos().getIdBanco()));
			if(Parser.isCad(constante.getAbreviatura()))
				crite.add(Restrictions.eq("abreviatura",constante.getAbreviatura()));
		}
		return (ConstantesArchivoDom)crite.uniqueResult();
	}

}
