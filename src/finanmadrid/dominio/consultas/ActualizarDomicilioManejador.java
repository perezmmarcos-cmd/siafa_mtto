package finanmadrid.dominio.consultas;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.apertura.solicitud.Identificable;
import finanmadrid.beans.solicitud.AccTelefonable;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.beans.solicitud.ActualizaBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.amortizador.AmortizadorManejador;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.forms.cobranza.RefCobranzaForm;
import finanmadrid.forms.consulta.ActualizarDomicilioForm;
import finanmadrid.persistencia.DAO.CatCiudadesDAO;
import finanmadrid.persistencia.DAO.CatEstadosDAO;
import finanmadrid.persistencia.DAO.CatTipoTelefonosDAO;
import finanmadrid.persistencia.DAO.CatTiposCalleDAO;
import finanmadrid.persistencia.DAO.CpDAO;
import finanmadrid.persistencia.DAO.FisicasDAO;
import finanmadrid.persistencia.DAO.MoralesDAO;
import finanmadrid.persistencia.ext.dao.CpExtDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosFisicosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosMoralesExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO.AttProspecto;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTCatRegimenFiscal;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

@SuppressWarnings("unchecked")
public class ActualizarDomicilioManejador extends OperacionesManejador
{
	private transient final CatTiposCalleDAO ctcdao = new CatTiposCalleDAO();
	private transient final DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
	private transient final CpExtDAO cpdao = new CpExtDAO();
	private transient final ProspectosFisicosExtDAO pfdao = new ProspectosFisicosExtDAO();
	private transient final ProspectosMoralesExtDAO pmdao = new ProspectosMoralesExtDAO();
	private transient final TelefonosExtDAO tdao = new TelefonosExtDAO();
	private transient final ProspectoExtDAO pdao = new ProspectoExtDAO();
	
	AmortizadorManejador amortizadorManejador;
	
