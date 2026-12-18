package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.HqlFactory.Conds;

import java.util.ArrayList;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.DAO.RelPerfilObjetosDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;

@SuppressWarnings("unchecked")
public class RelPerfilObjetosExtDAO extends RelPerfilObjetosDAO {
	public List<RelPerfilObjetos> findBy(RelPerfilObjetos rpo) {
		List<HqlBean> params = new ArrayList<HqlBean>();
		if (rpo.getId() != null) {
			if (rpo.getId().getCatPerfiles() != null) {
				if (rpo.getId().getCatPerfiles().getCvePerfil() != null) {
					HqlBean param = new HqlBean();
					param.setCond(Conds.EQ);
					param.setName("perfil");
					param.setPath("id.catPerfiles.cvePerfil");
					param.setVo(rpo.getId().getCatPerfiles().getCvePerfil());
					params.add(param);

				}
				if (Parser.isCad(rpo.getId().getCatPerfiles().getNombre())) {
					HqlBean param = new HqlBean();
					param.setCond(Conds.LIKE);
					param.setName("pername");
					param.setPath("id.catPerfiles.nombre");
					param.setVo(rpo.getId().getCatPerfiles().getNombre());
					params.add(param);

				}
				if (Parser.isCad(rpo.getId().getCatPerfiles().getDescripcion())) {
					HqlBean param = new HqlBean();
					param.setCond(Conds.LIKE);
					param.setName("perdesc");
					param.setPath("id.catPerfiles.descripcion");
					param.setVo(rpo.getId().getCatPerfiles().getDescripcion());
					params.add(param);

				}
			}

			if (rpo.getId().getCatObjetos() != null) {
				if (rpo.getId().getCatObjetos().getId() != null) {
					if (rpo.getId().getCatObjetos().getId().getCatPantallas() != null) {
						if (rpo.getId().getCatObjetos().getId().getCatPantallas().getId() != null) {
							if (rpo.getId().getCatObjetos().getId().getCatPantallas().getId().getCatModulos() != null) {
								if (rpo.getId().getCatObjetos().getId().getCatPantallas().getId().getCatModulos().getId() != null) {
									if (rpo.getId().getCatObjetos().getId().getCatPantallas().getId().getCatModulos().getId().getCveModulo() != null) {

										HqlBean param = new HqlBean();
										param.setCond(Conds.EQ);
										param.setName("cvemod");
										param.setPath("id.catObjetos.id.catPantallas.id.catModulos.id.cveModulo");
										param.setVo(rpo.getId().getCatObjetos().getId().getCatPantallas().getId().getCatModulos().getId().getCveModulo());
										params.add(param);

									}
								}
							}
							if (rpo.getId().getCatObjetos().getId().getCatPantallas().getId().getCvePantalla() != null) {

								HqlBean param = new HqlBean();
								param.setCond(Conds.EQ);
								param.setName("cvepan");
								param.setPath("id.catObjetos.id.catPantallas.id.cvePantalla");
								param.setVo(rpo.getId().getCatObjetos().getId().getCatPantallas().getId().getCvePantalla());
								params.add(param);
							}
						}
					}

					if (rpo.getId().getCatObjetos().getId().getCveObjeto() != null) {

						HqlBean param = new HqlBean();
						param.setCond(Conds.EQ);
						param.setName("cveobj");
						param.setPath("id.catObjetos.id.cveObjeto");
						param.setVo(rpo.getId().getCatObjetos().getId().getCveObjeto());
						params.add(param);

					}
				}
			}
		}

		if (Parser.isCad(rpo.getRestriccion())) {

			HqlBean param = new HqlBean();
			param.setCond(Conds.LIKE);
			param.setName("restriccion");
			param.setPath("restriccion");
			param.setVo(rpo.getRestriccion());
			params.add(param);

		}
		HqlFactory factory = new HqlFactory();
		return factory.factoriza("RelPerfilObjetos", params, getSession()).list();
	}

	public List<RelPerfilObjetos> findByPerfiles(Long idScreen, List<CatPerfiles> perfiles) {
		String cps = "";
		Session session = HibernateSessionFactory.getSession();
		try {
			for (CatPerfiles pf : perfiles) {
				cps += pf.getCvePerfil() + ",";
			}
			if (cps.length() == 0)
				return new ArrayList<RelPerfilObjetos>();
			cps = cps.substring(0, cps.length() - 1);
			return session.createSQLQuery(" select distinct 0 CVE_PERFIL, CVE_OBJETO, RESTRICCION, CVE_PANTALLA, CVE_MODULO, CVE_SISTEMA " + "from Rel_Perfil_Objetos " + "where cve_pantalla =:idScreen and cve_perfil in (" + cps + ") " + "order by CVE_OBJETO ").addEntity(RelPerfilObjetos.class)
					.setParameter("idScreen", idScreen).list();
		} catch (Exception e) {
		}finally{
			session.flush();
			session.close();
		}
		return null;
	
	}

//	public List<RelPerfilObjetos> findByPerfiles(Long idScreen, Set<CatPerfiles> perfiles) {
//		Criteria cite = getSession().createCriteria(RelPerfilObjetos.class);
//		if (idScreen != null)
//			cite.add(Expression.eq("id.catObjetos.id.catPantallas.id.cvePantalla", idScreen));
//
//		cite.add(Expression.in("id.catPerfiles", perfiles));
//		return cite.list();
//	}

}
