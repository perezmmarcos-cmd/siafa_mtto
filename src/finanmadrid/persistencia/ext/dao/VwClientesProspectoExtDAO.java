package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory.Conds;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;
import hildebrando.framework.util.hql.SqlFactory;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class VwClientesProspectoExtDAO extends BaseHibernateDAO
{
	
	public void pattern(VwClientesProspecto pat, List<HqlBean>params, String prex)
	{
		if(pat != null)
		{
			if (pat.getRfc() != null) 
			{
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("rfcCliente");
				param.setPath(prex + "vwClientesProspecto.rfc");
				param.setVo(pat.getRfc().trim());
				params.add(param);			
			}
			if (pat.getNombre() != null) 
			{
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("nombreCliente");
				param.setPath(prex + "vwClientesProspecto.nombre");
				param.setVo(pat.getNombre());
				params.add(param);
			}
			if (pat.getPaterno() != null) 
			{
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("paternoCliente");
				param.setPath(prex + "vwClientesProspecto.paterno");
				param.setVo(pat.getPaterno());
				params.add(param);
			}
			if (pat.getMaterno() != null) 
			{
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("maternoCliente");
				param.setPath(prex + "vwClientesProspecto.materno");
				param.setVo(pat.getMaterno());
				params.add(param);
			}
			if(pat.getProspectoOperaciones() != null)
			{
				if(pat.getProspectoOperaciones().getDatosPerNiveles() != null)
				{
					if (pat.getProspectoOperaciones().getDatosPerNiveles().getRfc() != null) 
					{
						HqlBean param = new HqlBean();
						param.setCond(Conds.LIKE);
						param.setName("rfcPres");
						param.setPath(prex + "vwClientesProspecto.prospectoOperaciones.datosPerNiveles.rfc");
						param.setVo(pat.getProspectoOperaciones().getDatosPerNiveles().getRfc());
						params.add(param);
					}
					if (pat.getProspectoOperaciones().getDatosPerNiveles().getNombre() != null) 
					{
						HqlBean param = new HqlBean();
						param.setCond(Conds.LIKE);
						param.setName("nombrePres");
						param.setPath(prex + "vwClientesProspecto.prospectoOperaciones.datosPerNiveles.nombre");
						param.setVo(pat.getProspectoOperaciones().getDatosPerNiveles().getNombre());
						params.add(param);
					}
					if (pat.getProspectoOperaciones().getDatosPerNiveles().getPaterno() != null) 
					{
						HqlBean param = new HqlBean();
						param.setCond(Conds.LIKE);
						param.setName("paternoPres");
						param.setPath(prex + "vwClientesProspecto.prospectoOperaciones.datosPerNiveles.paterno");
						param.setVo(pat.getProspectoOperaciones().getDatosPerNiveles().getPaterno());
						params.add(param);
					}
					if (pat.getProspectoOperaciones().getDatosPerNiveles().getMaterno() != null) 
					{
						HqlBean param = new HqlBean();
						param.setCond(Conds.LIKE);
						param.setName("maternoPres");
						param.setPath(prex + "vwClientesProspecto.prospectoOperaciones.datosPerNiveles.materno");
						param.setVo(pat.getProspectoOperaciones().getDatosPerNiveles().getMaterno());
						params.add(param);
					}
				}
				if(pat.getProspectoOperaciones().getCatStatusOperacion() != null)
				{
					if(pat.getProspectoOperaciones().getCatStatusOperacion().getDescripcion() != null) 
					{
						HqlBean param = new HqlBean();
						param.setCond(Conds.EQ);
						param.setName("status");
						param.setPath(prex + "vwClientesProspecto.prospectoOperaciones.catStatusOperacion.descripcion");
						param.setVo(
							pat.getProspectoOperaciones().getCatStatusOperacion().getDescripcion());
						params.add(param);
						
					}
					if(pat.getProspectoOperaciones().getCatStatusOperacion().getCveStatus() != null) 
					{
						HqlBean param = new HqlBean();
						param.setCond(Conds.EQ);
						param.setName("cvsta");
						param.setPath(prex + "vwClientesProspecto.prospectoOperaciones.catStatusOperacion.cveStatus");
						param.setVo(pat.getProspectoOperaciones().getCatStatusOperacion().getCveStatus());
						params.add(param);
					}
				}
			}
		}

	}
	public String sqlIds(List<SqlBean> params)
	{
		List<SqlBean> vcpParams = new ArrayList<SqlBean>();
		for(SqlBean param : params)
		{
			SqlBean dparam = new SqlBean();
			if(param.getName().equals("nombre"))
			{
				dparam.setName("nombre");
			}else if(param.getName().equals("paterno")){
				dparam.setName("paterno");
			}else if(param.getName().equals("materno")){
				dparam.setName("materno");
			}
			dparam.setCond(SqlConds.LIKE);
			dparam.setVo("'%"+param.getVo()+"%'");
			vcpParams.add(dparam);
		}
		return "(select id_pros_oper " + mkSqlFind(vcpParams) + " )";
	}
	private String mkSqlFind(List<SqlBean>params)
	{
		return  "from ( " + SourceSqlParameters.sqlSolicitaRDAO.getMessage("sqlClienteProspecto") + " )" + SqlFactory.mkParamsWhere(params);
	}
	/**
	 * 
	 * @param id es el ID_PROS_OPER
	 * @return
	 */
	public VwClientesProspecto findById(Long id)
	{
		if(id == null)
			return null;
		return (VwClientesProspecto) getSession().createSQLQuery(SourceSqlParameters.sqlSolicitaRDAO.getMessage("sqlClienteProspecto") + " where po.id_pros_oper =:id ").
			addEntity(VwClientesProspecto.class).
			setParameter("id", id).
			uniqueResult();
	}
}
