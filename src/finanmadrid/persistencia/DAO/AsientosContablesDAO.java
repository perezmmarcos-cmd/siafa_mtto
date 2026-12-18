package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.SqlAsientosTxt;

/**
 * A data access object (DAO) providing persistence and search support for
 * AsientosContables entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("unchecked")
public class AsientosContablesDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(AsientosContablesDAO.class);
	
	public String getPeriodoActual()
	{
		return (String) getSession().createQuery(" select substr(PERIODO, 1, 4)||'0'||substr(PERIODO, -2) "+
				 " from VwFechaPeriodoConta "+
				 " where ABIERTO = 'S' ").uniqueResult();
	}
	
	public List<SqlAsientosTxt> getTableCierre(){
		try{
			String sql="  select NOMBRE_ARCHIVO, count(NOMBRE_ARCHIVO)registros, "+
			"  sum(decode(id_cuenta, 13120200, "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_13120200, "+
			"  sum(decode(id_cuenta, 13190800,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_13190800, "+
			"  sum(decode(id_cuenta, 14030002,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_14030002, "+
			"  sum(decode(id_cuenta, 13120100,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_13120100, "+
			"  sum(decode(id_cuenta, 13190500,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_13190500, "+
			"  sum(decode(id_cuenta, 14030100,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_14030100, "+
			"  sum(decode(id_cuenta, 13533200, "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_13533200, "+
			"  sum(decode(id_cuenta, 13530300, "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_13530300, "+
			"  sum(decode(id_cuenta, 13720100,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_13720100, "+
			"  sum(decode(id_cuenta, 14030200,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_14030200, "+
			"  sum(decode(id_cuenta, 78000305,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_78000305, "+
			"  sum(decode(id_cuenta, 78000306,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_78000306, "+
			"  sum(decode(id_cuenta, 53050001, "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_53050001, "+
			"  sum(decode(id_cuenta, 24030701, "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_24030701, "+
			"   sum(decode(id_cuenta, 63014000, "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_63014000, "+
			"   sum(decode(id_cuenta, 53050002,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_53050002, "+
			"   sum(decode(id_cuenta, 24030702, "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_24030702, "+
			"   sum(decode(id_cuenta, 62010000,  "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_62010000, "+
			"   sum(decode(id_cuenta, 26010100, "+
			"   case naturaleza "+
			"    when 'C' then (importe * -1) "+
			"    else importe "+
			"   end)) C_26010100, PERIODO "+
			"   from asientos_txt "+
			"   where periodo = "+getPeriodoActual()+""+
			"   group by NOMBRE_ARCHIVO, PERIODO "+
			"   order by NOMBRE_ARCHIVO " 
			;
			List<SqlAsientosTxt> lista = getSession().createSQLQuery(
				sql).addEntity(SqlAsientosTxt.class).list();
				return lista;
		}catch(RuntimeException re){
			log.error("El campo periodo_actual", re);
			throw re;
		}
	}
}