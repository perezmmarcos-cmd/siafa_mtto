package finanmadrid.dominio.apertura.solicitud;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.apertura.pmorales.accionistas.MenuAccionistaWrapper;
import finanmadrid.beans.apertura.solicitud.AvalBean;
import finanmadrid.beans.apertura.solicitud.Localizable;
import finanmadrid.beans.apertura.solicitud.OperaBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.apertura.solicitud.fisica.BeneficiarioBean;
import finanmadrid.beans.apertura.solicitud.fisica.EmpleoBean;
import finanmadrid.beans.apertura.solicitud.fisica.PersonaBean;
import finanmadrid.beans.apertura.solicitud.fisica.RefPersonalBean;
import finanmadrid.beans.apertura.solicitud.fisica.SolicitudFisicaBean;
import finanmadrid.beans.apertura.solicitud.moral.MoralBean;
import finanmadrid.beans.apertura.solicitud.moral.RefComercialBean;
import finanmadrid.beans.apertura.solicitud.moral.SolicitudMoralBean;
import finanmadrid.beans.solicitud.AccTelefonable;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.consultas.MenuAccionistasManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.CatalogosDAO;
import finanmadrid.persistencia.DAO.RefPersonalesDAO;
import finanmadrid.persistencia.ext.dao.BeneficiariosExtDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.EmpleosExtDAO;
import finanmadrid.persistencia.ext.dao.FisicasExtDAO;
import finanmadrid.persistencia.ext.dao.FmatfTRefPolizasExtDAO;
import finanmadrid.persistencia.ext.dao.InfEconomicaFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.InfEconomicaMoralExtDAO;
import finanmadrid.persistencia.ext.dao.InfJuridicaExtDAO;
import finanmadrid.persistencia.ext.dao.MoralesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosFisicosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosMoralesExtDAO;
import finanmadrid.persistencia.ext.dao.RefBancariasExtDAO;
import finanmadrid.persistencia.ext.dao.RefComercialesExtDAO;
import finanmadrid.persistencia.ext.dao.RefPersonalesExtDAO;
import finanmadrid.persistencia.ext.dao.RelPagoProveedorExtDAO;
import finanmadrid.persistencia.ext.dao.ResidenciaMovtosCotizacionExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.ext.dao.VariantesConfianzaExtDAO;
import finanmadrid.persistencia.ext.dao.VariantesExtraExtDAO;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsDeposDomExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.ext.pojo.BeneficiariosExt;
import finanmadrid.persistencia.ext.pojo.CotizacionesExt;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.EmpleosExt;
import finanmadrid.persistencia.ext.pojo.FisicasExt;
import finanmadrid.persistencia.ext.pojo.InfEconomicaFisicaExt;
import finanmadrid.persistencia.ext.pojo.InfEconomicaMoralExt;
import finanmadrid.persistencia.ext.pojo.InfJuridicaExt;
import finanmadrid.persistencia.ext.pojo.MoralesExt;
import finanmadrid.persistencia.ext.pojo.ProspectoOperacionesExt;
import finanmadrid.persistencia.ext.pojo.ProspectosFisicosExt;
import finanmadrid.persistencia.ext.pojo.ProspectosMoralesExt;
import finanmadrid.persistencia.ext.pojo.RefBancariasExt;
import finanmadrid.persistencia.ext.pojo.RefComercialesExt;
import finanmadrid.persistencia.ext.pojo.RefPersonalesExt;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;
import finanmadrid.persistencia.ext.pojo.VariantesConfianzaExt;
import finanmadrid.persistencia.ext.pojo.VariantesExtraExt;
import finanmadrid.persistencia.ext.pojo.VehiculosExt;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatfTCatOrigenRecursos;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelPagoProveedorId;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacionId;
import finanmadrid.persistencia.pojo.VariantesConfianza;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsDeposDom;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

/**
 * 
 * @author AMARROQUIN
 * @deprecated Usar SolicitudesManejador
 */
public class SolicitudManejador extends Manejador 
{
	private static Log log =  LogFactory.getLog(SolicitudManejador.class);
	
