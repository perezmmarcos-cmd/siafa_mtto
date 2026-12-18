package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.HqlFactory.Conds;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwResumenCobros;

@SuppressWarnings("unchecked")
public class VwResumenCobrosExtDAO extends BaseHibernateDAO {
	public List<VwResumenCobros> consulta(VwResumenCobros vwResumenCobros, Date fechaInicio, Date fechaFin) {
		getSession().flush();
		getSession().clear();
		List<HqlBean> params = new ArrayList<HqlBean>();
		if (vwResumenCobros != null) {
			VwClientesProspectoExtDAO cpp = new VwClientesProspectoExtDAO();
			cpp.pattern(vwResumenCobros.getVwClientesProspecto(), params, "");
			if (vwResumenCobros.getOperaciones() != null) {
				if (vwResumenCobros.getOperaciones().getIdOper() != null) {
					HqlBean param = new HqlBean();
					param.setCond(Conds.EQ);
					param.setName("vrcIdOper");
					param.setPath("operaciones.idOper");
					param.setVo(vwResumenCobros.getOperaciones().getIdOper());
					params.add(param);
				}
				if (vwResumenCobros.getOperaciones().getNumeroContrato() != null) {
					HqlBean param = new HqlBean();
					param.setCond(Conds.LIKE);
					param.setName("vrcNumCon");
					param.setPath("operaciones.numeroContrato");
					param.setVo(vwResumenCobros.getOperaciones().getNumeroContrato());
					params.add(param);
				}
			}
			if (vwResumenCobros.getId() != null) {
				if (vwResumenCobros.getId() != null) {
					if (vwResumenCobros.getId().getDetCobros() != null) {
						if (vwResumenCobros.getId().getDetCobros().getCobros() != null) {
							if (vwResumenCobros.getId().getDetCobros().getCobros().getCatBancos() != null) {
								if (vwResumenCobros.getId().getDetCobros().getCobros().getCatBancos().getIdBanco() != null) {
									HqlBean param = new HqlBean();
									param.setCond(Conds.EQ);
									param.setName("vrcIdBank");
									param.setPath("id.detCobros.cobros.catBancos.idBanco");
									param.setVo(vwResumenCobros.getId().getDetCobros().getCobros().getCatBancos().getIdBanco());
									params.add(param);
								}
							}
						}
					}
				}
				if (fechaInicio != null) {
					HqlBean param = new HqlBean();
					param.setCond(Conds.GE);
					param.setName("datIni");
					param.setPath("id.detCobros.cobros.fechaCobro");
					param.setVo(fechaInicio);
					params.add(param);
				}
				if (fechaFin != null) {
					HqlBean param = new HqlBean();
					param.setCond(Conds.LE);
					param.setName("datFin");
					param.setPath("id.detCobros.cobros.fechaCobro");
					param.setVo(fechaFin);
					params.add(param);
				}

			}
		}
		HqlFactory factory = new HqlFactory();
		return factory.factoriza("VwResumenCobros", params, getSession()).list();
	}
}
