package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.beans.solicitud.moral.InfJuridicaBean;
import finanmadrid.beans.solicitud.moral.ProspectoAccionistaBean;
import finanmadrid.beans.solicitud.moral.ProspectoMoralBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.bitacora.BitacoraManejador;
import finanmadrid.forms.apertura.pmorales.accionistas.DatosGeneralesAccionistaForm;
import finanmadrid.persistencia.DAO.MoralesDAO;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTAccionistaMoral;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * Data access object (DAO) aplicado para operación a Datos Generales.
 * 
 * 
 * @author amarroquin
 */
@SuppressWarnings("unchecked")
public class DatosGeneralesMoralesExtDAO extends DatosGeneralesExtDAO {
	private static final Log log = LogFactory.getLog(DatosGeneralesMoralesExtDAO.class);

	private transient MoralesExtDAO moralesDao = new MoralesExtDAO();
	private transient ProspectosMoralesExtDAO prospectoMoralDao = new ProspectosMoralesExtDAO();
	private transient InfJuridicaExtDAO infJuridicaDao = new InfJuridicaExtDAO();
	private volatile static BitacoraManejador bitacoraManejador = null;
	
	public static BitacoraManejador getBitacoraManejador()
	{
		if(bitacoraManejador == null)
		{
			synchronized(BitacoraManejador.class)
			{
				if(bitacoraManejador == null)
					bitacoraManejador = new BitacoraManejador();
			}
		}
		return bitacoraManejador;
	}

	/**
	 * Actualiza la infromación del aval
	 * 
	 * @param moral
	 * @param prospectoMoralBean
	 * @throws Exception
	 */
	public void updatedDB(ProspectoOperaciones prospectoOperaciones, Morales moral, List accesoriosList, Long idPersonaFisicaAnterior, Rol rol) throws Exception {
		log.debug("Iniciando afectacion a la BD. Modificación de los datos generales de una Persona Fisica");
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {

			// Evalua si hubo cambio en el RFC de la persona fisica
			if (idPersonaFisicaAnterior != moral.getIdPersona()) {
				log.debug("Actualizando referencias de los accesorios ...");
				// Si la persona fisica no esta registrada en el sistema se crea una nueva
				if (moral.getIdPersona() == null){
					moralesDao.attachDirty(moral);
				}
				// Si hubo cambio de persona fisica se debe de actualizar los accesorios restantes ligados al aval
				List<Long> tipoAccesorioList = new ArrayList<Long>();
				tipoAccesorioList.add(TipoAccesorio.PROSPECTOS_MORALES.getIdLong());
				tipoAccesorioList.add(TipoAccesorio.INFORMACION_JURIDICA_MORAL.getIdLong());
				tipoAccesorioList.add(TipoAccesorio.DOMICILIO.getIdLong());
				tipoAccesorioList.add(TipoAccesorio.TELEFONO.getIdLong());

				Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperaciones, idPersonaFisicaAnterior, TipoPersona.MORAL.getId(), null, null, null, null);
				List<Prospecto> prospectos = (List<Prospecto>) prospectoDao.findInTipoAccesorioListCriteria(prospecto, tipoAccesorioList, false);
				for (Prospecto prospectoAnterior : prospectos) {
					Prospecto prospectoNuevo = (Prospecto) prospectoAnterior.clone();
					prospectoNuevo.setId((ProspectoId) prospectoAnterior.getId().clone());
					prospectoNuevo.getId().setIdPersona(moral.getIdPersona());
					updateProspecto(prospectoAnterior, prospectoNuevo,session);
				}

				// Borramos los prospectos anteriores
				deleteProspectos(prospectoOperaciones.getIdProsOper(), idPersonaFisicaAnterior, null, rol, SiafaConstantes.TipoPersona.MORAL.getId(),session);
			}
			session.flush();
			log.debug("Actualizando información de los accesorios ...");
			for (Object entity : accesoriosList) {
				if (entity instanceof ProspectoMoralBean) {
					ProspectoMoralBean pm = (ProspectoMoralBean) entity;
					prospectoMoralDao.attachDirty(pm.getProspectoMoral(), session);
					session.saveOrUpdate(pm.getProspectoMoral());
					pm.getAccess().getId().setIdAccesorio(pm.getProspectoMoral().getIdProsMoral());
					pm.getAccess().getId().setIdPersona(moral.getIdPersona());
					session.saveOrUpdate(pm.getAccess());
				} else if (entity instanceof InfJuridicaBean) {
					InfJuridicaBean infj = (InfJuridicaBean) entity;
					infJuridicaDao.attachDirty(infj.getInfJuridica());
					session.saveOrUpdate(infj.getInfJuridica());
					infj.getAccess().getId().setIdAccesorio(infj.getInfJuridica().getIdInfJuridica());
					infj.getAccess().getId().setIdPersona(moral.getIdPersona());
					session.saveOrUpdate(infj.getAccess());
				} else if (entity instanceof DomicilioBean) {
					DomicilioBean domicilioBean = (DomicilioBean) entity;
					updateDomicilios(domicilioBean, moral.getIdPersona(), session);
				} else if (entity instanceof TelefonoBean) {
					TelefonoBean telefonoBean = (TelefonoBean) entity;
					updateTelefonos(telefonoBean, moral.getIdPersona(), session);
				}
			}
			tx.commit();
			log.debug("Modificación de los datos generales de una Persona Moral terminada.");
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
	}

	
	
