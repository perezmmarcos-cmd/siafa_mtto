package finanmadrid.dominio.apertura;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.solicitud.fisica.ConyugeBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.forms.apertura.pfisicas.DatosConyugeForm;
import finanmadrid.persistencia.DAO.CatTiposContratoDAO;
import finanmadrid.persistencia.ext.dao.EmpleosExtDAO;
import finanmadrid.persistencia.ext.dao.FisicasExtDAO;
import finanmadrid.persistencia.ext.dao.InfEconomicaFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosFisicosExtDAO;
import finanmadrid.persistencia.pojo.CatActividades;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatProfesiones;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 *
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 11/06/2007
 * 		20080526 jbalderas
 * 		20081029 jbalderas  
 */
//@SuppressWarnings("unchecked")
public class DatosConyugeManejador extends AccessManejador 
{	
	private transient FisicasExtDAO fisicasDAO = new FisicasExtDAO();
	private transient ProspectosFisicosExtDAO prospectosFisicosDAO = new ProspectosFisicosExtDAO();
	private transient EmpleosExtDAO empleosDAO = new EmpleosExtDAO();
	private transient InfEconomicaFisicaExtDAO infEconomicaFisicaDAO = new InfEconomicaFisicaExtDAO();
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
	private transient CatTiposContratoDAO catTiposContratoExtDAO = new CatTiposContratoDAO();
	private Fisicas fisicas = new Fisicas();
	private ProspectosFisicos prospectosFisicos = new ProspectosFisicos();
	private Empleos empleos = new Empleos();
	private InfEconomicaFisica infEconomicaFisica = new InfEconomicaFisica();
	private List<Prospecto> accDeath = new ArrayList<Prospecto>();
	
