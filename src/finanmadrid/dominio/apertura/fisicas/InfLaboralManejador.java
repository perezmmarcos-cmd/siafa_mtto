package finanmadrid.dominio.apertura.fisicas;

import hildebrando.framework.util.Fechas;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.pfisicas.infLaboral.EmpleoBean;
import finanmadrid.beans.apertura.pfisicas.infLaboral.InfLaboralBean;
import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.PersonasConsumoComercial;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoDomicilio;
import finanmadrid.constantes.AperturaConstantes.TipoTelefono;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.forms.apertura.pfisicas.InfLaboralForm;
import finanmadrid.persistencia.DAO.FisicasDAO;
import finanmadrid.persistencia.DAO.ProspectoDAO;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.DAO.ProspectosFisicosDAO;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.EmpleosExtDAO;
import finanmadrid.persistencia.ext.dao.FisicasExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosFisicosExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatActividades;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatProfesiones;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatTiposContrato;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtEmpleoInegi;
import finanmadrid.persistencia.pojo.FmatfTCatActividadEcoCnbv;
import finanmadrid.persistencia.pojo.FmatfTCatClienteEmpleado;
import finanmadrid.persistencia.pojo.FmatfTCatRegimenFiscal;
import finanmadrid.persistencia.pojo.FmatfTCatSectorEmpresa;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.FmatfTCatUsoCfdi;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.Telefonos;

public class InfLaboralManejador extends Manejador{
	//daos
	protected transient FisicasExtDAO fisicaDAO = new FisicasExtDAO();
	private transient ProspectosFisicosExtDAO prospectoFisicoDAO = new ProspectosFisicosExtDAO();
	private transient ProspectosFisicosDAO pFisicoDAO = new ProspectosFisicosDAO();
	private transient DomiciliosExtDAO domDAO = new DomiciliosExtDAO(); 
	private transient ProspectoExtDAO prosDAO = new ProspectoExtDAO();
	private transient TelefonosExtDAO telDAO = new TelefonosExtDAO();
	private transient EmpleosExtDAO empDAO = new EmpleosExtDAO();
	//pojos
	private Prospecto pros = null; 	
	private ProspectosFisicos pFisico = null; 	
	private Domicilios dom = null;
	private Telefonos tel = null;
	private Empleos emp = null;
	//////////////////////////////////////////////////////////////////////////1.- fisico
	public void insertInfLaboral(ValueObject object)
	{
		Long idPersonaTitular = 0L;	
		InfLaboralBean svBean = new InfLaboralBean();
		getAccess(object, TipoAccesorio.PROSPECTO_FISICO.getId()); //Prospecto fisico		
		List<Prospecto> catPros =prosDAO.findBy(pros);
		if( catPros == null || catPros.size() == 0)
			return;
		for(int i =0; i<catPros.size(); i++)
		{
			Prospecto prPFis = (Prospecto)catPros.get(i);
			svBean.setPFis(pFisicoDAO.findById(prPFis.getId().getIdAccesorio()));
			idPersonaTitular = prPFis.getId().getIdPersona();
		}
		
		
		mkInfLabBD(object, svBean);
		cpData(object, svBean);
		saveBean(object, svBean,idPersonaTitular);
	}
	
	private void mkInfLabBD(ValueObject object, InfLaboralBean svBean) //create prospectos & pojo saved in bd
	{
		flush();
		InfLaboralForm bean = (InfLaboralForm) object;
		String acPros[] = new String[7];
		acPros[0] = bean.getIdProsOper();
		acPros[1] = TipoAccesorio.EMPLEO.getId();
		acPros[2] = bean.getIdRol();
		acPros[3] = TipoPersona.FISICA.getId().toString();
		acPros[4] = bean.getIdPersona();
		acPros[5] = null;//idAccesorio
		acPros[6] = null;
		List<Prospecto> catPrEmp =prosDAO.findBy(prosDAO.mkProsNull(acPros));
		for(int i=0; i<catPrEmp.size();i++)
		{
			EmpleoBean emBean = new EmpleoBean();
			emBean.setPEmp((Prospecto)catPrEmp.get(i));
			acPros[2] = Rol.EMPLEO.getId();
			acPros[3] = TipoPersona.MORAL.getId().toString();
			acPros[4] = emBean.getPEmp().getId().getIdAccesorio().toString();//empleo.idPersona
			Empleos emo = empDAO.findById(emBean.getPEmp().getId().getIdAccesorio());
			emBean.setEmpleo(emo);
			if(bean.getCboSectorEmpresa()!=null){
				emBean.getEmpleo().setFmatfTCatSectorEmpresa(new FmatfTCatSectorEmpresa(bean.getCboSectorEmpresa()));
			}
			if(bean.getTxtAntigLaboral() != null && bean.getTxtAntigLaboralAnio() !=null){
				emo.setAniosLaborados(new Long(bean.getTxtAntigLaboralAnio()));
				if("".equals(bean.getTxtAntigLaboral())){
					emo.setMesesLaborados(new Long(0));	
				}else{
					emo.setMesesLaborados(new Long(bean.getTxtAntigLaboral()));
				}
				
				if("".equals(bean.getNombreJefeInmediato())){
					emo.setNombreJefeInmediato("");	
				}else{
					emo.setNombreJefeInmediato(bean.getNombreJefeInmediato());
				}
			}
			
			acPros[1] = TipoAccesorio.DOMICILIO.getId();
			List<Prospecto> catPEDom =prosDAO.findBy(prosDAO.mkProsNull(acPros));
			for(int k=0; k<catPEDom.size();k++)
			{
				flush();
				DomicilioBean domBean = new DomicilioBean();
				domBean.setPDom((Prospecto)catPEDom.get(k));
				domBean.setDom(domDAO.findNSId(domBean.getPDom().getId().getIdAccesorio()));
				emBean.getDoms().add(domBean);
			}
			
			acPros[1] = TipoAccesorio.TELEFONO.getId();
			List<Prospecto> catPETel = prosDAO.findBy(prosDAO.mkProsNull(acPros));
			for(int k=0; k<catPETel.size();k++)
			{
				TelefonoBean telBean = new TelefonoBean();
				telBean.setAccess((Prospecto)catPETel.get(k));
				Telefonos telo = telDAO.findById(telBean.getAccess().getId().getIdAccesorio());
				telBean.setTelefono(telo);
				emBean.getTels().add(telBean);
			}
			svBean.getEmpleos().add(emBean);
		}		
	}
	