	public void mkBean(ActualizarDomicilioForm bean)
	{
		if(bean.getIdProsOper() == null)
			return;
		OperacionBean opera = new OperacionBean();
		/* 
		 * @author gerflore
		 * @since 06/12/2012
		 * Mostrar si es exento o no el cliente
		 */
		//Mostrar si es exento
		VwProsVehiculoCotizacion   cot = pvcDAO.findByPOper(bean.getIdProsOper());
		if(cot.getCotizaciones().getCatIva().getCveIva()==5L){
			bean.setExento("1"); //EXENTO
			bean.setIva(cot.getCotizaciones().getCatIva().getCveIva().toString());
		}else{
			bean.setExento("2"); // NO EXENTO
			bean.setIva(cot.getCotizaciones().getCatIva().getCveIva().toString());
		}
	
		
		mkOpera(opera, bean.getIdProsOper());
		/*
		 * @author gerflore
		 * @since 06/12/2012
		 * Mostrar si el contrato es de SOFOM o no
		 */
		Calendar cal = Calendar.getInstance();
		cal.set(2013, Calendar.APRIL, 1, 0, 0, 0);
		if(cot.getCotizaciones().getFechaInicio().after(cal.getTime())){
		// FinanMadrid SOFOM
			bean.setSofom("S");
		}else{
		// FinanMadrid 
		   bean.setSofom("N");
		}
		
		Identificable iden = null;
		if(opera.getSol().getSolFisBean() != null)
		{
			iden = (Identificable)opera.getSol().getSolFisBean().getTitularBean();
		}else{
			iden = (Identificable)opera.getSol().getSolMorBean().getTitular();
		}
		if(iden != null)
		{
			DomiciliosExt sdom = iden.getDomStatus(AperturaConstantes.ACTIVO);
			if(sdom != null)
			{
				bean.setIdDomicilio(sdom.getDom().getIdDomicilio() + "");
				bean.setTxtInt_mod(sdom.getDom().getNumeroInt());
				bean.setTxtExt_mod(sdom.getDom().getNumeroExt());
				bean.setTxtCp_mod(sdom.getDom().getCp());			
				bean.setCboColonia(sdom.getDom().getColonia());
				bean.setCboEdo(sdom.getDom().getCatEstados().getCveEstado() + "");
				bean.setCboColonia(sdom.getDom().getCatCiudades().getCveCiudad() + "");
			}
			
			int i=0;
			for(TelefonosExt tel : iden.getCatTele())
			{
				if(i==0)
				{
					bean.setIdTelefono1(tel.getTel().getIdTelefono() + "");
					bean.setTxtLada1(tel.getTel().getLada());
					bean.setTxtTel1_mod(tel.getTel().getTelefono());					
					bean.setCboTipoTel1(tel.getTel().getCatTipoTelefonos().getCveTipoTelefono() + "");
				}else if(i==1){
					bean.setIdTelefono2(tel.getTel().getIdTelefono() + "");
					bean.setTxtLada2(tel.getTel().getLada());
					bean.setTxtTel2_mod(tel.getTel().getTelefono());
					bean.setCboTipoTel2(tel.getTel().getCatTipoTelefonos().getCveTipoTelefono() + "");
				}else{
					bean.setIdTelefono3(tel.getTel().getIdTelefono() + "");
					bean.setTxtLada3(tel.getTel().getLada());
					bean.setTxtTel3_mod(tel.getTel().getTelefono());
					bean.setCboTipoTel3(tel.getTel().getCatTipoTelefonos().getCveTipoTelefono() + "");
				}
				i++;
			}
		}
//		TelefonosExtDAO telefonosExtDAO  = new TelefonosExtDAO();
//		
//		if(!telefonosExtDAO.obtenerTelefonoOficina(bean.getIdProsOper()).isEmpty()){
//			for (Telefonos element : telefonosExtDAO.obtenerTelefonoOficina(bean.getIdProsOper())) {
//				bean.setIdTelefono3(element.getIdTelefono()==null?"":element.getIdTelefono() + "");
//				bean.setTxtLada3(element.getLada()==null?"":element.getLada());
//				bean.setTxtTel3_mod(element.getTelefono()==null?"":element.getTelefono());
//				bean.setCboTipoTel3(element.getCatTipoTelefonos().getCveTipoTelefono()==null?"":element.getCatTipoTelefonos().getCveTipoTelefono()+"");
//			}
//		}
		
		bean.setTp(opera.getTPerson() == "S" ? 1L : 2L);
		switch(SiafaConstantes.TipoPersona.getTipoPersonaById(bean.getTp()))
		{
			case FISICA:
				bean.setIdProspecto(opera.getSol().getSolFisBean().getTitularBean().getPFis().getPFis().getIdProsFisico());
				break;
			case MORAL:
				bean.setIdProspecto(opera.getSol().getSolMorBean().getTitular().getProsMoral().getProsMoral().getIdProsMoral());
				break;
		}
		bean.setMail(opera.getMail());
	}
	
	public void mkBeanDom(Object vo)
	{	
		ActualizarDomicilioForm bean = (ActualizarDomicilioForm)vo;
		Domicilios dom = domiciliosExtDAO.findById(Parser.mkLong(bean.getIdDomicilio()));
		if(dom == null)
			return;
		if(dom.getCatTiposCalle()!= null && dom.getCatTiposCalle().getCveTipoCalle()!= null)
			bean.setCboCalle(dom.getCatTiposCalle().getCveTipoCalle().toString());
		bean.setTxtDir_mod(dom.getCalle());
		Long idCol = null;
		if(dom.getColonia() != null)
		{
			idCol = Parser.mkLong(dom.getColonia());
			if(idCol == null)
			{
				List<Cp>cps = cpdao.findLAsenta(dom.getColonia().trim());
				for(Cp cp : cps)
				{
					idCol = cp.getIdCp();
				}
			}
		}
		if(idCol != null)
			bean.setCboColonia(idCol.toString());
	}
		
