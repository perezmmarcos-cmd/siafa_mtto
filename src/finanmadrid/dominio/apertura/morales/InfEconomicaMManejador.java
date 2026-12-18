package finanmadrid.dominio.apertura.morales;

import java.util.Iterator;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.pmorales.InfEconomicaMBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.InfEconomicaMoralExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.RefBancariasExtDAO;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.FmatfTCatRangoEmpleados;
import finanmadrid.persistencia.pojo.FmatfTCatTipoOrganizacion;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefBancarias;

/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 *
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 11/06/2007
 */
@SuppressWarnings("unchecked")
public class InfEconomicaMManejador extends Manejador 
{	
	private transient InfEconomicaMoralExtDAO infEconomicaMoralDAO = new InfEconomicaMoralExtDAO();
	private transient RefBancariasExtDAO refBancariasDAO = new RefBancariasExtDAO();
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
	private InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
	private RefBancarias refBancarias1 = new RefBancarias();
	private RefBancarias refBancarias2 = new RefBancarias();

	public void inserta(ValueObject objeto) 
	{
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {		
			copiaDatos(objeto, infEconomicaMoral, refBancarias1, refBancarias2);
			// Verifica Accesorio InfEconomicaMoral
			List accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMBean) objeto, new Long("15"));
			if (accesorio==null || accesorio.size() == 0) { // si no existe, crea un id
				infEconomicaMoral.setIdIem(infEconomicaMoralDAO.maxIdAccesorio());
				infEconomicaMoralDAO.attachDirty(infEconomicaMoral);
				prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((InfEconomicaMBean) objeto, new Long("15"),
						new Long("1"), new Long("2"), "S", infEconomicaMoral.getIdIem()));
				
			} else { //si existe el accesorio extrae el id de prospecto
				infEconomicaMoral.setIdIem(((Prospecto) accesorio.get(0))
						.getId().getIdAccesorio());
				infEconomicaMoralDAO.attachDirty(infEconomicaMoral);
			}			
			
			//Verifica si existen refBancarias
			accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMBean) objeto, new Long("5"));
			boolean existe = false;
			int flag = 1;
			for (Iterator iter = accesorio.iterator(); iter.hasNext();) {
				existe = true;
				Prospecto element = (Prospecto) iter.next();
				if(flag==1){ //Verifica si es la referencia (1)
					refBancarias1.setIdRefBancaria(element.getId().getIdAccesorio());
					refBancariasDAO.attachDirty(refBancarias1);
				}else {
					refBancarias2.setIdRefBancaria(element.getId().getIdAccesorio());
					refBancariasDAO.attachDirty(refBancarias2);					
				}
				flag ++;
			}
			if (!existe){
				//Guarda la referencia (1)
				refBancarias1.setIdRefBancaria(refBancariasDAO.maxIdAccesorio());
				prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((InfEconomicaMBean) objeto, new Long("5"),
						new Long("1"), new Long("2"), "S", refBancarias1.getIdRefBancaria()));
				refBancariasDAO.attachDirty(refBancarias1);
				//Guarda la referencia (2)
				refBancarias2.setIdRefBancaria(refBancariasDAO.maxIdAccesorio()+1);
				prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((InfEconomicaMBean) objeto, new Long("5"),
						new Long("1"), new Long("2"), "S", refBancarias2.getIdRefBancaria()));
				refBancariasDAO.attachDirty(refBancarias2);
			}			
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			session.close();
		}
	}
	
	public void carga(ValueObject objeto) 
	{
		Session session = HibernateSessionFactory.getSession();
		try {
			//Verifica Accesorio InfEconomicaMoral
			List accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMBean) objeto, new Long("15"));
			if (accesorio!=null && accesorio.size() > 0) {
				infEconomicaMoral = infEconomicaMoralDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());				
				// Verifica si existen refBancarias
				accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMBean) objeto, new Long("5"));
				int flag = 1;
				for (Iterator iter = accesorio.iterator(); iter.hasNext();) {
					Prospecto element = (Prospecto) iter.next();
					// Verifica si es la referencia (1)
					if (flag==1)
						refBancarias1 = refBancariasDAO.findById(element.getId().getIdAccesorio());
					else
						refBancarias2 = refBancariasDAO.findById(element.getId().getIdAccesorio());
					flag ++;
				}
				cargaDatos(objeto, infEconomicaMoral,refBancarias1, refBancarias2);
			} else {
				iniciaDatos(objeto);
			}
		}catch (Exception e) {
			catalogaError(e);
		} finally {
			session.close();
		}
	}
		
	private void copiaDatos(ValueObject objeto, InfEconomicaMoral infEconomicaMoral, RefBancarias refBancarias1,
			RefBancarias refBancarias2) 
	{
		InfEconomicaMBean bean = (InfEconomicaMBean) objeto;
		infEconomicaMoral.setFacturacionUltimoMes(Parser.mkDouble(bean.getTxtFacUltMes()));
		infEconomicaMoral.setFacturacionUltimoEjercicio(Parser.mkDouble(bean.getTxtFacUltEje()));
		infEconomicaMoral.setUtilidadUltimoEjercicio(Parser.mkDouble(bean.getTxtUtiUltEje()));
		infEconomicaMoral.setActivo(Parser.mkDouble(bean.getTxtActivo()));
		infEconomicaMoral.setPasivo(Parser.mkDouble(bean.getTxtPasivo()));
		infEconomicaMoral.setDeudores(Parser.mkDouble(bean.getTxtDeudores()));
		infEconomicaMoral.setAcredores(Parser.mkDouble(bean.getTxtAcreedores()));
		infEconomicaMoral.setCapitalSocial(Parser.mkDouble(bean.getTxtCapSocial()));
		infEconomicaMoral.setCapitalContable(Parser.mkDouble(bean.getTxtCapContable()));
		infEconomicaMoral.setNumEmpleados(Parser.mkLong(bean.getTxtNumEmp()));
		infEconomicaMoral.setCatClavesBanxico(new CatClavesBanxico());
		infEconomicaMoral.getCatClavesBanxico().setCveClaveBanxico(Parser.mkLong(bean.getCboDescBanxico()));
		
		infEconomicaMoral.setOtrosPasivos(Parser.mkDouble(bean.getTxtOtrosPasivos()));
		infEconomicaMoral.setProveedores(Parser.mkDouble(bean.getTxtProveedores()));
		infEconomicaMoral.setPasivoLargoPlazo(Parser.mkDouble(bean.getTxtPasivoLargoPlazo()));
		infEconomicaMoral.setPasivoCortoPlazo(Parser.mkDouble(bean.getTxtPasivoCortoPlazo()));
		infEconomicaMoral.setActivoFijo(Parser.mkDouble(bean.getTxtActivoFijo()));
		infEconomicaMoral.setActivoCirculante(Parser.mkDouble(bean.getTxtActivoCirculante()));
		if(bean.getComboRangoEmpleados()!=null){
			infEconomicaMoral.setFmatfTCatRangoEmpleados(new FmatfTCatRangoEmpleados(bean.getComboRangoEmpleados()));
		}
		if(bean.getComboTipoOrganizacion()!=null){
			infEconomicaMoral.setFmatfTCatTipoOrganizacion(new FmatfTCatTipoOrganizacion(bean.getComboTipoOrganizacion()));
		}

		//No se guarda origen de recursos para morales, solo aval fisica
//		infEconomicaMoral.setIdOrigenRecursos(new Long (bean.getCboOrigenRecursos()));
//		if(infEconomicaMoral.getIdOrigenRecursos()== 10)
//			infEconomicaMoral.setDetalleOrigenOtros(bean.getDetalleOrigenOtros());
//		else
//			infEconomicaMoral.setDetalleOrigenOtros(null);
		infEconomicaMoral.setIdOrigenRecursos(null);
		infEconomicaMoral.setDetalleOrigenOtros(null);

		
		infEconomicaMoral.setUtilidadOperativaActual(Parser.mkDouble(bean.getUtilidadOperativaActualTxt()));
		infEconomicaMoral.setUtilidadOperativaAnterior(Parser.mkDouble(bean.getUtilidadOperativaAnteriorTxt()));
		infEconomicaMoral.setEbitda(Parser.mkDouble(bean.getEbitdaTxt()));
		infEconomicaMoral.setBancosCortoPlazo(Parser.mkDouble(bean.getBancosCortoPlazoTxt()));
		infEconomicaMoral.setFilialesCortoPlazo(Parser.mkDouble(bean.getFilialesCortoPlazoTxt()));
		infEconomicaMoral.setBancosLargoPlazo(Parser.mkDouble(bean.getBancosLargoPlazoTxt()));
		infEconomicaMoral.setFilialesLargoPlazo(Parser.mkDouble(bean.getFilialesLargoPlazoTxt()));
		
		
		if(Parser.isCad(bean.getCboBanco1()))
		{
			refBancarias1.setCatBancos(new CatBancos());
			refBancarias1.getCatBancos().setIdBanco(Parser.mkLong(bean.getCboBanco1()));
		}
			
		if(Parser.isCad(bean.getCboTipoCta1()))
		{
			refBancarias1.setCatTiposCuenta(new CatTiposCuenta());
			refBancarias1.getCatTiposCuenta().setCveTipoCuenta(Parser.mkLong(bean.getCboTipoCta1()));
		}
			
		refBancarias1.setNumCuenta(bean.getTxtNumCuenta1());
		refBancarias1.setDepositoUltMes(Parser.mkDouble(bean.getTxtIngresosUlt1()));
		refBancarias1.setDepositoPenMes(Parser.mkDouble(bean.getTxtIngresosPen1()));
		refBancarias1.setDepositoAntMes(Parser.mkDouble(bean.getTxtIngresosAnt1()));		
		refBancarias1.setRetiroUltMes(Parser.mkDouble(bean.getTxtEgresosUlt1()));
		refBancarias1.setRetiroPenMes(Parser.mkDouble(bean.getTxtEgresosPen1()));
		refBancarias1.setRetiroAntMes(Parser.mkDouble(bean.getTxtEgresosAnt1()));
		refBancarias1.setPromedioUltMes(Parser.mkDouble(bean.getTxtPromedioUlt1()));
		refBancarias1.setPromedioPenMes(Parser.mkDouble(bean.getTxtPromedioPen1()));
		refBancarias1.setPromedioAntMes(Parser.mkDouble(bean.getTxtPromedioAnt1()));

		if(Parser.isCad(bean.getCboBanco2()))
		{
			refBancarias2.setCatBancos(new CatBancos());
			refBancarias2.getCatBancos().setIdBanco(Parser.mkLong(bean.getCboBanco2()));
		}
			
		if(Parser.isCad(bean.getCboTipoCta2()))
		{
			refBancarias2.setCatTiposCuenta(new CatTiposCuenta());
			refBancarias2.getCatTiposCuenta().setCveTipoCuenta(Parser.mkLong(bean.getCboTipoCta2()));
		}
			
		refBancarias2.setNumCuenta(bean.getTxtNumCuenta2());
		refBancarias2.setDepositoUltMes(Parser.mkDouble(bean.getTxtIngresosUlt2()));
		refBancarias2.setDepositoPenMes(Parser.mkDouble(bean.getTxtIngresosPen2()));
		refBancarias2.setDepositoAntMes(Parser.mkDouble(bean.getTxtIngresosAnt2()));		
		refBancarias2.setRetiroUltMes(Parser.mkDouble(bean.getTxtEgresosUlt2()));
		refBancarias2.setRetiroPenMes(Parser.mkDouble(bean.getTxtEgresosPen2()));
		refBancarias2.setRetiroAntMes(Parser.mkDouble(bean.getTxtEgresosAnt2()));	
		refBancarias2.setPromedioUltMes(Parser.mkDouble(bean.getTxtPromedioUlt2()));
		refBancarias2.setPromedioPenMes(Parser.mkDouble(bean.getTxtPromedioPen2()));
		refBancarias2.setPromedioAntMes(Parser.mkDouble(bean.getTxtPromedioAnt2()));
	}
	
	private void cargaDatos(ValueObject objeto, InfEconomicaMoral infEconomicaMoral, RefBancarias refBancarias1, RefBancarias refBancarias2) 
	{
		InfEconomicaMBean bean = (InfEconomicaMBean) objeto;

		if(infEconomicaMoral.getFmatfTCatRangoEmpleados()!= null){
			bean.setComboRangoEmpleados(infEconomicaMoral.getFmatfTCatRangoEmpleados().getIdCatRangoEmpleados());	
			
		}
		
		
		if(infEconomicaMoral.getFmatfTCatTipoOrganizacion()!= null){
			bean.setComboTipoOrganizacion(infEconomicaMoral.getFmatfTCatTipoOrganizacion().getIdTipoOrganizacion());	
		}

		bean.setTxtOtrosPasivos(Decora.noNumberExp(infEconomicaMoral.getOtrosPasivos()));
		bean.setTxtProveedores(Decora.noNumberExp(infEconomicaMoral.getProveedores()));
		bean.setTxtPasivoCortoPlazo(Decora.noNumberExp(infEconomicaMoral.getPasivoCortoPlazo()));
		bean.setTxtPasivoLargoPlazo(Decora.noNumberExp(infEconomicaMoral.getPasivoLargoPlazo()));
		bean.setTxtActivoFijo(Decora.noNumberExp(infEconomicaMoral.getActivoFijo()));
		bean.setTxtActivoCirculante(Decora.noNumberExp(infEconomicaMoral.getActivoCirculante()));
		
		bean.setTxtFacUltMes(Decora.noNumberExp(infEconomicaMoral.getFacturacionUltimoMes()));
		bean.setTxtFacUltEje(Decora.noNumberExp(infEconomicaMoral.getFacturacionUltimoEjercicio()));
		bean.setTxtUtiUltEje(Decora.noNumberExp(infEconomicaMoral.getUtilidadUltimoEjercicio()));
		bean.setTxtActivo(Decora.noNumberExp(infEconomicaMoral.getActivo()));
		bean.setTxtPasivo(Decora.noNumberExp(infEconomicaMoral.getPasivo()));
		bean.setTxtDeudores(Decora.noNumberExp(infEconomicaMoral.getDeudores()));
		bean.setTxtAcreedores(Decora.noNumberExp(infEconomicaMoral.getAcredores()));
		bean.setTxtCapSocial(Decora.noNumberExp(infEconomicaMoral.getCapitalSocial()));
		bean.setTxtCapContable(Decora.noNumberExp(infEconomicaMoral.getCapitalContable()));
		bean.setTxtNumEmp(infEconomicaMoral.getNumEmpleados().toString());
		bean.setCboRamoBanxico(infEconomicaMoral.getCatClavesBanxico().getCatTiposBanxico().getCveTipoBanxico().toString());
		bean.setCboDescBanxico(infEconomicaMoral.getCatClavesBanxico().getCveClaveBanxico().toString());
		
		bean.setUtilidadOperativaActualTxt((Decora.noNumberExp(infEconomicaMoral.getUtilidadOperativaActual())));
		bean.setUtilidadOperativaAnteriorTxt((Decora.noNumberExp(infEconomicaMoral.getUtilidadOperativaAnterior())));
		bean.setEbitdaTxt((Decora.noNumberExp(infEconomicaMoral.getEbitda())));
		bean.setBancosCortoPlazoTxt((Decora.noNumberExp(infEconomicaMoral.getBancosCortoPlazo())));
		bean.setFilialesCortoPlazoTxt((Decora.noNumberExp(infEconomicaMoral.getFilialesCortoPlazo())));
		bean.setBancosLargoPlazoTxt((Decora.noNumberExp(infEconomicaMoral.getBancosLargoPlazo())));
		bean.setFilialesLargoPlazoTxt((Decora.noNumberExp(infEconomicaMoral.getFilialesLargoPlazo())));
		
		//asigna valores para origen de recursos
		bean.setIdOrigenRecursos(infEconomicaMoral.getIdOrigenRecursos());
		if(bean.getIdOrigenRecursos()!=null)
			bean.setCboOrigenRecursos(bean.getIdOrigenRecursos().toString());
		else
			bean.setCboOrigenRecursos("");
		
		bean.setDetalleOrigenOtros(infEconomicaMoral.getDetalleOrigenOtros());
		
		if(refBancarias1 != null)
		{
			if(refBancarias1.getCatBancos() != null  && refBancarias1.getCatBancos().getIdBanco() != null ){	
				bean.setCboBanco1(refBancarias1.getCatBancos().getIdBanco().toString());
			}
			if (refBancarias1.getCatTiposCuenta() != null && refBancarias1.getCatTiposCuenta().getCveTipoCuenta() != null){
				bean.setCboTipoCta1(refBancarias1.getCatTiposCuenta().getCveTipoCuenta().toString());
			}
			if (refBancarias1.getNumCuenta() != null){
				bean.setTxtNumCuenta1(refBancarias1.getNumCuenta());
			}
			if(refBancarias1.getDepositoUltMes() != null){
				bean.setTxtIngresosUlt1(Decora.noNumberExp(refBancarias1.getDepositoUltMes()));
			}
			if(refBancarias1.getDepositoPenMes()!= null){
				bean.setTxtIngresosPen1(Decora.noNumberExp(refBancarias1.getDepositoPenMes()));
			}
			if(refBancarias1.getDepositoAntMes()!= null){
				bean.setTxtIngresosAnt1(Decora.noNumberExp(refBancarias1.getDepositoAntMes()));
			}
			if(refBancarias1.getRetiroUltMes()!= null){
				bean.setTxtEgresosUlt1(Decora.noNumberExp(refBancarias1.getRetiroUltMes()));
			}
			if(refBancarias1.getRetiroPenMes()!= null){
				bean.setTxtEgresosPen1(Decora.noNumberExp(refBancarias1.getRetiroPenMes()));
			}
			if(refBancarias1.getRetiroAntMes()!= null){							
				bean.setTxtEgresosAnt1(Decora.noNumberExp(refBancarias1.getRetiroAntMes()));		
			}
			if(refBancarias1.getPromedioUltMes()!= null){
				bean.setTxtPromedioUlt1(Decora.noNumberExp(refBancarias1.getPromedioUltMes()));
			}
			if(refBancarias1.getPromedioPenMes()!= null){
				bean.setTxtPromedioPen1(Decora.noNumberExp(refBancarias1.getPromedioPenMes()));
			}
			if(refBancarias1.getPromedioAntMes()!= null){
				bean.setTxtPromedioAnt1(Decora.noNumberExp(refBancarias1.getPromedioAntMes()));
		}
		}
		if(refBancarias2 != null)
		{
			if(refBancarias2.getCatBancos() != null  && refBancarias2.getCatBancos().getIdBanco() != null ){
				bean.setCboBanco2(refBancarias2.getCatBancos().getIdBanco().toString());
			}
			if(refBancarias2.getCatTiposCuenta() != null  && refBancarias2.getCatTiposCuenta().getCveTipoCuenta() != null ){
				bean.setCboTipoCta2(refBancarias2.getCatTiposCuenta().getCveTipoCuenta().toString());
			}
			
			if (refBancarias2.getNumCuenta() != null)
				bean.setTxtNumCuenta2(refBancarias2.getNumCuenta());
			if(refBancarias2.getDepositoUltMes() != null)
				bean.setTxtIngresosUlt2(Decora.noNumberExp(refBancarias2.getDepositoUltMes()));
			if(refBancarias2.getDepositoPenMes() != null)
				bean.setTxtIngresosPen2(Decora.noNumberExp(refBancarias2.getDepositoPenMes()));
			if(refBancarias2.getDepositoAntMes() != null)
				bean.setTxtIngresosAnt2(Decora.noNumberExp(refBancarias2.getDepositoAntMes()));
			if(refBancarias2.getRetiroUltMes() != null)
				bean.setTxtEgresosUlt2(Decora.noNumberExp(refBancarias2.getRetiroUltMes()));
			if(refBancarias2.getRetiroPenMes() != null)
				bean.setTxtEgresosPen2(Decora.noNumberExp(refBancarias2.getRetiroPenMes()));
			if(refBancarias2.getRetiroAntMes() != null)
				bean.setTxtEgresosAnt2(Decora.noNumberExp(refBancarias2.getRetiroAntMes()));		
			if(refBancarias2.getPromedioUltMes() != null)
				bean.setTxtPromedioUlt2(Decora.noNumberExp(refBancarias2.getPromedioUltMes()));
			if(refBancarias2.getPromedioPenMes() != null)
				bean.setTxtPromedioPen2(Decora.noNumberExp(refBancarias2.getPromedioPenMes()));
			if(refBancarias2.getPromedioAntMes() != null)
				bean.setTxtPromedioAnt2(Decora.noNumberExp(refBancarias2.getPromedioAntMes()));
		}
	}
	
	private void iniciaDatos(ValueObject objeto) 
	{
		InfEconomicaMBean bean = (InfEconomicaMBean) objeto;
		
		
		bean.setTxtOtrosPasivos("0");
		bean.setTxtProveedores("0");
		bean.setTxtPasivoCortoPlazo("0");
		bean.setTxtPasivoLargoPlazo("0");
		bean.setTxtActivoFijo("0");
		bean.setTxtActivoCirculante("0");
		
		
		bean.setTxtFacUltMes("0");
		bean.setTxtFacUltEje("0");
		bean.setTxtUtiUltEje("0");
		bean.setTxtActivo("0");
		bean.setTxtPasivo("0");
		bean.setTxtDeudores("0");
		bean.setTxtAcreedores("0");
		bean.setTxtCapSocial("0");
		bean.setTxtCapContable("0");		
		bean.setTxtNumEmp("");
		bean.setCboRamoBanxico("");
		bean.setCboDescBanxico("");
		
		bean.setCboBanco1("-1");
		bean.setCboTipoCta1("-1");
		bean.setTxtNumCuenta1("");
		bean.setTxtEgresosUlt1("0");
		bean.setTxtEgresosPen1("0");
		bean.setTxtEgresosAnt1("0");
		bean.setTxtIngresosUlt1("0");
		bean.setTxtIngresosPen1("0");
		bean.setTxtIngresosAnt1("0");
		bean.setTxtPromedioUlt1("0");
		bean.setTxtPromedioPen1("0");
		bean.setTxtPromedioAnt1("0");
		
		bean.setCboBanco2("-1");
		bean.setCboTipoCta2("-1");
		bean.setTxtNumCuenta2("");
		bean.setTxtEgresosUlt2("0");
		bean.setTxtEgresosPen2("0");
		bean.setTxtEgresosAnt2("0");
		bean.setTxtIngresosUlt2("0");
		bean.setTxtIngresosPen2("0");
		bean.setTxtIngresosAnt2("0");
		bean.setTxtPromedioUlt2("0");
		bean.setTxtPromedioPen2("0");
		bean.setTxtPromedioAnt2("0");
		bean.setDetalleOrigenOtros("");
		bean.setIdOrigenRecursos(1L);
	}
}