	private boolean storeDB(InfLaboralBean svBean,InfLaboralForm forma,Long idPersonaTitular)
	{
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try
		{	
			
			pFisicoDAO.attachDirty(svBean.getPFis());			
			for(int i=0; i < svBean.getEmpleos().size();i++)
			{
				EmpleoBean svEmp = (EmpleoBean) svBean.getEmpleos().get(i);
				for(int k =0; k < svEmp.getDoms().size(); k++)
				{
					DomicilioBean svDom = (DomicilioBean) svEmp.getDoms().get(k);
					if(svDom.isSaved())
					{
						prosDAO.attachDirty(svDom.getPDom());
						domDAO.attachDirty(svDom.getDom());
						continue;
					} 
					if(svDom.getPDom().getId() != null && svDom.getDom().getIdDomicilio() != null)
					{
						prosDAO.delete(svDom.getPDom(),session);
						domDAO.delete(svDom.getDom());
					}
				}
				for(int k =0; k< svEmp.getTels().size(); k++)
				{
					TelefonoBean svTel = (TelefonoBean) svEmp.getTels().get(k);
					if(svTel.isSaved())
					{
						prosDAO.attachDirty(svTel.getAccess());
						telDAO.attachDirty(svTel.getTelefono());
						continue;
					}
					if(svTel.getAccess().getId() != null && svTel.getTelefono().getIdTelefono() != null)
					{
						prosDAO.delete(svTel.getAccess(),session);
						telDAO.delete(svTel.getTelefono());
					}
				}
				if(svEmp.isSaved())
				{
					prosDAO.attachDirty(svEmp.getPEmp());
					empDAO.attachDirty(svEmp.getEmpleo());
					continue;
				}
				if(svEmp.getPEmp().getId() != null && svEmp.getEmpleo().getIdEmpleo() != null)
				{
					prosDAO.delete(svEmp.getPEmp(),session);
					empDAO.delete(svEmp.getEmpleo());
				}
			}			
			//////////////////////////////////////////domicilio fiscal
			Long iDom = domDAO.maxId()+1;
			
			if(forma.getCboCalleDomiFiscal()!=null){
				if(!"".equals(forma.getCboCalleDomiFiscal())){
					
					List<Prospecto> listaPros = prosDAO.getProspectos(1L, 27L, idPersonaTitular, null, 1L, "'S'", new Long(forma.getIdProsOper()));
						
				    if(!listaPros.isEmpty()){
						
							DomiciliosExtDAO dao = new DomiciliosExtDAO();
							List<Domicilios> listaDomi = dao.obtenerDomicilioFiscalInicial(new Long(forma.getIdProsOper()));
								if(!listaDomi.isEmpty()){
									for (Domicilios domicilio : listaDomi) {
										
										if(forma.getTxtCalleDomiFiscal() != null ||
												forma.getCboCalleDomiFiscal() != null ||
												forma.getCboColoniaDomiFiscal() != null ||
												forma.getTxtCPDomiFiscal() != null ||
												forma.getCboCiudadDomiFiscal() != null ||
												forma.getCboEstadoDomiFiscal() != null ||
												forma.getTxtNoExtDomiFiscal() != null ||
												forma.getTxtNoIntDomiFiscal() != null){
											
											domicilio.setCalle(forma.getTxtCalleDomiFiscal());
											domicilio.setCatTiposCalle(new CatTiposCalle());
											domicilio.getCatTiposCalle().setCveTipoCalle(new Long(forma.getCboCalleDomiFiscal()));
											domicilio.setColonia(forma.getCboColoniaDomiFiscal());
											domicilio.setCp(forma.getTxtCPDomiFiscal());
											domicilio.setCatCiudades(new CatCiudades());
											domicilio.getCatCiudades().setCveCiudad(new Long(forma.getCboCiudadDomiFiscal()));
											domicilio.setCatEstados(new CatEstados());
											domicilio.getCatEstados().setCveEstado(new Long(forma.getCboEstadoDomiFiscal()));
											domicilio.setNumeroExt(forma.getTxtNoExtDomiFiscal());
											domicilio.setNumeroInt(forma.getTxtNoIntDomiFiscal());	
											domDAO.attachDirty(domicilio);
											
											
											
										}
										
									}								
								}

						
				    }else{
					
				    	Domicilios domicilio = new Domicilios();
						domicilio.setIdDomicilio(iDom);
						domicilio.setCalle(forma.getTxtCalleDomiFiscal());
						domicilio.setCatTiposCalle(new CatTiposCalle());
						domicilio.getCatTiposCalle().setCveTipoCalle(new Long(forma.getCboCalleDomiFiscal()));
						domicilio.setColonia(forma.getCboColoniaDomiFiscal());
						domicilio.setCp(forma.getTxtCPDomiFiscal());
						domicilio.setCatCiudades(new CatCiudades());
						domicilio.getCatCiudades().setCveCiudad(new Long(forma.getCboCiudadDomiFiscal()));
						domicilio.setCatEstados(new CatEstados());
						domicilio.getCatEstados().setCveEstado(new Long(forma.getCboEstadoDomiFiscal()));
						domicilio.setNumeroExt(forma.getTxtNoExtDomiFiscal());
						domicilio.setNumeroInt(forma.getTxtNoIntDomiFiscal());
						domDAO.attachDirty(domicilio);
						
						Prospecto prospecto = new Prospecto();
						ProspectoOperaciones opera = new ProspectoOperaciones();
						ProspectoOperacionesDAO daoPro = new ProspectoOperacionesDAO();
						opera = daoPro.findById(new Long(forma.getIdProsOper()));
						
						prospecto = ProspectoExtDAO.construirProspecto(opera, idPersonaTitular, TipoPersona.FISICA.getId(), iDom, TipoAccesorio.DOMICILIO_FACTUARACION.getIdLong(), Long.valueOf(Rol.TITULAR
							.getId()), "S");
						
						prosDAO.attachDirty(prospecto);
				    }
				}
				
			}
			
			tx.commit();
			return true;
		}catch(Exception e){
			tx.rollback();
			catalogaError(e);
			return false;
		}finally{
			session.close();	
		}
	}
	