	private transient VwProsVehiculoCotizacionExtDAO vpvcDAO = new VwProsVehiculoCotizacionExtDAO();
	private transient ProspectoOperacionesExtDAO prosOperDAO = new ProspectoOperacionesExtDAO();
	private transient FisicasExtDAO fisDAO = new FisicasExtDAO();
	private transient MoralesExtDAO morDAO = new MoralesExtDAO();
	private transient RefPersonalesDAO daoRef = new RefPersonalesDAO();
	private transient ProspectosFisicosExtDAO prosFisDAO = new ProspectosFisicosExtDAO();
	private transient ProspectosMoralesExtDAO prosMoraDAO = new ProspectosMoralesExtDAO();
	private transient ProspectoExtDAO prosDAO = new ProspectoExtDAO();
	private transient TelefonosExtDAO teleDAO = new TelefonosExtDAO();
	private transient DomiciliosExtDAO domDAO = new DomiciliosExtDAO();
	private transient InfEconomicaFisicaExtDAO iEconDAO = new InfEconomicaFisicaExtDAO();
	private transient EmpleosExtDAO empDAO = new EmpleosExtDAO();
	private transient RefBancariasExtDAO refBanDAO = new RefBancariasExtDAO();
	private transient RefPersonalesExtDAO referenciasPersonalesDAO = new RefPersonalesExtDAO();
	private transient BeneficiariosExtDAO beneDAO = new BeneficiariosExtDAO();
	private transient RefComercialesExtDAO refComerDAO = new RefComercialesExtDAO();
	private transient InfEconomicaMoralExtDAO infEconDAO = new InfEconomicaMoralExtDAO();
	private transient InfJuridicaExtDAO infJurDAO = new InfJuridicaExtDAO();
	private transient ResidenciaMovtosCotizacionExtDAO rsMovtoCotDAO = new ResidenciaMovtosCotizacionExtDAO();
	private transient VariantesExtraExtDAO varExtraDAO = new VariantesExtraExtDAO();
	private transient VariantesConfianzaExtDAO varConfiaDAO = new VariantesConfianzaExtDAO();
	private transient RelPagoProveedorExtDAO rppDAO = new RelPagoProveedorExtDAO();
	private transient FmatfTRefPolizasExtDAO rpdao = new FmatfTRefPolizasExtDAO();
	private transient VwProsDeposDomExtDAO vpddDAO = new VwProsDeposDomExtDAO();
	private transient VwClientesProspectoExtDAO vcpdao = new VwClientesProspectoExtDAO();
	private transient CatalogosDAO cat = new CatalogosDAO();
	
	
	private MenuAccionistasManejador accionistasManejador = new MenuAccionistasManejador();
	
	public void mkSolOpera(ValueObject object) 
	{
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		if (bean.getIdProsOper() == null)
			return;
		// get person by rol on opera
		bean.setOperBean(new OperaBean());
		bean.getOperBean().setProsOper(new ProspectoOperacionesExt(prosOperDAO.findById(bean.getIdProsOper())));
		if (bean.getOperBean().getProsOper().getProsOper() == null)
			return;
		chooseTp(object);
		bean.setDeposBean(makeDepos(bean));// deposBean
		bean.setAvales(new ArrayList<AvalBean>());
		mkNiveles(bean);
		mkTpAval(makePersonas("2", bean),1,bean); //Fisicos
		mkTpAval(makeMorales("2",bean),2,bean); //Morales
		if (TipoPersona.MORAL.getId().toString().equals(bean.getTipoPersona())){
			mkAccionistas(bean);
		}
		mkOpera(bean);
		//bean.setCat(catManejador.mkCat(bean.getOperBean().getToFinan(), lstVwTabla, pagos));
	}
	