	private void mkConyDB(DatosConyugeForm bean)
	{
		if(bean.getConyuge() == null)
			bean.setConyuge(new ConyugeBean());
		// Verifica si existe el conyuge
		List<Prospecto> accesorio = mkAccessTPO(18L, bean.getProspectoOperacion(), 1L); 
			//verificaConyuge(objeto);
		if (accesorio !=null && accesorio.size() > 0) 
		{ 
			bean.getConyuge().setAccCony((Prospecto) accesorio.get(0));
			bean.getConyuge().setFisicas(fisicasDAO.findById(bean.getConyuge().getAccCony().getId().getIdAccesorio())); 				
		}
		if(bean.getConyuge().getFisicas() == null)
		{
			List<Fisicas> conys = fisicasDAO.findByRfc(bean.getTxtRFC());
			for(Fisicas cn : conys)
			{
				bean.getConyuge().setFisicas(cn);
			}
			return;
		}	
		
		// Verifica Accesorio Empleo del conyuge
		accesorio = prospectoExtDAO.verificaAccesorio(
			bean.getProspectoOperacion().getIdProsOper(), 
			AperturaConstantes.TipoAccesorio.EMPLEO.getIdLong(), 
			bean.getConyuge().getFisicas().getIdPersona());
		if (accesorio != null && accesorio.size() > 0) 
		{
			bean.getConyuge().setAccEmpleo((Prospecto) accesorio.get(0));
			bean.getConyuge().setEmpleos(empleosDAO.findById(bean.getConyuge().getAccEmpleo().getId().getIdAccesorio()));
		}
		
		// Verifica Accesorio ProspectosFisicos
		accesorio = prospectoExtDAO.verificaAccesorio(bean.getProspectoOperacion().getIdProsOper(),AperturaConstantes.TipoAccesorio.PROSPECTO_FISICO.getIdLong(),bean.getConyuge().getFisicas().getIdPersona());
		if (accesorio != null && accesorio.size() > 0) { 
			bean.getConyuge().setAccProsFisico((Prospecto) accesorio.get(0));
			bean.getConyuge().setProspectosFisicos(prospectosFisicosDAO.findById(bean.getConyuge().getAccProsFisico().getId().getIdAccesorio()));
		}
		
		accesorio = prospectoExtDAO.verificaAccesorio(
			bean.getProspectoOperacion().getIdProsOper(), 
			AperturaConstantes.TipoAccesorio.INFORMACION_ECONOMICA_FISICA.getIdLong(), 
			bean.getConyuge().getFisicas().getIdPersona());
		if (accesorio != null && accesorio.size() > 0) 
		{ 
			bean.getConyuge().setAccInfEconFisica((Prospecto) accesorio.get(0));
			bean.getConyuge().setInfEconomicaFisica(infEconomicaFisicaDAO.findById(
					bean.getConyuge().getAccInfEconFisica().getId().getIdAccesorio()));
		}
		
		if(!(bean.getTxtRFC().equals(bean.getConyuge().getFisicas().getRfc())))
		{
			bean.getConyuge().setFisicas(null);
			accDeath.add(bean.getConyuge().getAccCony());
			bean.getConyuge().setAccCony(null);
			
			if(bean.getConyuge().getAccEmpleo()!= null)
			{
				accDeath.add(bean.getConyuge().getAccEmpleo());
				bean.getConyuge().setAccEmpleo(null);
			}	
			if(bean.getConyuge().getAccProsFisico()!= null)
			{
				accDeath.add(bean.getConyuge().getAccProsFisico());
				bean.getConyuge().setAccProsFisico(null);
			}
			if(bean.getConyuge().getAccInfEconFisica()!= null)
			{
				accDeath.add(bean.getConyuge().getAccInfEconFisica());
				bean.getConyuge().setAccInfEconFisica(null);
			}
				
			List<Fisicas> conys = (List<Fisicas>) fisicasDAO.findByRfc(bean.getTxtRFC());
			for(Fisicas cn : conys)
			{
				bean.getConyuge().setFisicas(cn);
				bean.getConyuge().getAccCony().getId().setIdAccesorio(bean.getConyuge().getFisicas().getIdPersona());
				if(bean.getConyuge().getAccEmpleo()!= null)
					bean.getConyuge().getAccEmpleo().getId().setIdPersona(bean.getConyuge().getFisicas().getIdPersona());
				if(bean.getConyuge().getAccProsFisico()!= null)
					bean.getConyuge().getAccProsFisico().getId().setIdPersona(bean.getConyuge().getFisicas().getIdPersona());
				if(bean.getConyuge().getAccInfEconFisica()!= null)
					bean.getConyuge().getAccInfEconFisica().getId().setIdPersona(bean.getConyuge().getFisicas().getIdPersona());
			}
		}
	}
	