	private void saveBean(ValueObject object, InfLaboralBean svBean, Long idPersonaTitular)
	{
		InfLaboralForm bean = (InfLaboralForm) object;
		String acPros[] = new String[7];
		acPros[0] = bean.getIdProsOper();//prosOper
		int iEmp = empDAO.maxId().intValue();
		int iDom = domDAO.maxId().intValue();
		int iTel = telDAO.maxId().intValue();
		
		for(int i=0; i<svBean.getEmpleos().size();i++)
		{
			acPros[1] = TipoAccesorio.EMPLEO.getId();
			acPros[2] = bean.getIdRol();
			acPros[3] = TipoPersona.FISICA.getId().toString();
			acPros[4] = bean.getIdPersona();//idPersona
			EmpleoBean svEmp = (EmpleoBean) svBean.getEmpleos().get(i);
			if(svEmp.getPEmp().getId() == null || svEmp.getPEmp().getId().getIdAccesorio() == null)
			{
				acPros[5] = Integer.toString(iEmp);//idAccesorio
				acPros[6] = svEmp.getPEmp().getStatusActivo();
				svEmp.getEmpleo().setIdEmpleo(new Long(iEmp));
				svEmp.setPEmp(prosDAO.mkProsNull(acPros));
				iEmp++;
			}
			acPros[1] = TipoAccesorio.DOMICILIO.getId();
			acPros[2] = Rol.EMPLEO.getId();
			acPros[3] = TipoPersona.MORAL.getId().toString();
			for(int k=0; k<svEmp.getDoms().size(); k++)
			{
				DomicilioBean svDom = (DomicilioBean) svEmp.getDoms().get(k); 
				if(svDom.getPDom().getId() == null || svDom.getPDom().getId().getIdAccesorio() == null)
				{
					acPros[4] = svEmp.getEmpleo().getIdEmpleo().toString();//empleo.idPersona
					acPros[5] = Integer.toString(iDom);//domicilio.idAccesorio
					acPros[6] = svDom.getPDom().getStatusActivo();
					svDom.getDom().setIdDomicilio(new Long(iDom));
					svDom.setPDom(prosDAO.mkProsNull(acPros));
					svEmp.getDoms().set(k, svDom);
					iDom++;	
				}				
			}
			
			acPros[1] = TipoAccesorio.TELEFONO.getId();
			for(int k=0; k<svEmp.getTels().size(); k++)
			{	
				TelefonoBean svTel = (TelefonoBean) svEmp.getTels().get(k); 
				if(svTel.getAccess().getId() == null || svTel.getAccess().getId().getIdAccesorio() == null)
				{
					acPros[4] = svEmp.getEmpleo().getIdEmpleo().toString();//empleo.idPersona
					acPros[5] = Integer.toString(iTel);//telefono.idAccesorio
					acPros[6] = svTel.getAccess().getStatusActivo();
					svTel.getTelefono().setIdTelefono(new Long(iTel));
					svTel.setAccess(prosDAO.mkProsNull(acPros));
					svEmp.getTels().set(k, svTel);
					iTel++;	
				}
			}
			svBean.getEmpleos().set(i, svEmp);
		}
		
//		Integer idTipoPersonaFisica = TipoPersonaFisica.PF.getId();
//		if (TipoCartera.COMERCIAL.getId().equals(svBean.getPFis().getFmatfTCatTiposCartera().getIdTipoCartera())){
//			idTipoPersonaFisica = TipoPersonaFisica.PFAE.getId();
//		}
		
		//guardarExento(Parser.mkLong(bean.getIdProsOper()), Long.parseLong(bean.getIdPersona()), idTipoPersonaFisica,bean.getCboDescBanxico());
		
		if(!storeDB(svBean,bean,idPersonaTitular))
			bean.setMsg("Error al guardar datos");
	}
	
	private int getPosTel(EmpleoBean svEmp, String edo)
	{
		TelefonoBean svTel = null;
		if(svEmp.getTels()!= null && svEmp.getTels().size() > 0)
		{
			for(int i=0; i<svEmp.getTels().size(); i++)
			{
				svTel = (TelefonoBean)svEmp.getTels().get(i);				
				if(!svTel.isSaved())
				{
					svTel.setSaved(true);
					svEmp.getTels().set(i, svTel);
					return i;
				}
				svTel = null;
			}
		}
		svTel = new TelefonoBean();
		svTel.setAccess(new Prospecto());			
		svTel.getAccess().setStatusActivo(edo);
		svTel.setTelefono(new Telefonos());
		svTel.setSaved(true);
		svEmp.getTels().add(svTel);
		return svEmp.getTels().size()-1;
	}
	
	private int getPosDom(EmpleoBean svEmp, String edo)
	{
		DomicilioBean svDom = null;
		if(svEmp.getDoms()!= null && svEmp.getDoms().size() > 0)
		{
			for(int i=0; i<svEmp.getDoms().size(); i++)
			{
				svDom = (DomicilioBean)svEmp.getDoms().get(i);				
				if(!svDom.isSaved())
				{
					svDom.setSaved(true);
					svEmp.getDoms().set(i, svDom);
					return i;					
				}
				svDom = null;
			}
		}
		svDom = new DomicilioBean();
		svDom.setPDom(new Prospecto());			
		svDom.getPDom().setStatusActivo(edo);
		svDom.setDom(new Domicilios());
		svDom.setSaved(true);
		svEmp.getDoms().add(svDom);
		return svEmp.getDoms().size()-1;
	}
	
	private int getPosEmp(String edo, InfLaboralBean svBean)
	{
		EmpleoBean svEmp = null;
		if(svBean.getEmpleos()!= null && svBean.getEmpleos().size() > 0)
		{
			for(int i=0; i<svBean.getEmpleos().size(); i++)
			{
				svEmp = (EmpleoBean)svBean.getEmpleos().get(i);
				if(svEmp.getPEmp().getStatusActivo().equals(edo))
				{
					svEmp.setSaved(true);
					svBean.getEmpleos().set(i, svEmp);
					return i;
				}
				svEmp = null;
			}
		} 
		svEmp = new EmpleoBean();
		svEmp.setPEmp(new Prospecto());
		svEmp.getPEmp().setStatusActivo(edo);
		svEmp.setEmpleo(new Empleos());
		svEmp.setSaved(true);
		svBean.getEmpleos().add(svEmp);
		return svBean.getEmpleos().size() -1;
	}
	