	public SolicitudOperacionBean generaInformacionAperturaPDF(ValueObject object) {
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		if (bean.getIdProsOper() == null)
			return null;
		bean.setOperBean(new OperaBean());
		bean.getOperBean().setProsOper(new ProspectoOperacionesExt(prosOperDAO.findById(bean.getIdProsOper())));
		if (bean.getOperBean().getProsOper().getProsOper() == null)
			return null;
		chooseTp(object);
		bean.setDeposBean(makeDepos(bean));
		bean.setAvales(new ArrayList<AvalBean>());
		mkNiveles(bean);
		mkTpAval(makePersonas("2", bean),1,bean); 
		mkTpAval(makeMorales("2",bean),2,bean); 
		if (TipoPersona.MORAL.getId().toString().equals(bean.getTipoPersona())){
			mkAccionistas(bean);
		}
		mkOpera(bean);
		return bean;
	}
	
	/**
	 * Obtiene y asigna accionistas de la persona moral titular de la solicitud
	 * @param bean
	 * @author amarroquin
	 */
	private void mkAccionistas(SolicitudOperacionBean bean){
		try {
			List<MenuAccionistaWrapper> accionistasList = accionistasManejador.consultarAccionistas(bean.getOperBean().getProsOper().getProsOper().getIdProsOper());
			accionistasList.addAll(accionistasManejador.consultarAccionistasMorales(bean.getOperBean().getProsOper().getProsOper().getIdProsOper()));
			
			bean.getSolMorBean().getTitular().setAccionistas(accionistasList);	
		} catch (Exception e) {
			log.error(e);
		}
	}
	
	private void mkNiveles(SolicitudOperacionBean bean)
	{
		if(bean.getNiveles()== null)
			return;
	}
	
	private void mkTpAval(List<?> catAva, int tp, ValueObject object)
	{
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		for (int i = 0; i < catAva.size(); i++) 
		{
			AvalBean aval = new AvalBean();
			aval.setTp(tp);
			if(tp == 1)
			{
				aval.setFis((PersonaBean) catAva.get(i));
			}else if(tp == 2){
				aval.setMora((MoralBean) catAva.get(i));
			}
			bean.getAvales().add(aval);
		}
	}
	
	private void chooseTp(ValueObject object) 
	{
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		VwClientesProspecto vcp = vcpdao.findById(bean.getIdProsOper());
		if(vcp == null)
			return;
		bean.setTipoPersona(SiafaConstantes.TipoPersona.getTipoPersonaById(vcp.getTp()));
		switch(bean.getTipoPersona())
		{
			case FISICA:
				mkTpFis(object);
				return;
			case MORAL:
				mkTpMor(object);
				return;
		}
	}

	private void mkTpFis(ValueObject object) {
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		bean.setSolMorBean(null);
		bean.setSolFisBean(new SolicitudFisicaBean());
		bean.getSolFisBean().setTitularBean(makePersona(AperturaConstantes.Rol.TITULAR.getId(), bean));
		bean.getSolFisBean().setConyuBean(makePersona(AperturaConstantes.Rol.CONYUGE.getId(), bean));
		bean.getSolFisBean().setRefPers(makeRefPer(bean));
		bean.getSolFisBean().setBenes(makeBenes(bean));

	}

	private void mkTpMor(ValueObject object) {
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		bean.setSolFisBean(null);
		bean.setSolMorBean(new SolicitudMoralBean());
		bean.getSolMorBean().setTitular(mkMoral(AperturaConstantes.Rol.TITULAR.getId(), object));
	}

	private MoralBean mkMoral(String rol, ValueObject object) 
	{
		MoralBean moral = new MoralBean();
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		String pros[] = new String[7];
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 status
		pros[0] = bean.getIdProsOper() + "";
		pros[1] = null;
		pros[2] = rol;
		pros[3] = null;
		pros[4] = null;
		pros[5] = null;
		pros[6] = SiafaConstantes.ACTIVO;

		List<Prospecto> catAcc = prosDAO.findAccRol(prosDAO.mkProsNull(pros));
		if (catAcc.size() == 0)
			return null;
		for (Prospecto acc : catAcc) {
			accesoriza(acc, null, moral, bean.getSolMorBean().getRefComer(), bean.getIdProsOper());
		}
		return moral;

	}

