package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.HqlFactory.Conds;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;
import hildebrando.framework.util.hql.SqlFactory;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import oracle.jdbc.OracleTypes;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

@SuppressWarnings("unchecked")
public class DatosPerNivelesExtDAO extends BaseHibernateDAO 
{
	
	private static final Log log = LogFactory.getLog(DatosPerNivelesExtDAO.class);
	
	public DatosPerNiveles findById(java.lang.Long id) {
		log.debug("getting DatosPerNiveles instance with id: " + id);
		try {
			DatosPerNiveles instance = (DatosPerNiveles) getSession().get(
					"finanmadrid.persistencia.pojo.DatosPerNiveles", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	/**
	 * generar el parametro de consulta sql para consultas por usuario de venta
	 * @param params
	 * @return
	 */
	protected HqlBean patterIdSql(List<HqlBean> params)
	{
		HqlBean param = new HqlBean();
		param.setPath("po.id_datos_per_nivel");
		param.setCond(Conds.IN);
		param.setVo(hqlIds(params));
		return param;
	}
	
	/**
	 * generar el parametro de consulta hql para consultas por usuario de venta
	 * @param params
	 * @return
	 */
	protected HqlBean patterIdHql(List<HqlBean> params)
	{
		HqlBean param = new HqlBean();
		param.setPath("pvc.prospectoOperaciones.datosPerNiveles.idDatosPerNivel");
		param.setCond(Conds.IN);
		param.setVo(getIdsHql(params));
		return param;
	}

	/**
	 * crea mapeo hql de foreing keys 
	 * @param dpn
	 * @return
	 */
	public List<HqlBean> mkKeysHql(DatosPerNiveles dpn)
	{
		List<HqlBean> params = new ArrayList<HqlBean>();
		if(dpn.getCatNivel1() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpnn1");
			dparam.setPath("dpn.CatNivel1.id.idNivel1");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel1().getId().getIdNivel1());
			params.add(dparam);
		}
		if(dpn.getCatNivel2() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpnn2");
			dparam.setPath("dpn.CatNivel2.id.idNivel2");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel2().getId().getIdNivel2());
			params.add(dparam);
		}
		if(dpn.getCatNivel3() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpnn");
			dparam.setPath("dpn.CatNivel.id.idNivel");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel3().getId().getIdNivel3());
			params.add(dparam);
		}
		if(dpn.getCatNivel4() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpnn4");
			dparam.setPath("dpn.CatNivel4.id.idNivel4");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel4().getId().getIdNivel4());
			params.add(dparam);
		}
		if(dpn.getCatNivel5() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpnn5");
			dparam.setPath("dpn.CatNivel5.id.idNivel5");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel5().getId().getIdNivel5());
			params.add(dparam);
		}
		return params;
	}

	/**
	 * crea mapeo sql de foreing keys
	 * @param dpn
	 * @return
	 */
	public List<HqlBean> mkKeys(DatosPerNiveles dpn)
	{
		List<HqlBean> params = new ArrayList<HqlBean>();
		if(dpn.getCatNivel1() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpn.ID_NIVEL_1");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel1().getId().getIdNivel1());
			params.add(dparam);
		}
		if(dpn.getCatNivel2() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpn.ID_NIVEL_2");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel2().getId().getIdNivel2());
			params.add(dparam);
		}
		if(dpn.getCatNivel3() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpn.ID_NIVEL_3");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel3().getId().getIdNivel3());
			params.add(dparam);
		}
		if(dpn.getCatNivel4() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpn.ID_NIVEL_4");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel4().getId().getIdNivel4());
			params.add(dparam);
		}
		if(dpn.getCatNivel5() != null)
		{
			HqlBean dparam = new HqlBean();
			dparam.setName("dpn.ID_NIVEL_5");
			dparam.setCond(Conds.EQ);
			dparam.setVo(dpn.getCatNivel5().getId().getIdNivel5());
			params.add(dparam);
		}
		return params;
	}
	
	/**
	 * crea mapeo de atributos
	 * @param dpn
	 * @return
	 */
	public List<SqlBean> mkParamsDatos(DatosPerNiveles dpn)
	{
		List<SqlBean> params = new ArrayList<SqlBean>();
		if(Parser.isCad(dpn.getNombre()))
		{
			SqlBean dparam = new SqlBean();
			dparam.setName("dpn.nombre");
			dparam.setCond(SqlConds.LIKE);
			dparam.setVo("'%" + dpn.getNombre() + "%'");
			params.add(dparam);
		}
		if(Parser.isCad(dpn.getPaterno()))
		{
			SqlBean dparam = new SqlBean();
			dparam.setName("dpn.paterno");
			dparam.setCond(SqlConds.LIKE);
			dparam.setVo("'%" + dpn.getPaterno() + "%'");
			params.add(dparam);
		}
		if(Parser.isCad(dpn.getMaterno()))
		{
			SqlBean dparam = new SqlBean();
			dparam.setName("dpn.materno");
			dparam.setCond(SqlConds.LIKE);
			dparam.setVo("'%" + dpn.getMaterno() + "%'");
			params.add(dparam);
		}
		return params;
	}
		
	/**
	 * genera cadena de llaves hql de parametros atributos
	 * @param params
	 * @return
	 */
	protected String getIdsHql(List<HqlBean> params)
	{
		return "(select dpn.idDatosPerNivel from DatosPerNiveles dpn " + HqlFactory.mkParamsWhere(params) + " )";
	}

	/**
	 * crea cadena where hql de parametros persistentes 
	 * @param params
	 * @return
	 */
	protected String hqlIds(List<HqlBean> params)
	{
		return sqlIds(HqlFactory.mkParamsWhere(params));
	}

	/**
	 * crea cadena where sql de parametros persistentes 
	 * @param params
	 * @return
	 */
	public String sqlIds(List<SqlBean> params)
	{
		return sqlIds(SqlFactory.mkParamsWhere(params));
	}

	/**
	 * genera cadena de llaves sql de parametros atributos
	 * @param params
	 * @return
	 */
	protected String sqlIds(String params)
	{
		return "(select dpn.id_datos_per_nivel from datos_per_niveles dpn " + params + " )";
	}

	/**
	 * obtiene los datos personales de la ascendencia de un objeto persistente
	 * @param dpn
	 * @param nivel
	 * @return
	 */
	public String getDNivel(DatosPerNiveles dpn, int nivel)
	{
		if(dpn == null)
			return "";
		DatosPerNiveles sdpn = (DatosPerNiveles)dpn.clone();
		int max = 0;
		if(sdpn.getCatNivel1() != null)
			max++;
		if(sdpn.getCatNivel2() != null)
			max++;
		if(sdpn.getCatNivel3() != null)
			max++;
		if(sdpn.getCatNivel4() != null)
			max++;
		if(sdpn.getCatNivel5() != null)
			max++;
		if(nivel > max)
			return "";
		switch(nivel)
		{
			case 0:
				sdpn.setCatNivel1(null);
			case 1:
				sdpn.setCatNivel2(null);
			case 2:
				sdpn.setCatNivel3(null);
			case 3:
				sdpn.setCatNivel4(null);
			case 4:
				sdpn.setCatNivel5(null);
		}
		return Decora.getFullName(findByNv(sdpn));
	}

	/**
	 * obtiene los datos per nivel del objeto patron
	 * @param find
	 * @return
	 */
	public DatosPerNiveles findByNv(DatosPerNiveles find)
	{
		Criteria cite = getSession().createCriteria(DatosPerNiveles.class);
		if(find.getCatNivel1() != null && find.getCatNivel1().getId() != null && find.getCatNivel1().getId().getIdNivel1() != null)
		{
			cite.add(Expression.eq("catNivel1.id.idNivel1",find.getCatNivel1().getId().getIdNivel1()));
		} else {
			cite.add(Expression.isNull("catNivel1.id.idNivel1"));
		}
		if(find.getCatNivel2() != null && find.getCatNivel2().getId() != null && find.getCatNivel2().getId().getIdNivel2() != null)
		{
			cite.add(Expression.eq("catNivel2.id.idNivel2",find.getCatNivel2().getId().getIdNivel2()));
		} else {
			cite.add(Expression.isNull("catNivel2.id.idNivel2"));
		}
		if(find.getCatNivel3() != null && find.getCatNivel3().getId() != null && find.getCatNivel3().getId().getIdNivel3() != null)
		{
			cite.add(Expression.eq("catNivel3.id.idNivel3",find.getCatNivel3().getId().getIdNivel3()));
		} else {
			cite.add(Expression.isNull("catNivel3.id.idNivel3"));
		}
		if(find.getCatNivel4() != null && find.getCatNivel4().getId() != null && find.getCatNivel4().getId().getIdNivel4() != null)
		{
			cite.add(Expression.eq("catNivel4.id.idNivel4",find.getCatNivel4().getId().getIdNivel4()));
		} else {
			cite.add(Expression.isNull("catNivel4.id.idNivel4"));
		}
		if(find.getCatNivel5() != null && find.getCatNivel5().getId() != null && find.getCatNivel5().getId().getIdNivel5() != null)
		{
			cite.add(Expression.eq("catNivel5.id.idNivel5",find.getCatNivel5().getId().getIdNivel5()));
		} else {
			cite.add(Expression.isNull("catNivel5.id.idNivel5"));
		}
		List<DatosPerNiveles> nvs = cite.list();
		if(nvs == null || nvs.size() == 0)
			return null;
		return nvs.get(0);
	}
	
	/**
	 * crea lista de criterio para el objeto persistente referencia
	 * @param find
	 * @return
	 */
	private static List<Pattern> mkCriteria(DatosPerNiveles find)
	{
		List<Pattern> exp = new ArrayList<Pattern>();
		if(find == null)
			return exp;
		if(find.getIdDatosPerNivel() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("idDatosPerNivel");
			pat.setAtt(find.getIdDatosPerNivel());
			exp.add(pat);
		}
		if(find.getPaterno() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("paterno");
			pat.setAtt(find.getPaterno());
			exp.add(pat);
		}
		if(find.getMaterno() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("materno");
			pat.setAtt(find.getMaterno());
			exp.add(pat);
		}
		if(find.getCanal() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("canal");
			pat.setAtt(find.getCanal());
			exp.add(pat);
		}
		if(find.getEMail() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("EMail");
			pat.setAtt(find.getEMail());
			exp.add(pat);
		}		
		if(find.getTarifas() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("tarifas");
			pat.setAtt(find.getTarifas());
			exp.add(pat);
		}
		if(find.getRfc() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("rfc");
			pat.setAtt(find.getRfc());
			exp.add(pat);
		}
		if(find.getIdGrupo() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("idGrupo");
			pat.setAtt(find.getIdGrupo());
			exp.add(pat);
		}
		if(find.getCveMarca() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("cveMarca");
			pat.setAtt(find.getCveMarca());
			exp.add(pat);
		}
		if(find.getCabecera() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("cabecera");
			pat.setAtt(find.getCabecera());
			exp.add(pat);
		}

		if(find.getNombre() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("nombre");
			pat.setAtt(find.getNombre());
			exp.add(pat);
		}
		
		if(find.getCatNivel1() != null && find.getCatNivel1().getId() != null && find.getCatNivel1().getId().getIdNivel1() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("catNivel1.id.idNivel1");
			pat.setAtt(find.getCatNivel1().getId().getIdNivel1());
			exp.add(pat);
		}
		if(find.getCatNivel2() != null && find.getCatNivel2().getId() != null && find.getCatNivel2().getId().getIdNivel2() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("catNivel2.id.idNivel2");
			pat.setAtt(find.getCatNivel2().getId().getIdNivel2());
			exp.add(pat);
		}
		if(find.getCatNivel3() != null && find.getCatNivel3().getId() != null && find.getCatNivel3().getId().getIdNivel3() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("catNivel3.id.idNivel3");
			pat.setAtt(find.getCatNivel3().getId().getIdNivel3());
			exp.add(pat);
		}
		if(find.getCatNivel4() != null && find.getCatNivel4().getId() != null && find.getCatNivel4().getId().getIdNivel4() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("catNivel4.id.idNivel4");
			pat.setAtt(find.getCatNivel4().getId().getIdNivel4());
			exp.add(pat);
		}
		if(find.getCatNivel5() != null && find.getCatNivel5().getId() != null && find.getCatNivel5().getId().getIdNivel5() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("catNivel5.id.idNivel5");
			pat.setAtt(find.getCatNivel5().getId().getIdNivel5());
			exp.add(pat);
		}
		return exp;
	}
	
	/**
	 * obtiene la lista de objetos persistentes con el objeto patron
	 * @param find
	 * @return
	 */
	public List<DatosPerNiveles> findBy(DatosPerNiveles find)
	{
		Criteria cite = getSession().createCriteria(DatosPerNiveles.class);
		List<Pattern> exp = mkCriteria(find);
		for(int i=0; i<exp.size(); i++)
		{
			Pattern pat = (Pattern) exp.get(i);
			cite.add(Expression.eq(pat.getName(),pat.getAtt()));
		}
		return cite.list();
	}
	
	/**
	 * obtiene la lista de objetos persistentes con el objeto patron con condciones like
	 * @param find
	 * @return
	 */
	public List<DatosPerNiveles> findByLike(DatosPerNiveles find)
	{
		Criteria cite = getSession().createCriteria(DatosPerNiveles.class);
		if(Parser.isCad(find.getPaterno()))
		{
			cite.add(Expression.like("paterno",find.getPaterno()));
		}
		if(Parser.isCad(find.getMaterno()))
		{
			cite.add(Expression.like("materno",find.getMaterno()));
		}
		if(Parser.isCad(find.getRfc()))
		{
			cite.add(Expression.like("rfc",find.getRfc()));
		}
		if(Parser.isCad(find.getNombre()))
		{
			cite.add(Expression.like("nombre",find.getNombre()));
		}
		return cite.list();
	}
	
	/**
	 * obtiene el siguiente id de los objetos persistentes
	 * @return
	 */
	public Long maxId() 
    {
        log.debug("finding max idDatosPerNivel ");
        try {
           String queryString = "select nvl(max(model.idDatosPerNivel),0) +1 from DatosPerNiveles as model";           
           return (Long)getSession().createQuery(queryString).uniqueResult();
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}
	
	/**
	 * llamada a store de reestructura de niveles
	 * @param usrActual
	 * @param usrNuevo
	 * @param niv1_A
	 * @param niv2_A
	 * @param niv3_A
	 * @param niv4_A
	 * @param niv5_A
	 * @param niv1_N
	 * @param niv2_N
	 * @param niv3_N
	 * @param niv4_N
	 * @param niv5_N
	 * @param usr
	 * @return
	 */
	public String ejecutaStrore(String usrActual, String usrNuevo, Long niv1_A, Long niv2_A, Long niv3_A, Long niv4_A, Long niv5_A, 
		Long niv1_N, Long niv2_N, Long niv3_N, Long niv4_N, Long niv5_N, String usr) 
	{
		Session session = getSession();
		session.flush();
		session.clear();
		Connection con = HibernateSessionFactory.getConnection();
		try {
			CallableStatement st = con.prepareCall("begin ?:= F_MUEVE_ESTRUCTURA (?,?,?,?,?,?,?,?,?,?,?,?,?); end;");
			st.registerOutParameter(1, OracleTypes.VARCHAR);
			st.setString(2, usrActual);
			st.setString(3, usrNuevo);
			st.setInt(4, niv1_A.intValue());
			st.setInt(5, niv2_A.intValue());
			st.setInt(6, niv3_A.intValue());
			st.setInt(7, niv4_A.intValue());
			st.setInt(8, niv5_A.intValue());
			st.setInt(9, niv1_N.intValue());
			st.setInt(10, niv2_N.intValue());
			st.setInt(11, niv3_N.intValue());
			st.setInt(12, niv4_N.intValue());
			st.setInt(13, niv5_N.intValue());
			st.setString(14, usr);
			st.execute();
			String resp = st.getObject(1).toString();
			log.info("ejecucion exitosa " + resp);
			return resp;			
		} catch (SQLException e) {
			e.printStackTrace();
			return "Error al Ejecutar";
		} catch (Exception i) {
			i.printStackTrace();
			return "Error al Ejecutar";
		}
	}
	
	/**
	 * obtiene el nombre de la central 
	 * @param id
	 * @return
	 */
	public DatosPerNiveles getNameCentral(Long id)
	{
		return (DatosPerNiveles) getSession().createSQLQuery(" select * " +
				"from datos_per_niveles dpn " +
				"where id_nivel_1 =:id and id_nivel_2 is null and id_nivel_3 is null and id_nivel_4 is null and id_nivel_5 is null ").
			addEntity(DatosPerNiveles.class).
			setParameter("id", id).
			uniqueResult();
	}
	public List<DatosPerNiveles> findOperadoresPosiblesAnalistas()
    {
    	try {
    		 Query query = getSession().createQuery("FROM DatosPerNiveles P WHERE " +
    			"(P.catNivel2.id.idNivel2 is not null or P.catNivel1.id.idNivel1 is null) and " +
    			"P.catNivel3.id.idNivel3 is null and P.catNivel4.id.idNivel4 is null and P.catNivel5.id.idNivel5 is null " +
    			"and trim(P.idDatosPerNivel) not in (Select trim(L.idDatosPerNivel) from LimiteAutorizadoAnalista L) " +
    			"and trim(P.idDatosPerNivel) not in (Select trim(R.datosPerNiveles.idDatosPerNivel) from RelUsuarioNivel R " +
    			"where R.catUsuarios.catStatusUsuario.cveStatusUsuario = 2) ORDER BY COALESCE(P.paterno, P.materno, P.nombre)");
    		 return query.list();
        } catch (RuntimeException re) {
           throw re;
}
    }
	
	public DatosPerNiveles findByPresRfc(String rfc)
	{
		if(!Str.esVacio(rfc))
			return new DatosPerNiveles();
		Criteria cite = getSession().createCriteria(DatosPerNiveles.class);
		cite.add(Expression.eq("rfc",rfc));
		return (DatosPerNiveles)cite.uniqueResult();
	}
}
