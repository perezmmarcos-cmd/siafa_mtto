/**
 * 
 */
package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;
import hildebrando.framework.util.hql.SqlFactory;

import java.util.ArrayList;
import java.util.List;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlCriteriosConsulta;
import finanmadrid.persistencia.pojo.SqlCriteriosConsultaId;

/**
 * @author rlezama
 *		20081003 jbalderas
 */
@SuppressWarnings("unchecked")
public class SqlCriteriosConsultaExtDAO extends BaseHibernateDAO 
{	
	private String sqlBaseSearch()
	{
		return SourceSqlParameters.sqlParameter.getMessage("searchCriteria");
	}

	public SqlCriteriosConsulta findOper(Long id) {
			SqlCriteriosConsulta instance = new SqlCriteriosConsulta();
			instance.setId(new SqlCriteriosConsultaId());
			instance.getId().setOperaciones(new Operaciones());
			instance.getId().getOperaciones().setIdOper(id);
			List<SqlBean> params = new ArrayList<SqlBean>();
			SqlBean param = new SqlBean();
			param.setName("g.id_rol");
			param.setCond(SqlConds.EQ);
			param.setVo("1");
			params.add(param);
			return unique(findAlike(instance, params));
	}
	
	public List<SqlCriteriosConsulta> findCliente(SqlCriteriosConsulta instance) {
		List<SqlBean> params = new ArrayList<SqlBean>();
		
		SqlBean param = new SqlBean();
		param.setName("o.id_pros_oper");
		param.setCond(SqlConds.IN);
		param.setVo(
//			"( select id_pros_oper from prospecto_operaciones where cve_status in (" + DataHard.getParamStr("CVE_STATUS_REVERSO") + "))");
			"( select id_pros_oper from prospecto_operaciones where cve_status in (" + ParametrosSistema.obtenerValor(IndiceParametros.CVE_STATUS_REVERSO) + "))");
		params.add(param);
		param = new SqlBean();
		param.setName("g.id_rol");
		param.setCond(SqlConds.EQ);
		param.setVo("1");
		params.add(param);
		return findAlike(instance, params);
	}
	
	private SqlCriteriosConsulta unique(List<SqlCriteriosConsulta> search)
	{
		if(search == null || search.size() > 1)
			return null;
		return search.get(0);
	}
	
	
	private List<SqlCriteriosConsulta> findAlike(SqlCriteriosConsulta instance, List<SqlBean> params) 
	{
		
		Session session = getSession();
		try {
			
			
			if(instance.getId() != null)
			{
				if(instance.getId().getOperaciones() != null)
				{
					
					if(instance.getTpPlan() != null){
						SqlBean param = new SqlBean();
						param.setName("TIPO_PLAN.ID_VARIANTE");
						param.setCond(SqlConds.EQ);
						param.setVo(instance.getTpPlan());
						params.add(param);
					}
					if (instance.getId().getOperaciones().getNumeroContrato() != null) 
					{
						SqlBean param = new SqlBean();
						param.setName("o.numero_contrato");
						param.setCond(SqlConds.LIKE);
						param.setVo("'%" + instance.getId().getOperaciones().getNumeroContrato().trim() + "%'");
						params.add(param);
					}
					if (instance.getId().getOperaciones().getIdOper() != null) 
					{
						SqlBean param = new SqlBean();
						param.setName("o.id_oper");
						param.setCond(SqlConds.EQ);
						param.setVo(instance.getId().getOperaciones().getIdOper());
						params.add(param);
					}
					if (instance.getId().getOperaciones().getProspectoOperaciones() != null) 
					{
						if (instance.getId().getOperaciones().getProspectoOperaciones().getIdProsOper() != null) 
						{
							SqlBean param = new SqlBean();
							param.setName("o.id_pros_oper");
							param.setCond(SqlConds.EQ);
							param.setVo(instance.getId().getOperaciones().getProspectoOperaciones().getIdProsOper());
							params.add(param);
						}
						if (instance.getId().getOperaciones().getProspectoOperaciones().getCatStatusOperacion() != null) 
						{
							if (instance.getId().getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getCveStatus() != null) 
							{
								SqlBean param = new SqlBean();
								param.setName("o.id_pros_oper");
								param.setCond(SqlConds.IN);
								param.setVo("( select id_pros_oper " +
									"from prospecto_operaciones " +
									"where cve_status = " + 
										instance.getId().getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getCveStatus()+")");
								params.add(param);						}
						}
					}
				}
			}
			if(instance.getCatRoles() != null)
			{
				if(instance.getCatRoles().getIdRol() != null)
				{
					SqlBean param = new SqlBean();
					param.setName("g.id_rol");
					param.setCond(SqlConds.EQ);
					param.setVo(instance.getCatRoles().getIdRol());
					params.add(param);
				}
			}
			if(Parser.isCad(instance.getRfc())) 
			{
				SqlBean param = new SqlBean();
				param.setName("gt.rfc");
				param.setCond(SqlConds.LIKE);
				param.setVo("'%" + instance.getRfc().trim()+ "%'");
				params.add(param);			
			}
			if(Parser.isCad(instance.getNombre())) 
			{
				SqlBean param = new SqlBean();
				param.setName("gt.nombre");
				param.setCond(SqlConds.LIKE);
				param.setVo("'%" + instance.getNombre()+ "%'");
				params.add(param);
			}
			if(Parser.isCad(instance.getPaterno())) 
			{
				SqlBean param = new SqlBean();
				param.setName("gt.paterno");
				param.setCond(SqlConds.LIKE);
				param.setVo("'%" + instance.getPaterno()+ "%'");
				params.add(param);
			}
			if(Parser.isCad(instance.getMaterno())) 
			{
				SqlBean param = new SqlBean();
				param.setName("gt.materno");
				param.setCond(SqlConds.LIKE);
				param.setVo("'%" + instance.getMaterno()+ "%'");
				params.add(param);
			}
			return session.
				createSQLQuery(sqlBaseSearch() + SqlFactory.mkParamsWhere(params) + " order by 4, 1 ").
				addEntity(SqlCriteriosConsulta.class).
				list();
		} finally {
			session.close();
			
		}
	}
	
	
	

}