	private MoralBean mkMoral(Prospecto accPF) 
	{
		MoralBean moral = new MoralBean();
		String pros[] = new String[7];
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 status
		pros[0] = accPF.getId().getProspectoOperaciones().getIdProsOper() + "";
		pros[1] = null;
		pros[2] = accPF.getId().getCatRoles().getIdRol() + "";
		pros[3] = null;
		pros[4] = accPF.getId().getIdPersona() + "";
		pros[5] = null;
		pros[6] = SiafaConstantes.ACTIVO;

		List<Prospecto> catAcc = prosDAO.findByPoIrIpS(prosDAO.mkProsNull(pros));
		if (catAcc.size() == 0)
			return null;
		for (Prospecto acc : catAcc)//int i = 0; i < catAcc.size(); i++) 
		{
			accesoriza(acc, null, moral, null, accPF.getId().getProspectoOperaciones().getIdProsOper());
		}
		return moral;
	}

	private List<?> mkCatTipo(String idProsOper, String idRol, String tpAcc, String idPerson) 
	{
		String pros[] = new String[7];
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 estatus
		pros[0] = idProsOper;
		pros[1] = tpAcc;
		pros[2] = idRol;
		pros[3] = null;
		pros[4] = idPerson;
		pros[5] = null;
		pros[6] = SiafaConstantes.ACTIVO;

		List<Prospecto> catAcc = prosDAO.findByPropertyRol(prosDAO.mkProsNull(pros));
		if (catAcc.size() == 0)
			return null;
		Localizable local = new PersonaBean();
		for (Prospecto acc : catAcc)//int i = 0; i < catAcc.size(); i++) 
		{
			accesoriza(acc,(PersonaBean) local, null, null, null);
		}
		switch(AperturaConstantes.TipoAccesorio.getTpAcces(Parser.mkLong(tpAcc)))
		{
			case DOMICILIO:
				return local.getDoms();
			case TELEFONO:
				return local.getTels();
		}
		return new ArrayList<Object>();
	}