	public void updatedDBMorales(ProspectoOperaciones prospectoOperaciones, Morales moral, List accesoriosList, Long idPersonaFisicaAnterior, Rol rol
			,DatosGeneralesAccionistaForm datosGeneralesForm) throws Exception {
		log.debug("Iniciando afectacion a la BD. Modificación de los datos generales de una Persona Fisica");
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {

			// Evalua si hubo cambio en el RFC de la persona fisica
			if (idPersonaFisicaAnterior != moral.getIdPersona()) {
				log.debug("Actualizando referencias de los accesorios ...");
				// Si la persona fisica no esta registrada en el sistema se crea una nueva
				if (moral.getIdPersona() == null){
					moralesDao.attachDirty(moral);
				}
				
				if(datosGeneralesForm!= null){
					if(datosGeneralesForm.getTxtFechaNacimiento()!= null){
					
						MoralesDAO moralesDao = new MoralesDAO();
						FmatfTAccionistaMoral consulta = moralesDao.findUniqueByFmatfTAccionistaMoral(new Long(moral.getIdPersona()));
						
						if(consulta!= null){
							consulta.setFechaActa(Parser.mkDate(datosGeneralesForm.getTxtFechaNacimiento()));
							consulta.setMorales(new Morales(new Long(moral.getIdPersona())));
							
							moralesDao.attachDirtyFmatfTAccionistaMoral(consulta);	
						}else{
							FmatfTAccionistaMoral fmatfTAccionistaMoralNuevo = new FmatfTAccionistaMoral();
							fmatfTAccionistaMoralNuevo.setFechaActa(Parser.mkDate(datosGeneralesForm.getTxtFechaNacimiento()));
							fmatfTAccionistaMoralNuevo.setMorales(new Morales(new Long(moral.getIdPersona())));

							moralesDao.attachDirtyFmatfTAccionistaMoral(fmatfTAccionistaMoralNuevo);	
						}
						
					
					}
				}
				
				// Si hubo cambio de persona fisica se debe de actualizar los accesorios restantes ligados al aval
				List<Long> tipoAccesorioList = new ArrayList<Long>();
				tipoAccesorioList.add(TipoAccesorio.PROSPECTOS_MORALES.getIdLong());
				tipoAccesorioList.add(TipoAccesorio.INFORMACION_JURIDICA_MORAL.getIdLong());
				tipoAccesorioList.add(TipoAccesorio.DOMICILIO.getIdLong());
				tipoAccesorioList.add(TipoAccesorio.TELEFONO.getIdLong());

				Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperaciones, idPersonaFisicaAnterior, TipoPersona.MORAL.getId(), null, null, null, null);
				List<Prospecto> prospectos = (List<Prospecto>) prospectoDao.findInTipoAccesorioListCriteria(prospecto, tipoAccesorioList, false);
				for (Prospecto prospectoAnterior : prospectos) {
					Prospecto prospectoNuevo = (Prospecto) prospectoAnterior.clone();
					prospectoNuevo.setId((ProspectoId) prospectoAnterior.getId().clone());
					prospectoNuevo.getId().setIdPersona(moral.getIdPersona());
					updateProspecto(prospectoAnterior, prospectoNuevo,session);
				}

				// Borramos los prospectos anteriores
				deleteProspectos(prospectoOperaciones.getIdProsOper(), idPersonaFisicaAnterior, null, rol, SiafaConstantes.TipoPersona.MORAL.getId(),session);
			}
			session.flush();
			log.debug("Actualizando información de los accesorios ...");
			for (Object entity : accesoriosList) {
				if (entity instanceof ProspectoMoralBean) {
					ProspectoMoralBean pm = (ProspectoMoralBean) entity;
					prospectoMoralDao.attachDirty(pm.getProspectoMoral(), session);
					session.saveOrUpdate(pm.getProspectoMoral());
					pm.getAccess().getId().setIdAccesorio(pm.getProspectoMoral().getIdProsMoral());
					pm.getAccess().getId().setIdPersona(moral.getIdPersona());
					session.saveOrUpdate(pm.getAccess());
				} else if (entity instanceof InfJuridicaBean) {
					InfJuridicaBean infj = (InfJuridicaBean) entity;
					infJuridicaDao.attachDirty(infj.getInfJuridica());
					session.saveOrUpdate(infj.getInfJuridica());
					infj.getAccess().getId().setIdAccesorio(infj.getInfJuridica().getIdInfJuridica());
					infj.getAccess().getId().setIdPersona(moral.getIdPersona());
					session.saveOrUpdate(infj.getAccess());
				} else if (entity instanceof DomicilioBean) {
					DomicilioBean domicilioBean = (DomicilioBean) entity;
					updateDomicilios(domicilioBean, moral.getIdPersona(), session);
				} else if (entity instanceof TelefonoBean) {
					TelefonoBean telefonoBean = (TelefonoBean) entity;
					updateTelefonos(telefonoBean, moral.getIdPersona(), session);
				}
			}
			tx.commit();
			log.debug("Modificación de los datos generales de una Persona Moral terminada.");
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
	}
	
	
	/**
	 * Inserta en DB una persona moral con todos sus accesorios
	 * 
	 * @param moral
	 * @param accesoriosList
	 * @throws Exception
	 */
	public void insertarDb(ProspectoOperaciones prospectoOperacion, Morales moral, List accesoriosList, Rol rol, Object usr) throws Exception {
		log.debug("Iniciando afectacion a la BD. Modificación de los datos generales de una Persona Fisica");
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			//En caso de que sea una nueva apertura se debe generar un nuevo Prospecto Operacion
			if (prospectoOperacion.getIdProsOper() == null) {				
				//prospectoOperacionesDAO.attachDirty(prospectoOperacion,usr);
				getBitacoraManejador().logEstatusSolicitud(usr, prospectoOperacion);
			}

			moralesDao.attachDirty(moral);
			log.debug("Actualizando información de los accesorios del Aval...");
			for (Object entity : accesoriosList) {
				if (entity instanceof ProspectoMoralBean) {
					ProspectoMoralBean pm = (ProspectoMoralBean) entity;
					prospectoMoralDao.attachDirty(pm.getProspectoMoral());
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperacion, moral.getIdPersona(), TipoPersona.MORAL.getId(), pm.getProspectoMoral().getIdProsMoral(), TipoAccesorio.PROSPECTOS_MORALES.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					prospectoDao.attachDirty(prospecto);
				} else if (entity instanceof InfJuridicaBean) {
					InfJuridicaBean infj = (InfJuridicaBean) entity;
					infJuridicaDao.attachDirty(infj.getInfJuridica());
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperacion, moral.getIdPersona(), TipoPersona.MORAL.getId(), infj.getInfJuridica().getIdInfJuridica(), TipoAccesorio.INFORMACION_JURIDICA_MORAL.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					prospectoDao.attachDirty(prospecto);
				} else if (entity instanceof DomicilioBean) {
					DomicilioBean domicilioBean = (DomicilioBean) entity;
					domicilioDAO.attachDirty(domicilioBean.getDom());
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperacion, moral.getIdPersona(), TipoPersona.MORAL.getId(), domicilioBean.getDom().getIdDomicilio(), TipoAccesorio.DOMICILIO.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					prospectoDao.attachDirty(prospecto);
				} else if (entity instanceof TelefonoBean) {
					TelefonoBean telefonoBean = (TelefonoBean) entity;
					telefonosDAO.attachDirty(telefonoBean.getTelefono());
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperacion, moral.getIdPersona(), TipoPersona.MORAL.getId(), telefonoBean.getTelefono().getIdTelefono(), TipoAccesorio.TELEFONO.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					prospectoDao.attachDirty(prospecto);
				}
			}
			
			CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
			if("ACTIVO".equals(catParametrosExtDAO.findParam(AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO).getValor())) {
				List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoList = moralesDao.consultarExpedienteCibancoPorId(prospectoOperacion.getIdProsOper());
				if(!fmatFtExpedienteCibancoList.isEmpty()) {
					for (FmatFtExpedienteCibanco element : fmatFtExpedienteCibancoList) {
						element.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperacion.getIdProsOper()));
						element.setCatUsuarios(new CatUsuarios((Long)usr));
						element.setFecha(new Date());
						moralesDao.attachDirtyExpedienteCibanco(element);	
					}
				}else {
					FmatFtExpedienteCibanco fmatFtExpedienteCibanco = new FmatFtExpedienteCibanco();
					fmatFtExpedienteCibanco.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperacion.getIdProsOper()));
					fmatFtExpedienteCibanco.setCatUsuarios(new CatUsuarios((Long) usr));
					fmatFtExpedienteCibanco.setFecha(new Date());
					moralesDao.attachDirtyExpedienteCibanco(fmatFtExpedienteCibanco);	
				}
			}
			
			tx.commit();
			
			log.debug("Modificación de los datos generales de una Persona Moral terminada.");
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
	}
	
	
	
	
	
	
	public void insertarDbJustMorales(ProspectoOperaciones prospectoOperacion, Morales moral, List accesoriosList, Rol rol,DatosGeneralesAccionistaForm datosGeneralesForm) throws Exception {
		log.debug("Iniciando afectacion a la BD. Modificación de los datos generales de una Persona Fisica");
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			//En caso de que sea una nueva apertura se debe generar un nuevo Prospecto Operacion
//			if (prospectoOperacion.getIdProsOper() == null) {				
//				//prospectoOperacionesDAO.attachDirty(prospectoOperacion,usr);
//				getBitacoraManejador().logEstatusSolicitud(usr, prospectoOperacion);
//			}

			moralesDao.attachDirty(moral);
			log.debug("Actualizando información de los accesorios del Aval...");
			
			FmatfTProspectosAccionistasExtDAO prospectosAccionistasDAO = new FmatfTProspectosAccionistasExtDAO();

			for (Object entity : accesoriosList) {
				if (entity instanceof ProspectoAccionistaBean) {
					ProspectoAccionistaBean prospectoAccionistaBean = (ProspectoAccionistaBean) entity;
					prospectosAccionistasDAO.attachDirty(prospectoAccionistaBean.getProspectoAccionista());
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperacion
							, moral.getIdPersona(), TipoPersona.MORAL.getId()
							, prospectoAccionistaBean.getProspectoAccionista().getIdProsAccionista()
							, TipoAccesorio.ACCIONISTA.getIdLong()
							, rol.getIdLong()
							, AperturaConstantes.ACTIVO);
					prospectoDao.attachDirty(prospecto);
				}
			}
			
			if(datosGeneralesForm!= null){
				if(datosGeneralesForm.getTxtFechaNacimiento()!= null){
				
					MoralesDAO moralesDao = new MoralesDAO();
					FmatfTAccionistaMoral consulta = moralesDao.findUniqueByFmatfTAccionistaMoral(new Long(moral.getIdPersona()));
					
					if(consulta!= null){
						consulta.setFechaActa(Parser.mkDate(datosGeneralesForm.getTxtFechaNacimiento()));
						consulta.setMorales(new Morales(new Long(moral.getIdPersona())));
						
						moralesDao.attachDirtyFmatfTAccionistaMoral(consulta);	
					}else{
						FmatfTAccionistaMoral fmatfTAccionistaMoralNuevo = new FmatfTAccionistaMoral();
						fmatfTAccionistaMoralNuevo.setFechaActa(Parser.mkDate(datosGeneralesForm.getTxtFechaNacimiento()));
						fmatfTAccionistaMoralNuevo.setMorales(new Morales(new Long(moral.getIdPersona())));

						moralesDao.attachDirtyFmatfTAccionistaMoral(fmatfTAccionistaMoralNuevo);	
					}
					
				
				}
			}
			
			tx.commit();
			log.debug("Modificación de los datos generales de una Persona Moral terminada.");
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
	}
	
	
	
	
	
	
	

}