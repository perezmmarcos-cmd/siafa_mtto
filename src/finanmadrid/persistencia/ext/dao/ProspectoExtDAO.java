package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;
import hildebrando.framework.util.hql.SqlFactory;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.beans.apertura.RefPersonalesBean;
import finanmadrid.beans.apertura.SeguroVidaBean;
import finanmadrid.beans.apertura.pfisicas.aval.InfEconomicaAvalBean;
import finanmadrid.beans.apertura.pmorales.InfEconomicaMBean;
import finanmadrid.beans.apertura.pmorales.RefComercialesBean;
import finanmadrid.beans.apertura.pmorales.aval.InfEconomicaMAvalBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.apertura.consultas.MenuAvalesForm;
import finanmadrid.persistencia.DAO.ProspectoDAO;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * ProspectoExtDAO clase para el acceso a los atributos de la solicitud.
 * 
 * @author jbaldera
 * 
 */
@SuppressWarnings("unchecked")
public class ProspectoExtDAO extends ProspectoDAO {
	private static final Log log = LogFactory.getLog(ProspectoDAO.class);
	public static final String STATUS_ACTIVO = "statusActivo";

	public List<Prospecto> getProspectos(Object tp, Object ta, Object idPerson, Object idAccess, Object idRol, Object st, Object idProsOper) {
		List<SqlBean> params = new ArrayList<SqlBean>();
		SqlBean param;
		if (idProsOper != null) {
			param = new SqlBean();
			param.setName("ID_PROS_OPER");
			param.setCond(SqlConds.EQ);
			param.setVo(idProsOper);
			params.add(param);
		}
		if (tp != null) {
			param = new SqlBean();
			param.setName("TIPO_PERSONA");
			param.setCond(SqlConds.EQ);
			param.setVo(tp);
			params.add(param);
		}
		if (ta != null) {
			param = new SqlBean();
			param.setName("TIPO_ACCESORIO");
			param.setCond(SqlConds.EQ);
			param.setVo(ta);
			params.add(param);
		}
		if (idPerson != null) {
			param = new SqlBean();
			param.setName("ID_PERSONA");
			param.setCond(SqlConds.EQ);
			param.setVo(idPerson);
			params.add(param);
		}
		if (idAccess != null) {
			param = new SqlBean();
			param.setName("ID_ACCESORIO");
			param.setCond(SqlConds.EQ);
			param.setVo(idAccess);
			params.add(param);
		}
		if (idRol != null) {
			param = new SqlBean();
			param.setName("ID_ROL");
			param.setCond(SqlConds.EQ);
			param.setVo(idRol);
			params.add(param);
		}
		if (st != null) {
			param = new SqlBean();
			param.setName("STATUS_ACTIVO");
			param.setCond(SqlConds.EQ);
			param.setVo(st);
			params.add(param);
		}
		return getSession().createSQLQuery(" select * from prospecto " + SqlFactory.mkParamsWhere(params)).addEntity(Prospecto.class).list();
	}

	/**
	 * 
	 * 
	 * @param idProsOper
	 * @param tipoAccesorio
	 * @param idPersona
	 * @return
	 */
	public List<Prospecto> verificaAccesorio(Long idProsOper, Long tipoAccesorio, Long idPersona) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
		prospecto.getId().setIdPersona(idPersona);

