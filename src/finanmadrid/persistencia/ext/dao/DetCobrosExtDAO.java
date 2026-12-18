package finanmadrid.persistencia.ext.dao;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Date;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.criterion.Restrictions;

import finanmadrid.persistencia.DAO.DetCobrosDAO;
import finanmadrid.persistencia.pojo.DetCobros;

/*metodo 				Descripción:											Elaboró:	Fecha  
 *cobrosRegistrados 	Cuenta los cobros regstrados para cada operación.		DMH			11/08/2008 
 *cobrosRegistrados 	con la referencia exacta                              	JBalderas	26/08/2008
 *pagosPendienres		verificacion por estatus de aplicacion                 	JBalderas	22/01/2009
 */
public class DetCobrosExtDAO extends DetCobrosDAO 
{	
	public int getCobros(Object id)
	{
		return ((BigDecimal) getSession().createSQLQuery(" select count(*) " +
			"from det_cobros dc " +
			"where id_cobro in ( " +
				"select id_cobro " +
				"from det_cobros " +
				"where id_det_cobro =:id " +
			") ").setParameter("id", id).uniqueResult()).intValue();

	}
//	public Long findMax()
//	{
//		Criteria crite = getSession().createCriteria(DetCobros.class);
//		ProjectionList projList = Projections.projectionList();
//        projList.add(Projections.max("idDetCobro"));
//		crite.setProjection(projList);
//		List ret = crite.list(); 
//		Long id = 1L;
//		if (ret != null && ret.size() > 0)
//		{					
//			id = (Long) ret.get(0) + 1;
//		}		
//		return id;
//	}
	
//	public List<DetCobros> pagosPendienres(String propertyName, Collection restricciones) {
//		Criteria cri = getSession().createCriteria(DetCobros.class);
//		cri.add(Restrictions.eq("aplicar", "S"));
//		cri.add(Restrictions.isNull("fechaAplicacion"));
//		cri.add(Restrictions.in(propertyName, restricciones));
//		return cri.list();		
//	}

	public Long cobrosRegistrados(String referencia)
	{
		Criteria cri = getSession().createCriteria(DetCobros.class);
		cri.add(Restrictions.eq("referencia", referencia));
		Long numeroCobros = new Long(cri.list().size()); 
		return numeroCobros;		
	}	
	
	/**
	 *  Regresa el numero (Long) total de cobros por aplicar
	 *  
	 * @param date
	 * @return
	 * @author amarroqu
	 */
	public Long consultarConteoCobrosPorAplicar(final Date date) throws HibernateException, SQLException {
		StringBuffer stringQuery = new StringBuffer();
		stringQuery.append("select count(c.idCobro) ");
		stringQuery.append("from Cobros c ");
		stringQuery.append("left join c.detCobroses dc ");
		stringQuery.append("where ");
		stringQuery.append("dc.fechaAplicacion is null ");
		stringQuery.append("and trunc(c.fechaCarga) = trunc(:fechaCarga) ");
		Query query = getSession().createQuery(stringQuery.toString());
		query.setParameter("fechaCarga", date);
		return (Long) query.uniqueResult();
		
	}
	
	
	/**
	 * Regresa una lista con el nombre de los archivos que fueron aplicador y el número total de cobros por archivo 
	 * 
	 * @param date
	 * @return
	 * @author amarroqu
	 */
//	public List<NombreValor> consultarConteoCobrosAplicados(final Date date) throws HibernateException, SQLException {
//		StringBuffer stringQuery = new StringBuffer();
//		stringQuery.append("select new finanmadrid.comun.dominio.NombreValor(c.archivo, count(c.idCobro)) ");
//		stringQuery.append("from Cobros c ");
//		stringQuery.append("left join c.detCobroses dc ");
//		stringQuery.append("where ");
//		stringQuery.append("trunc(c.fechaCarga) = trunc(:fechaCarga) ");
//		stringQuery.append("and dc.fechaAplicacion is not null ");
//		stringQuery.append("group by c.archivo");
//		Query query = getSession().createQuery(stringQuery.toString());
//		query.setParameter("fechaCarga", date);
//		return (List<NombreValor>) query.list();
//	} 
	
	/**
	 * Regresa una lista con el nombre de los archivos que fueron aplicador y el número total de cobros por archivo 
	 * 
	 * @param date
	 * @return
	 * @author amarroqu
	 * ( Long idBanco, Long idTipoCobro, String archivo, Long cobrosAplicados)
	 */
//	public List<SqlConciliacionCobros> consultarConteoCobrosAplicadosBanco(final Date date) throws HibernateException, SQLException {
//		StringBuffer stringQuery = new StringBuffer();
//		stringQuery.append("select  new finanmadrid.model.nopersistente.ConteoCobros(min(c.catBancos.idBanco), min(c.catTiposCobro.idTipoCobro),  c.archivo, count(c.idCobro)  )  ");
//		stringQuery.append("from Cobros c ");
//		stringQuery.append("left join c.detCobroses dc ");
//		stringQuery.append("where ");
//		stringQuery.append("trunc(c.fechaCarga) = trunc(:fechaCarga) ");
//		stringQuery.append("and dc.fechaAplicacion is not null ");
//		stringQuery.append("group by c.archivo");
//		Query query = getSession().createQuery(stringQuery.toString());
//		query.setParameter("fechaCarga", date);			
//		return (List<SqlConciliacionCobros>) query.list();
//	}
	
//	public int getTotalXreferencia(String referencia){
//		return ((BigDecimal) getSession().createSQLQuery(" select COUNT(det.REFERENCIA) " +
//			"from det_cobros det " +
//				"where det.REFERENCIA = :referencia" ).setParameter("referencia", referencia).uniqueResult()).intValue();
//
//	}
	
	
//	public int getMaximoIdCobro(String referencia){
//		return ((BigDecimal) getSession().createSQLQuery(" select " +
//			"max(det.id_det_cobro) cobro " +
//			"from det_cobros det " +
//				"where det.referencia = :referencia" ).setParameter("referencia", referencia).uniqueResult()).intValue();
//
//	}
	
//	public int getUltimoIdentificadorCnbv(int id){
//		return ((BigDecimal) getSession().createSQLQuery(" select det.identificador_cobro_cnbv " +
//			"from det_cobros det " +
//				"where det.id_det_cobro = :id " ).setParameter("id", id).uniqueResult()).intValue();
//
//	}
	

	public int getUltimoIdentificadorXReverso(String referencia){
		return ((BigDecimal) getSession().createSQLQuery(" select case when max(det.identificador_cobro_cnbv) is null then 0 else max(det.identificador_cobro_cnbv) end " +
			"from det_cobros det " +
				"where det.referencia= :referencia " ).setParameter("referencia", referencia).uniqueResult()).intValue();

	}

	public String getReferenciaXPagoManual(String contrato){
		return ((String) getSession().createSQLQuery(" select max(o.referencia_unica) referencia from operaciones o " +
			" left join det_cobros det on o.referencia_unica = det.referencia " +
				" where o.numero_contrato = :contrato " ).setParameter("contrato", contrato).uniqueResult());

	}
	
	
}
