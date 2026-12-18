
package finanmadrid.persistencia.ext.dao;

import java.util.List;

//import finanmadrid.persistencia.pojo.CatMarcas;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.SqlRptJato;
@SuppressWarnings("unchecked")
public class SqlRptJatoExtDAO extends BaseHibernateDAO {

	public List<SqlRptJato> rptJatoMarcas(String fechaI, String fechaF)
	{	
		Session session = HibernateSessionFactory.getSession();

		try {
			return session.createSQLQuery(
					" select DESCRIPCION MARCA, CANTIDAD "+
					"from CAT_MARCAS CM, "+
					"(select V.CVE_MARCA, count(*) CANTIDAD "+
					"from OPERACIONES O, VW_PROS_VEHICULO_COTIZACION VV, VEHICULOS V "+
					"where trunc(FECHA_ACTIVACION) between "+
					"to_date('"+fechaI+"', 'DD/MM/RRRR') and "+
					"to_date('"+fechaF+"', 'DD/MM/RRRR') "+
					"and O.ID_PROS_OPER = VV.ID_PROS_OPER "+
					"and VV.ID_VEHICULO = V.ID_VEHICULO "+
					"group by V.CVE_MARCA) VEHI "+
					"where CM.CVE_MARCA = VEHI.CVE_MARCA "+
					"order by 1 ").addEntity(SqlRptJato.class).list();			
		} catch (Exception e) {
			// TODO: handle exception
		}finally {
			session.flush();
			session.close();
		}
		return null;

	}
	
	public List<SqlRptJato> rptJatoPlazo(String fechaI, String fechaF)	
	{	
		Session session = HibernateSessionFactory.getSession();
		try {
			return session.createSQLQuery(	
					" select  'hasta' || to_char(C.PLAZO) || 'meses' MARCA, count(*) CANTIDAD "+
					" from OPERACIONES O, VW_PROS_VEHICULO_COTIZACION VV, COTIZACIONES C "+
					" where trunc(FECHA_ACTIVACION) between "+
					"      to_date('"+fechaI+"', 'DD/MM/RRRR') and "+
					"      to_date('"+fechaF+"', 'DD/MM/RRRR') "+
					" and O.ID_PROS_OPER = VV.ID_PROS_OPER "+
					" and VV.ID_COTIZACION = C.ID_COTIZACION "+
					" group by C.PLAZO "+ 
					" order by 1 ").addEntity(SqlRptJato.class).list();			
		} catch (Exception e) {
			// TODO: handle exception
		}finally {
			session.flush();
			session.close();
		}
		return null;
	}
	
	
	public List<SqlRptJato> rptJatoEstado(String fechaI, String fechaF)	
	{	
		Session session = HibernateSessionFactory.getSession();
		try {
			return session.createSQLQuery(		
					" select DESCRIPCION MARCA, OPERACIONES CANTIDAD "+
					"	from CAT_ESTADOS CE, "+
					"	(select V.CVE_ESTADO, count(*) OPERACIONES "+
					"	from OPERACIONES O, VW_PROS_VEHICULO_COTIZACION VV, VEHICULOS V "+
					"	where trunc(FECHA_ACTIVACION) between "+
					"	to_date('"+fechaI+"', 'DD/MM/RRRR') and "+
					"	to_date('"+fechaF+"', 'DD/MM/RRRR') "+
					"	and O.ID_PROS_OPER = VV.ID_PROS_OPER "+
					"	and VV.ID_VEHICULO = V.ID_VEHICULO "+
					"	group by V.CVE_ESTADO) VEHI "+
					"	where CE.CVE_ESTADO = VEHI.CVE_ESTADO "+
					"	order by 1 ").addEntity(SqlRptJato.class).list();			
		} catch (Exception e) {
			// TODO: handle exception
		}finally {
			session.flush();
			session.close();
		}
		return null;
	}
	

	
	
	
	public List<SqlRptJato> rptJatoUso(String fechaI, String fechaF)	
	{	
		Session session = HibernateSessionFactory.getSession();
		try {
			return session.createSQLQuery(		
					"	 select V.USADO MARCA, count(*) CANTIDAD "+
		            "    from OPERACIONES O, VW_PROS_VEHICULO_COTIZACION VV, VEHICULOS V "+ 
		            "    where trunc(FECHA_ACTIVACION) between "+
		            "    to_date('"+fechaI+"', 'DD/MM/RRRR') and  "+
		            "    to_date('"+fechaF+"', 'DD/MM/RRRR')  "+
		            "    and O.ID_PROS_OPER = VV.ID_PROS_OPER  "+
		            "    and VV.ID_VEHICULO = V.ID_VEHICULO  "+
				    "    group by V.USADO ").addEntity(SqlRptJato.class).list();
			
		} catch (Exception e) {
			// TODO: handle exception
		}finally {
			session.flush();
			session.close();
		}
		return null;
	}
	

	
	
}
