package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.HqlFactory.Conds;
import hildebrando.framework.util.hql.PagerBean;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwConsultaComisiones;

public class VwConsultaComisionesExtDAO extends BaseHibernateDAO {

	private List<HqlBean> mkParamsBy(VwConsultaComisiones instance, Date range[]) {
		HibernateSessionFactory.getSession().flush();
		HibernateSessionFactory.getSession().clear();
		List<HqlBean> params = new ArrayList<HqlBean>();
		if (instance.getOperaciones() != null) {
			if (instance.getOperaciones().getNumeroContrato() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("numContra");
				param.setPath("operaciones.numeroContrato");
				param.setVo(instance.getOperaciones().getNumeroContrato().trim());
				params.add(param);
			}

			if (instance.getOperaciones().getProspectoOperaciones() != null) {
				if (instance.getOperaciones().getProspectoOperaciones().getCatStatusOperacion() != null) {
					if (instance.getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getCveStatus() != null) {
						HqlBean param = new HqlBean();
						param.setCond(Conds.EQ);
						param.setName("ocvesta");
						param.setPath("operaciones.prospectoOperaciones.catStatusOperacion.cveStatus");
						param.setVo(instance.getOperaciones().getProspectoOperaciones().getCatStatusOperacion().getCveStatus());
						params.add(param);
					}
				}
			}

		}
		if (range[0] != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.GE);
			param.setName("fechaActivacionIni");
			param.setPath("operaciones.fechaActivacion");
			param.setVo(range[0]);
			params.add(param);
		}
		if (range[1] != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.LE);
			param.setName("fechaActivacionFin");
			param.setPath("operaciones.fechaActivacion");
			param.setVo(range[1]);
			params.add(param);
		}

		if (instance.getVwClientesProspecto() != null) {
			if (instance.getVwClientesProspecto().getRfc() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("rfcCliente");
				param.setPath("vwClientesProspecto.rfc");
				param.setVo(instance.getVwClientesProspecto().getRfc().trim());
				params.add(param);
			}
			if (instance.getVwClientesProspecto().getNombre() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("nombreCliente");
				param.setPath("vwClientesProspecto.nombre");
				param.setVo(instance.getVwClientesProspecto().getNombre());
				params.add(param);
			}
			if (instance.getVwClientesProspecto().getPaterno() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("paternoCliente");
				param.setPath("vwClientesProspecto.paterno");
				param.setVo(instance.getVwClientesProspecto().getPaterno());
				params.add(param);
			}
			if (instance.getVwClientesProspecto().getMaterno() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("maternoCliente");
				param.setPath("vwClientesProspecto.materno");
				param.setVo(instance.getVwClientesProspecto().getMaterno());
				params.add(param);
			}
		}

		if (instance.getDatosPerNiveles1() != null && instance.getDatosPerNiveles1().getIdDatosPerNivel() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("dpn1");
			param.setPath("datosPerNiveles1.idDatosPerNivel");
			param.setVo(instance.getDatosPerNiveles1().getIdDatosPerNivel());
			params.add(param);
		}

		if (instance.getDatosPerNiveles2() != null) {
			if (instance.getDatosPerNiveles2().getRfc() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("rfcAsesor");
				param.setPath("datosPerNiveles2.rfc");
				param.setVo(instance.getDatosPerNiveles2().getRfc().trim());
				params.add(param);
			}
			if (instance.getDatosPerNiveles2().getNombre() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("nombreAsesor");
				param.setPath("datosPerNiveles2.nombre");
				param.setVo(instance.getDatosPerNiveles2().getNombre());
				params.add(param);
			}
			if (instance.getDatosPerNiveles2().getPaterno() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("paternoAsesor");
				param.setPath("datosPerNiveles2.paterno");
				param.setVo(instance.getDatosPerNiveles2().getPaterno());
				params.add(param);
			}
			if (instance.getDatosPerNiveles2().getMaterno() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("maternoAsesor");
				param.setPath("datosPerNiveles2.materno");
				param.setVo(instance.getDatosPerNiveles2().getMaterno());
				params.add(param);
			}
		}

		if (instance.getDatosPerNiveles3() != null) {
			if (instance.getDatosPerNiveles3().getRfc() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("rfcPres");
				param.setPath("datosPerNiveles3.rfc");
				param.setVo(instance.getDatosPerNiveles3().getRfc().trim());
				params.add(param);
			}
			if (instance.getDatosPerNiveles3().getNombre() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("nombrePres");
				param.setPath("datosPerNiveles3.nombre");
				param.setVo(instance.getDatosPerNiveles3().getNombre());
				params.add(param);
			}
			if (instance.getDatosPerNiveles3().getPaterno() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("paternoPres");
				param.setPath("datosPerNiveles3.paterno");
				param.setVo(instance.getDatosPerNiveles3().getPaterno());
				params.add(param);
			}
			if (instance.getDatosPerNiveles3().getMaterno() != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("maternoPres");
				param.setPath("datosPerNiveles3.materno");
				param.setVo(instance.getDatosPerNiveles3().getMaterno());
				params.add(param);
			}
		}

		if (instance.getDatosPerNiveles4() != null && instance.getDatosPerNiveles4().getIdDatosPerNivel() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("dpn4");
			param.setPath("datosPerNiveles4.idDatosPerNivel");
			param.setVo(instance.getDatosPerNiveles4().getIdDatosPerNivel());
			params.add(param);
		}

		if (instance.getDatosPerNiveles5() != null && instance.getDatosPerNiveles5().getIdDatosPerNivel() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("dpn5");
			param.setPath("datosPerNiveles5.idDatosPerNivel");
			param.setVo(instance.getDatosPerNiveles5().getIdDatosPerNivel());
			params.add(param);
		}

		HqlBean param = new HqlBean();
		param.setCond(Conds.IN);
		param.setName("status");
		param.setPath("operaciones.prospectoOperaciones.catStatusOperacion.cveStatus");
		param.setVo("7,8,10,9,18,19,20,21,22,23,25,58");
		params.add(param);
		return params;
	}

	public PagerBean pagerFind(VwConsultaComisiones instance, Date range[]) {
		HibernateSessionFactory.getSession().flush();
		HibernateSessionFactory.getSession().clear();
		List<HqlBean> params = mkParamsBy(instance, range);
		HqlFactory factory = new HqlFactory();
		return factory.pager(factory.count("VwConsultaComisiones", params, getSession()), factory.factoriza("VwConsultaComisiones", params, getSession()));
	}

}
