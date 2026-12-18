package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.HqlFactory.Conds;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.VwMenuActiva;

/**
 * @author jbaldera objeto para persistencia de operaciones de activacion
 */
@SuppressWarnings("unchecked")
public class VwMenuActivaExtDAO extends BaseHibernateDAO {
	public List<VwMenuActiva> findBy(VwMenuActiva act, DatosPerNiveles sign) {
		return findByEdoDate(act, null, null, sign);
	}

	public List<VwMenuActiva> findByEdo(VwMenuActiva act, String sts, DatosPerNiveles sign) {
		return findByEdoDate(act, sts, null, sign);
	}

	public List<VwMenuActiva> findByEdoDate(VwMenuActiva act, String sts, Date date, DatosPerNiveles sign) {
		getSession().clear();
		getSession().flush();
		if (sign == null)
			return new ArrayList<VwMenuActiva>();
		List<HqlBean> params = new ArrayList<HqlBean>();
		if (sign.getCatNivel1() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("sn1");
			param.setPath("prospectoOperaciones.datosPerNiveles.catNivel1.id.idNivel1");
			param.setVo(sign.getCatNivel1().getId().getIdNivel1());
			params.add(param);
		}
		if (sign.getCatNivel2() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("sn2");
			param.setPath("prospectoOperaciones.datosPerNiveles.catNivel2.id.idNivel2");
			param.setVo(sign.getCatNivel2().getId().getIdNivel2());
			params.add(param);
		}
		if (sign.getCatNivel3() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("sn3");
			param.setPath("prospectoOperaciones.datosPerNiveles.catNivel3.id.idNivel3");
			param.setVo(sign.getCatNivel3().getId().getIdNivel3());
			params.add(param);
		}
		if (sign.getCatNivel4() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("sn4");
			param.setPath("prospectoOperaciones.datosPerNiveles.catNivel4.id.idNivel4");
			param.setVo(sign.getCatNivel4().getId().getIdNivel4());
			params.add(param);
		}
		if (sign.getCatNivel5() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("sn5");
			param.setPath("prospectoOperaciones.datosPerNiveles.catNivel5.id.idNivel5");
			param.setVo(sign.getCatNivel5().getId().getIdNivel5());
			params.add(param);
		}
		if (act.getIdProsOper() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("idProsOper");
			param.setPath("idProsOper");
			param.setVo(act.getIdProsOper());
			params.add(param);
		}

		if (Parser.isCad(act.getNombre())) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.LIKE);
			param.setName("nombre");
			param.setPath("nombre");
			param.setVo(act.getNombre());
			params.add(param);
		}
		if (Parser.isCad(act.getPaterno())) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.LIKE);
			param.setName("paterno");
			param.setPath("paterno");
			param.setVo(act.getPaterno());
			params.add(param);
		}
		if (Parser.isCad(act.getMaterno())) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.LIKE);
			param.setName("materno");
			param.setPath("materno");
			param.setVo(act.getMaterno());
			params.add(param);
		}
		if (Parser.isCad(sts)) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.IN);
			param.setName("sts");
			param.setPath("prospectoOperaciones.catStatusOperacion.cveStatus");
			param.setVo(sts);
			params.add(param);
		}
		if (date != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.GE);
			param.setName("dt");
			param.setPath("operaciones.fechaFirma");
			param.setVo(date);
			params.add(param);
		}
		HqlFactory factory = new HqlFactory();
		try {
			return factory.factoriza("VwMenuActiva", params, getSession()).list();
		} catch (Exception e) {
			e.printStackTrace();
			return new ArrayList<VwMenuActiva>();
		}
	}

}