	private void setConyDB(DatosConyugeForm bean)
	{
		if (bean.getConyuge().getFisicas().getIdPersona() == null)
		{ // si no existe, busca en clientes
			bean.getConyuge().getFisicas().setIdPersona(fisicasDAO.maxId());
		}
		if(bean.getConyuge().getAccCony()== null)
		{
			bean.getConyuge().setAccCony(prospectoExtDAO.creaProspecto(
					bean.getProspectoOperacion().getIdProsOper(), 
					bean.getIdOwner(), 
					AperturaConstantes.TipoAccesorio.CONYUGE.getIdLong(), 
					AperturaConstantes.Rol.TITULAR.getIdLong(), 
					SiafaConstantes.TipoPersona.FISICA.getId(), 
					SiafaConstantes.ACTIVO,
					bean.getConyuge().getFisicas().getIdPersona()));
		}
		
		if(bean.getConyuge().getEmpleos().getIdEmpleo() == null) 
		{
			bean.getConyuge().getEmpleos().setIdEmpleo(empleosDAO.maxId());
		}
		if(bean.getConyuge().getAccEmpleo()==null)
		{
			bean.getConyuge().setAccEmpleo(prospectoExtDAO.creaProspecto(
					//idPersona, 	tipoAccesorio, 	idRol, 			tipoPersona, 	Activo, 		idAccesorio, 	idProsOper
					//idProsOper, 	idPersona, 		tipoAccesorio, 	idRol, 			tipoPersona, 	Activo, 		idAccesorio
				bean.getProspectoOperacion().getIdProsOper(),
				bean.getConyuge().getFisicas().getIdPersona(),
				AperturaConstantes.TipoAccesorio.EMPLEO.getIdLong(), 
				AperturaConstantes.Rol.CONYUGE.getIdLong(),
				SiafaConstantes.TipoPersona.FISICA.getId(), 
				SiafaConstantes.ACTIVO, 
				bean.getConyuge().getEmpleos().getIdEmpleo()));
		}
		if (bean.getConyuge().getProspectosFisicos().getIdProsFisico() == null) 
		{ 
//			bean.getConyuge().getProspectosFisicos().setIdProsFisico(prospectosFisicosDAO.maxIdAccesorio());
			bean.getConyuge().setAccProsFisico(prospectoExtDAO.creaProspecto(
				bean.getProspectoOperacion().getIdProsOper(),
				bean.getConyuge().getFisicas().getIdPersona(),
				AperturaConstantes.TipoAccesorio.PROSPECTO_FISICO.getIdLong(),
				AperturaConstantes.Rol.CONYUGE.getIdLong(),
				SiafaConstantes.TipoPersona.FISICA.getId(), 
				SiafaConstantes.ACTIVO, 
				bean.getConyuge().getProspectosFisicos().getIdProsFisico()));
		}
		if(bean.getConyuge().getAccProsFisico()==null)
		{
			bean.getConyuge().setAccProsFisico(prospectoExtDAO.creaProspecto(
				bean.getProspectoOperacion().getIdProsOper(),
				bean.getConyuge().getFisicas().getIdPersona(),
				AperturaConstantes.TipoAccesorio.PROSPECTO_FISICO.getIdLong(),
				AperturaConstantes.Rol.CONYUGE.getIdLong(), 
				SiafaConstantes.TipoPersona.FISICA.getId(), 
				SiafaConstantes.ACTIVO, 
				bean.getConyuge().getProspectosFisicos().getIdProsFisico()));
		}
		
		if (bean.getConyuge().getInfEconomicaFisica().getIdIef() == null) 
		{ 
			bean.getConyuge().getInfEconomicaFisica().setIdIef(infEconomicaFisicaDAO.maxIdAccesorio());
			bean.getConyuge().setAccInfEconFisica(prospectoExtDAO.creaProspecto(
				bean.getProspectoOperacion().getIdProsOper(),
				bean.getConyuge().getFisicas().getIdPersona(),
				AperturaConstantes.TipoAccesorio.INFORMACION_ECONOMICA_FISICA.getIdLong(),
				AperturaConstantes.Rol.CONYUGE.getIdLong(), 
				SiafaConstantes.TipoPersona.FISICA.getId(), 
				SiafaConstantes.ACTIVO,
				bean.getConyuge().getInfEconomicaFisica().getIdIef()));
		}		
		if(bean.getConyuge().getAccInfEconFisica()==null)
		{
			bean.getConyuge().setAccInfEconFisica(prospectoExtDAO.creaProspecto(
				bean.getProspectoOperacion().getIdProsOper(),
				bean.getConyuge().getFisicas().getIdPersona(),
				AperturaConstantes.TipoAccesorio.INFORMACION_ECONOMICA_FISICA.getIdLong(),
				AperturaConstantes.Rol.CONYUGE.getIdLong(),
				SiafaConstantes.TipoPersona.FISICA.getId(), 
				SiafaConstantes.ACTIVO,
				bean.getConyuge().getInfEconomicaFisica().getIdIef()));
		}
	}
	