	public void validaGuarda(Object obj)
	{
		ActualizarDomicilioForm forma = (ActualizarDomicilioForm)obj;
		try{
			guardar(forma);
		}catch(Exception e){
			catalogaSiafaErrorParam(e, "msgErr.noAllData");
		}
		
		//recarga de fragmento de IVA Exento
		
		//Mostrar si es exento
		VwProsVehiculoCotizacion   cot = pvcDAO.findByPOper(forma.getIdProsOper());
		if(cot.getCotizaciones().getCatIva().getCveIva()==5L){
			forma.setExento("1"); //EXENTO
			forma.setIva(cot.getCotizaciones().getCatIva().getCveIva().toString());
		}else{
			forma.setExento("2"); // NO EXENTO
			forma.setIva(cot.getCotizaciones().getCatIva().getCveIva().toString());
		}
		
		Calendar cal = Calendar.getInstance();
		cal.set(2013, Calendar.APRIL, 1, 0, 0, 0);
		if(cot.getCotizaciones().getFechaInicio().after(cal.getTime())){
		// FinanMadrid SOFOM
			forma.setSofom("S");
		}else{
		// FinanMadrid 
			forma.setSofom("N");
		}
		//***************************************************************************************
		cargaCombos(obj);
	}
	
	
////////////Anexo guardar de vieja arquitectura descartada previemente
	public void guardar(Object obj)
	{
		ActualizarDomicilioForm forma = (ActualizarDomicilioForm)obj;
		/*List<Long> keys = new ArrayList<Long>();
		addKey(Parser.mkLong(forma.getIdTelefono1()), keys);
		addKey(Parser.mkLong(forma.getIdTelefono2()), keys);*/
		ActualizaBean bean = containDB(forma.getIdProsOper() /*Parser.mkLong(forma.getIdDomicilio()), forma.getTp(),forma.getIdProspecto()/*, keys*/);
		fillDB(bean, forma);
		fillKeys(bean.getTeles(), forma.getIdProsOper(), bean.getTipoPersona(), bean.getIdPersona());
		Session session = org.fmm.dao.HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		tx.begin();
		try {
			if(bean.getDom()!= null)
				bean.getDom().setUltimaModificacionDomicilio(new Date());
				domiciliosExtDAO.attachDirty(bean.getDom());
			for(AccTelefonable tele : /*Telefonos tele : */bean.getTeles()/*.values()*/)
			{
				if(tele.isPersiste())
				{
					if(tele.getTelefono().getIdTelefono() == null)
					{
						tele.getTelefono().setIdTelefono(tdao.maxId());
						tele.getMap().getId().setIdAccesorio(tele.getTelefono().getIdTelefono());
					}
					pdao.attachDirty(tele.getMap());
					tdao.attachDirty(tele.getTelefono());
				}else{
					pdao.delete(tele.getMap(),session);
					tdao.delete(tele.getTelefono());
				}
			}
			if(bean.getPfisico() != null)
			{
				pfdao.attachDirty(bean.getPfisico());
			}else if(bean.getpMorales() != null){
				pmdao.attachDirty(bean.getpMorales());
			}
			tx.commit();
			catalogaSiafaMsgParam("msg.save");
		}catch (Exception e) {
			tx.rollback();
			catalogaSiafaErrorParam(e,"msg.errSaveData");
		} finally {
			session.close();
		}
	}
	
	
	
	
	
	
	private ActualizaBean containDB(Long idProsOper/*idDomicilio, Long tp, Long idProspecto /*, List<Long>idTeles*/)
	{
		OperacionBean opera = new OperacionBean();
		mkOpera(opera, idProsOper);
		ActualizaBean bean = new ActualizaBean();
		bean.setTipoPersona(opera.getSol().getTipoPersona());
		bean.setDom(opera.getDomExt().getDom()/*domiciliosExtDAO.findById(idDomicilio)*/);
		switch(bean.getTipoPersona()/*SiafaConstantes.TipoPersona.getTipoPersonaById(tp)*/)
		{
			case FISICA:
				bean.setPfisico(opera.getSol().getSolFisBean().getTitularBean().getPFis().getPFis()/*pfdao.findById(idProspecto)*/);
				bean.setTeles(opera.getSol().getSolFisBean().getTitularBean().getAccTeles());
				bean.setIdPersona(opera.getSol().getSolFisBean().getTitularBean().getFis().getFis().getIdPersona());
				break;
			case MORAL:
				bean.setpMorales(opera.getSol().getSolMorBean().getTitular().getProsMoral().getProsMoral()/*pmdao.findById(idProspecto)*/);
				bean.setTeles(opera.getSol().getSolMorBean().getTitular().getAccTeles());
				bean.setIdPersona(opera.getSol().getSolMorBean().getTitular().getMoral().getMoral().getIdPersona());
				break;
		}
		for(AccTelefonable tele : bean.getTeles())
		{
			tele.setPersiste(false);
		}
		/*
		bean.setTeles(new HashMap<Long, Telefonos>());
		for(Long idTele : idTeles)
		{
			bean.getTeles().put(idTele, tdao.findById(idTele));
		}
		*/
		return bean;
	}
	
