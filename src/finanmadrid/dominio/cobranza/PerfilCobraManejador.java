package finanmadrid.dominio.cobranza;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

import java.util.ArrayList;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.cobranza.PerfilCobraBean;
import finanmadrid.beans.cobranza.PerfilCobradorBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.PerfilCobraForm;
import finanmadrid.persistencia.DAO.CobradoresDAO;
import finanmadrid.persistencia.DAO.EmpresasCarteraDAO;
import finanmadrid.persistencia.ext.dao.CatPerfilesExDAO;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
import finanmadrid.persistencia.ext.dao.RelUsuarioPerfilesExtDAO;
import finanmadrid.persistencia.ext.dao.SqlCobrersExtDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.RelUsuarioPerfilesId;

public class PerfilCobraManejador extends Manejador 
{
	private transient final CobradoresDAO cdao = new CobradoresDAO();
	private transient final SqlCobrersExtDAO scdao = new SqlCobrersExtDAO();
	private transient final CatPerfilesExDAO perdao = new CatPerfilesExDAO();
//	private transient final CatParametrosExtDAO cpdao = new CatParametrosExtDAO();
	private transient final EmpresasCarteraDAO ecdao = new EmpresasCarteraDAO();
	private transient final DatosPerNivelesExtDAO dpndao = new DatosPerNivelesExtDAO();
	private transient final RelUsuarioPerfilesExtDAO rupdao = new RelUsuarioPerfilesExtDAO();
	
	public String[] getPerfsUser(Long idUser)
	{
		String tag[] ={"per"+idUser, ""};
//		List<CatParametros>params = cpdao.findByProperty("descripcion", "GRUPO_COBRANZA");
//		for(CatParametros param : params)
//		{
		String grupoCobranzaParam = ParametrosSistema.obtenerValor(IndiceParametros.GRUPO_COBRANZA);
			List<CatPerfiles> perfs = perdao.perfsParam(grupoCobranzaParam);
			List<CatPerfiles> uperfs =perdao.perfsParamUser(grupoCobranzaParam,idUser);
			for(CatPerfiles perf : perfs)
			{
				tag[1] +="<input type=\"radio\" name=\"cvePerfil" + idUser + "\" value=\"" + perf.getCvePerfil() + "\"";
				for(CatPerfiles uperf : uperfs)
				{
					if(perf.getCvePerfil().equals(uperf.getCvePerfil()))
					{
						tag[1] +=" checked ";
					}
				}
				tag[1] +=" onclick=\"jsPerfUser(" + perf.getCvePerfil() + "," + idUser + ")\">" + perf.getDescripcion() + "&nbsp;";
			}
//		}
		return tag;
	}
	
	private List<SqlBean> filters(PerfilCobraForm bean)
	{
		List<SqlBean> params = new ArrayList<SqlBean>();
		if(Parser.isCad(bean.getTxtNombre()) || Parser.isCad(bean.getTxtPaterno()) || Parser.isCad(bean.getTxtMaterno()))
		{
			DatosPerNiveles dpn = new DatosPerNiveles();
			if(Parser.isCad(bean.getTxtNombre()))
			{
				dpn.setNombre(bean.getTxtNombre());
			}
			if(Parser.isCad(bean.getTxtPaterno()))
			{
				dpn.setPaterno(bean.getTxtPaterno());
			}
			if(Parser.isCad(bean.getTxtMaterno()))
			{
				dpn.setMaterno(bean.getTxtMaterno());
			}
			SqlBean param = new SqlBean();
			param.setName("dpn.id_datos_per_nivel");
			param.setCond(SqlConds.IN);
			param.setVo(dpndao.sqlIds(dpndao.mkParamsDatos(dpn)));
			params.add(param);
		}
		return params;
	}
	
	public void search(PerfilCobraForm bean)
	{
		bean.setDatos(scdao.cobrers(filters(bean)));
	}
	
	/*
	public void searchNew(PerfilCobraForm bean)
	{	
		bean.setDatos(ucdao.cobrerables(filters(bean)));
	}
	*/
	