	public void inserta(ValueObject objeto)
	{
		DatosConyugeForm bean = (DatosConyugeForm) objeto;
		if (validaFecha(bean))
		{
		//FisicaBean cony = new FisicaBean();
		//cony.setFisica(new Fisicas());
		//cony.getFisica().setIdPersona(Parser.mkLong(((DatosConyugeForm)objeto).getIdPersona()));
		mkConyDB(bean);
		copiaDatos(objeto);
		
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try
		{
			setConyDB(bean);
			for(Prospecto acc : accDeath)
			{
				prospectoExtDAO.delete(acc,session);
			}
			
			Fisicas fisica = bean.getConyuge().getFisicas();
			
			if(fisica.getCatClavesBanxico() == null){
				fisica.setActividad(2);
				CatClavesBanxico cbx = fisicasDAO.getClaveBanxico(0L);
				fisica.setCatClavesBanxico(cbx);
			}
			
			fisicasDAO.attachDirty(fisica);
			prospectoExtDAO.attachDirty(bean.getConyuge().getAccCony());
			if(bean.getConyuge().getEmpleos() != null){
				bean.getConyuge().getEmpleos().setMesesLaborados(0L);
			}
			empleosDAO.attachDirty(bean.getConyuge().getEmpleos());
			prospectoExtDAO.attachDirty(bean.getConyuge().getAccEmpleo());
			prospectosFisicosDAO.attachDirty(bean.getConyuge().getProspectosFisicos());
			bean.getConyuge().getAccProsFisico().getId().setIdAccesorio(bean.getConyuge().getProspectosFisicos().getIdProsFisico());
			prospectoExtDAO.attachDirty(bean.getConyuge().getAccProsFisico());
			infEconomicaFisicaDAO.attachDirty(bean.getConyuge().getInfEconomicaFisica());
			prospectoExtDAO.attachDirty(bean.getConyuge().getAccInfEconFisica());

			tx.commit();
		}catch(Exception e){
			e.printStackTrace();
			tx.rollback();
			catalogaError(e);
		}finally{ 
			session.close();
		}
	  }else {
		  bean.setMsg("Verifique la Fechas de Inicio o Fecha de Contrato Actual, no puede ser mayor a Hoy ");
	  }
	}
	
	public void carga(ValueObject objeto) {
		DatosConyugeForm bean = (DatosConyugeForm)objeto;
		//Verifica si existe el conyuge
		List<Prospecto> accesorio = mkAccessTPO(
			AperturaConstantes.TipoAccesorio.CONYUGE.getIdLong(), 
			bean.getProspectoOperacion().getIdProsOper(), 
			AperturaConstantes.Rol.TITULAR.getIdLong());
			//verificaConyuge(objeto);
		if (accesorio != null && accesorio.size() > 0) { 
			fisicas = fisicasDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
			// Verifica Accesorio Empleo del conyuge
			accesorio = prospectoExtDAO.verificaAccesorio(
				bean.getProspectoOperacion().getIdProsOper(), 
				AperturaConstantes.TipoAccesorio.EMPLEO.getIdLong(), 
				fisicas.getIdPersona());
			if (accesorio != null && accesorio.size() > 0) {
				empleos = empleosDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
			}

			// Verifica Accesorio ProspectosFisicos
			accesorio = prospectoExtDAO.verificaAccesorio(
				bean.getProspectoOperacion().getIdProsOper(),
				AperturaConstantes.TipoAccesorio.PROSPECTO_FISICO.getIdLong(), 
				fisicas.getIdPersona());
			if (accesorio != null && accesorio.size() > 0) {
				prospectosFisicos = prospectosFisicosDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
			}

			// Verifica Accesorio InfEconomicaFisica
			accesorio = prospectoExtDAO.verificaAccesorio(
				bean.getProspectoOperacion().getIdProsOper(), 
				AperturaConstantes.TipoAccesorio.INFORMACION_ECONOMICA_FISICA.getIdLong(), 
				fisicas.getIdPersona());
			if (accesorio != null && accesorio.size() > 0) {
				infEconomicaFisica = infEconomicaFisicaDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
			}			
			cargaDatos(objeto, fisicas, prospectosFisicos, empleos, infEconomicaFisica);
		} else {
			iniciaDatos(objeto);
		}
	}