	private void fillKTele(Long id, List<AccTelefonable> /*HashMap<Long, Telefonos>*/ teles, String lada, String numero, Long tp)
	{
		if(!Parser.isCad(numero))
		{
			return;
		}
		AccTelefonable tele = null;
		if(id != null)
		{
			for(AccTelefonable tl: teles)
			{
				if(tl.getTelefono().getIdTelefono().intValue() == id.intValue())
				{
					tele = tl;
				}
			}			
		}
		if(tele == null)
		{
			tele = new AccesorioBean();
			teles.add(tele);
		}
		tele.setPersiste(true);
		if(tele.getTelefono() == null)
		{
			tele.setTelefono(new Telefonos());
		}
		tele.getTelefono().setLada(lada);
		tele.getTelefono().setTelefono(numero);				
		if(tp == null)
			return;
		CatTipoTelefonos catTipoTelefonos = new CatTipoTelefonos();
		catTipoTelefonos.setCveTipoTelefono(tp);
		tele.getTelefono().setCatTipoTelefonos(catTipoTelefonos);
	}
	
	private void fillDB(ActualizaBean bean, ActualizarDomicilioForm forma)
	{
		if(bean.getDom() != null)
		{
			CatTiposCalle catTiposCalle = ctcdao.findById(Parser.mkLong(forma.getCboCalle()));
			bean.getDom().setCatTiposCalle(catTiposCalle);
			bean.getDom().setCalle(forma.getTxtDir_mod());
			bean.getDom().setNumeroExt(forma.getTxtExt_mod());
			bean.getDom().setNumeroInt(forma.getTxtInt_mod());
			bean.getDom().setCp(forma.getTxtCp_mod());
			
			Cp cp = null;
			Long idCol = Parser.mkLong(forma.getCboColonia());
			if(idCol != null)
				cp = cpdao.findById(idCol);
			if(cp != null)
			{
				bean.getDom().setColonia(cp.getIdCp() + "");
				bean.getDom().setCatEstados(cp.getCatEstados());
				bean.getDom().setCatCiudades(cp.getCatCiudades());
			}
		}
		
		fillKTele(Parser.mkLong(forma.getIdTelefono1()), bean.getTeles(), forma.getTxtLada1(),forma.getTxtTel1_mod(),Parser.mkLong(forma.getCboTipoTel1()));
		fillKTele(Parser.mkLong(forma.getIdTelefono2()), bean.getTeles(), forma.getTxtLada2(),forma.getTxtTel2_mod(),Parser.mkLong(forma.getCboTipoTel2()));
		fillKTele(Parser.mkLong(forma.getIdTelefono3()), bean.getTeles(), forma.getTxtLada3(),forma.getTxtTel3_mod(),Parser.mkLong(forma.getCboTipoTel3()));
		
		if(bean.getPfisico() != null)
		{
			bean.getPfisico().setCorreo(forma.getMail());
		}else if(bean.getpMorales() != null){
			bean.getpMorales().setCorreo(forma.getMail());
		}			
	}
	/*
	private void addKey(Long id, List<Long> keys)
	{
		if(id == null)
			return;
		keys.add(id);
	}*/
	private void fillKeys(List<AccTelefonable> teles, Long idProsOper, TipoPersona tp, Long idPersona)
	{
		String pros[] = new String[7];
		pros[AttProspecto.ID_PROS_OPER.getAtt()] = idProsOper + "";
		pros[AttProspecto.TIPO_ACCESORIO.getAtt()] = TipoAccesorio.TELEFONO.getId();
		pros[AttProspecto.ID_ROL.getAtt()] = Rol.TITULAR.getId();
		pros[AttProspecto.TIPO_PERSONA.getAtt()] = tp.getId() + "";
		pros[AttProspecto.ID_PERSONA.getAtt()] = idPersona + "";
		//pros[AttProspecto.ID_ACCESORIO.getAtt()] = ;
		pros[AttProspecto.STATUS.getAtt()] = AperturaConstantes.ACTIVO;
		Prospecto map = pdao.mkProsNull(pros);
		for(AccTelefonable tele : teles)
		{
			if(tele.getMap() == null && tele.isPersiste())
			{
				tele.setMap(map);
			}
		}
	}
	
