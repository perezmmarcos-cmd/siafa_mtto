package finanmadrid.dominio.apertura.morales.aval;

import java.util.Iterator;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.pmorales.aval.InfEconomicaMAvalBean;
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
 * @version 1.0.0, 24/07/2007
 */
public class InfEconomicaAvalMoralesManejador extends Manejador {
	
	private transient InfEconomicaMoralExtDAO infEconomicaMoralDAO = new InfEconomicaMoralExtDAO();
	private transient RefBancariasExtDAO refBancariasDAO = new RefBancariasExtDAO();
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
	private InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
	private RefBancarias refBancarias1 = new RefBancarias();
	private RefBancarias refBancarias2 = new RefBancarias();
	
	public void inserta(ValueObject objeto) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {		
			copiaDatos(objeto, infEconomicaMoral, refBancarias1, refBancarias2);
			// Verifica Accesorio InfEconomicaMoral
			List accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMAvalBean) objeto, new Long("15"));
			if (accesorio==null || accesorio.size() == 0) { // si no existe, crea un id
				infEconomicaMoral.setIdIem(infEconomicaMoralDAO.maxIdAccesorio());
				infEconomicaMoralDAO.attachDirty(infEconomicaMoral);
				prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((InfEconomicaMAvalBean)objeto, new Long("15"),
					new Long("2"), new Long("2"), "S",infEconomicaMoral.getIdIem()));
				
			} else { //si existe el accesorio extrae el id de prospecto
				infEconomicaMoral.setIdIem(((Prospecto) accesorio.get(0))
						.getId().getIdAccesorio());
				infEconomicaMoralDAO.attachDirty(infEconomicaMoral);
			}			
			
			//Verifica si existen refBancarias
			accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMAvalBean) objeto, new Long("5"));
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
				prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((InfEconomicaMAvalBean)objeto, new Long("5"), 
					new Long("2"), new Long("2"), "S", refBancarias1.getIdRefBancaria()));
				refBancariasDAO.attachDirty(refBancarias1);
				//Guarda la referencia (2)
				refBancarias2.setIdRefBancaria(refBancariasDAO.maxIdAccesorio()+1);
				prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((InfEconomicaMAvalBean)objeto, new Long("5"),
					new Long("2"), new Long("2"), "S", refBancarias2.getIdRefBancaria()));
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
	
	public void carga(ValueObject objeto) {
		Session session = HibernateSessionFactory.getSession();
		try {
			//Verifica Accesorio InfEconomicaMoral
			List accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMAvalBean) objeto, new Long("15"));
			if (accesorio!=null && accesorio.size() > 0) {
				infEconomicaMoral = infEconomicaMoralDAO
						.findById(((Prospecto) accesorio.get(0)).getId()
								.getIdAccesorio());				
				// Verifica si existen refBancarias
				accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMAvalBean) objeto, new Long("5"));
				int flag = 1;
				for (Iterator iter = accesorio.iterator(); iter.hasNext();) {
					Prospecto element = (Prospecto) iter.next();
					// Verifica si es la referencia (1)
					if (flag==1)
						refBancarias1 = refBancariasDAO.findById(element
								.getId().getIdAccesorio());
					else
						refBancarias2 = refBancariasDAO.findById(element
								.getId().getIdAccesorio());
					flag ++;
				}
				cargaDatos(objeto, infEconomicaMoral,
						refBancarias1, refBancarias2);
			} else {
				IniciaDatos(objeto);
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
		InfEconomicaMAvalBean bean = (InfEconomicaMAvalBean) objeto;

		infEconomicaMoral.setFacturacionUltimoMes(new Double(bean
				.getTxtFacUltMes()));
		infEconomicaMoral.setFacturacionUltimoEjercicio(new Double(bean
				.getTxtFacUltEje()));
		infEconomicaMoral.setUtilidadUltimoEjercicio(new Double(bean
				.getTxtUtiUltEje()));
		infEconomicaMoral.setActivo(new Double(bean.getTxtActivo()));
		infEconomicaMoral.setPasivo(new Double(bean.getTxtPasivo()));
		infEconomicaMoral.setDeudores(new Double(bean.getTxtDeudores()));
		infEconomicaMoral.setAcredores(new Double(bean.getTxtAcreedores()));
		infEconomicaMoral.setCapitalSocial(new Double(bean.getTxtCapSocial()));
		infEconomicaMoral.setCapitalContable(new Double(bean
				.getTxtCapContable()));
		infEconomicaMoral.setNumEmpleados(new Long(bean.getTxtNumEmp()));
		infEconomicaMoral.setCatClavesBanxico(new CatClavesBanxico());
		infEconomicaMoral.getCatClavesBanxico().setCveClaveBanxico(new Long(bean.getCboDescBanxico()));

		infEconomicaMoral.setOtrosPasivos(Parser.mkDouble(bean.getTxtOtrosPasivos()));
		infEconomicaMoral.setProveedores(Parser.mkDouble(bean.getTxtProveedores()));
		infEconomicaMoral.setPasivoLargoPlazo(Parser.mkDouble(bean.getTxtPasivoLargoPlazo()));
		infEconomicaMoral.setPasivoCortoPlazo(Parser.mkDouble(bean.getTxtPasivoCortoPlazo()));
		infEconomicaMoral.setActivoFijo(Parser.mkDouble(bean.getTxtActivoFijo()));
		infEconomicaMoral.setActivoCirculante(Parser.mkDouble(bean.getTxtActivoCirculante()));
		infEconomicaMoral.setFmatfTCatRangoEmpleados(new FmatfTCatRangoEmpleados( Long.parseLong(bean.getCboRangoEmpleados()) ));
		infEconomicaMoral.setFmatfTCatTipoOrganizacion(new FmatfTCatTipoOrganizacion( Long.parseLong(bean.getCboTipoOrganizacion()) ));
		
		
		infEconomicaMoral.setUtilidadOperativaActual(Parser.mkDouble(bean.getUtilidadOperativaActualTxt()));
		infEconomicaMoral.setUtilidadOperativaAnterior(Parser.mkDouble(bean.getUtilidadOperativaAnteriorTxt()));
		infEconomicaMoral.setEbitda(Parser.mkDouble(bean.getEbitdaTxt()));
		infEconomicaMoral.setBancosCortoPlazo(Parser.mkDouble(bean.getBancosCortoPlazoTxt()));
		infEconomicaMoral.setFilialesCortoPlazo(Parser.mkDouble(bean.getFilialesCortoPlazoTxt()));
		infEconomicaMoral.setBancosLargoPlazo(Parser.mkDouble(bean.getBancosLargoPlazoTxt()));
		infEconomicaMoral.setFilialesLargoPlazo(Parser.mkDouble(bean.getFilialesLargoPlazoTxt()));

		
		//Ya no se captura origen de recursos para aval moral
//		infEconomicaMoral.setIdOrigenRecursos(new Long (bean.getCboOrigenRecursos()));
//		if(infEconomicaMoral.getIdOrigenRecursos()== 10)
//			infEconomicaMoral.setDetalleOrigenOtros(bean.getDetalleOrigenOtros());
//		else
//			infEconomicaMoral.setDetalleOrigenOtros(null);
		infEconomicaMoral.setIdOrigenRecursos(null);
		infEconomicaMoral.setDetalleOrigenOtros(null);

		if(bean.getCboBanco1()!=null&&!bean.getCboBanco1().equals(""))
		{
			refBancarias1.setCatBancos(new CatBancos());
			refBancarias1.getCatBancos().setIdBanco(new Long(bean.getCboBanco1()));
		}
			
		if(bean.getCboTipoCta1()!=null&&!bean.getCboTipoCta1().equals(""))
		{
			refBancarias1.setCatTiposCuenta(new CatTiposCuenta());
			refBancarias1.getCatTiposCuenta().setCveTipoCuenta(new Long(bean.getCboTipoCta1()));
		}
			
		refBancarias1.setNumCuenta(bean.getTxtNumCuenta1());
		refBancarias1.setDepositoUltMes(new Double(bean.getTxtIngresosUlt1()));
		refBancarias1.setDepositoPenMes(new Double(bean.getTxtIngresosPen1()));
		refBancarias1.setDepositoAntMes(new Double(bean.getTxtIngresosAnt1()));		
		refBancarias1.setRetiroUltMes(new Double(bean.getTxtEgresosUlt1()));
		refBancarias1.setRetiroPenMes(new Double(bean.getTxtEgresosPen1()));
		refBancarias1.setRetiroAntMes(new Double(bean.getTxtEgresosAnt1()));
		refBancarias1.setPromedioUltMes(new Double(bean.getTxtPromedioUlt1()));
		refBancarias1.setPromedioPenMes(new Double(bean.getTxtPromedioPen1()));
		refBancarias1.setPromedioAntMes(new Double(bean.getTxtPromedioAnt1()));

		if(bean.getCboBanco2()!=null&&!bean.getCboBanco2().equals(""))
		{
			refBancarias2.setCatBancos(new CatBancos());
			refBancarias2.getCatBancos().setIdBanco(new Long(bean.getCboBanco2()));
		}
		if(bean.getCboTipoCta2()!=null&&!bean.getCboTipoCta2().equals(""))
		{
			refBancarias2.setCatTiposCuenta(new CatTiposCuenta());
			refBancarias2.getCatTiposCuenta().setCveTipoCuenta(new Long(bean.getCboTipoCta2()));
		}
		refBancarias2.setNumCuenta(bean.getTxtNumCuenta2());
		refBancarias2.setDepositoUltMes(new Double(bean.getTxtIngresosUlt2()));
		refBancarias2.setDepositoPenMes(new Double(bean.getTxtIngresosPen2()));
		refBancarias2.setDepositoAntMes(new Double(bean.getTxtIngresosAnt2()));		
		refBancarias2.setRetiroUltMes(new Double(bean.getTxtEgresosUlt2()));
		refBancarias2.setRetiroPenMes(new Double(bean.getTxtEgresosPen2()));
		refBancarias2.setRetiroAntMes(new Double(bean.getTxtEgresosAnt2()));
		refBancarias2.setPromedioUltMes(new Double(bean.getTxtPromedioUlt2()));
		refBancarias2.setPromedioPenMes(new Double(bean.getTxtPromedioPen2()));
		refBancarias2.setPromedioAntMes(new Double(bean.getTxtPromedioAnt2()));
	}
	
	private void cargaDatos(ValueObject objeto,
			InfEconomicaMoral infEconomicaMoral, RefBancarias refBancarias1,RefBancarias refBancarias2) {
		
		InfEconomicaMAvalBean bean = (InfEconomicaMAvalBean) objeto;

		bean.setTxtOtrosPasivos(Decora.noNumberExp(infEconomicaMoral.getOtrosPasivos()));
		bean.setTxtProveedores(Decora.noNumberExp(infEconomicaMoral.getProveedores()));
		bean.setTxtPasivoCortoPlazo(Decora.noNumberExp(infEconomicaMoral.getPasivoCortoPlazo()));
		bean.setTxtPasivoLargoPlazo(Decora.noNumberExp(infEconomicaMoral.getPasivoLargoPlazo()));
		bean.setTxtActivoFijo(Decora.noNumberExp(infEconomicaMoral.getActivoFijo()));
		bean.setTxtActivoCirculante(Decora.noNumberExp(infEconomicaMoral.getActivoCirculante()));
		
		bean.setTxtFacUltMes(infEconomicaMoral.getFacturacionUltimoMes()
				.toString());
		bean.setTxtFacUltEje(infEconomicaMoral.getFacturacionUltimoEjercicio()
				.toString());
		bean.setTxtUtiUltEje(infEconomicaMoral.getUtilidadUltimoEjercicio()
				.toString());
		bean.setTxtActivo(infEconomicaMoral.getActivo().toString());
		bean.setTxtPasivo(infEconomicaMoral.getPasivo().toString());
		bean.setTxtDeudores(infEconomicaMoral.getDeudores().toString());
		bean.setTxtAcreedores(infEconomicaMoral.getAcredores().toString());
		bean.setTxtCapSocial(infEconomicaMoral.getCapitalSocial().toString());
		bean.setTxtCapContable(infEconomicaMoral.getCapitalContable()
				.toString());
		bean.setTxtNumEmp(infEconomicaMoral.getNumEmpleados().toString());
		bean.setCboRamoBanxico(infEconomicaMoral.getCatClavesBanxico()
				.getCatTiposBanxico().getCveTipoBanxico().toString());
		bean.setCboDescBanxico(infEconomicaMoral.getCatClavesBanxico()
				.getCveClaveBanxico().toString());
		
		if(infEconomicaMoral.getFmatfTCatRangoEmpleados()!=null){
			if(infEconomicaMoral.getFmatfTCatRangoEmpleados().getIdCatRangoEmpleados()!=null){
		        bean.setCboRangoEmpleados(infEconomicaMoral.getFmatfTCatRangoEmpleados().getIdCatRangoEmpleados().toString());
			}
		}
		
		//asigna valores para origen de recursos
		bean.setIdOrigenRecursos(infEconomicaMoral.getIdOrigenRecursos());
		
		bean.setCboOrigenRecursos((bean.getIdOrigenRecursos()==null)?"":bean.getIdOrigenRecursos().toString());
		
		bean.setDetalleOrigenOtros(infEconomicaMoral.getDetalleOrigenOtros());
        
		if(refBancarias1.getCatBancos() != null){
			bean.setCboBanco1(refBancarias1.getCatBancos().getIdBanco().toString());
		}
		if(refBancarias1.getCatTiposCuenta()!= null){
			bean.setCboTipoCta1(refBancarias1.getCatTiposCuenta().getCveTipoCuenta().toString());
		}
		
		if (refBancarias1.getNumCuenta() != null){
			bean.setTxtNumCuenta1(refBancarias1.getNumCuenta().toString());
		}
		
		bean.setTxtIngresosUlt1((refBancarias1.getDepositoUltMes()==null)?"":refBancarias1.getDepositoUltMes().toString());
		bean.setTxtIngresosPen1((refBancarias1.getDepositoPenMes()==null)?"":refBancarias1.getDepositoPenMes().toString());
		bean.setTxtIngresosAnt1((refBancarias1.getDepositoAntMes()==null)?"":refBancarias1.getDepositoAntMes().toString());
		bean.setTxtEgresosUlt1((refBancarias1.getRetiroUltMes()==null)?"":refBancarias1.getRetiroUltMes().toString());
		bean.setTxtEgresosPen1((refBancarias1.getRetiroPenMes()==null)?"":refBancarias1.getRetiroPenMes().toString());
		bean.setTxtEgresosAnt1((refBancarias1.getRetiroAntMes()==null)?"":refBancarias1.getRetiroAntMes().toString());		
		bean.setTxtPromedioUlt1((refBancarias1.getPromedioUltMes()==null)?"":refBancarias1.getPromedioUltMes().toString());
		bean.setTxtPromedioPen1((refBancarias1.getPromedioPenMes()==null)?"":refBancarias1.getPromedioPenMes().toString());
		bean.setTxtPromedioAnt1((refBancarias1.getPromedioAntMes()==null)?"":refBancarias1.getPromedioAntMes().toString());

		if(refBancarias2.getCatBancos() != null){
			bean.setCboBanco2(refBancarias2.getCatBancos().getIdBanco().toString());
		}
		if(refBancarias2.getCatTiposCuenta() != null){
			bean.setCboTipoCta2(refBancarias2.getCatTiposCuenta().getCveTipoCuenta().toString());
		}
		if (refBancarias2.getNumCuenta() != null){
			bean.setTxtNumCuenta2(refBancarias2.getNumCuenta().toString());
		}
		bean.setTxtIngresosUlt2((refBancarias2.getDepositoUltMes()==null)?"":refBancarias2.getDepositoUltMes().toString());
		bean.setTxtIngresosPen2((refBancarias2.getDepositoPenMes()==null)?"":refBancarias2.getDepositoPenMes().toString());
		bean.setTxtIngresosAnt2((refBancarias2.getDepositoAntMes()==null)?"":refBancarias2.getDepositoAntMes().toString());
		bean.setTxtEgresosUlt2((refBancarias2.getRetiroUltMes()==null)?"":refBancarias2.getRetiroUltMes().toString());
		bean.setTxtEgresosPen2((refBancarias2.getRetiroPenMes()==null)?"":refBancarias2.getRetiroPenMes().toString());
		bean.setTxtEgresosAnt2((refBancarias2.getRetiroAntMes()==null)?"":refBancarias2.getRetiroAntMes().toString());		
		bean.setTxtPromedioUlt2((refBancarias2.getPromedioUltMes()==null)?"":refBancarias2.getPromedioUltMes().toString());
		bean.setTxtPromedioPen2((refBancarias2.getPromedioPenMes()==null)?"":refBancarias2.getPromedioPenMes().toString());
		bean.setTxtPromedioAnt2((refBancarias2.getPromedioAntMes()==null)?"":refBancarias2.getPromedioAntMes().toString());
		
		bean.setUtilidadOperativaActualTxt((infEconomicaMoral.getUtilidadOperativaActual()==null)?"":Decora.noNumberExp(infEconomicaMoral.getUtilidadOperativaActual()));
		bean.setUtilidadOperativaAnteriorTxt((infEconomicaMoral.getUtilidadOperativaAnterior()==null)?"":Decora.noNumberExp(infEconomicaMoral.getUtilidadOperativaAnterior()));
		bean.setEbitdaTxt((infEconomicaMoral.getEbitda()==null)?"":Decora.noNumberExp(infEconomicaMoral.getEbitda()));
		bean.setBancosCortoPlazoTxt((infEconomicaMoral.getBancosCortoPlazo()==null)?"":Decora.noNumberExp(infEconomicaMoral.getBancosCortoPlazo()));
		bean.setFilialesCortoPlazoTxt((infEconomicaMoral.getFilialesCortoPlazo()==null)?"":Decora.noNumberExp(infEconomicaMoral.getFilialesCortoPlazo()));
		bean.setBancosLargoPlazoTxt((infEconomicaMoral.getBancosLargoPlazo()==null)?"":Decora.noNumberExp(infEconomicaMoral.getBancosLargoPlazo()));
		bean.setFilialesLargoPlazoTxt((infEconomicaMoral.getFilialesLargoPlazo()==null)?"":Decora.noNumberExp(infEconomicaMoral.getFilialesLargoPlazo()));
	
		
	}
	
	private void IniciaDatos(ValueObject objeto) {
		InfEconomicaMAvalBean bean = (InfEconomicaMAvalBean) objeto;
		
		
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
	}
}