	private void copiaDatos(ValueObject objeto) 
	{
		DatosConyugeForm bean = (DatosConyugeForm) objeto;
		if(bean.getConyuge().getFisicas() == null)
			bean.getConyuge().setFisicas(new Fisicas());
		bean.getConyuge().getFisicas().setNombre(bean.getTxtNombre());
		bean.getConyuge().getFisicas().setMaterno(bean.getTxtMaterno());
		bean.getConyuge().getFisicas().setPaterno(bean.getTxtPaterno());
		bean.getConyuge().getFisicas().setFechaNacimiento(Parser.mkDate(bean.getTxtFechaNacimiento()));
		bean.getConyuge().getFisicas().setRfc(bean.getTxtRFC());
		if(bean.getConyuge().getEmpleos() == null)
			bean.getConyuge().setEmpleos(new Empleos());
		bean.getConyuge().getEmpleos().setNombre(bean.getTxtEmpresa());
		bean.getConyuge().getEmpleos().setPuesto(bean.getTxtPuesto());		
		bean.getConyuge().getEmpleos().setGiro(bean.getTxtActEmpresa());
		bean.getConyuge().getEmpleos().setCatTiposContrato(null);
		Long id = Parser.mkLong(bean.getCboTipoContrato());
		if(id !=null)
		{	
			bean.getConyuge().getEmpleos().setCatTiposContrato(catTiposContratoExtDAO.findById(id));
		}		
		bean.getConyuge().getEmpleos().setCatActividades(null);
		if(bean.getCboGiroEmpresa()!=null && !bean.getCboGiroEmpresa().equals("0"))
		{
			bean.getConyuge().getEmpleos().setCatActividades(new CatActividades());
			bean.getConyuge().getEmpleos().getCatActividades().setCveActividad(new Long(bean.getCboGiroEmpresa()));
		}		
		bean.getConyuge().getEmpleos().setAniosLaborados(new Long("0"));
		if(bean.getConyuge().getProspectosFisicos() == null)
			bean.getConyuge().setProspectosFisicos(new ProspectosFisicos());
		bean.getConyuge().getProspectosFisicos().setCatProfesiones(new CatProfesiones());
		bean.getConyuge().getProspectosFisicos().getCatProfesiones().setCveProfesion(new Long(bean.getCboProfesion()));
		if(bean.getTxtInicioLaboral()!=null && !bean.getTxtInicioLaboral().equals("")){
			bean.getConyuge().getProspectosFisicos().setInicioLaboral(Parser.mkDate(bean.getTxtInicioLaboral()));	
		}
		if(bean.getTxtContratoAct()!=null && !bean.getTxtContratoAct().equals("")){
			bean.getConyuge().getProspectosFisicos().setContratoActual(Parser.mkDate(bean.getTxtContratoAct()));			
		}	
		bean.getConyuge().getProspectosFisicos().setSexo("M");	

		if(bean.getConyuge().getInfEconomicaFisica() == null)
			bean.getConyuge().setInfEconomicaFisica(new InfEconomicaFisica());
		bean.getConyuge().getInfEconomicaFisica().setIngresoFijo(new Double(bean.getTxtIngresosFijos()));
		bean.getConyuge().getInfEconomicaFisica().setIngresoBienRaiz(new Double(bean.getTxtIngresosVariables()));
		bean.getConyuge().getInfEconomicaFisica().setIngresoBienRaizConcepto(bean.getTxtConceptoVariables());
		bean.getConyuge().getInfEconomicaFisica().setOtroIngreso(new Double(bean.getTxtOtrosIngresos()));
		bean.getConyuge().getInfEconomicaFisica().setIngresoOtroConcepto(bean.getTxtConceptoOtrosIngresos());		
	}
	