	//Variable para el consecutivo
	Long idBit = null;
	
	public void cargaCombos(Object obj) {
		ActualizarDomicilioForm forma = (ActualizarDomicilioForm)obj;
		forma.setListCalle(lstCalle());
		forma.setListTipo(lstTipo());
		if(SiafaConstantes.UNO_LONG.equals(forma.getTp())){
			forma.setListaRegimenFiscal(mkRegimenFiscalFisica());
		}else if(SiafaConstantes.DOS_LONG.equals(forma.getTp())){
			forma.setListaRegimenFiscal(mkRegimenFiscalMoral());
		}
	}
		
	public List<NombreValor> mkRegimenFiscalMoral() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		MoralesDAO catCallesDAO = new MoralesDAO();
		List<FmatfTCatRegimenFiscal> listaMorales = catCallesDAO.findAllRegimenFiscalMoral();
		for (int i = 0; listaMorales != null && i < listaMorales.size(); i++) {
			if(listaMorales.get(i).getClasificaMoral() != null){
				FmatfTCatRegimenFiscal catCalle = (FmatfTCatRegimenFiscal) listaMorales.get(i);
				listaRet.add(new NombreValor(catCalle.getDescripcion(), catCalle.getIdRegimenFiscal().toString()));
		    }
			
		}
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}
	
	public List<NombreValor> mkRegimenFiscalFisica() {
		List<NombreValor> listaRet = new ArrayList<NombreValor>();

		FisicasDAO catCallesDAO = new FisicasDAO();
		List<FmatfTCatRegimenFiscal> listaFisicas = catCallesDAO.findAllRegimenFiscalFisica();
		for (int i = 0; listaFisicas != null && i < listaFisicas.size(); i++) {
			if(listaFisicas.get(i).getClasificaFisico() != null){
				FmatfTCatRegimenFiscal catCalle = (FmatfTCatRegimenFiscal) listaFisicas.get(i);
				listaRet.add(new NombreValor(catCalle.getDescripcion(), catCalle.getIdRegimenFiscal().toString()));
			}
		}
		
		
		Parser.orderLNV(listaRet, true);
		return listaRet;
	}
	
	
	public void cargaCombosRefCobranza(Object obj) {
		RefCobranzaForm forma = (RefCobranzaForm)obj;
		forma.setListCalle(lstCalle());
		forma.setListTipo(lstTipo());
	}
	
	public List<NombreValor> lstCalle()
	{
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<CatTiposCalle> listaCalles =  ctcdao.findAll();
		listaRet.add(new NombreValor("Seleccione Calle",""));
		for(CatTiposCalle catCalle : listaCalles)//int i = 0; listaCalles != null && i < listaCalles.size(); i++)
		{
			//CatTiposCalle catCalle = (CatTiposCalle) listaCalles.get(i);
			listaRet.add(new NombreValor(catCalle.getDescripcion(), catCalle.getCveTipoCalle().toString())); 
		}		  
		return listaRet;
	}
	
	public List<NombreValor> lstTipo()
	{
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		CatTipoTelefonosDAO catTipoTelefonosDAO = new CatTipoTelefonosDAO();
		List<CatTipoTelefonos> listaTelefonos = catTipoTelefonosDAO.findAll();
		for(int i = 0; listaTelefonos != null && i < listaTelefonos.size(); i++)
		{
			CatTipoTelefonos catTipoTelefonos = (CatTipoTelefonos) listaTelefonos.get(i);
			listaRet.add(new NombreValor(catTipoTelefonos.getDescripcion(), catTipoTelefonos.getCveTipoTelefono().toString())); 
		}		  
		return listaRet;
	}
	
	public List<NombreValor>[] mkListCp(String cp) {
		List<NombreValor> arrList[] = new List[3];
		arrList[0] = mkCdPuente(cp);
		arrList[1] = mkColPuente(cp);
		arrList[2] = mkEdoPuente(cp);
		return arrList;
	}