		return findBy(prospecto);
	}

	/**
	 * 
	 * @param idProsOper
	 * @param tipoAccesorio
	 * @param idPersona
	 * @param tipoRol
	 * @return
	 */
	public List<Prospecto> verificaAccesorio(Long idProsOper, Long tipoAccesorio, Long idPersona, Long tipoRol, Long idAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(tipoRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
		prospecto.getId().setIdPersona(idPersona);
		prospecto.getId().setIdAccesorio(idAccesorio);

		return findBy(prospecto);
	}

	public List<Prospecto> verificaBeneficiario(SeguroVidaBean bean) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(19L);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));

		return findByPropertyRITA_3(prospecto);
	}

	public List<Prospecto> buscaReferencia(SeguroVidaBean bean, Long idAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getTxtIdPersona()));
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(new Long("19"));
		prospecto.getId().setIdAccesorio(idAccesorio);
		return findByPropertyTIPA(prospecto);
	}

	public List<Prospecto> verificaAccesorio(RefPersonalesBean bean, Long tipoAccesorio, Long idPersona) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getIdProsOper()));
		prospecto.getId().setIdPersona(idPersona);
		prospecto.getId().getCatRoles().setIdRol(new Long("9"));
		return findByPropertyRIP(prospecto);
	}

	public Prospecto creaProspecto(RefPersonalesBean bean, Long tipoAccesorio, Long idRol, Long tipoPersona, String Activo, Long idAccesorio, Long idPersona) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().getCatPersonas().setTipoPersona(tipoPersona);
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(idRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getIdProsOper()));
		prospecto.getId().setIdPersona(idPersona);
		prospecto.getId().setIdAccesorio(idAccesorio);
		prospecto.setStatusActivo(Activo);
		return prospecto;
	}

	public List<Prospecto> verificaReferencia(RefPersonalesBean bean) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getIdPersona()));
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(new Long("17"));
		return findByPropertyTIP(prospecto);
	}

	public List buscaReferencia(RefPersonalesBean bean, Long idAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getIdPersona()));
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(new Long("17"));
		prospecto.getId().setIdAccesorio(idAccesorio);
		return findByPropertyTIPA(prospecto);
	}

	public Prospecto creaProspecto(SeguroVidaBean bean, Long tipoAccesorio, Long idRol, Long tipoPersona, String Activo, Long idAccesorio, Long idPersona) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().getCatPersonas().setTipoPersona(tipoPersona);
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(idRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(idPersona);
		prospecto.getId().setIdAccesorio(idAccesorio);
		prospecto.setStatusActivo(Activo);
		return prospecto;
	}

	public List<Prospecto> verificaComercial(Long idProsOper) {
		Prospecto prospecto = new Prospecto();
		ProspectoId prospectoId = new ProspectoId();
		prospectoId.setProspectoOperaciones(new ProspectoOperaciones());
		prospectoId.getProspectoOperaciones().setIdProsOper(idProsOper);
		prospectoId.setCatRoles(new CatRoles());
		prospectoId.getCatRoles().setIdRol(new Long("5"));
		prospecto.setId(prospectoId);
		return findByPersona(prospecto);
	}

	public List buscaReferencia(RefComercialesBean bean, Long idAccesorio) {
		Prospecto prospecto = new Prospecto();
		ProspectoId prospectoId = new ProspectoId();
		prospectoId.setProspectoOperaciones(new ProspectoOperaciones());
		prospectoId.getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospectoId.setIdPersona(new Long(bean.getTxtIdPersona()));
		prospectoId.setCatAccesorios(new CatAccesorios());
		prospectoId.getCatAccesorios().setTipoAccesorio(new Long("20"));
		prospectoId.setIdAccesorio(idAccesorio);
		prospecto.setId(prospectoId);
		return findByPropertyTIPA(prospecto);
	}

	public ProspectoId mkProsId(ProspectoOperaciones prosOper, CatRoles rol, CatPersonas per, CatAccesorios acc, Long idPersona, Long idAcc) {
		ProspectoId prI = new ProspectoId();
		prI.setProspectoOperaciones(prosOper);
		prI.setCatRoles(rol);
		prI.setCatPersonas(per);
		prI.setCatAccesorios(acc);
		prI.setIdPersona(idPersona);
		prI.setIdAccesorio(idAcc);
		return prI;
	}

	public Prospecto creaProspecto(InfEconomicaMBean bean, Long tipoAccesorio, Long idRol, Long tipoPersona, String Activo, Long idAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().getCatPersonas().setTipoPersona(tipoPersona);
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(idRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getTxtIdPersona()));
		prospecto.getId().setIdAccesorio(idAccesorio);
		prospecto.setStatusActivo(Activo);
		return prospecto;
	}

	/**
	 * 
	 * @param idProsOper
	 *            solicitud
	 * @param idPersona
	 *            persona (moral/fisica)
	 * @param tipoAccesorio
	 *            tipo accesorio
	 * @param idRol
	 *            rol del objeto en la solicitud
	 * @param tipoPersona
	 *            tipo persona (moral/fisica)
	 * @param Activo
	 *            status del objeto en la solicitud
	 * @param idAccesorio
	 *            identificador del objeto
	 * @return
	 */
	public Prospecto creaProspecto(Long idProsOper, Long idPersona, Long tipoAccesorio, Long idRol, Long tipoPersona, String Activo, Long idAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().getCatPersonas().setTipoPersona(tipoPersona);
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(idRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(idProsOper);
		prospecto.getId().setIdPersona(idPersona);
		prospecto.getId().setIdAccesorio(idAccesorio);
		prospecto.setStatusActivo(Activo);
		return prospecto;
	}

	/**
	 * Inicaializa un nuevo prospecto
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param tipoPersona
	 * @param idAccesorio
	 * @param tipoAccesorio
	 * @param idRol
	 * @param statusActivo
	 * @return
	 */
	public static Prospecto construirProspecto(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long tipoPersona, final Long idAccesorio, final Long tipoAccesorio, final Long idRol, final String statusActivo) {
		// Se construlyen instancias de Prospecto y ProspectoId
		Prospecto prospecto = new Prospecto();
		prospecto.setStatusActivo(statusActivo);

		ProspectoId prospectoId = new ProspectoId();
		prospectoId.setCatAccesorios(new CatAccesorios());
		prospectoId.setCatRoles(new CatRoles());
		prospectoId.setCatPersonas(new CatPersonas());

		// Se inicializa prospectoId
		prospectoId.setProspectoOperaciones(prospectoOperacion);
		prospectoId.setIdPersona(idPersona);
		prospectoId.getCatPersonas().setTipoPersona(tipoPersona);
		prospectoId.setIdAccesorio(idAccesorio);
		prospectoId.getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospectoId.getCatRoles().setIdRol(idRol);

		prospecto.setId(prospectoId);
		return prospecto;
	}

	/**
	 * Inicaializa un nuevo prospecto
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param tipoPersona
	 * @param idAccesorio
	 * @param tipoAccesorio
	 * @param idRol
	 * @param statusActivo
	 * @return
	 */
	public static Prospecto construirProspecto(final Long idProsOper, final Long idPersona, final Long tipoPersona, final Long idAccesorio, final Long tipoAccesorio, final Long idRol, final String statusActivo) {
		// Se construlyen instancias de Prospecto y ProspectoId
		Prospecto prospecto = new Prospecto();
		prospecto.setStatusActivo(statusActivo);

		ProspectoId prospectoId = new ProspectoId();
		prospectoId.setCatAccesorios(new CatAccesorios());
		prospectoId.setCatRoles(new CatRoles());
		prospectoId.setCatPersonas(new CatPersonas());

		// Se inicializa prospectoId
		ProspectoOperaciones prospectoOperacion = new ProspectoOperaciones();
		prospectoOperacion.setIdProsOper(idProsOper);
		prospectoId.setProspectoOperaciones(prospectoOperacion);
		prospectoId.setIdPersona(idPersona);
		prospectoId.getCatPersonas().setTipoPersona(tipoPersona);
		prospectoId.setIdAccesorio(idAccesorio);
		prospectoId.getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospectoId.getCatRoles().setIdRol(idRol);

		prospecto.setId(prospectoId);
		return prospecto;
	}

	public List verificaAccesorio(InfEconomicaMBean bean, Long tipoAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setIdPersona(new Long(bean.getTxtIdPersona()));

		return findByProperty(prospecto);
	}

	public Prospecto creaProspecto(InfEconomicaMAvalBean bean, Long tipoAccesorio, Long idRol, Long tipoPersona, String Activo, Long idAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().getCatPersonas().setTipoPersona(tipoPersona);
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(idRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getTxtIdPersonaAval()));
		prospecto.getId().setIdAccesorio(idAccesorio);
		prospecto.setStatusActivo(Activo);
		return prospecto;
	}

	public List<Prospecto> verificaAccesorio(InfEconomicaMAvalBean bean, Long tipoAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getTxtIdPersonaAval()));

		return findByProperty(prospecto);
	}

	public Prospecto creaProspecto(InfEconomicaAvalBean bean, Long tipoAccesorio, Long idRol, Long tipoPersona, String Activo, Long idAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().getCatPersonas().setTipoPersona(tipoPersona);
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(idRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getTxtIdPersonaAval()));
		prospecto.getId().setIdAccesorio(idAccesorio);
		prospecto.setStatusActivo(Activo);
		return prospecto;
	}

	public List<Prospecto> verificaAccesorio(InfEconomicaAvalBean bean, Long tipoAccesorio, Long idRol) {

		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(idRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getTxtIdPersonaAval()));

		return findBy(prospecto);
	}

	public Prospecto creaProspecto(MenuAvalesForm bean, Long tipoAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getIdProsOper()));
		prospecto.getId().setIdPersona(new Long(bean.getIdPersonaAval()));
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(new Long("2"));
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().getCatPersonas().setTipoPersona(new Long("2"));
		return prospecto;
	}

	public Prospecto creaProspecto_2(MenuAvalesForm bean, Long tipoAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getIdProsOper()));
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(new Long("2"));
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().getCatPersonas().setTipoPersona(new Long("2"));
		return prospecto;
	}

	public Prospecto creaProspecto_3(MenuAvalesForm bean, Long tipoAccesorio) {
		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(bean.getIdProsOper()));
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		return prospecto;
	}

	/**
	 * enumeracion indice String[] para formar el mapeo
	 * 
	 */
	public static enum AttProspecto {
		ID_PROS_OPER(0), TIPO_ACCESORIO(1), ID_ROL(2), TIPO_PERSONA(3), ID_PERSONA(4), ID_ACCESORIO(5), STATUS(6);
		private int att;

		private AttProspecto(int att) {
			this.att = att;
		}

		public int getAtt() {
			return att;
		}
	}

	/**
	 * crea prospecto con los indices 0 idProsOper 1 tipoAccesorio 2 idRol 3
	 * tipoPersona 4 idPersona 5 idAccesorio 6 estatus
	 * 
	 * @param pros
	 * @return
	 */
	public Prospecto mkProsNull(String pros[]) {
		Prospecto prospecto = new Prospecto();
		ProspectoId prospectoId = new ProspectoId();

		if (pros[0] != null) {
			prospectoId.setProspectoOperaciones(new ProspectoOperaciones());
			prospectoId.getProspectoOperaciones().setIdProsOper(Parser.mkLong(pros[0]));
		}

		if (pros[1] != null) {
			prospectoId.setCatAccesorios(new CatAccesorios());
			prospectoId.getCatAccesorios().setTipoAccesorio(Parser.mkLong(pros[1]));

		}
		if (pros[2] != null) {
			prospectoId.setCatRoles(new CatRoles());
			prospectoId.getCatRoles().setIdRol(Parser.mkLong(pros[2]));
		}
		if (pros[3] != null) {
			prospectoId.setCatPersonas(new CatPersonas());
			prospectoId.getCatPersonas().setTipoPersona(Parser.mkLong(pros[3]));
		}
		if (pros[4] != null) {
			prospectoId.setIdPersona(Parser.mkLong(pros[4]));
		}
		if (pros[5] != null) {
			prospectoId.setIdAccesorio(Parser.mkLong(pros[5]));
		}
		if (pros[6] != null) {
			prospecto.setStatusActivo(pros[6]);
		}

		prospecto.setId(prospectoId);

		return prospecto;
	}

	public List<Prospecto> findProsTp(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String query = "FROM Prospecto as model WHERE model.id.prospectoOperaciones.idProsOper=:idPO and " + "model.statusActivo='S' AND model.id.catAccesorios.tipoAccesorio in (4,9) and model.id.catRoles.idRol=:rol";
			Query queryObject = getSession().createQuery(query);
			queryObject.setParameter("idPO", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}

	}

	public List<Prospecto> findAccRol(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.catRoles.idRol=:rol";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findBy(Prospecto pros) {
		log.debug("Iniciando busqueda de prospectos...");
		if (pros == null)
			return null;
		try {
			Criteria crit = getSession().createCriteria(Prospecto.class);

			if (pros.getId() != null) {
				if (pros.getId().getCatAccesorios() != null) {
					if (pros.getId().getCatAccesorios().getTipoAccesorio() != null) {
						crit.add(Expression.eq("id.catAccesorios.tipoAccesorio", pros.getId().getCatAccesorios().getTipoAccesorio()));
					}
				}
				if (pros.getId().getCatRoles() != null) {
					if (pros.getId().getCatRoles().getIdRol() != null) {
						crit.add(Expression.eq("id.catRoles.idRol", pros.getId().getCatRoles().getIdRol()));
					}
				}
				if (pros.getId().getCatPersonas() != null) {
					if (pros.getId().getCatPersonas() != null) {
						if (pros.getId().getCatPersonas().getTipoPersona() != null) {
							crit.add(Expression.eq("id.catPersonas.tipoPersona", pros.getId().getCatPersonas().getTipoPersona()));
						}
					}
				}
				if (pros.getId().getIdPersona() != null) {
					crit.add(Expression.eq("id.idPersona", pros.getId().getIdPersona()));
				}
				if (pros.getId().getProspectoOperaciones() != null) {
					if (pros.getId().getProspectoOperaciones().getIdProsOper() != null) {
						crit.add(Expression.eq("id.prospectoOperaciones.idProsOper", pros.getId().getProspectoOperaciones().getIdProsOper()));
					}
				}
				if (pros.getId().getIdAccesorio() != null) {
					crit.add(Expression.eq("id.idAccesorio", pros.getId().getIdAccesorio()));
				}
			}
			if (Parser.isCad(pros.getStatusActivo())) {
				crit.add(Expression.like("statusActivo", pros.getStatusActivo()));
			}
			log.debug("Busqueda de prospectos terminada.");
			return (List<Prospecto>) crit.list();
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	/**
	 * 
	 * @param pros
	 * @return
	 */
	public List<Prospecto> findInTipoAccesorioListCriteria(Prospecto pros, List<Long> TipoAccesorioList, boolean in) {
		log.debug("Iniciando busqueda de prospectos...");
		if (pros == null)
			return null;
		try {
			Criteria crit = getSession().createCriteria(Prospecto.class);

			if (pros.getId() != null) {
				if (TipoAccesorioList != null) {
					if (in) {
						crit.add(Expression.in("id.catAccesorios.tipoAccesorio", TipoAccesorioList));
					} else {
						crit.add(Expression.not(Expression.in("id.catAccesorios.tipoAccesorio", TipoAccesorioList)));
					}

				}
				if (pros.getId().getIdPersona() != null) {
					crit.add(Expression.eq("id.idPersona", pros.getId().getIdPersona()));
				}
				if (pros.getId().getProspectoOperaciones() != null) {
					if (pros.getId().getProspectoOperaciones().getIdProsOper() != null) {
						crit.add(Expression.eq("id.prospectoOperaciones.idProsOper", pros.getId().getProspectoOperaciones().getIdProsOper()));
					}
				}
			}
			if (Parser.isCad(pros.getStatusActivo())) {
				crit.add(Expression.like("statusActivo", pros.getStatusActivo()));
			}
			log.debug("Busqueda de prospectos terminada.");
			return crit.list();
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	/**
	 * Regresa el numero de avales activos de la operación
	 * 
	 * @param idProsOper
	 * @param idRol
	 * @return
	 * @throws SQLException
	 */
	public int obtenNumAval(Long idProsOper, Long idRol) throws SQLException {
		log.debug("finding obtenNumAval instance, value: " + idProsOper + " " + idRol);
		try {
			String queryString = "select count (distinct model.id.idPersona) from Prospecto as model where " + "model.id.prospectoOperaciones.idProsOper =:pOper and model.statusActivo = 'S' and " + "model.id.catAccesorios.tipoAccesorio in (4,9) and model.id.catRoles.idRol =:rol";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("pOper", idProsOper);
			queryObject.setParameter("rol", idRol);
			return ((Long) queryObject.uniqueResult()).intValue();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public int obtenNumAccionistas(Long idProsOper, Long idRol) throws SQLException {
		log.debug("finding obtenNumAccionistas instance, value: " + idProsOper + " " + idRol);
		try {
			String queryString = "select count (distinct model.id.idPersona) from Prospecto as model where " + "model.id.prospectoOperaciones.idProsOper =:pOper and model.statusActivo = 'S' and " + "model.id.catAccesorios.tipoAccesorio = 9 and model.id.catRoles.idRol =:rol";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("pOper", idProsOper);
			queryObject.setParameter("rol", idRol);
			return ((Long) queryObject.uniqueResult()).intValue();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public Long findDeposBy(Long idProsOper) {
		String acPros[] = new String[7];
		acPros[0] = idProsOper.toString();
		acPros[1] = "21";
		acPros[2] = null;
		acPros[3] = null;
		acPros[4] = null;
		acPros[5] = null;
		acPros[6] = "S";
		ProspectoExtDAO prosDAO = new ProspectoExtDAO();
		return findAccTpStaBy(prosDAO.mkProsNull(acPros));
	}

	public Long findAccTpStaBy(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.catAccesorios.tipoAccesorio=:tp and modelo.statusActivo=:st";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("tp", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("st", pros.getStatusActivo());
			if (queryObject.uniqueResult() == null)
				return null;
			return (Long) ((Prospecto) queryObject.uniqueResult()).getId().getIdAccesorio();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByProperty(Prospecto pros) {
		return findBy(pros);
	}

	public List<Prospecto> findByPropertyRol(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catAccesorios.tipoAccesorio=:tipo and " + "modelo.id.prospectoOperaciones.idProsOper=:id and modelo.id.idPersona=:persona and modelo.id.catRoles.idRol=:rol";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("persona", pros.getId().getIdPersona());
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByRol(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catRoles.idRol=:rol and " + "modelo.id.prospectoOperaciones.idProsOper=:id ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findBuro(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catRoles.idRol=:rol and " + "modelo.id.prospectoOperaciones.idProsOper=:id and modelo.id.idPersona=:per and modelo.statusActivo='S' and " + "modelo.id.catAccesorios.tipoAccesorio in (1,4)";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("per", pros.getId().getIdPersona());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public Long obtenNumBen(Long idProsOper, Long idAcc) {
		log.debug("finding obtenNumAval instance, value: " + idProsOper + " " + idAcc);
		try {
			String queryString = "select count (distinct model.id.idAccesorio) from Prospecto as model where " + "model.id.prospectoOperaciones.idProsOper =:pOper and model.statusActivo = 'S' and " + "model.id.catAccesorios.tipoAccesorio=:acc";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("pOper", idProsOper);
			queryObject.setParameter("acc", idAcc);
			return (Long) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			re.printStackTrace();
			return null;
		}
	}

	public List<String> getAllMorales(String idRol, String idTipoPersona) throws SQLException {
		List<String> result = new ArrayList<String>();
		try {
			String queryString = "from Prospecto as model where model.id.catRoles.idRol=:rol and " + "model.id.catPersonas.tipoPersona=:per";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("rol", new Long(idRol));
			queryObject.setParameter("per", new Long(idTipoPersona));
			for (int i = 0; i < queryObject.list().size(); i++) {
				Prospecto pros = (Prospecto) queryObject.list().get(i);
				String data = pros.getId().getProspectoOperaciones().getIdProsOper().toString() + "|" + pros.getId().getIdPersona();
				result.add(data);
			}
			return result;
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByActAcc(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.idPersona=:per and modelo.statusActivo=:edo and modelo.id.catAccesorios.tipoAccesorio=:acc";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("per", pros.getId().getIdPersona());
			queryObject.setParameter("acc", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("edo", pros.getStatusActivo());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	public List<Prospecto> findByActAcc2(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		
		List<Prospecto> lista = new ArrayList<Prospecto>();
		org.hibernate.Session ses = getSession();
		ses.beginTransaction();
		
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.idPersona=:per and modelo.statusActivo=:edo and modelo.id.catAccesorios.tipoAccesorio=:acc";
			Query queryObject = ses.createQuery(queryString);
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("per", pros.getId().getIdPersona());
			queryObject.setParameter("acc", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("edo", pros.getStatusActivo());
			lista=  queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}finally{
			ses.close();	
		}
		if(lista.isEmpty())
			lista = null;
		
		return lista;
	}

	public List<Prospecto> findByRolEdo(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from  Prospecto as modelo where modelo.id.catAccesorios.tipoAccesorio=:tipo and " + "modelo.id.prospectoOperaciones.idProsOper=:id and modelo.id.idPersona=:persona and " + "modelo.id.catRoles.idRol=:rol and modelo.statusActivo=:edo";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("persona", pros.getId().getIdPersona());
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			queryObject.setParameter("edo", pros.getStatusActivo());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByPerDoc(Long idProsOper) {
		log.debug("finding Prospecto instance, value: " + idProsOper);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.catRoles.idRol in (1,2) and modelo.id.catAccesorios.tipoAccesorio in (4,9) and " + "modelo.statusActivo = 'S' order by modelo.id.catPersonas.descripcion";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", idProsOper);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	public List<Prospecto> findByPorCotizacion(Long idProsOper) {
		log.debug("finding Prospecto instance, value: " + idProsOper);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.catRoles.idRol in (8) and modelo.id.catAccesorios.tipoAccesorio in (8) and " + "modelo.statusActivo = 'S' order by modelo.id.catPersonas.descripcion";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", idProsOper);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	

	public List<Prospecto> findByPropertyTipPer(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catAccesorios.tipoAccesorio=:tipo and " + "modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.idPersona=:persona and modelo.id.catPersonas.tipoPersona=:tpPer";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("persona", pros.getId().getIdPersona());
			queryObject.setParameter("tpPer", pros.getId().getCatPersonas().getTipoPersona());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByPersona(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catRoles.idRol=:rol and " + "modelo.id.prospectoOperaciones.idProsOper=:id and modelo.id.catAccesorios.tipoAccesorio = 2 ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

public List<Prospecto> findByIdAndRol(Prospecto pros) {
		log.debug("findByPropertyRol instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.catRoles.idRol=:rol ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());

			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByPropertyRIP(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catAccesorios.tipoAccesorio=:tipo and " + "modelo.id.prospectoOperaciones.idProsOper=:id and modelo.id.idPersona=:persona and modelo.id.catRoles.idRol=:rol ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("persona", pros.getId().getIdPersona());
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByPropertyTIP(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catAccesorios.tipoAccesorio=:tipo and " + "modelo.id.prospectoOperaciones.idProsOper=:id and modelo.id.idPersona=:persona ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("persona", pros.getId().getIdPersona());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByPropertyTIPA(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catAccesorios.tipoAccesorio=:tipo and " + "modelo.id.prospectoOperaciones.idProsOper=:id and modelo.id.idPersona=:persona and modelo.id.idAccesorio=:idAcce";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("persona", pros.getId().getIdPersona());
			queryObject.setParameter("idAcce", pros.getId().getIdAccesorio());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findDeposByAcc(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.catAccesorios.tipoAccesorio=:tipo and modelo.statusActivo=:status ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("status", pros.getStatusActivo());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByPoTaRS(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.catAccesorios.tipoAccesorio=:tipo and modelo.id.catRoles.idRol=:rol and " + "modelo.statusActivo=:status ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("status", pros.getStatusActivo());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<Prospecto> findByPoIrIpS(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.prospectoOperaciones.idProsOper=:id and " + "modelo.id.idPersona=:per and modelo.id.catRoles.idRol=:rol and " + "modelo.statusActivo=:status ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			queryObject.setParameter("rol", pros.getId().getCatRoles().getIdRol());
			queryObject.setParameter("per", pros.getId().getIdPersona());
			queryObject.setParameter("status", pros.getStatusActivo());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public Long findIdPersona(Long idProsOper) {
		log.debug("finding Prospecto instance, value: " + idProsOper);
		try {
			String queryString = "select DISTINCT modelo.id.idPersona from Prospecto as modelo where " + "modelo.id.prospectoOperaciones.idProsOper = :id and modelo.id.catRoles = 1 ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("id", idProsOper);
			return (Long) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

//	public int obtenerIdAccesorio(Long idProsOper, Long tipoAccesorio) {
//		log.debug("finding Prospecto instance, value: " + idProsOper);
//		try {
//			String queryString = "from Prospecto as modelo where modelo.id.catRoles.idRol=1 and " + "modelo.id.prospectoOperaciones.idProsOper=:ide and modelo.id.catAccesorios.tipoAccesorio=:tipo and modelo.statusActivo = 'S' ";
//			Query queryObject = getSession().createQuery(queryString);
//			queryObject.setParameter("ide", idProsOper);
//			queryObject.setParameter("tipo", tipoAccesorio);
//			return ((Long) queryObject.uniqueResult()).intValue();
//		} catch (RuntimeException re) {
//			log.error("find by property name failed", re);
//			throw re;
//		}
//	}
	
	public Long obtenerIdAccesorio(Long idProsOper, Long tipoAccesorio) {
		log.debug("finding Prospecto instance, value: " + idProsOper);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catRoles.idRol=1 and " + "modelo.id.prospectoOperaciones.idProsOper=:ide and modelo.id.catAccesorios.tipoAccesorio=:tipo and modelo.statusActivo = 'S' ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("ide", idProsOper);
			queryObject.setParameter("tipo", tipoAccesorio);
			if (queryObject.uniqueResult() == null)
				return null;
			return (Long) ((Prospecto) queryObject.uniqueResult()).getId().getIdAccesorio();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	public List<Prospecto> findByPropertyRITA_3(Prospecto pros) {
		log.debug("finding Prospecto instance, value: " + pros);
		try {
			String queryString = "from Prospecto as modelo where modelo.id.catAccesorios.tipoAccesorio=:tipo and " + "modelo.id.prospectoOperaciones.idProsOper=:id and modelo.statusActivo = 'S'";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tipo", pros.getId().getCatAccesorios().getTipoAccesorio());
			queryObject.setParameter("id", pros.getId().getProspectoOperaciones().getIdProsOper());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public Query updFactura(Prospecto pros, Long factura, String status) {
		return getSession().createSQLQuery("update prospecto set id_accesorio =:id, status_activo=:st where tipo_accesorio =24 and id_pros_oper =:prosOper and id_rol = 1").setParameter("id", factura).setParameter("st", status).setParameter("prosOper",
				pros.getId().getProspectoOperaciones().getIdProsOper());
	}

	/**
	 * Carga un prosperto por su ProspectoId que ya esta en memoria
	 * 
	 * @param prospectoId
	 * @return
	 */
	public Prospecto loadProspecto(ProspectoId prospectoId) {
		return (Prospecto) getSession().load(Prospecto.class, prospectoId);
	}

	/**
	 * Regresa la instancia de un detached object, en caso de que no exista,
	 * regresa una instancia nueva del objecto
	 * 
	 * @param prospectoParam
	 * @return
	 */
	public Prospecto getProspecto(Prospecto prospectoParam) {
		Prospecto prospecto = null;
		if (prospectoParam != null) {
			if (prospectoParam.getId() != null) {
				prospecto = (Prospecto) getSession().get(Prospecto.class, prospectoParam.getId());
			}
			if (prospecto == null) {
				prospecto = prospectoParam;
			}
		} else {
			prospecto = new Prospecto();
		}
		return prospecto;
	}

	/**
	 * Se sobre escribe el metodo para verificar si el id es null obtener uno de
	 * forma manual
	 */
	public void attachDirty(Prospecto instance, Session session) {
		log.debug("attaching dirty Prospecto instance");
		try {
			session.saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void delete(Prospecto persistentInstance, Session session) {
		log.debug("deleting Prospecto instance");
		try {
			session.delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	/**
	 * 
	 * @param prospectoParam
	 * @return
	 */
	public Prospecto findUniqueById(Prospecto prospectoParam) {
		Prospecto prospecto = null;
		try {
			log.debug("Iniciando busqueda de prospectos...");
			if (prospectoParam != null && prospectoParam.getId() != null && prospectoParam.getId().getCatAccesorios() != null && prospectoParam.getId().getCatAccesorios().getTipoAccesorio() != null && prospectoParam.getId().getCatRoles() != null
					&& prospectoParam.getId().getCatRoles().getIdRol() != null && prospectoParam.getId().getCatPersonas() != null && prospectoParam.getId().getCatPersonas() != null && prospectoParam.getId().getCatPersonas().getTipoPersona() != null
					&& prospectoParam.getId().getProspectoOperaciones() != null && prospectoParam.getId().getProspectoOperaciones().getIdProsOper() != null && Parser.isCad(prospectoParam.getStatusActivo())) {
				Criteria crit = getSession().createCriteria(Prospecto.class);
				crit.add(Expression.eq("id.catAccesorios.tipoAccesorio", prospectoParam.getId().getCatAccesorios().getTipoAccesorio()));
				crit.add(Expression.eq("id.catRoles.idRol", prospectoParam.getId().getCatRoles().getIdRol()));
				crit.add(Expression.eq("id.catPersonas.tipoPersona", prospectoParam.getId().getCatPersonas().getTipoPersona()));
				crit.add(Expression.eq("id.idPersona", prospectoParam.getId().getIdPersona()));
				crit.add(Expression.eq("id.prospectoOperaciones.idProsOper", prospectoParam.getId().getProspectoOperaciones().getIdProsOper()));
				crit.add(Expression.like("statusActivo", prospectoParam.getStatusActivo()));
				prospecto = (Prospecto) crit.uniqueResult();
				log.debug("Busqueda de prospectos terminada.");
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return prospecto;
	}
	
	public BigDecimal obtenerCotizacionActiva(Long idProsOper)
	{	
		return (BigDecimal)getSession().createSQLQuery(
		" select distinct(co.id_cotizacion)  "+
		" from vw_pros_vehiculo_cotizacion vw  "+
		" INNER JOIN PROSPECTO PRO ON VW.id_pros_oper = PRO.ID_PROS_OPER "+
		" INNER JOIN COTIZACIONES CO ON VW.id_COTIZACION = CO.ID_COTIZACION "+
		" WHERE VW.id_pros_oper = "+idProsOper+" AND PRO.STATUS_ACTIVO = 'S'  ").uniqueResult();
	}
	
	public BigDecimal obtenerNumeroControlBuro(Long idProsOper){	
		return (BigDecimal)getSession().createSQLQuery(
		" select bu.num_control_bc  "+
		" from prospecto pro  "+
		" inner join buros_autenticados bu on pro.id_accesorio = bu.id_autenticacion and pro.tipo_accesorio = 11 and pro.status_activo = 'S' "+
		" inner join prospecto_operaciones vw on pro.id_pros_oper = vw.ID_PROS_OPER and pro.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	public BigDecimal obtenerTipoCarteraFisico(Long idProsOper){	
		return (BigDecimal)getSession().createSQLQuery(
		" select jj.id_tipo_cartera  "+
		" from prospecto proo  "+
		" inner join prospectos_fisicos jj on proo.id_accesorio = jj.id_pros_fisico "+
		" where proo.tipo_accesorio= 4 and proo.id_rol = 1 and proo.status_activo = 'S' and proo.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}

	public BigDecimal obtenerTipoPersona(Long idProsOper){	
		return (BigDecimal)getSession().createSQLQuery(
		" select proo.tipo_accesorio  "+
		" from prospecto proo  "+
		" where proo.tipo_accesorio in (4,9) and proo.id_rol = 1 and "+
		" proo.status_activo = 'S' and proo.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	public BigDecimal obtenerIdAccesorio(Long idProsOper, Long tipoAccesorio, Long idRol){	
		return (BigDecimal)getSession().createSQLQuery(
		" select proo.id_accesorio  "+
		" from prospecto proo  "+
		" where proo.tipo_accesorio in ("+tipoAccesorio+") and proo.id_rol = "+idRol+" and "+
		" proo.status_activo = 'S' and proo.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	public BigDecimal obtenerIdRol(Long idProsOper, Long idPersona, Long tipoAccesorio){	
		return (BigDecimal)getSession().createSQLQuery(
		" select proo.id_rol  "+
		" from prospecto proo  "+
		" where proo.tipo_accesorio in ("+tipoAccesorio+") and proo.id_persona = "+idPersona+" and "+
		" proo.status_activo = 'S' and proo.id_pros_oper = "+idProsOper+" "+
		" ").uniqueResult();
	}
	
	
}