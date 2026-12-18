package finanmadrid.dominio.apertura.fisicas.aval;

import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.pfisicas.aval.InfEconomicaAvalBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.DAO.ProspectosFisicosDAO;
import finanmadrid.persistencia.ext.dao.InfEconomicaFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.RefBancariasExtDAO;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RefBancarias;

/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 *
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 24/07/2007
 * 		jbalderas 20081009
 */
public class InfEconomicaAvalManejador extends Manejador {
	
	private transient InfEconomicaFisicaExtDAO infEconomicaFisicaDAO = new InfEconomicaFisicaExtDAO();
	private transient RefBancariasExtDAO refBancariasDAO = new RefBancariasExtDAO();
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();

	private InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
	private RefBancarias refBancarias = new RefBancarias();
	

	public void inserta(ValueObject objeto) {
		copiaDatos(objeto, infEconomicaFisica, refBancarias);
		if(infEconomicaFisica.getIngresoBruto()==null)
			infEconomicaFisica.setIngresoBruto(new Double("0.0"));
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {			
			//Verifica Accesorio InfEconomicaFisica
			List accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaAvalBean)objeto,6L,2L);
			if (accesorio==null || accesorio.size() == 0) { // si no existe, crea un id
				infEconomicaFisica.setIdIef(infEconomicaFisicaDAO.maxIdAccesorio());
				infEconomicaFisicaDAO.attachDirty(infEconomicaFisica);
				prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((InfEconomicaAvalBean)objeto, 6L, 2L,1L, "S", 
					infEconomicaFisica.getIdIef()));
			} else { //si existe el accesorio extrae el id de prospecto
				infEconomicaFisica.setIdIef(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
				infEconomicaFisicaDAO.attachDirty(infEconomicaFisica);
			}
			//Verifica Accesorio refBancarias
			accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaAvalBean)objeto,5L,2L);
			if (accesorio==null || accesorio.size() == 0) { // si no existe, crea un id
				refBancarias.setIdRefBancaria(refBancariasDAO.maxIdAccesorio());
				refBancariasDAO.attachDirty(refBancarias);
				prospectoExtDAO.attachDirty(prospectoExtDAO.creaProspecto((InfEconomicaAvalBean)objeto, 5L,2L, 1L, "S", 
					refBancarias.getIdRefBancaria()));
			} else { //si existe el accesorio extrae el id de prospecto
				refBancarias.setIdRefBancaria(((Prospecto) accesorio.get(0))
						.getId().getIdAccesorio());
				refBancariasDAO.attachDirty(refBancarias);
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
			//Verifica Accesorio InfEconomicaFisica
			List accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaAvalBean)objeto, 6L,2L);
			if (accesorio!=null && accesorio.size() > 0) {
				infEconomicaFisica = infEconomicaFisicaDAO
						.findById(((Prospecto) accesorio.get(0)).getId()
								.getIdAccesorio());
				//Verifica Accesorio refBancarias
				accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaAvalBean)objeto, 5L,2L);
				if (accesorio!=null && accesorio.size() > 0) {
					refBancarias = refBancariasDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
				}
				cargaDatos(objeto, infEconomicaFisica, refBancarias);
			} else {
				IniciaDatos(objeto);
			}
		}catch (Exception e) {
			catalogaError(e);
		} finally {
			session.close();
		}
	}
	
	
	private void copiaDatos(ValueObject objeto, InfEconomicaFisica infEconomicaFisica, RefBancarias refBancarias) 
	{
		InfEconomicaAvalBean bean = (InfEconomicaAvalBean) objeto;
		infEconomicaFisica.setIngresoFijo(new Double(bean.getTxtNeto()));
		infEconomicaFisica.setEgresoFijo(new Double(bean.getTxtFijo()));
		infEconomicaFisica.setIngresoBienRaiz(new Double(bean.getTxtVariable()));
		infEconomicaFisica.setIngresoBienRaizConcepto(bean.getTxtConceptoVariable());
		infEconomicaFisica.setEgresoBienRaiz(new Double(bean.getTxtAlquiler()));
		infEconomicaFisica.setOtroIngreso(new Double(bean.getTxtOtrosIngresos()));
		infEconomicaFisica.setIngresoOtroConcepto(bean.getTxtConceptoOtrosIngresos());
		infEconomicaFisica.setVehiculoSn(bean.getCboVehiculoPropio());
		infEconomicaFisica.setVehiculoModelo(bean.getTxtModeloAnio());
		infEconomicaFisica.setPatrimonio(new Double(bean.getTxtPatrimonio()));
		infEconomicaFisica.setPatrimonioConcepto(bean.getTxtConceptoPatrimonio());
		infEconomicaFisica.setEfirma(bean.getEfirma());
		
		infEconomicaFisica.setIdOrigenRecursos(new Long (bean.getCboOrigenRecursos()));
		if(infEconomicaFisica.getIdOrigenRecursos()== 10)
			infEconomicaFisica.setDetalleOrigenOtros(bean.getDetalleOrigenOtros());
		else
			infEconomicaFisica.setDetalleOrigenOtros(null);
		
		infEconomicaFisica.setIngresoBruto((bean.getTxtBruto()==null?0.0: Parser.mkDouble(bean.getTxtBruto())));
		
		if(bean.getCboBanco()!=null&&!bean.getCboBanco().equals(""))
		{
			refBancarias.setCatBancos(new CatBancos());
			refBancarias.getCatBancos().setIdBanco(new Long(bean.getCboBanco()));
		}
			
		if(bean.getCboTipoCta()!=null&&!bean.getCboTipoCta().equals(""))
		{
			refBancarias.setCatTiposCuenta(new CatTiposCuenta());
			refBancarias.getCatTiposCuenta().setCveTipoCuenta(new Long(bean.getCboTipoCta()));
		}
					
		refBancarias.setNumCuenta(bean.getTxtNumCuenta());
		refBancarias.setDepositoUltMes(new Double(bean.getTxtIngresosUlt()));
		refBancarias.setDepositoPenMes(new Double(bean.getTxtIngresosPen()));
		refBancarias.setDepositoAntMes(new Double(bean.getTxtIngresosAnt()));		
		refBancarias.setRetiroUltMes(new Double(bean.getTxtEgresosUlt()));
		refBancarias.setRetiroPenMes(new Double(bean.getTxtEgresosPen()));
		refBancarias.setRetiroAntMes(new Double(bean.getTxtEgresosAnt()));
		refBancarias.setPromedioUltMes(new Double(bean.getTxtPromedioUlt()));
		refBancarias.setPromedioPenMes(new Double(bean.getTxtPromedioPen()));
		refBancarias.setPromedioAntMes(new Double(bean.getTxtPromedioAnt()));		
	}
	
	private void cargaDatos(ValueObject objeto, InfEconomicaFisica infEconomicaFisica, RefBancarias refBancarias) 
	{
		InfEconomicaAvalBean bean = (InfEconomicaAvalBean) objeto;
		if(infEconomicaFisica != null)
		{
			bean.setTxtNeto(infEconomicaFisica.getIngresoFijo() + "");
			bean.setTxtFijo(infEconomicaFisica.getEgresoFijo()+ "");
			bean.setTxtVariable(infEconomicaFisica.getIngresoBienRaiz()+ "");
			bean.setTxtConceptoVariable(infEconomicaFisica.getIngresoBienRaizConcepto());
			bean.setTxtAlquiler(infEconomicaFisica.getEgresoBienRaiz()+ "");
			bean.setTxtOtrosIngresos(infEconomicaFisica.getOtroIngreso()+ "");
			bean.setTxtConceptoOtrosIngresos(infEconomicaFisica.getIngresoOtroConcepto());
			bean.setCboVehiculoPropio(infEconomicaFisica.getVehiculoSn());
			bean.setTxtModeloAnio(infEconomicaFisica.getVehiculoModelo());
			bean.setTxtPatrimonio(infEconomicaFisica.getPatrimonio()+ "");
			bean.setTxtConceptoPatrimonio(infEconomicaFisica.getPatrimonioConcepto());
			bean.setEfirma(infEconomicaFisica.getEfirma());
			//asigna valores para origen de recursos
			bean.setIdOrigenRecursos(infEconomicaFisica.getIdOrigenRecursos());
			bean.setCboOrigenRecursos(bean.getIdOrigenRecursos().toString());
			bean.setDetalleOrigenOtros(infEconomicaFisica.getDetalleOrigenOtros());
			
			bean.setTxtBruto((infEconomicaFisica.getIngresoBruto()==null?"":infEconomicaFisica.getIngresoBruto().toString()));
			
		}
		bean.setTxtNumCuenta("");
		if(refBancarias != null)
		{
			if(refBancarias.getCatBancos() != null)
				bean.setCboBanco(refBancarias.getCatBancos().getIdBanco()+ "");
			if(refBancarias.getCatTiposCuenta() != null)
				bean.setCboTipoCta(refBancarias.getCatTiposCuenta().getCveTipoCuenta()+ "");
			if (Parser.isCad(refBancarias.getNumCuenta()))
				bean.setTxtNumCuenta(refBancarias.getNumCuenta());
			bean.setTxtEgresosUlt(refBancarias.getRetiroUltMes()+ "");
			bean.setTxtEgresosPen(refBancarias.getRetiroPenMes()+ "");
			bean.setTxtEgresosAnt(refBancarias.getRetiroAntMes()+ "");		
			bean.setTxtIngresosUlt(refBancarias.getDepositoUltMes()+ "");
			bean.setTxtIngresosPen(refBancarias.getDepositoPenMes()+ "");
			bean.setTxtIngresosAnt(refBancarias.getDepositoAntMes()+ "");
			bean.setTxtPromedioUlt(refBancarias.getPromedioUltMes()+ "");
			bean.setTxtPromedioPen(refBancarias.getPromedioPenMes()+ "");
			bean.setTxtPromedioAnt(refBancarias.getPromedioAntMes()+ "");
		}
	}
	
	private void IniciaDatos(ValueObject objeto) {
		InfEconomicaAvalBean bean = (InfEconomicaAvalBean) objeto;
		
		bean.setTxtNeto("0");
		bean.setTxtFijo("0");
		bean.setTxtVariable("0");
		bean.setTxtConceptoVariable("");
		bean.setTxtAlquiler("0");
		bean.setTxtOtrosIngresos("0");
		bean.setTxtConceptoOtrosIngresos("");
		bean.setCboVehiculoPropio("N");
		bean.setTxtModeloAnio("");
		bean.setTxtPatrimonio("0");
		bean.setTxtConceptoPatrimonio("");
		
		bean.setCboBanco("-1");
		bean.setCboTipoCta("-1");
		bean.setTxtNumCuenta("");
		bean.setTxtEgresosUlt("0");
		bean.setTxtEgresosPen("0");
		bean.setTxtEgresosAnt("0");
		bean.setTxtIngresosUlt("0");
		bean.setTxtIngresosPen("0");
		bean.setTxtIngresosAnt("0");
		bean.setTxtPromedioUlt("0");
		bean.setTxtPromedioPen("0");
		bean.setTxtPromedioAnt("0");		
	}
		
	public String getCveVivienda(ValueObject objecto)
	{
		String cveVivienda = "";
		ProspectosFisicosDAO prospectosFisicosDAO = new ProspectosFisicosDAO();
		ProspectosFisicos prospectosFisicos = new ProspectosFisicos();
		List<Prospecto> accesorios = prospectoExtDAO.verificaAccesorio((InfEconomicaAvalBean)objecto,4L,2L);
		for(Prospecto accesorio : accesorios) 
		{
			prospectosFisicos = prospectosFisicosDAO.findById(accesorio.getId().getIdAccesorio());
			if(prospectosFisicos != null && prospectosFisicos.getCatSituacionVivienda() != null)
				cveVivienda = prospectosFisicos.getCatSituacionVivienda().getCveVivienda()+ "";
		}		
	    return cveVivienda;			
	}

}