//	private List<NombreValor> mkCd(String cp) 
//	{
//		List<NombreValor> listaRet = new ArrayList<NombreValor>();
//		List<Cp> listCp = (new CpDAO()).findByCp(cp);
//		if (listCp == null)
//			return listaRet;
//		for (Cp cpBean : listCp)//int i = 0; i < listCp.size(); i++) 
//		{
//			//Cp cpBean = (Cp) listCp.get(i);
//			CatCiudades cd = (new CatCiudadesDAO()).findById(cpBean.getCatCiudades().getCveCiudad());
//			listaRet.add(new NombreValor(cd.getDescripcion(), cd.getCveCiudad().toString()));
//			return listaRet;
//		}
//		return listaRet;
//	}

	
	private List<NombreValor> mkCdPuente(String cp) 
	{
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCpPuente(cp);
		if (listCp == null)
			return listaRet;
		for (Cp cpBean : listCp)//int i = 0; i < listCp.size(); i++) 
		{
			//Cp cpBean = (Cp) listCp.get(i);
			CatCiudades cd = (new CatCiudadesDAO()).findById(cpBean.getCatCiudades().getCveCiudad());
			listaRet.add(new NombreValor(cd.getDescripcion(), cd.getCveCiudad().toString()));
			return listaRet;
		}
		return listaRet;
	}
	
//	private List<NombreValor> mkCol(String cp) 
//	{
//		List<NombreValor> listaRet = new ArrayList<NombreValor>();
//		List<Cp> listCp = (new CpDAO()).findByCp(cp);
//		if (listCp == null || listCp.size() == 0)
//			return listaRet;
//		listaRet.add(new NombreValor("Seleccione Colonia", ""));
//		for (int i = 0; i < listCp.size(); i++) {
//			Cp cpBean = (Cp) listCp.get(i);
//			listaRet.add(new NombreValor(cpBean.getAsenta(), cpBean.getIdCp().toString()));
//		}
//		return listaRet;
//	}

	
	private List<NombreValor> mkColPuente(String cp) 
	{
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCpPuente(cp);
		if (listCp == null || listCp.size() == 0)
			return listaRet;
		listaRet.add(new NombreValor("Seleccione Colonia", ""));
		for (int i = 0; i < listCp.size(); i++) {
			Cp cpBean = (Cp) listCp.get(i);
			listaRet.add(new NombreValor(cpBean.getAsenta(), cpBean.getIdCp().toString()));
		}
		return listaRet;
	}
	
