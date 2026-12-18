package finanmadrid.dominio.apertura.fisicas;

import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.InfEconomicaBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.persistencia.DAO.ProspectosFisicosDAO;
import finanmadrid.persistencia.ext.dao.InfEconomicaFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.RefBancariasExtDAO;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RefBancarias;

/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 *
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 11/06/2007
 */
@SuppressWarnings("unchecked")
public class InfEconomicaManejador extends Manejador 
{	
	private transient InfEconomicaFisicaExtDAO infEconomicaFisicaDAO = new InfEconomicaFisicaExtDAO();
	private transient RefBancariasExtDAO refBancariasDAO = new RefBancariasExtDAO();
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();

	private InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
	private RefBancarias refBancarias = new RefBancarias();
	

	public void inserta(ValueObject objeto) 
	{
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {			
			copiaDatos(objeto, infEconomicaFisica, refBancarias);
			//Verifica Accesorio InfEconomicaFisica
			List accesorio = verificaAccesorio(objeto, new Long("6"));
			if (accesorio==null || accesorio.size() == 0) { // si no existe, crea un id
				infEconomicaFisica.setIdIef(infEconomicaFisicaDAO.maxIdAccesorio());
				
				infEconomicaFisicaDAO.attachDirty(infEconomicaFisica);
				prospectoExtDAO.attachDirty(creaProspecto(objeto, new Long("6"),new Long("1"), new Long("1"), "S", 
					infEconomicaFisica.getIdIef()));
				
			} else { //si existe el accesorio extrae el id de prospecto
				infEconomicaFisica.setIdIef(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
				infEconomicaFisicaDAO.attachDirty(infEconomicaFisica);
			}
			//Verifica Accesorio refBancarias
			accesorio = verificaAccesorio(objeto, new Long("5"));
			if (accesorio==null || accesorio.size() == 0) { // si no existe, crea un id
				refBancarias.setIdRefBancaria(refBancariasDAO.maxIdAccesorio());
				refBancariasDAO.attachDirty(refBancarias);
				prospectoExtDAO.attachDirty(creaProspecto(objeto, new Long("5"), new Long("1"), new Long("1"), "S", 
					refBancarias.getIdRefBancaria()));
			} else { //si existe el accesorio extrae el id de prospecto
				refBancarias.setIdRefBancaria(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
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
			List accesorio = verificaAccesorio(objeto, new Long("6"));
			if (accesorio!=null && accesorio.size() > 0) {
				infEconomicaFisica = infEconomicaFisicaDAO
						.findById(((Prospecto) accesorio.get(0)).getId()
								.getIdAccesorio());
				//Verifica Accesorio refBancarias
				accesorio = verificaAccesorio(objeto, new Long("5"));
				if (accesorio!=null && accesorio.size() > 0) {
					refBancarias = refBancariasDAO.findById(((Prospecto) accesorio.get(0))
							.getId().getIdAccesorio());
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
	
	public List verificaAccesorio(ValueObject objeto, Long tipoAccesorio){
		InfEconomicaBean bean = (InfEconomicaBean) objeto;
		Prospecto prospecto = new Prospecto();		
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long (bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(new Long (bean.getTxtIdPersona()));
		
		return prospectoExtDAO.findByProperty(prospecto);		
	}	
	
	private void copiaDatos(ValueObject objeto, InfEconomicaFisica infEconomicaFisica, RefBancarias refBancarias) 
	{
		InfEconomicaBean bean = (InfEconomicaBean) objeto;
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
		infEconomicaFisica.setIdOrigenRecursos(new Long (bean.getCboOrigenRecursos()));
		infEconomicaFisica.setIngresoBruto(new Double(bean.getTxtBruto()));
		infEconomicaFisica.setEfirma(bean.getEfirma());
		
		
		if(infEconomicaFisica.getIdOrigenRecursos()== 10)
			infEconomicaFisica.setDetalleOrigenOtros(bean.getDetalleOrigenOtros());
		else
			infEconomicaFisica.setDetalleOrigenOtros(null);
		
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
		InfEconomicaBean bean = (InfEconomicaBean) objeto;
		
		bean.setTxtNeto(infEconomicaFisica.getIngresoFijo().toString());
		bean.setTxtFijo(infEconomicaFisica.getEgresoFijo().toString());
		bean.setTxtVariable(infEconomicaFisica.getIngresoBienRaiz().toString());
		bean.setTxtConceptoVariable(infEconomicaFisica.getIngresoBienRaizConcepto());
		bean.setTxtAlquiler(infEconomicaFisica.getEgresoBienRaiz().toString());
		bean.setTxtOtrosIngresos(infEconomicaFisica.getOtroIngreso().toString());
		bean.setTxtConceptoOtrosIngresos(infEconomicaFisica.getIngresoOtroConcepto());
		bean.setCboVehiculoPropio(infEconomicaFisica.getVehiculoSn());
		bean.setTxtModeloAnio(infEconomicaFisica.getVehiculoModelo());
		bean.setTxtPatrimonio(infEconomicaFisica.getPatrimonio().toString());
		bean.setTxtConceptoPatrimonio(infEconomicaFisica.getPatrimonioConcepto());
		//asigna valores para origen de recursos
		bean.setIdOrigenRecursos(infEconomicaFisica.getIdOrigenRecursos());
		bean.setCboOrigenRecursos(bean.getIdOrigenRecursos().toString());
		bean.setDetalleOrigenOtros(infEconomicaFisica.getDetalleOrigenOtros());
		bean.setTxtBruto(infEconomicaFisica.getIngresoBruto().toString());
		bean.setEfirma(infEconomicaFisica.getEfirma());
		if(refBancarias != null)
		{
			if(refBancarias.getCatBancos() != null)
				bean.setCboBanco(refBancarias.getCatBancos().getIdBanco().toString());
			if(refBancarias.getCatTiposCuenta() != null)
				bean.setCboTipoCta(refBancarias.getCatTiposCuenta().getCveTipoCuenta().toString());
			if (refBancarias.getNumCuenta()!=null)
				bean.setTxtNumCuenta(refBancarias.getNumCuenta().toString());
			else
				bean.setTxtNumCuenta("");
			bean.setTxtEgresosUlt((refBancarias.getRetiroUltMes()==null?"":refBancarias.getRetiroUltMes().toString()));
			bean.setTxtEgresosPen((refBancarias.getRetiroPenMes()==null?"":refBancarias.getRetiroPenMes().toString()));
			bean.setTxtEgresosAnt((refBancarias.getRetiroAntMes()==null?"":refBancarias.getRetiroAntMes().toString()));		
			bean.setTxtIngresosUlt((refBancarias.getDepositoUltMes()==null?"":refBancarias.getDepositoUltMes().toString()));
			bean.setTxtIngresosPen((refBancarias.getDepositoPenMes()==null?"":refBancarias.getDepositoPenMes().toString()));
			bean.setTxtIngresosAnt((refBancarias.getDepositoAntMes()==null?"":refBancarias.getDepositoAntMes().toString()));		
			bean.setTxtPromedioUlt((refBancarias.getPromedioUltMes()==null?"":refBancarias.getPromedioUltMes().toString()));
			bean.setTxtPromedioPen((refBancarias.getPromedioPenMes()==null?"":refBancarias.getPromedioPenMes().toString()));
			bean.setTxtPromedioAnt((refBancarias.getPromedioAntMes()==null?"":refBancarias.getPromedioAntMes().toString()));
		}
	}
	
	private void IniciaDatos(ValueObject objeto) 
	{
		InfEconomicaBean bean = (InfEconomicaBean) objeto;
		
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
		bean.setDetalleOrigenOtros("");
		bean.setIdOrigenRecursos(1L);
		
		bean.setTxtBruto("0");
	}
	
	private Prospecto creaProspecto(ValueObject objeto, Long tipoAccesorio, Long idRol, Long tipoPersona, String Activo, 
		Long idAccesorio) 
	{		
		InfEconomicaBean bean = (InfEconomicaBean) objeto;
		Prospecto prospecto = new Prospecto();		
		prospecto.setId(new ProspectoId());
		prospecto.getId().setCatAccesorios(new CatAccesorios());
		prospecto.getId().getCatAccesorios().setTipoAccesorio(tipoAccesorio);
		prospecto.getId().setCatPersonas(new CatPersonas());
		prospecto.getId().getCatPersonas().setTipoPersona(tipoPersona);
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(idRol);
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long (bean.getTxtIdProsOper()));
		prospecto.getId().setIdPersona(new Long (bean.getTxtIdPersona()));
		prospecto.getId().setIdAccesorio(idAccesorio);
		prospecto.setStatusActivo(Activo);		
		return prospecto;
	}
	
	public String getCveVivienda(ValueObject objecto)
	{
		ProspectosFisicosDAO prospectosFisicosDAO = new ProspectosFisicosDAO();
		ProspectosFisicos prospectosFisicos = new ProspectosFisicos();
		List<Prospecto> accesorios = verificaAccesorio(objecto, new Long("4"));
		for(Prospecto accesorio : accesorios) 
		{
			prospectosFisicos = prospectosFisicosDAO.findById(accesorio.getId().getIdAccesorio());
			if(prospectosFisicos != null && prospectosFisicos.getCatSituacionVivienda() != null)
				return prospectosFisicos.getCatSituacionVivienda().getCveVivienda() + "";
		}		
	    return "";			
	}

}