	private List<BeneficiarioBean> makeBenes(ValueObject object) 
	{
		List<BeneficiarioBean> benes = new ArrayList<BeneficiarioBean>();
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		String pros[] = new String[7];
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 estatus
		pros[0] = bean.getIdProsOper() + "";
		pros[1] = "19";
		pros[2] = null;
		pros[3] = null;
		pros[4] = null;
		pros[5] = null;
		pros[6] = "S";

		List<Prospecto> catAcc = prosDAO.findByPropertyRITA_3(prosDAO.mkProsNull(pros));
		for (int i = 0; i < catAcc.size(); i++) {
			Prospecto acc = (Prospecto) catAcc.get(i);
			if (acc.getStatusActivo().equals("N"))
				continue;
			BeneficiarioBean bene = new BeneficiarioBean();
			bene.setBene(new BeneficiariosExt(beneDAO.findById(acc.getId().getIdAccesorio())));			
			List<Prospecto> accesorio = prosDAO.verificaAccesorio(bean.getIdProsOper(), 2L, bene.getBene().getBene().getIdBeneficiario());
			List<TelefonosExt> catTel = new ArrayList<TelefonosExt>();
			if (accesorio != null && accesorio.size() > 0) {
				catTel.add(new TelefonosExt(teleDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio())));
			}
			bene.setCatTel(catTel);
			benes.add(bene);
		}
		return benes;
	}

	private DomiciliosExt mkDomExt(Prospecto acc)
	{
		DomiciliosExt dom = new DomiciliosExt(domDAO.findNSId(acc.getId().getIdAccesorio()));
		dom.setStatus(acc.getStatusActivo());
		return dom;
	}
	
	private PersonaBean makeDepos(ValueObject object)
	{
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		PersonaBean person = new PersonaBean(); 
		if(bean.getIdProsOper() == null)
			return person;
		VwProsDeposDom vpdd = vpddDAO.findById(bean.getIdProsOper());
		if(vpdd == null)
			vpdd = new VwProsDeposDom();
		person.setFis(new FisicasExt(vpdd.getFisicas()));
		if(person.getCatDom() == null)
			person.setCatDom(new ArrayList<DomiciliosExt>());
		if(vpdd.getDomicilios() != null)
		{
			DomiciliosExt dom = new DomiciliosExt();
			dom.setDom(vpdd.getDomicilios());
			dom.setStatus(SiafaConstantes.ACTIVO);
			person.getCatDom().add(dom);
		}
			
		return person;
	}
	
	private void accesoriza(Prospecto acc, PersonaBean person, MoralBean moral, List<RefComercialBean> refsComer, Long idProsOper)
	{
		TipoAccesorio ta = AperturaConstantes.TipoAccesorio.getTpAcces(acc.getId().getCatAccesorios().getTipoAccesorio());
		switch(ta)
		{	
			case FISICAS:
				return;
			case COTIZACION:
				return;
			case VEHICULO:
				//if (rol.equals("1") && acc.getId().getCatAccesorios().getTipoAccesorio() == 14)// ;VEHICULOS;
				return;
			case CONYUGE:
				return;
			case BENEFICIARIO:
				return;
			case REFERENCIAS_COMERCIALES:
				if(refsComer == null || idProsOper == null)
					return;
				RefComercialBean refComer = new RefComercialBean();
				refComer.setRefComer(new RefComercialesExt(refComerDAO.findById(acc.getId().getIdAccesorio())));
				refComer.setDoms(mkCatTipo(idProsOper + "", "5", "1", acc.getId().getIdAccesorio() + ""));
				refComer.setTels(mkCatTipo(idProsOper + "", "5", "2", acc.getId().getIdAccesorio() + ""));
				refsComer.add(refComer);
				return;
		}
		if(person != null)
		{
			switch(ta)
			{	
				case EMPLEO:
					person.getCatEmp().add(mkEmpBean(acc));
					return;
				case PROSPECTO_FISICO:
					//if (acc.getStatusActivo().equals(AperturaConstantes.NO_ACTIVO))continue;
					person.setFis(new FisicasExt(fisDAO.findById(acc.getId().getIdPersona())));
					person.setPFis(new ProspectosFisicosExt(prosFisDAO.findById(acc.getId().getIdAccesorio())));
					return;
				case REFERENCIAS_BANCARIAS:
					person.setRefBancarias(new RefBancariasExt(refBanDAO.findById(acc.getId().getIdAccesorio())));
					return;
				case INFORMACION_ECONOMICA_FISICA:
					//if (acc.getStatusActivo().equals(AperturaConstantes.NO_ACTIVO))continue;
					person.setInfEcono(new InfEconomicaFisicaExt(iEconDAO.findById(acc.getId().getIdAccesorio())));
					
					FmatfTCatOrigenRecursos catalogo = new FmatfTCatOrigenRecursos();
					try {
						if(catalogo.getIdOrigenRecursos()!=null){
							catalogo  = (FmatfTCatOrigenRecursos)cat.findUniqueFromCatalog(FmatfTCatOrigenRecursos.class, person.getInfEcono().getInfEconFis().getIdOrigenRecursos());
						}
					
					} catch (FinanMadridException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
						
					if (catalogo.getDescripcion()!= null){
						person.getInfEcono().getInfEconFis().setDescripcionOrigenRecursos(catalogo.getDescripcion());
					}
					return;
				case REFERENCIA_PERSONAL:
					person.setRefPersonales(new RefPersonalesExt(referenciasPersonalesDAO.findById(acc.getId().getIdAccesorio())));
					return;
			}
		}
		if(moral != null)
		{
			switch(ta)
			{	
				case REFERENCIAS_BANCARIAS:
					if (moral.getRefBank() == null)
						moral.setRefBank(new ArrayList<RefBancariasExt>());
					moral.getRefBank().add(new RefBancariasExt(refBanDAO.findById(acc.getId().getIdAccesorio())));				
					return;
				case PROSPECTOS_MORALES:
					moral.setMoral(new MoralesExt(morDAO.findById(acc.getId().getIdPersona())));
					moral.setProsMoral(new ProspectosMoralesExt(prosMoraDAO.findById(acc.getId().getIdAccesorio())));
					return;
				case INFORMACION_ECONOMICA_MORAL:
					moral.setInfEcon(new InfEconomicaMoralExt(infEconDAO.findById(acc.getId().getIdAccesorio())));
					return;
				case INFORMACION_JURIDICA_MORAL:
					moral.setInfJuridica(new InfJuridicaExt(infJurDAO.findById(acc.getId().getIdAccesorio())));
					return;
			}
		}
		Localizable local = null;
		if(person != null)
		{
			local = (Localizable)person;
		}else{
			local = (Localizable)moral;
		}
		if(local != null)
		{
			switch(ta)
			{	
				case DOMICILIO:
					local.getDoms().add(mkDomExt(acc));
					return;
				case TELEFONO:
					AccTelefonable tele = new AccesorioBean();
					tele.setMap(acc);
					tele.setTelefono(teleDAO.findById(acc.getId().getIdAccesorio()));
					local.getAccTeles().add(tele);					
					local.getTels().add(new TelefonosExt(tele.getTelefono()));
					return;
			}
		}
	}
	
	private PersonaBean makePersona(String rol, ValueObject object) 
	{
		PersonaBean person = new PersonaBean();
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		String pros[] = Parser.inAStr(7);
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 estatus
		pros[0] = bean.getIdProsOper() + "";
		pros[2] = rol;
		pros[6] = SiafaConstantes.ACTIVO;

		List<Prospecto> catAcc = prosDAO.findBy(prosDAO.mkProsNull(pros));
		if (catAcc == null || catAcc.size() == 0)
			return null;
		for (Prospecto acc : catAcc) 
		{
			accesoriza(acc, person, null,null, bean.getIdProsOper());
		}
		return person;
	}

	private EmpleoBean mkEmpBean(Prospecto acc) {
		EmpleoBean emp = new EmpleoBean();
		emp.setEmp(new EmpleosExt(empDAO.findById(acc.getId().getIdAccesorio())));
		if(emp.getEmp().getEmp() == null)
			return emp;
		emp.setStatus(acc.getStatusActivo());
		String pros[] = Parser.inAStr(7);
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 estatus
		pros[0] = acc.getId().getProspectoOperaciones().getIdProsOper().toString();
		pros[2] = "6";
		pros[3] = "2";
		pros[4] = emp.getEmp().getEmp().getIdEmpleo().toString();
		pros[6] = acc.getStatusActivo();

		pros[1] = "1";
		List<Prospecto> catDom = prosDAO.findBy(prosDAO.mkProsNull(pros));
		for (int k = 0; catDom != null && k < catDom.size(); k++) {
			emp.getDoms().add(mkDomExt(catDom.get(k)));
		}
		pros[1] = "2";
		List<Prospecto> catTel = prosDAO.findBy(prosDAO.mkProsNull(pros));
		for (int k = 0; catTel != null && k < catTel.size(); k++) 
		{
			Prospecto pTel = catTel.get(k);
			TelefonosExt tel = new TelefonosExt(teleDAO.findById(pTel.getId().getIdAccesorio()));
			emp.getTels().add(tel);
		}
		return emp;
	}
	
	private List<MoralBean> makeMorales(String rol, ValueObject object) {
		List<MoralBean> moralesRol = new ArrayList<MoralBean>();
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		String pros[] = new String[7];
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 status
		pros[0] = bean.getIdProsOper() + "";
		pros[1] = "9";
		pros[2] = rol;
		pros[3] = null;
		pros[4] = null;
		pros[5] = null;
		pros[6] = "S";
		List<Prospecto> catMRol = prosDAO.findByPoTaRS(prosDAO.mkProsNull(pros));
		for(Prospecto accMR : catMRol)//int i=0 ; i<catMRol.size(); i++)
		{
			//Prospecto accMR = (Prospecto) catMRol.get(i); 
			MoralBean moral = mkMoral(accMR);
			moralesRol.add(moral);
		}
		return moralesRol;
	}
	
	private List<PersonaBean> makePersonas(String rol, ValueObject object) 
	{
		List<IPersonBean> personsRol = new ArrayList<IPersonBean>();
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		String pros[] = new String[7];
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 status
		pros[0] = bean.getIdProsOper() + "";
		pros[1] = null;
		pros[2] = rol;
		pros[3] = null;
		pros[4] = null;
		pros[5] = null;
		pros[6] = SiafaConstantes.ACTIVO;
		boolean bandera = false;
		List<Prospecto> catAcc = prosDAO.findAccRol(prosDAO.mkProsNull(pros));
		long valores[] = new long[catAcc.size()];
		for (Prospecto acc : catAcc)//int i = 0; i < catAcc.size(); i++) 
		{
			//Prospecto acc = (Prospecto) catAcc.get(i);
			for (int j = 0; j < valores.length; j++) {
				if (valores[j]==acc.getId().getIdPersona().longValue()){
					bandera=true;
				}
			}
			if(bandera){
				bandera=false;
				continue;
			}

			if (acc.getId().getCatAccesorios().getTipoAccesorio() == 4) { // PROSPECTOS FISICOS;
				if (acc.getStatusActivo().equals("N"))
					continue;

				IPersonBean iPerson = new IPersonBean();
				iPerson.idPersonRol = acc.getId().getIdPersona();
				iPerson.person.setFis(new FisicasExt(fisDAO.findById(acc.getId().getIdPersona())));
				iPerson.person.setPFis(new ProspectosFisicosExt(prosFisDAO.findById(acc.getId().getIdAccesorio())));
				personsRol.add(iPerson);

			}
		}
		
		for (int i = 0; i < catAcc.size(); i++) {
			Prospecto acc = (Prospecto) catAcc.get(i);
			int k;
			IPersonBean iPerson = null;
			for (k = 0; k < personsRol.size(); k++) {
				iPerson = (IPersonBean) personsRol.get(k);
				if (iPerson.idPersonRol.equals(acc.getId().getIdPersona())) {
					break;
				}
				iPerson = null;
				continue;
			}
			if (iPerson == null)
				continue;
			accesoriza(acc, iPerson.person, null, null, bean.getIdProsOper());
			personsRol.set(k, iPerson);
		}
		
		List<PersonaBean> resp = new ArrayList<PersonaBean>();
		for (int i = 0; i < personsRol.size(); i++) {
				resp.add(personsRol.get(i).person);
		}
		return resp;
	}
	
	private List<RefPersonalBean> makeRefPer(ValueObject object) {
		List<IRefPerBean> personsRol = new ArrayList<IRefPerBean>();
		SolicitudOperacionBean bean = (SolicitudOperacionBean) object;
		String pros[] = new String[7];
		// 0 idProsOper 1 tipoAccesorio 2 idRol 3 tipoPersona 4 idPersona 5 idAccesorio 6 status
		pros[0] = bean.getIdProsOper() + "";
		pros[1] = null;
		pros[2] = "9";
		pros[3] = null;
		pros[4] = null;
		pros[5] = null;
		pros[6] = "S";
		boolean bandera = false;
		List<Prospecto> catAcc = prosDAO.findAccRol(prosDAO.mkProsNull(pros));
		long valores[] = new long[catAcc.size()];
		for (int i = 0; i < catAcc.size(); i++) 
		{
			Prospecto acc = (Prospecto) catAcc.get(i);
			for (int j = 0; j < valores.length; j++) {
				if (valores[j]==acc.getId().getIdPersona().longValue()){
					bandera=true;
				}
			}
			if(bandera){
				bandera=false;
				continue;
			}
				if (acc.getStatusActivo().equals("N"))
					continue;

				IRefPerBean iRefPer = null;
				for(int k=0; k<personsRol.size(); k++)
				{
					iRefPer = (IRefPerBean) personsRol.get(k);
					if(iRefPer.idPersonRol.equals(acc.getId().getIdPersona()))
						break;
					iRefPer = null;
				}
				if(iRefPer != null)
				{
					continue;
				}
				iRefPer =new IRefPerBean();
				iRefPer.idPersonRol = acc.getId().getIdPersona();
				iRefPer.person.setRefer(new RefPersonalesExt(daoRef.findById(acc.getId().getIdPersona())));
				personsRol.add(iRefPer);
		}
		
		for (int i = 0; i < catAcc.size(); i++) {
			Prospecto acc = (Prospecto) catAcc.get(i);
			int k;
			IRefPerBean iRefPer = null;
			for (k = 0; k < personsRol.size(); k++) {
				iRefPer = (IRefPerBean) personsRol.get(k);
				if (iRefPer.idPersonRol.equals(acc.getId().getIdPersona())) {
					break;
				}
				iRefPer = null;
				continue;
			}
			if (iRefPer == null)
				continue;
			if (acc.getId().getCatAccesorios().getTipoAccesorio() == 1)// ;DOMICILIO;
			{
				iRefPer.person.setDom(mkDomExt(acc));
			}
			if (acc.getId().getCatAccesorios().getTipoAccesorio() == 2)// ;TELEFONO;
			{
				iRefPer.person.setTel(new TelefonosExt(teleDAO.findById(acc.getId().getIdAccesorio())));
			}
		}
		
		List<RefPersonalBean> resp = new ArrayList<RefPersonalBean>();
		for (int i = 0; i < personsRol.size(); i++) 
		{
			resp.add((personsRol.get(i)).person);
		}
		return resp;
	}

	private class IRefPerBean{
		public Long idPersonRol = null;
		public RefPersonalBean person = new RefPersonalBean();
	}
	private class IPersonBean {
		public Long idPersonRol = null;
		public PersonaBean person = new PersonaBean();
	}

	private void mkOpera(SolicitudOperacionBean bean) 
	{
		VwProsVehiculoCotizacion vpcv = vpvcDAO.findByPOper(bean.getOperBean().getProsOper().getProsOper().getIdProsOper());
		if (vpcv == null)
			vpcv = new VwProsVehiculoCotizacion();
		bean.getOperBean().setVehi(new VehiculosExt(vpcv.getVehiculos()));
		bean.getOperBean().setCot(new CotizacionesExt(vpcv.getCotizaciones()));
		if(bean.getOperBean().getCot().getCot() != null && bean.getOperBean().getCot().getCot().getIdCotizacion() != null)
		{
			List<ResidenciaMovtosCotizacion> catMovtos = rsMovtoCotDAO.findByCot(bean.getOperBean().getCot().getCot());
			bean.getOperBean().setAccs(new ArrayList<ResidenciaMovtosCotizacionExt>());
			for (int k = 0; k < catMovtos.size(); k++) 
			{
				bean.getOperBean().getAccs().add(new ResidenciaMovtosCotizacionExt(catMovtos.get(k)));
			}
			bean.getOperBean().setExtPays(new ArrayList<VariantesExtraExt>());
			List<VariantesExtra> catExtPays = varExtraDAO.findByCot(bean.getOperBean().getCot().getCot());
			for (int k = 0; k < catExtPays.size(); k++) 
			{
				bean.getOperBean().getExtPays().add(new VariantesExtraExt(catExtPays.get(k)));
			}
			List<VariantesConfianza> catConfia = varConfiaDAO.findByCot(bean.getOperBean().getCot().getCot());
			for(int k = 0; k < catConfia.size(); k++) 
			{
				bean.getOperBean().setVarConfia(new VariantesConfianzaExt(catConfia.get(k)));
			}
			RelPagoProveedor find = new RelPagoProveedor();
			find.setId(new RelPagoProveedorId());
			find.getId().setResidenciaMovtosCotizacion(new ResidenciaMovtosCotizacion());
			find.getId().getResidenciaMovtosCotizacion().setId(new ResidenciaMovtosCotizacionId());
			find.getId().getResidenciaMovtosCotizacion().getId().setCotizaciones(bean.getOperBean().getCot().getCot());
			bean.getOperBean().setPgsProveedor(rppDAO.findBy(find));
			bean.getOperBean().setRefsProveedor(rpdao.findByCotiza(bean.getOperBean().getCot().getCot().getIdCotizacion()));
		}
		if(bean.getOperBean().getCot().getCot() == null)
			bean.getOperBean().getCot().setCot(new Cotizaciones());
		if(bean.getOperBean().getVehi().getVehi() == null)
			bean.getOperBean().getVehi().setVehi(new Vehiculos());
	}
}