	private void cpData(ValueObject object, InfLaboralBean svBean)
	{
		InfLaboralForm bean = (InfLaboralForm) object;
		
		svBean.getPFis().setCatProfesiones(new CatProfesiones());
		svBean.getPFis().getCatProfesiones().setCveProfesion(new Long(bean.getCboProfesion()));
		svBean.getPFis().setInicioLaboral(Fechas.datConvierteFecha(bean.getTxtInicioLaboral(), "dd/MM/yyyy"));
		
		
		svBean.getPFis().setContratoActual(Fechas.datConvierteFecha(bean.getTxtContratoActual(), "dd/MM/yyyy"));
		
//		if("1".equals(bean.getIsActividadEmpresarial())) {
//			svBean.getPFis().setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(Long.valueOf(PersonasConsumoComercial.COMERCIAL.getId())));
//		}else if("0".equals(bean.getIsActividadEmpresarial())) {
//			svBean.getPFis().setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(Long.valueOf(PersonasConsumoComercial.CONSUMO.getId())));
//		}
		
		int posEmp = getPosEmp(AperturaConstantes.ACTIVO, svBean);
		EmpleoBean svEmp = (EmpleoBean) svBean.getEmpleos().get(posEmp);
		svEmp.getEmpleo().setCatTiposContrato(new CatTiposContrato());
		svEmp.getEmpleo().getCatTiposContrato().setCveContrato(new Long(bean.getCboTipoContrato()));
		svEmp.getEmpleo().setNombre(bean.getTxtEmpresa());
		svEmp.getEmpleo().setPuesto(bean.getTxtPuesto());
		svEmp.getEmpleo().setCatActividades(new CatActividades());
		svEmp.getEmpleo().getCatActividades().setCveActividad(new Long(bean.getCboGiroEmpresa()));
		svEmp.getEmpleo().setGiro(bean.getTxtActEmpresa());
		svEmp.getEmpleo().setAniosLaborados(new Long(bean.getTxtAntigLaboralAnio()));
		svEmp.getEmpleo().setMesesLaborados(new Long(bean.getTxtAntigLaboral()));
		svEmp.getEmpleo().setEmail(bean.getTxtEmail());
		svEmp.getEmpleo().setPaginaWeb(bean.getTxtWeb());
		svEmp.getEmpleo().setFmatfTCatClienteEmpleado(new FmatfTCatClienteEmpleado(bean.getCboClienteEmpleado()));
		svEmp.getEmpleo().setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(bean.getCboEmpleoInegi()));
		svEmp.getEmpleo().setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(bean.getCboActividadCnbv()));
		svEmp.getEmpleo().setFmatfTCatRegimenFiscal(new FmatfTCatRegimenFiscal(bean.getComboRegimenFiscal()));
		
		if(new Long(SiafaConstantes.General_de_Ley_Personas_Morales).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Personas_Morales_con_Fines_no_Lucrativos).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Arrendamiento).equals(bean.getComboRegimenFiscal())
				|| new Long(SiafaConstantes.Personas_Fisicas_con_Actividades_Empresariales_y_Profesionales).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Sociedades_Cooperativas_de_Produccion_que_optan_por_diferir_sus_ingresos).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Incorporacion_Fiscal).equals(bean.getComboRegimenFiscal())
				|| new Long(SiafaConstantes.Actividades_Agricolas_Ganaderas_Silvicolas_y_Pesqueras).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Opcional_para_Grupos_de_Sociedades).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Coordinados).equals(bean.getComboRegimenFiscal())
				|| new Long(SiafaConstantes.Regimen_de_las_Actividades_Empresariales_con_ingresos_a_traves_de_Plataformas_Tecnologicas).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Regimen_Simplificado_de_Confianza).equals(bean.getComboRegimenFiscal())){
			svEmp.getEmpleo().setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Gastos_en_general));

		}else if( new Long(SiafaConstantes.Sueldos_y_Salarios_e_Ingresos_Asimilados_a_Salarios).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Demas_ingresos).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Residentes_en_el_Extranjero_sin_Establecimiento_Permanente_en_Mexico).equals(bean.getComboRegimenFiscal()) || 
				new Long(SiafaConstantes.Ingresos_por_Dividendos).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Ingresos_por_intereses).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Sin_obligaciones_fiscales).equals(bean.getComboRegimenFiscal()) || 
				new Long(SiafaConstantes.Regimen_de_Enajenacion_o_Adquisicion_de_Bienes).equals(bean.getComboRegimenFiscal()) || new Long(SiafaConstantes.Regimen_de_los_ingresos_por_obtencion_de_premios).equals(bean.getComboRegimenFiscal())){
			svEmp.getEmpleo().setFmatfTCatUsoCfdi(new FmatfTCatUsoCfdi(SiafaConstantes.CFDI_Sin_efectos_fiscales));

		}
		
		
		
		if(bean.getCboCiudad()!= null){
			int posDom = getPosDom(svEmp, AperturaConstantes.ACTIVO);
			DomicilioBean svDom = (DomicilioBean) svEmp.getDoms().get(posDom);
			svDom.getDom().setCalle(bean.getTxtCalle());
			svDom.getDom().setCatTiposCalle(new CatTiposCalle());
			svDom.getDom().getCatTiposCalle().setCveTipoCalle(new Long(bean.getCboCalle()));
			svDom.getDom().setColonia(bean.getCboColonia());
			svDom.getDom().setCp(bean.getTxtCP());
			svDom.getDom().setCatCiudades(new CatCiudades());
			svDom.getDom().getCatCiudades().setCveCiudad(new Long(bean.getCboCiudad()));
			svDom.getDom().setCatEstados(new CatEstados());
			svDom.getDom().getCatEstados().setCveEstado(new Long(bean.getCboEstado()));
			svDom.getDom().setNumeroExt(bean.getTxtNoExt());
			svDom.getDom().setNumeroInt(bean.getTxtNoInt());
			svEmp.getDoms().set(posDom, svDom);	
		}

		
		int posTel = getPosTel(svEmp, AperturaConstantes.ACTIVO);
		TelefonoBean svTel = (TelefonoBean) svEmp.getTels().get(posTel);
		svTel.getTelefono().setExtension(bean.getTxtExtension1());
		svTel.getTelefono().setLada(bean.getTxtLada1());
		svTel.getTelefono().setTelefono(bean.getTxtTelefono1());
		svTel.getTelefono().setCatTipoTelefonos(new CatTipoTelefonos());
		svTel.getTelefono().getCatTipoTelefonos().setCveTipoTelefono(new Long(2));//office
		svEmp.getTels().set(posTel, svTel);
		
		if(bean.getTxtTelefono2() != null && !bean.getTxtTelefono2().equals(""))
		{
			posTel = getPosTel(svEmp, AperturaConstantes.ACTIVO);
			svTel = (TelefonoBean) svEmp.getTels().get(posTel);
			svTel.getTelefono().setExtension(bean.getTxtExtension2());
			svTel.getTelefono().setLada(bean.getTxtLada2());
			svTel.getTelefono().setTelefono(bean.getTxtTelefono2());
			svTel.getTelefono().setCatTipoTelefonos(new CatTipoTelefonos());
			svTel.getTelefono().getCatTipoTelefonos().setCveTipoTelefono(new Long(5));//fax
			svEmp.getTels().set(posTel, svTel);
		}
		svBean.getEmpleos().set(posEmp, svEmp);
		cpDataLast(object,svBean);
  	}
	
	private void cpDataLast(ValueObject object, InfLaboralBean svBean)
	{
		InfLaboralForm bean = (InfLaboralForm) object;
		//int oldMonths = Integer.parseInt(bean.getTxtAntigLaboral());
//		int oldYears = 0;
//		if (oldMonths != 0){
//			oldYears = oldMonths/12;
//		}
		
		int anios = Integer.parseInt(bean.getTxtAntigLaboralAnio());
		int meses = Integer.parseInt(bean.getTxtAntigLaboral());
		
		if(!((anios <= 1 && meses <1) || (anios < 1 && meses >= 1)) ){
			return;
		}
		
		int posEmp = getPosEmp(AperturaConstantes.NO_ACTIVO, svBean);
		EmpleoBean svEmp = (EmpleoBean) svBean.getEmpleos().get(posEmp);
		svEmp.getEmpleo().setNombre(bean.getTxtEmpresaEmpAnt());
		svEmp.getEmpleo().setPuesto(bean.getTxtPuestoEmpAnt());
		if(bean.getTxtAntigLaboralEmpAnt() != null){
			if(!"".equals(bean.getTxtAntigLaboralEmpAnt())){
				svEmp.getEmpleo().setAniosLaborados(new Long(bean.getTxtAntigLaboralEmpAnt()));
			}else{
				svEmp.getEmpleo().setAniosLaborados(new Long(0L));
			}
		}else{
			svEmp.getEmpleo().setAniosLaborados(new Long(0L));
		}
		
		svEmp.getEmpleo().setMesesLaborados(new Long(0));
		
		int posDom = getPosDom(svEmp, AperturaConstantes.NO_ACTIVO);
		DomicilioBean svDom = (DomicilioBean) svEmp.getDoms().get(posDom);
		svDom.getDom().setCalle(bean.getTxtCalleEmpAnt());
		svDom.getDom().setCatTiposCalle(new CatTiposCalle());
		if(!"".equals(bean.getCboCalleEmpAnt())){
			svDom.getDom().getCatTiposCalle().setCveTipoCalle(new Long(bean.getCboCalleEmpAnt()));
		}
		
		svDom.getDom().setColonia(bean.getCboColoniaEmpAnt());
		svDom.getDom().setCp(bean.getTxtCPEmpAnt());
		svDom.getDom().setCatCiudades(new CatCiudades());
		if(bean.getCboCiudadEmpAnt() != null){
			svDom.getDom().getCatCiudades().setCveCiudad(new Long(bean.getCboCiudadEmpAnt()));
		}
		
		svDom.getDom().setCatEstados(new CatEstados());
		if(bean.getCboEstadoEmpAnt() != null){
			svDom.getDom().getCatEstados().setCveEstado(new Long(bean.getCboEstadoEmpAnt()));
		}
		
		svDom.getDom().setNumeroExt(bean.getTxtNoExtEmpAnt());
		svDom.getDom().setNumeroInt(bean.getTxtNoIntEmpAnt());
		svEmp.getDoms().set(posDom, svDom);
		
		int posTel = getPosTel(svEmp, AperturaConstantes.NO_ACTIVO);
		TelefonoBean svTel = (TelefonoBean) svEmp.getTels().get(posTel);
		svTel.getTelefono().setExtension(bean.getTxtExtensionEmpAnt());
		svTel.getTelefono().setLada(bean.getTxtLadaEmpAnt());
		svTel.getTelefono().setTelefono(bean.getTxtTelefonoEmpAnt());
		svEmp.getTels().set(posDom, svTel);
		svBean.getEmpleos().set(posEmp, svEmp);
	}
		
	public Prospecto getAccessRol(ValueObject object, Prospecto pFth, String parm[])
	{
		// 0 idProsOper  1 tipoAccesorio  2 idRol  3 tipoPersona  4 idPersona  5 idAccesorio  6 estatus
		String acPros[] = new String[7];
		acPros[0] = ((InfLaboralForm)object).getIdProsOper();
		acPros[1] = parm[1];
		acPros[2] = parm[0];
		acPros[3] = null;
		acPros[4] = pFth.getId().getIdAccesorio().toString();
		acPros[5] = null;
		acPros[6] = null;
		return prosDAO.mkProsNull(acPros);
	}
	
	public void getAccess(ValueObject object, String access)
	{
		InfLaboralForm bean = (InfLaboralForm) object;
		String acPros[] = new String[7];
		acPros[0] = bean.getIdProsOper();
		acPros[1] = access; 
		acPros[2] = bean.getIdRol();
		acPros[3] = null;
		acPros[4] = bean.getIdPersona(); 
		acPros[5] = null;
		acPros[6] = null;
		pros = prosDAO.mkProsNull(acPros);
	}
	
	private void backTel(ValueObject object)
	{
		InfLaboralForm bean = (InfLaboralForm) object;
		if(tel != null)
		{
			if(tel.getCatTipoTelefonos() != null)
			{
				if(tel.getCatTipoTelefonos().getCveTipoTelefono() == 2)
				{
					bean.setTxtExtension1(tel.getExtension());
					bean.setTxtLada1(tel.getLada());
					bean.setTxtTelefono1(tel.getTelefono());
					return;
				} 
				if(tel.getCatTipoTelefonos().getCveTipoTelefono() == 5)
				{
					bean.setTxtExtension2(tel.getExtension());
					bean.setTxtLada2(tel.getLada());
					bean.setTxtTelefono2(tel.getTelefono());
					return;
				}	
			}	

			if(bean.getTxtTelefono1() == null || bean.getTxtTelefono1().equals(""))
			{
				bean.setTxtExtension1(tel.getExtension());
				bean.setTxtLada1(tel.getLada());
				bean.setTxtTelefono1(tel.getTelefono());
				return;
			} 
			bean.setTxtExtension2(tel.getExtension());
			bean.setTxtLada2(tel.getLada());
			bean.setTxtTelefono2(tel.getTelefono());
		}
	}
	
	private void backData(ValueObject object)
	{
		InfLaboralForm bean = (InfLaboralForm) object;
		if(pFisico.getCatProfesiones() != null && pFisico.getCatProfesiones().getCveProfesion() != null)
			bean.setCboProfesion(pFisico.getCatProfesiones().getCveProfesion().toString());
		bean.setTxtInicioLaboral(Fechas.strFormateaFecha(pFisico.getInicioLaboral(), "dd/MM/yyyy", false));
		bean.setTxtContratoActual(Fechas.strFormateaFecha(pFisico.getContratoActual(), "dd/MM/yyyy", false));
		
		if(emp != null)
		{
			if(emp.getCatTiposContrato() != null)
				bean.setCboTipoContrato(emp.getCatTiposContrato().getCveContrato().toString());
			bean.setTxtEmpresa(emp.getNombre());
			bean.setTxtPuesto(emp.getPuesto());
			bean.setCboGiroEmpresa(emp.getCatActividades().getCveActividad().toString());
			bean.setTxtActEmpresa(emp.getGiro());
			bean.setTxtAntigLaboral(emp.getMesesLaborados().toString());
			bean.setTxtAntigLaboralAnio(emp.getAniosLaborados().toString());
			bean.setTxtWeb(emp.getPaginaWeb());
			bean.setTxtEmail(emp.getEmail());
		}
		
		if(dom!= null)
		{
			bean.setTxtCalle(dom.getCalle());
			bean.setCboCalle(dom.getCatTiposCalle().getCveTipoCalle().toString());
			bean.setCboColonia(dom.getColonia());
			bean.setTxtCP(dom.getCp());		
			bean.setCboCiudad(dom.getCatCiudades().getCveCiudad().toString());
			bean.setCboEstado(dom.getCatEstados().getCveEstado().toString());
			bean.setTxtNoExt(dom.getNumeroExt());
			bean.setTxtNoInt(dom.getNumeroInt());	
		}	
	}
	
	private void backDataLast(ValueObject object)
	{
		InfLaboralForm bean = (InfLaboralForm) object;
		if(emp != null)
		{
			bean.setTxtEmpresaEmpAnt(emp.getNombre());
			bean.setTxtPuestoEmpAnt(emp.getPuesto());
			bean.setTxtAntigLaboralEmpAnt(emp.getAniosLaborados().toString());	
		}
		
		if(dom != null)
		{
			bean.setTxtCalleEmpAnt(dom.getCalle());
			bean.setCboCalleEmpAnt(dom.getCatTiposCalle().getCveTipoCalle().toString());
			bean.setCboColoniaEmpAnt(dom.getColonia());
			bean.setTxtCPEmpAnt(dom.getCp());		
			bean.setCboCiudadEmpAnt(dom.getCatCiudades().getCveCiudad().toString());
			bean.setCboEstadoEmpAnt(dom.getCatEstados().getCveEstado().toString());
			bean.setTxtNoExtEmpAnt(dom.getNumeroExt());
			bean.setTxtNoIntEmpAnt(dom.getNumeroInt());	
		}
		
		if(tel != null)
		{
			bean.setTxtExtensionEmpAnt(tel.getExtension());
			bean.setTxtLadaEmpAnt(tel.getLada());
			bean.setTxtTelefonoEmpAnt(tel.getTelefono());	
		}
	}
	
	/**
	 * Obtiene de la BD los siguientes objetos: ProspectoOperacion,  ProspectoFisico, Domicilios, Telefonos, Referencia Personal
	 * 
	 * @param infLaboralForm
	 */
	public void consultaInformacionLaboral(InfLaboralForm infLaboralForm) {
		// Reiniciamos los ojetos que serán consultados
		infLaboralForm.resetPersistentObjects();

		// PERSONA FISICA
		if (Str.tieneValor(infLaboralForm.getIdPersona())) {
			infLaboralForm.getFisicaBean().setFisica(fisicaDAO.findById(Parser.mkLong((infLaboralForm.getIdPersona()))));
//			FisicasDAO fisicasDAO = new FisicasDAO();
//			Fisicas persona = fisicasDAO.findById(Parser.mkLong(infLaboralForm.getIdPersona()));
//			if(persona.getActividad() != null && persona.getActividad() == 1){
//				infLaboralForm.setExento(persona.getActividad().toString());
//				if(persona.getCatClavesBanxico() != null){
//					infLaboralForm.setCboRamoBanxico(persona.getCatClavesBanxico().getCatTiposBanxico().getCveTipoBanxico().toString());
//					infLaboralForm.setCboDescBanxico(persona.getCatClavesBanxico().getCveClaveBanxico().toString());
//				}
//			}else{
//				infLaboralForm.setExento("2");
//			}
		}

		Prospecto prospecto = new Prospecto();
		prospecto.setId(new ProspectoId());
		prospecto.getId().setIdPersona(new Long(infLaboralForm.getFisicaBean().getFisica().getIdPersona()));
		prospecto.getId().setProspectoOperaciones(new ProspectoOperaciones());
		prospecto.getId().getProspectoOperaciones().setIdProsOper(new Long(infLaboralForm.getIdProsOper()));
		prospecto.getId().setCatRoles(new CatRoles());
		prospecto.getId().getCatRoles().setIdRol(new Long(infLaboralForm.getIdRol()));
		prospecto.getId().setCatAccesorios(new CatAccesorios());

		// PROSPECTO FISICO
		prospecto.getId().getCatAccesorios().setTipoAccesorio(new Long(TipoAccesorio.PROSPECTO_FISICO.getId()));
		List<Prospecto> valores = prosDAO.findByPropertyRol(prospecto);

		for (Iterator<Prospecto> iter = valores.iterator(); iter.hasNext();) {
			Prospecto element = (Prospecto) iter.next();
			ProspectosFisicos prospectoFisico = new ProspectosFisicos();			
			prospectoFisico.setIdProsFisico(element.getId().getIdAccesorio());
			prospectoFisico = prospectoFisicoDAO.findById(prospectoFisico);
			infLaboralForm.getProspectoFisicoBean().setPFisica((prospectoFisico));
		}

		// EMPLEOS
		prospecto.getId().getCatAccesorios().setTipoAccesorio(new Long(TipoAccesorio.EMPLEO.getId()));
		valores = prosDAO.findByPropertyRol(prospecto);
		for (Iterator<Prospecto> iter = valores.iterator(); iter.hasNext();) {
			Prospecto element = (Prospecto) iter.next();

			Empleos empleos = empDAO.findById(element.getId().getIdAccesorio());
			EmpleoBean empleoBean = new EmpleoBean();
			empleoBean.setPEmp(element);
			empleoBean.setEmpleo(empleos);

			if (empleos != null) {
				prospecto.getId().setIdPersona(empleos.getIdEmpleo());
				CatPersonas catPersonas = new CatPersonas();
				catPersonas.setTipoPersona(TipoPersona.MORAL.getId());
				prospecto.getId().setCatPersonas(catPersonas);
				CatRoles catRoles = new CatRoles();
				catRoles.setIdRol(Rol.EMPLEO.getIdLong());
				prospecto.getId().setCatRoles(catRoles);

				// Obtenemos los domicilios
				Map<TipoDomicilio, DomicilioBean> domiciliosMap = new HashMap<TipoDomicilio, DomicilioBean>();
				consultaDomicilios(prospecto, domiciliosMap);

				// Obtenemos los telefonos
				Map<TipoTelefono, TelefonoBean> telefonosMap = new HashMap<TipoTelefono, TelefonoBean>();
				consultaTelefonos(prospecto, telefonosMap);
				Integer tipoEmpleo = null;
				if (AperturaConstantes.ACTIVO.equals(empleoBean.getPEmp().getStatusActivo())) {
					tipoEmpleo = AperturaConstantes.EMPLEO_ACTUAL;
				} else if (AperturaConstantes.NO_ACTIVO.equals(empleoBean.getPEmp().getStatusActivo())) {
					tipoEmpleo = AperturaConstantes.EMPLEO_ANTERIOR;
				}
				if (tipoEmpleo != null) {
					infLaboralForm.getEmpleosMap().put(tipoEmpleo, empleoBean);
					infLaboralForm.getDomiciliosMap().put(tipoEmpleo, domiciliosMap);
					infLaboralForm.getTelefonosMap().put(tipoEmpleo, telefonosMap);
				}
				if(empleos.getFmatfTCatClienteEmpleado()!=null){
					infLaboralForm.setCboClienteEmpleado(empleos.getFmatfTCatClienteEmpleado().getIdClienteEmpleado());
				}
				if(empleos.getFmatFtEmpleoInegi()!=null){
					infLaboralForm.setCboEmpleoInegi(empleos.getFmatFtEmpleoInegi().getIdEmpleoInegi());
				}
				if(empleos.getFmatfTCatActividadEcoCnbv()!=null){
					infLaboralForm.setCboActividadCnbv(empleos.getFmatfTCatActividadEcoCnbv().getIdActividadEcoCnbv());
				}
				if(empleos.getFmatfTCatSectorEmpresa()!=null){
					infLaboralForm.setCboSectorEmpresa(empleos.getFmatfTCatSectorEmpresa().getIdCatSectorEmpresa());
				}
				if(empleos.getFmatfTCatRegimenFiscal()!=null){
					infLaboralForm.setComboRegimenFiscal(empleos.getFmatfTCatRegimenFiscal().getIdRegimenFiscal());
				}
//				if(empleos.getFmatfTCatUsoCfdi()!=null){
//					infLaboralForm.setComboUsoCfdi(empleos.getFmatfTCatUsoCfdi().getIdUsoCfdi());
//				}
				
				
				
			}
		}
	}
	
	/**
	 * 
	 * 
	 * @param prospecto
	 * @param domiciliosMap
	 */
	private void consultaDomicilios(Prospecto prospecto, Map<TipoDomicilio, DomicilioBean> domiciliosMap){
		prospecto.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.DOMICILIO.getIdLong());		
		List<Prospecto> valores = prosDAO.findByPropertyRol(prospecto);
		for (Iterator<Prospecto> iter = valores.iterator(); iter.hasNext();) {
			Prospecto prospectos = (Prospecto) iter.next();
			Domicilios domicilio = domDAO.findNSId(prospectos.getId().getIdAccesorio());
			DomicilioBean domicilioBean = new DomicilioBean();
			domicilioBean.setPDom(prospectos);
			domicilioBean.setDom(domicilio);
			if (TipoDomicilio.ACTUAL.getId().equals(domicilioBean.getPDom().getStatusActivo())) {
				domiciliosMap.put(TipoDomicilio.ACTUAL, domicilioBean);
			} else if (TipoDomicilio.ANTERIOR.getId().equals(domicilioBean.getPDom().getStatusActivo())) {
				domiciliosMap.put(TipoDomicilio.ANTERIOR, domicilioBean);
			}
		}
		
		prospecto.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.DOMICILIO_FACTUARACION.getIdLong());		
		for (Iterator<Prospecto> iter = valores.iterator(); iter.hasNext();) {
			Prospecto prospectos = (Prospecto) iter.next();
			Domicilios domicilio = domDAO.findNSId(prospectos.getId().getIdAccesorio());
			DomicilioBean domicilioBean = new DomicilioBean();
			domicilioBean.setPDom(prospectos);
			domicilioBean.setDom(domicilio);
//			if (TipoDomicilio.ACTUAL.getId().equals(domicilioBean.getPDom().getStatusActivo())) {
				domiciliosMap.put(TipoDomicilio.ACTUAL, domicilioBean);
//			} 
//			else if (TipoDomicilio.ANTERIOR.getId().equals(domicilioBean.getPDom().getStatusActivo())) {
//				domiciliosMap.put(TipoDomicilio.ANTERIOR, domicilioBean);
//			}
		}
		
		
		
	}
	
	/**
	 * 
	 * 
	 * @param prospecto
	 * @param telefonosMap
	 */
	private void consultaTelefonos(Prospecto prospecto, Map<TipoTelefono, TelefonoBean> telefonosMap){
		prospecto.getId().getCatAccesorios().setTipoAccesorio(TipoAccesorio.TELEFONO.getIdLong());
		List<Prospecto> valores = prosDAO.findByPropertyRol(prospecto);
		for (Iterator<Prospecto> iter = valores.iterator(); iter.hasNext();) {
			Prospecto prospectos = (Prospecto) iter.next();
			Telefonos telefono = telDAO.findById(prospectos.getId().getIdAccesorio());

			TelefonoBean telefonoBean = new TelefonoBean();
			telefonoBean.setAccess(prospectos);
			telefonoBean.setTelefono(telefono);
			if (telefono.getCatTipoTelefonos() != null) {
				if (TipoTelefono.OFICINA.getIdLong().equals(telefono.getCatTipoTelefonos().getCveTipoTelefono())) {
					telefonosMap.put(TipoTelefono.OFICINA, telefonoBean);
					continue;
				}
				if (TipoTelefono.FAX.getIdLong().equals(telefono.getCatTipoTelefonos().getCveTipoTelefono())) {
					telefonosMap.put(TipoTelefono.FAX, telefonoBean);
					continue;
				}
			} else {
					telefonosMap.put(TipoTelefono.OTRO, telefonoBean);
					continue;
			}
		}
	}
	
	/**
	 * 
	 * @param object
	 */
	public void mkBean(ValueObject object)
	{
		InfLaboralForm bean = (InfLaboralForm) object;
		getAccess( bean, TipoAccesorio.PROSPECTO_FISICO.getId()); //Prospecto fisico
		List<Prospecto> catPros = prosDAO.findBy(pros);
		if( catPros == null || catPros.size() == 0){
			return;
		}
		for(int i=0; i<catPros.size(); i++)
		{
			String cPros[] = new String[7];
			cPros[0] = bean.getIdProsOper();
			pFisico = pFisicoDAO.findById(((Prospecto)catPros.get(i)).getId().getIdAccesorio());
			getAccess(bean, TipoAccesorio.EMPLEO.getId()); //empleos
			List<Prospecto> catEmp =prosDAO.findBy(pros);
			if(catEmp != null && catEmp.size() > 0)
			{ //Exite al menos una empresa para esa operacion.
				for(int k=0; k<catEmp.size(); k++)
				{
					Prospecto prosEmp = (Prospecto) catEmp.get(k);
					String data[] = new String[2];
					data[0] = Rol.EMPLEO.getId();
					data[1] = TipoAccesorio.DOMICILIO.getId();
					Prospecto prosDom = getAccessRol(bean, prosEmp, data);
					data[1] = TipoAccesorio.TELEFONO.getId();
					Prospecto prosTel = getAccessRol(bean, prosEmp, data);
					List<Prospecto> catDom = prosDAO.findBy(prosDom); //empleo.Domicilios
					List<Prospecto> catTel = prosDAO.findBy(prosTel); //empleo.Telefonos						
					for(int d=0; d<catDom.size(); d++)
					{
						prosDom = (Prospecto) catDom.get(d);
						dom = domDAO.findNSId(prosDom.getId().getIdAccesorio());
					}
					for(int t=0; t<catTel.size(); t++)
					{
						prosTel = (Prospecto) catTel.get(t);
						tel = telDAO.findById(prosTel.getId().getIdAccesorio());
						if(prosTel.getStatusActivo().equals("S"))
							backTel(bean);
					}
					emp = empDAO.findById(prosEmp.getId().getIdAccesorio());						
					if(prosEmp.getStatusActivo().equals("S"))
					{
						backData(bean);
					} else {
						backDataLast(bean);
					}
				}
			}
		}
	}
	
	public String getNacDate(ValueObject object)
	{
		InfLaboralForm bean = (InfLaboralForm)object;
		FisicasDAO fisDAO = new FisicasDAO(); 
		Fisicas fis = fisDAO.findById(new Long(bean.getIdPersona()));
		if(fis == null)
			return null;
		SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
	    return sFormat.format(fis.getFechaNacimiento());			
	}
	
	public String getNowDate()
	{
		SimpleDateFormat sFormat = new SimpleDateFormat("yyyyMMdd");
	    return sFormat.format(Calendar.getInstance().getTime());			
	}
	
	public void flush()
	{
		HibernateSessionFactory.getSession().flush();
		HibernateSessionFactory.getSession().clear();
	}
	
	
	/**
	 * Metodo para indicar si la persona fisica, tiene como actividad exenta de iva.
	 * @param forma del mod apertura, apartado cotizador
	 * @author gerflore
	 * @since 06/12/2012
	 */
	
	public void guardarExento(Long idProsOper, Long idPersona,Integer idTipoPersonaFisica, String cveClaveBanxico){
		FisicasDAO fisicasDAO = new FisicasDAO();
		Fisicas persona = fisicasDAO.findById(idPersona);
		
		//Inactiva la cotización actual
		if (!idTipoPersonaFisica.equals(persona.getActividad())) {
			ProspectoDAO prospectoDAO = new  ProspectoDAO();
			List<Prospecto> prospectosList = (List<Prospecto>) prospectoDAO.findByProperties("statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.catAccesorios.tipoAccesorio = ? ", idProsOper, Rol.VEHICULO.getIdLong(), TipoAccesorio.COTIZACION.getIdLong());
			if (!prospectosList.isEmpty()) {
				Prospecto prospectoCotizacion = (Prospecto) prospectosList.get(0);
				if (prospectoCotizacion != null) {
					//prospectoCotizacion.setStatusActivo(SiafaConstantes.NO_ACTIVO);
					prospectoDAO.attachDirty(prospectoCotizacion);
				}
			}
			
		}
		
		
		persona.setActividad(idTipoPersonaFisica);
		if (TipoPersonaFisica.PFAE.getId().equals(idTipoPersonaFisica)){
			persona.setCatClavesBanxico(new CatClavesBanxico());
			persona.getCatClavesBanxico().setCveClaveBanxico(Parser.mkLong(cveClaveBanxico));
		}else{
			persona.setCatClavesBanxico(new CatClavesBanxico());
			persona.getCatClavesBanxico().setCveClaveBanxico(new Long(0));
		}
		fisicasDAO.save(persona);
	}
}