	public void mkCombos(PerfilCobraForm bean)
	{
		bean.setPerfiles(getPerfiles());
		CatalogosManejador handler = new CatalogosManejador();
		bean.setEmpres(handler.empsCobra());
	}
	
	public void save(PerfilCobraForm bean)
	{
		bean.setWrap(new PerfilCobraBean());
		bean.getWrap().setCobras(new ArrayList<PerfilCobradorBean>());
		for(int i=0; i<bean.getDatos().size(); i++)//SqlCobrers dato : bean.getDatos())
		{
			Long idPerf = Parser.mkLong(bean.getDatos().get(i).getCvePerfil()); 
			Integer idec = Parser.mkInteger(bean.getDatos().get(i).getIdEmpresa());
			bean.getDatos().set(i, scdao.findById(bean.getDatos().get(i).getIdUsuario()));
			if(bean.getDatos().get(i) == null || (idPerf == null && idec == null))
			{
				continue;
			}
			PerfilCobradorBean sdato = new PerfilCobradorBean();
			if(bean.getDatos().get(i).getCobradores() == null)
			{
				sdato.setCobrador(new Cobradores());
				sdato.getCobrador().setCatUsuarios(bean.getDatos().get(i).getCatUsuarios());
			}else{
				sdato.setCobrador(bean.getDatos().get(i).getCobradores());
			}
			if(idec != null)
			{
				sdato.getCobrador().setEmpresasCartera(ecdao.findById(idec));
			}
			if(sdato.getCobrador().getEmpresasCartera() == null)
			{
				continue;	
			}
			if(idPerf != null)
			{
				sdato.setPerfil(new RelUsuarioPerfiles());
				sdato.getPerfil().setId(new RelUsuarioPerfilesId());
				sdato.getPerfil().getId().setCatPerfiles(perdao.findById(idPerf));
				if(sdato.getPerfil().getId().getCatPerfiles() == null)
				{
					sdato.setPerfil(null);
				}
				sdato.getPerfil().getId().setCatUsuarios(sdato.getCobrador().getCatUsuarios());
			}
			bean.getWrap().getCobras().add(sdato);
		}
		storeDB(bean);
	}
		
	private void storeDB(PerfilCobraForm bean)
	{
		int saves = 0;
//		List<CatParametros>params = cpdao.findByProperty("descripcion", "GRUPO_COBRANZA");
//		String perCobra = null;
		String perCobra = ParametrosSistema.obtenerValor(IndiceParametros.GRUPO_COBRANZA);
//		for(CatParametros param : params)
//		{
//			perCobra = param.getValor();
//		}
		
		if(perCobra == null)
		{
			catalogaSiafaErrorParam(new FinanMadridException(), "msg.errSaveData");
			return;
		}
		for(PerfilCobradorBean cobra : bean.getWrap().getCobras())
		{
			Session sx = HibernateSessionFactory.getSession();
			Transaction tx = sx.beginTransaction();
			try{
				if(cobra.getPerfil() != null)
				{
					rupdao.resetUserCobraPerfil(perCobra, cobra.getCobrador().getCatUsuarios().getIdUsuario()).executeUpdate();
					rupdao.attachDirty(cobra.getPerfil());
				}
				cdao.attachDirty(cobra.getCobrador());
				tx.commit();
				saves++;
			}catch(Exception e){
				tx.rollback();
				Logger.log(Logger.ERROR, PerfilCobraManejador.class + " error:storeDB " + e.getMessage());
				//e.printStackTrace();
			}finally {
				sx.clear();
				sx.close();
				sx = null;
				tx = null;
			}
		}
		catalogaSiafaMsgParam("msg.regsSaveOf", saves + " / " + bean.getWrap().getCobras().size());
	}
	
	private List<CatPerfiles> getPerfiles()
	{
//		List<CatParametros>params = cpdao.findByProperty("descripcion", "GRUPO_COBRANZA");
//		for(CatParametros param : params)
//		{
		String grupoCobranzaParam = ParametrosSistema.obtenerValor(IndiceParametros.GRUPO_COBRANZA);
			return perdao.perfsParam(grupoCobranzaParam);
//		}
//		return new ArrayList<CatPerfiles>();
	}	
}