//	private List<NombreValor> mkEdo(String cp) 
//	{
//		List<NombreValor> listaRet = new ArrayList<NombreValor>();
//		List<Cp> listCp = (new CpDAO()).findByCp(cp);
//		if (listCp == null)
//			return listaRet;
//		for (Cp cpBean : listCp)//int i = 0; i < listCp.size(); i++) 
//		{
//			//Cp cpBean = (Cp) listCp.get(i);
//			CatEstados edo = (new CatEstadosDAO()).findById(cpBean.getCatEstados().getCveEstado());
//			listaRet.add(new NombreValor(edo.getDescripcion(), edo.getCveEstado().toString()));
//			return listaRet;
//		}
//		return listaRet;
//	}
	
	private List<NombreValor> mkEdoPuente(String cp) 
	{
		List<NombreValor> listaRet = new ArrayList<NombreValor>();
		List<Cp> listCp = (new CpDAO()).findByCp(cp);
		if (listCp == null)
			return listaRet;
		for (Cp cpBean : listCp)//int i = 0; i < listCp.size(); i++) 
		{
			//Cp cpBean = (Cp) listCp.get(i);
			CatEstados edo = (new CatEstadosDAO()).findByIdPuente(cpBean.getCatEstados().getCveEstado());
			listaRet.add(new NombreValor(edo.getDescripcion(), edo.getCveEstado().toString()));
			return listaRet;
		}
		return listaRet;
	}
	
	public AmortizadorManejador getAmortizadorManejador() {
		return amortizadorManejador;
	}

	public void setAmortizadorManejador(AmortizadorManejador amortizadorManejador) {
		this.amortizadorManejador = amortizadorManejador;
	}
	
//private void guardarBitacoraIvaInicial(Cotizaciones cotizaciones,Long idoper,Transaction tx,CatUsuarios catUsuarios){
//		
////		Session session = finanmadrid.bo.DAO.session.HibernateSessionFactory.getSession();
//		//Transaction tx = session.beginTransaction();
//		//tx.begin();
//		try{
//			
//			Long idBit = null;
//			Calendar cal = null;
//			cal = Calendar.getInstance();
//			cal.add(Calendar.DAY_OF_MONTH, -1);   
//			//Obtener el ultimo dia del mes
//			Calendar calUltDiaMes = Calendar.getInstance();  
//			calUltDiaMes.set(Calendar.DAY_OF_MONTH, calUltDiaMes.getActualMaximum(Calendar.DAY_OF_MONTH));
//			calUltDiaMes.set(calUltDiaMes.get(Calendar.YEAR), calUltDiaMes.get(Calendar.MONTH), calUltDiaMes.get(Calendar.DATE), 00, 00, 00);  
//			
//			FmatftBitacoraIva bitIvaNuevo = new FmatftBitacoraIva();
//			//cal.add(Calendar.DAY_OF_MONTH, 1);
//			bitIvaNuevo.setCatIva(cotizaciones.getCatIva());
//			bitIvaNuevo.setCatUsuarios(catUsuarios);
//			
//			//Obtener el primer dia del mes sig
//			calUltDiaMes.add(Calendar.DAY_OF_MONTH, 1);
//			bitIvaNuevo.setFechaInicio(calUltDiaMes.getTime());
//			
//			//Fecha fin de nuevo registro
//			cal.set(2050, Calendar.DECEMBER, 31, 0, 0, 0);
//			bitIvaNuevo.setFechaFin(cal.getTime());
//			//otros valores para el nuevo registro
//			
//			Operaciones ope = (Operaciones)findUniqueByProperty("idOper", idoper, Operaciones.class);
//			
//			bitIvaNuevo.setMensualidad(ope.getMensualidad());
//			bitIvaNuevo.setPlazo(cotizaciones.getPlazo());
//
//			
//			idBit = bitIvaDAO.getMaxId(FmatftBitacoraIva.class, "idBitacora");			
//			bitIvaNuevo.setIdBitacora(idBit);
//			
//			bitIvaNuevo.setOperaciones(ope);
//			bitIvaDAO.save(bitIvaNuevo);
//			
//		
//			
//			//tx.commit();
//			catalogaSiafaMsgParam("msg.save");
//		}catch (Exception e) {
//			//tx.rollback();
//			e.printStackTrace();
//			catalogaSiafaErrorParam(e,"msg.errSaveData");
//		} 
//		
//	}
}