	private void cargaDatos(ValueObject objeto, Fisicas fisicas, ProspectosFisicos prospectosFisicos, Empleos empleos, InfEconomicaFisica infEconomicaFisica) 
	{
		DatosConyugeForm bean = (DatosConyugeForm) objeto;	
		
		bean.setTxtNombre(fisicas.getNombre());
		bean.setTxtMaterno(fisicas.getMaterno());
		bean.setTxtPaterno(fisicas.getPaterno());
		bean.setTxtFechaNacimiento(Parser.shDate(fisicas.getFechaNacimiento()));
		bean.setTxtRFC(fisicas.getRfc());

		bean.setTxtEmpresa(empleos.getNombre());
		bean.setTxtPuesto(empleos.getPuesto());
		if(empleos.getCatActividades()!=null){
//			bean.setDescGiroEmpresa(empleos.getCatActividades().getDescripcion());
			bean.setCboGiroEmpresa(empleos.getCatActividades().getCveActividad().toString());
		}		
		bean.setTxtActEmpresa(empleos.getGiro());
		if(empleos.getCatTiposContrato() != null){
			bean.setCboTipoContrato(empleos.getCatTiposContrato().getCveContrato().toString());
//			bean.setDesTipoContrato(empleos.getCatTiposContrato().getDescripcion());
		}
			
		if(prospectosFisicos.getCatProfesiones() != null){
//			bean.setDescProfesion(prospectosFisicos.getCatProfesiones().getDescripcion());
			bean.setCboProfesion(prospectosFisicos.getCatProfesiones().getCveProfesion().toString());
		}
		if(prospectosFisicos.getInicioLaboral()!=null && !prospectosFisicos.getInicioLaboral().equals("")){
			bean.setTxtInicioLaboral(Parser.shDate(prospectosFisicos.getInicioLaboral()));
		}
		if(prospectosFisicos.getContratoActual()!=null && !prospectosFisicos.getContratoActual().equals("")){
			bean.setTxtContratoAct(Parser.shDate(prospectosFisicos.getContratoActual()));			
		}
		if(infEconomicaFisica != null)
		{
			if(infEconomicaFisica.getIngresoFijo() != null)
				bean.setTxtIngresosFijos(infEconomicaFisica.getIngresoFijo().toString());
			if(infEconomicaFisica.getIngresoBienRaiz() != null)
				bean.setTxtIngresosVariables(infEconomicaFisica.getIngresoBienRaiz().toString());
			bean.setTxtConceptoVariables(infEconomicaFisica.getIngresoBienRaizConcepto());
			if(infEconomicaFisica.getOtroIngreso() != null)
				bean.setTxtOtrosIngresos(infEconomicaFisica.getOtroIngreso().toString());
			bean.setTxtConceptoOtrosIngresos(infEconomicaFisica.getIngresoOtroConcepto());
		}		
	}
	
	private void iniciaDatos(ValueObject objeto) {
		DatosConyugeForm bean = (DatosConyugeForm) objeto;

		bean.setTxtIngresosFijos("0");
		bean.setTxtIngresosVariables("0");
		bean.setTxtOtrosIngresos("0");
	}

	public String getNowDate()
	{	
		SimpleDateFormat sFormat = new SimpleDateFormat("yyyyMMdd");
	    return sFormat.format(Calendar.getInstance().getTime());			
	}
	
	private Boolean validaFecha(ValueObject obj){
		DatosConyugeForm bean = (DatosConyugeForm) obj;
		Calendar calendario = new GregorianCalendar();
		Calendar calendario2 = new GregorianCalendar();
		Date fecha = Parser.mkDate(bean.getTxtContratoAct());
		if(fecha == null)
		{
			return true;
		}
		calendario2.setTime(fecha);
		if (calendario.getTimeInMillis()>calendario2.getTimeInMillis())
		{
			fecha = Parser.mkDate(bean.getTxtInicioLaboral());
			calendario2.setTime(fecha);
			if (calendario.getTimeInMillis()>calendario2.getTimeInMillis())
				return true;
			else 
				return false;
		}
		else 
			return false;
	}
}
