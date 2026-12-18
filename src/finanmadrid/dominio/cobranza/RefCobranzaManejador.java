package finanmadrid.dominio.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.cobranza.RefCobraOperBean;
import finanmadrid.beans.cobranza.referencia.RefCobranzaBean;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.ParamsHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.cobranza.RefCobranzaForm;
import finanmadrid.persistencia.DAO.CatEstadosDAO;
import finanmadrid.persistencia.DAO.CatTipoTelefonosDAO;
import finanmadrid.persistencia.DAO.CatTiposCalleDAO;
import finanmadrid.persistencia.ext.dao.CatCiudadesExtDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.RefPersonalesExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefPersonales;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class RefCobranzaManejador extends Manejador 
{
	private transient final TelefonosExtDAO tdao = new TelefonosExtDAO();
	private transient final ProspectoExtDAO pdao = new ProspectoExtDAO();
	private transient final DomiciliosExtDAO ddao = new DomiciliosExtDAO();
	private transient final OperacionesExtDAO odao = new OperacionesExtDAO();
	private transient final RefPersonalesExtDAO rpdao = new RefPersonalesExtDAO();
	
	private transient final CatEstadosDAO cedao = new CatEstadosDAO();
	private transient final CatCiudadesExtDAO ccdao = new CatCiudadesExtDAO();
	private transient final CatTiposCalleDAO ctcdao = new CatTiposCalleDAO();
	private transient final CatTipoTelefonosDAO cttdao = new CatTipoTelefonosDAO();
	
	private transient final VwClientesProspectoExtDAO vcpdao = new VwClientesProspectoExtDAO();
	
	public void clean(RefCobranzaForm bean)
	{
		bean.setTxtNombre("");
		bean.setTxtPaterno("");
		bean.setTxtMaterno("");
		bean.setCboCalle("");
		bean.setTxtCalle("");
		bean.setTxtNoExt("");
		bean.setTxtNoInt("");
		bean.setTxtCP("");
		bean.setCboEstado("");
		bean.setCboCiudad("");
		bean.setCboColonia("");
		bean.setCboTipoTel("");
		bean.setTxtLada("");
		bean.setTxtTelefono("");
		bean.setTxtExt("");
		bean.setIdRefCobra("");
	}
	
	public void mkBean(RefCobranzaForm bean)
	{
		Long idProsOper = Parser.mkLong(bean.getIdProsOper());
		if(idProsOper == null)
			return;
		if(bean.getWrap() == null)
			bean.setWrap(new RefCobraOperBean());
		bean.getWrap().setOper(odao.findByIdProsOper(idProsOper));
		bean.getWrap().setRefsCobra(getRefCobraDB(idProsOper));
		bean.getWrap().setRefsCaptura(getRefCapturaDB(idProsOper));
		bean.getWrap().setRefer(findRC(bean,Parser.mkLong(bean.getIdRefCobra())));
		if(bean.getWrap().getOper() == null)
			return;
		bean.setContrato(bean.getWrap().getOper().getNumeroContrato());
		bean.setCliente(Decora.getFullName(vcpdao.findById(idProsOper)));
	}
	
//	public void chLsts(RefCobranzaForm bean)
//	{
//		CatalogosManejador handler = new CatalogosManejador();
//		bean.setLstTpCalle(handler.lstTiposCalles());
//		bean.setLstTpTel(handler.lstTiposTel());
//		if(bean.getWrap() == null)
//			bean.setWrap(new RefCobraOperBean());
//		bean.getWrap().setRefsCobra(getRefCobraDB(Parser.mkLong(bean.getIdProsOper())));
//		bean.getWrap().setRefsCaptura(getRefCapturaDB(Parser.mkLong(bean.getIdProsOper())));
//	}
	
	public String[] getRefCobra(Long idProsOper, Long idrc)
	{
		String cade[] = {"","","",""};
		if(idProsOper == null || idrc == null)
			return cade;
		List<RefCobranzaBean>refs = getRefCobraDB(idProsOper);
		for(RefCobranzaBean rc : refs)
		{
			if(((RefPersonales)rc.getRefer().getVo()).getIdRefPersonales().equals(idrc))
			{
				cade[0] = ((RefPersonales)rc.getRefer().getVo()).getIdRefPersonales() + "";
				cade[1] = ((RefPersonales)rc.getRefer().getVo()).getNombre()!= null ?((RefPersonales)rc.getRefer().getVo()).getNombre():"";
				cade[2] = ((RefPersonales)rc.getRefer().getVo()).getPaterno()!=null ?((RefPersonales)rc.getRefer().getVo()).getPaterno():"";
				cade[3] = ((RefPersonales)rc.getRefer().getVo()).getMaterno()!=null ?((RefPersonales)rc.getRefer().getVo()).getMaterno():"";
				return cade;
			}
		}
		return cade;
	}
	
	public String[] getDomRefCobra(Long idProsOper, Long idrc)
	{
		String cade[] = {"","","","","",""};
		if(idProsOper == null || idrc == null)
			return cade;
		List<RefCobranzaBean>refs = getRefCobraDB(idProsOper);
		for(RefCobranzaBean rc : refs)
		{
			if(((RefPersonales)rc.getRefer().getVo()).getIdRefPersonales().equals(idrc))
			{
				for(AccesorioBean dom : rc.getDoms())
				{
					cade[0] = ((Domicilios)dom.getVo()).getCatTiposCalle() != null ? 
						((Domicilios)dom.getVo()).getCatTiposCalle().getCveTipoCalle() + "" : "";
					cade[1] = ((Domicilios)dom.getVo()).getCalle() != null ? ((Domicilios)dom.getVo()).getCalle() : "";
					cade[2] = ((Domicilios)dom.getVo()).getNumeroExt() != null ? ((Domicilios)dom.getVo()).getNumeroExt() : "";
					cade[3] = ((Domicilios)dom.getVo()).getNumeroInt() != null ? ((Domicilios)dom.getVo()).getNumeroInt() : "";
					cade[4] = ((Domicilios)dom.getVo()).getCp() != null ? ((Domicilios)dom.getVo()).getCp() : "";
					cade[5] = ((Domicilios)dom.getVo()).getColonia() != null ? ((Domicilios)dom.getVo()).getColonia() : "";
					return cade;
				}
			}
		}
		return cade;
	}
	
	public String[] getTelRefCobra(Long idProsOper, Long idrc)
	{
		String cade[] = {"","","","","",""};
		if(idProsOper == null || idrc == null)
			return cade;
		List<RefCobranzaBean>refs = getRefCobraDB(idProsOper);
		for(RefCobranzaBean rc : refs)
		{
			if(((RefPersonales)rc.getRefer().getVo()).getIdRefPersonales().equals(idrc))
			{
				for(AccesorioBean tel : rc.getTels())
				{	
					cade[0] = ((Telefonos)tel.getVo()).getCatTipoTelefonos().getCveTipoTelefono() + "";
					cade[1] = ((Telefonos)tel.getVo()).getLada() != null ? ((Telefonos)tel.getVo()).getLada() : "";
					cade[2] = ((Telefonos)tel.getVo()).getTelefono() != null ? ((Telefonos)tel.getVo()).getTelefono() : "";
					cade[3] = ((Telefonos)tel.getVo()).getExtension()!= null ? ((Telefonos)tel.getVo()).getExtension() : "";
					return cade;
				}
			}
		}
		return cade;
	}
	
	private List<RefCobranzaBean> getRefCobraDB(Long idProsOper)
	{
		List<RefCobranzaBean> refs = new ArrayList<RefCobranzaBean>();
		if(idProsOper == null)
			return refs;
		List<Prospecto>maps = pdao.getProspectos(
				null, //tp 
				(Object)22L, //ta -22,REF COBRANZA
				null, //idPerson
				null, //idAccess
				(Object)1L, //idRol
				null, //st
				(Object)idProsOper); //idProsOper
		for(Prospecto map :maps)
		{
			RefCobranzaBean ref = new RefCobranzaBean();
			ref.setRefer(new AccesorioBean());
			ref.getRefer().setMap(map);
			refs.add(ref);
		}
		for(int i=0;i<refs.size();i++)
		{
			RefCobranzaBean ref = refs.get(i);
			ref.getRefer().setVo(rpdao.findById(ref.getRefer().getMap().getId().getIdAccesorio()));
			attDoms(ref,10L);
			attTels(ref,10L);
			refs.set(i, ref);
		}
		return refs;
	}
	
	private List<RefCobranzaBean> getRefCapturaDB(Long idProsOper)
	{
		if(idProsOper == null)
			return new ArrayList<RefCobranzaBean>();
		VwClientesProspecto vcp = vcpdao.findById(idProsOper);
		if(vcp == null)
			return new ArrayList<RefCobranzaBean>();
		if(vcp.getTp().equals(ParamsHard.FISICA))
		{
			return getRefCFisicaDB(idProsOper);
		}else if(vcp.getTp().equals(ParamsHard.MORAL)) {
			return getRefCMoralDB(idProsOper);
		}
		return new ArrayList<RefCobranzaBean>();
	}
	
	private List<RefCobranzaBean> getRefCFisicaDB(Long idProsOper)
	{
		List<RefCobranzaBean> refs = new ArrayList<RefCobranzaBean>();
		if(idProsOper == null)
			return refs;
		List<Prospecto>maps = pdao.getProspectos(
				null, //tp 
				(Object)17L, //ta -22,REF COBRANZA
				null, //idPerson
				null, //idAccess
				(Object)1L, //idRol
				null, //st
				(Object)idProsOper); //idProsOper
		for(Prospecto map :maps)
		{
			RefCobranzaBean ref = new RefCobranzaBean();
			ref.setRefer(new AccesorioBean());
			ref.getRefer().setMap(map);
			refs.add(ref);
		}
		for(int i=0;i<refs.size();i++)
		{
			RefCobranzaBean ref = refs.get(i);
			ref.getRefer().setVo(rpdao.findById(ref.getRefer().getMap().getId().getIdAccesorio()));
			attDoms(ref,9L);
			attTels(ref,9L);
			refs.set(i, ref);
		}
		return refs;
	}
	
	private List<RefCobranzaBean> getRefCMoralDB(Long idProsOper)
	{
		List<RefCobranzaBean> refs = new ArrayList<RefCobranzaBean>();
		if(idProsOper == null)
			return refs;
		List<Prospecto>maps = pdao.getProspectos(
				null, //tp 
				(Object)20L, //ta -22,REF COBRANZA
				null, //idPerson
				null, //idAccess
				(Object)1L, //idRol
				null, //st
				(Object)idProsOper); //idProsOper
		for(Prospecto map :maps)
		{
			RefCobranzaBean ref = new RefCobranzaBean();
			ref.setRefer(new AccesorioBean());
			ref.getRefer().setMap(map);
			refs.add(ref);
		}
		for(int i=0;i<refs.size();i++)
		{
			RefCobranzaBean ref = refs.get(i);
			ref.getRefer().setVo(rpdao.findById(ref.getRefer().getMap().getId().getIdAccesorio()));
			attDoms(ref,5L);
			attTels(ref,5L);
			refs.set(i, ref);
		}
		return refs;
	}
	
	private void attDoms(RefCobranzaBean ref, Object rol)
	{
		List<Prospecto>maps = pdao.getProspectos(
				(Object)1L, //tp
				(Object)1L, //ta
				(Object)ref.getRefer().getMap().getId().getIdAccesorio(), //idPerson
				null, //idAccess
				rol, //idRol-10,REF COBRANZA
				null, //st
				(Object)ref.getRefer().getMap().getId().getProspectoOperaciones().getIdProsOper()); //idProsOper
		ref.setDoms(new ArrayList<AccesorioBean>());
		for(Prospecto map : maps)
		{
			AccesorioBean dom = new AccesorioBean();
			dom.setMap(map);
			dom.setVo(ddao.findById(dom.getMap().getId().getIdAccesorio()));
			ref.getDoms().add(dom);
		}
	}
	
	private void attTels(RefCobranzaBean ref, Object rol)
	{
		List<Prospecto>maps = pdao.getProspectos(
				(Object)1L, //tp
				(Object)2L, //ta
				(Object)ref.getRefer().getMap().getId().getIdAccesorio(), //idPerson
				null, //idAccess
				rol, //idRol-10,REF COBRANZA
				null, //st
				(Object)ref.getRefer().getMap().getId().getProspectoOperaciones().getIdProsOper()); //idProsOper
		ref.setTels(new ArrayList<AccesorioBean>());
		for(Prospecto map : maps)
		{
			AccesorioBean tel = new AccesorioBean();
			tel.setMap(map);
			tel.setVo(tdao.findById(tel.getMap().getId().getIdAccesorio()));
			ref.getTels().add(tel);
		}
	}
	
	private RefCobranzaBean mkRefCobra(RefCobranzaForm bean, Long idRC)
	{
		if(idRC != null)
		{
			for(RefCobranzaBean ref : bean.getWrap().getRefsCobra())
			{
				RefPersonales rp = (RefPersonales) ref.getRefer().getVo();
				if(rp.getIdRefPersonales().equals(idRC))
				{
					return ref;
				}
			}
		}
		RefCobranzaBean ref = new RefCobranzaBean();
		ref.setRefer(new AccesorioBean());
		ref.getRefer().setVo(new RefPersonales());
		ref.setDoms(new ArrayList<AccesorioBean>());
		ref.setTels(new ArrayList<AccesorioBean>());
		return ref;
	}
	
	private void storeDB(RefCobranzaForm bean)
	{
		Session sx = HibernateSessionFactory.getSession();
		Transaction tx = sx.beginTransaction();
		try{
			pdao.attachDirty(pdao.merge(bean.getWrap().getRefer().getRefer().getMap()));
			rpdao.attachDirty(rpdao.merge((RefPersonales)bean.getWrap().getRefer().getRefer().getVo()));
			for(int i=0;i<bean.getWrap().getRefer().getDoms().size();i++)
			{
				ddao.attachDirty(ddao.merge((Domicilios)bean.getWrap().getRefer().getDoms().get(i).getVo()));
				pdao.attachDirty(pdao.merge(bean.getWrap().getRefer().getDoms().get(i).getMap()));
			}
			for(int i=0;i<bean.getWrap().getRefer().getTels().size();i++)
			{
				tdao.attachDirty(tdao.merge((Telefonos)bean.getWrap().getRefer().getTels().get(i).getVo()));
				pdao.attachDirty(pdao.merge(bean.getWrap().getRefer().getTels().get(i).getMap()));
			}
			tx.commit();
			clean(bean);
		}catch(Exception e){
			tx.rollback();
			Logger.log(Logger.ERROR, RefCobranzaManejador.class.getName() + " error:storeDB " + e.getMessage());
			catalogaSiafaErrorParam(e, "msg.errSaveData");
		} finally {
			sx.close();
		}
	}
	
	public void delete(RefCobranzaForm bean)
	{
		if(bean.getWrap().getRefer() == null)
			return;
		Session sx = HibernateSessionFactory.getSession();
		Transaction tx = sx.beginTransaction();
		try{
			pdao.delete(bean.getWrap().getRefer().getRefer().getMap(),sx);
			rpdao.delete((RefPersonales)bean.getWrap().getRefer().getRefer().getVo());
			for(int i=0;i<bean.getWrap().getRefer().getDoms().size();i++)
			{
				ddao.delete((Domicilios)bean.getWrap().getRefer().getDoms().get(i).getVo());
				pdao.delete(bean.getWrap().getRefer().getDoms().get(i).getMap(),sx);
			}
			for(int i=0;i<bean.getWrap().getRefer().getTels().size();i++)
			{
				tdao.delete((Telefonos)bean.getWrap().getRefer().getTels().get(i).getVo());
				pdao.delete(bean.getWrap().getRefer().getTels().get(i).getMap(),sx);
			}
			tx.commit();
			clean(bean);
		}catch(Exception e){
			tx.rollback();
			Logger.log(Logger.ERROR, RefCobranzaManejador.class.getName() + " error:delete " + e.getMessage());
		} finally {
			sx.close();
		}
	}
	
	private void fitBean(RefCobranzaForm bean)
	{
		VwClientesProspecto vcp = vcpdao.findById(Parser.mkLong(bean.getIdProsOper()));
		String pros[] = new String[7];//4 idPersona  5 idAccesorio
		pros[0] = bean.getIdProsOper();
		pros[6] = "S";
		if(bean.getWrap().getRefer().getRefer().getMap() == null)
		{	
			((RefPersonales)bean.getWrap().getRefer().getRefer().getVo()).setIdRefPersonales(rpdao.maxIdAccesorio());
			pros[1] = "22"; //REF COBRANZA
			pros[2] = "1";//titular
			pros[3] = vcp.getTp() + "";  
			pros[4] = vcp.getIdPersona() + "";
			pros[5] = ((RefPersonales)bean.getWrap().getRefer().getRefer().getVo()).getIdRefPersonales() + "";
			bean.getWrap().getRefer().getRefer().setMap(pdao.mkProsNull(pros));
		}
		pros[2] = "10";//REF COBRANZA
		pros[3] = "1";
		pros[4] = ((RefPersonales)bean.getWrap().getRefer().getRefer().getVo()).getIdRefPersonales() + ""; //pros[5];
		for(int i=0;i<bean.getWrap().getRefer().getDoms().size();i++)
		{
			if(bean.getWrap().getRefer().getDoms().get(i).getMap() == null)
			{
				((Domicilios)bean.getWrap().getRefer().getDoms().get(i).getVo()).setIdDomicilio(ddao.maxId());
				pros[1] = "1";//dom
				pros[5] = ((Domicilios)bean.getWrap().getRefer().getDoms().get(i).getVo()).getIdDomicilio() + "";
				bean.getWrap().getRefer().getDoms().get(i).setMap(pdao.mkProsNull(pros));
			}
		}
		for(int i=0;i<bean.getWrap().getRefer().getTels().size();i++)
		{
			if(bean.getWrap().getRefer().getTels().get(i).getMap() == null)
			{
				((Telefonos)bean.getWrap().getRefer().getTels().get(i).getVo()).setIdTelefono(tdao.maxId());
				pros[1] = "2";//tel
				pros[5] = ((Telefonos)bean.getWrap().getRefer().getTels().get(i).getVo()).getIdTelefono() + "";
				bean.getWrap().getRefer().getTels().get(i).setMap(pdao.mkProsNull(pros));
			}
		}
	}
	
	private void frmToDb(RefCobranzaForm bean)
	{
		bean.getWrap().setRefer(mkRefCobra(bean, Parser.mkLong(bean.getIdRefCobra())));
		((RefPersonales)bean.getWrap().getRefer().getRefer().getVo()).setCatParentescos(new CatParentescos(5L));
		if(Parser.isCad(bean.getTxtNombre()))
			((RefPersonales)bean.getWrap().getRefer().getRefer().getVo()).setNombre(bean.getTxtNombre());
		if(Parser.isCad(bean.getTxtPaterno()))
			((RefPersonales)bean.getWrap().getRefer().getRefer().getVo()).setPaterno(bean.getTxtPaterno());
		if(Parser.isCad(bean.getTxtMaterno()))
			((RefPersonales)bean.getWrap().getRefer().getRefer().getVo()).setMaterno(bean.getTxtMaterno());
		AccesorioBean tel = getTelRefCobra(bean.getWrap().getRefer().getTels());
		Long idTele = Parser.mkLong(bean.getCboTipoTel());
		if(idTele != null)
		{
			((Telefonos)tel.getVo()).setCatTipoTelefonos(cttdao.findById(idTele));
			((Telefonos)tel.getVo()).setLada(bean.getTxtLada());
			((Telefonos)tel.getVo()).setTelefono(bean.getTxtTelefono());
			((Telefonos)tel.getVo()).setExtension(bean.getTxtExt());
			bean.getWrap().getRefer().getTels().add(tel);
		}
		if(Parser.isCad(bean.getTxtCalle()) || Parser.isCad(bean.getCboColonia()) || Parser.isCad(bean.getTxtCP()))
		{
			AccesorioBean dom = getDomRefCobra(bean.getWrap().getRefer().getDoms());
			Long idCd = Parser.mkLong(bean.getCboCiudad());
			if(idCd != null)
			{
				((Domicilios)dom.getVo()).setCatCiudades(ccdao.findById(idCd));
			}
			Long idEdo = Parser.mkLong(bean.getCboEstado());
			if(idEdo != null)
			{
				((Domicilios)dom.getVo()).setCatEstados(cedao.findById(idEdo));
			}
			Long tpCalle = Parser.mkLong(bean.getCboCalle());
			if(tpCalle != null)
			{
				((Domicilios)dom.getVo()).setCatTiposCalle(ctcdao.findById(tpCalle));
			}
			((Domicilios)dom.getVo()).setCalle(bean.getTxtCalle());
			((Domicilios)dom.getVo()).setColonia(bean.getCboColonia());
			((Domicilios)dom.getVo()).setCp(bean.getTxtCP());
			((Domicilios)dom.getVo()).setNumeroExt(bean.getTxtNoExt());
			((Domicilios)dom.getVo()).setNumeroInt(bean.getTxtNoInt());
			bean.getWrap().getRefer().getDoms().add(dom);
		}
	}
	
	private AccesorioBean getDomRefCobra(List<AccesorioBean> doms)
	{
		if(doms.size() > 0)//for(int i=0;i<doms.size();i++)
		{
			return doms.remove(0);
		}
		AccesorioBean dom = new AccesorioBean();
		dom.setVo(new Domicilios());
		return dom;
	}
	
	private AccesorioBean getTelRefCobra(List<AccesorioBean> tels)
	{
		if(tels.size()>0)//for(int i=0;i<tels.size();i++)
		{
			return tels.remove(0);
		}
		AccesorioBean tel = new AccesorioBean();
		tel.setVo(new Telefonos());
		return tel;
	}
	
	private RefCobranzaBean findRC(RefCobranzaForm bean, Long idrc)
	{
		if(idrc == null)
			return null;
		
		for(RefCobranzaBean rc : bean.getWrap().getRefsCobra())
		{
			if(((RefPersonales)rc.getRefer().getVo()).getIdRefPersonales().equals(idrc))
			{
				return rc;
			}
		}
		return null;
	}
	
	public void save(RefCobranzaForm bean)
	{
		frmToDb(bean);
		fitBean(bean);
		storeDB(bean);
	}
}
