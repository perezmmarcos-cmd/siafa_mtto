package finanmadrid.dominio.apertura.morales.accionista;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;

import finanmadrid.actions.apertura.pmorales.accionistas.MenuAccionistaWrapper;
import finanmadrid.beans.solicitud.moral.ProspectoAccionistaBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.DatosGeneralesManejador;
import finanmadrid.dominio.apertura.consultas.MenuAccionistasManejador;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.apertura.pmorales.accionistas.DatosGeneralesAccionistaForm;
import finanmadrid.persistencia.ext.dao.DatosGeneralesFisicasExtDAO;
import finanmadrid.persistencia.ext.dao.DatosGeneralesMoralesExtDAO;
import finanmadrid.persistencia.ext.dao.MoralesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTAccionistaMoral;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class DatosGeneralesAccionistasManejador extends DatosGeneralesManejador {
	private static final Log log = LogFactory.getLog(DatosGeneralesAccionistasManejador.class);
	
	private transient DatosGeneralesFisicasExtDAO datosGeneralesFisicasExtDAO = new DatosGeneralesFisicasExtDAO();
	private transient MenuAccionistasManejador menuAccionistasManejador = new MenuAccionistasManejador();
	
	/**
	 * Inserta una nueva persona moral a la BD
	 * 
	 * @param prosOper
	 * @param objeto
	 * @param rol
	 * @throws Exception
	 */
	public Fisicas insertar(ProspectoOperaciones prospectoOperacion, Fisicas fisica, DatosGeneralesAccionistaForm datosGeneralesForm, Rol rol) throws ValidationException, Exception{
		// instanciamos los objectos minimos requeridos
		List accesoriosList = new ArrayList();
		
		ProspectoAccionistaBean prospectoAccionistaBean = new ProspectoAccionistaBean();
		prospectoAccionistaBean.setProspectoAccionista(new FmatfTProspectosAccionistas());
		accesoriosList.add(prospectoAccionistaBean);

		try {
			fisica = validarAccionista(fisica, datosGeneralesForm);			
			actualizarDatosAccionista(accesoriosList, datosGeneralesForm);
			datosGeneralesFisicasExtDAO.insertarDb(prospectoOperacion, fisica, accesoriosList, rol);
		} catch (ValidationException e){
			throw e;
		} catch (Exception e){
			log.error("Al insertar un Accionista: " + e.getMessage());
			throw e;
		}
		return fisica;
	}
	
	
	public Morales insertarMoralesAccionista(ProspectoOperaciones prospectoOperacion, Morales morales, DatosGeneralesAccionistaForm datosGeneralesForm, Rol rol) throws ValidationException, Exception{
		// instanciamos los objectos minimos requeridos
		List accesoriosList = new ArrayList();
		
		ProspectoAccionistaBean prospectoAccionistaBean = new ProspectoAccionistaBean();
		prospectoAccionistaBean.setProspectoAccionista(new FmatfTProspectosAccionistas());
		accesoriosList.add(prospectoAccionistaBean);

		try {
			morales = validarAccionistaMorales(morales, datosGeneralesForm);			
			actualizarDatosAccionista(accesoriosList, datosGeneralesForm);
			
			DatosGeneralesMoralesExtDAO datosGeneralesMoralesExtDAO = new DatosGeneralesMoralesExtDAO();
			datosGeneralesMoralesExtDAO.insertarDbJustMorales(prospectoOperacion, morales, accesoriosList, rol,datosGeneralesForm);
		} catch (ValidationException e){
			throw e;
		} catch (Exception e){
			log.error("Al insertar un Accionista: " + e.getMessage());
			throw e;
		}
		return morales;
	}
	
	
	
	/**
	 * Valida si la participación a ingresar, sumada a la de los demas accionistas, esta dentro del rango de 0-100
	 * 
	 * @param idProsOper
	 * @param participacion
	 * @throws ValidationException
	 * @throws Exception
	 */
	public void validarParticipacionTotal(Long idProsOper, Long idPersona,Integer participacion) throws ValidationException, Exception{
		List<MenuAccionistaWrapper> accesorioList = menuAccionistasManejador.consultarAccionistas(idProsOper);
		accesorioList.addAll(menuAccionistasManejador.consultarAccionistasMorales(idProsOper));
		int particiacionTotal=0;
		for (MenuAccionistaWrapper accionista : accesorioList) {
			if (!accionista.getIdAccionista().equals(idPersona)){
				particiacionTotal += accionista.getParticipacion();	
			}
		}
		if ((particiacionTotal + participacion) > AperturaConstantes.PARTICIPACION_TOTAL) {
			throw new ValidationException("validacion.accionistas.participacion", (AperturaConstantes.PARTICIPACION_TOTAL - particiacionTotal) + "");
		}
	}
	
	/**
	 * Realiza la actualizacion de los datos y la afectacion de los modelos en la BD
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param lst
	 */
	public Fisicas actualizar(ProspectoOperaciones prospectoOperaciones, Fisicas fisica, List accesoriosList, DatosGeneralesAccionistaForm datosGeneralesForm, Rol rol) throws Exception {
		log.info("[Iniciando] Modificación de Accionista...");
		
		try {
		
			// Guardamos el id del avalanterior para que podamos borrar los prospectos anteoriores
			Long idAvalAnterior = fisica.getIdPersona();
			// Buscamos si el RFC obtenido de la forma ya existe en la BD
			fisica = validarAccionista(fisica, datosGeneralesForm);
			//Actuializamos los accesorios con la informacion de la forma 
			actualizarDatosAccionista(accesoriosList, datosGeneralesForm);
			//Verificamoa los prospectos de cada modelo
			validarProspectoAccionista(prospectoOperaciones, fisica, accesoriosList, rol);
			// Realiza la afectacion a la BD de los modelos actualizados
			datosGeneralesFisicasExtDAO.updatedDB(prospectoOperaciones, fisica, accesoriosList, idAvalAnterior, rol);
			
		} catch (Exception e) {
			log.error("Al actualizar un Persona Moral: " + e.getMessage());
			throw e;
		}
		log.info("Modificación de Accionista [Terminado] ");
		return fisica;
		
	}
	
	
	public Morales actualizarMorales(ProspectoOperaciones prospectoOperaciones, Morales morales, List accesoriosList, DatosGeneralesAccionistaForm datosGeneralesForm, Rol rol) throws Exception {
		log.info("[Iniciando] Modificación de Accionista...");
		
		try {
		
			// Guardamos el id del avalanterior para que podamos borrar los prospectos anteoriores
			Long idAvalAnterior = morales.getIdPersona();
			// Buscamos si el RFC obtenido de la forma ya existe en la BD
			morales = validarAccionistaMorales(morales, datosGeneralesForm);
			//Actuializamos los accesorios con la informacion de la forma 
			actualizarDatosAccionista(accesoriosList, datosGeneralesForm);
			//Verificamoa los prospectos de cada modelo
			validarProspectoAccionistaMorales(prospectoOperaciones, morales, accesoriosList, rol);
			// Realiza la afectacion a la BD de los modelos actualizados
			
			DatosGeneralesMoralesExtDAO datosGeneralesMoralesExtDAO = new DatosGeneralesMoralesExtDAO();
			datosGeneralesMoralesExtDAO.updatedDBMorales(prospectoOperaciones, morales, accesoriosList, idAvalAnterior, rol,datosGeneralesForm);
			
		} catch (Exception e) {
			log.error("Al actualizar un Persona Moral: " + e.getMessage());
			throw e;
		}
		log.info("Modificación de Accionista [Terminado] ");
		return morales;
		
	}
	
	/**
	 * Verifica si el accesorio tiene un prospecto asignado si no crea uno nuevo
	 * 
	 * @param prosOper
	 * @param fisica
	 * @param accesoriosList
	 * @param rol
	 */
	private void validarProspectoAccionista(ProspectoOperaciones prosOper, Fisicas fisica, List accesoriosList, Rol rol){
		log.debug("Actualizando información de los accesorios del Aval...");
		for (Object entity : accesoriosList) {
			if (entity instanceof ProspectoAccionistaBean){
				ProspectoAccionistaBean prospectoAccionistaBean = (ProspectoAccionistaBean) entity;
				if (prospectoAccionistaBean.getAccess() == null){
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prosOper, fisica.getIdPersona(), TipoPersona.FISICA.getId(), prospectoAccionistaBean.getProspectoAccionista().getIdProsAccionista(), TipoAccesorio.ACCIONISTA.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					prospectoAccionistaBean.setAccess(prospecto);
				}
			}
		}
	}
	
	private void validarProspectoAccionistaMorales(ProspectoOperaciones prosOper, Morales morales, List accesoriosList, Rol rol){
		log.debug("Actualizando información de los accesorios del Aval...");
		for (Object entity : accesoriosList) {
			if (entity instanceof ProspectoAccionistaBean){
				ProspectoAccionistaBean prospectoAccionistaBean = (ProspectoAccionistaBean) entity;
				if (prospectoAccionistaBean.getAccess() == null){
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prosOper, morales.getIdPersona(), TipoPersona.MORAL.getId(), prospectoAccionistaBean.getProspectoAccionista().getIdProsAccionista(), TipoAccesorio.ACCIONISTA.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					prospectoAccionistaBean.setAccess(prospecto);
				}
			}
		}
	}
	
	/**
	 * Actualiza los los objetos de la lista con los del valueObject
	 * 
	 * @param moral
	 * @param accesoriosList
	 * @param objeto
	 */
	public void actualizarDatosAccionista(List accesoriosList, DatosGeneralesAccionistaForm datosGeneralesForm) throws Exception{
		try {

			for(Object accesorio:accesoriosList){
				if (accesorio instanceof ProspectoAccionistaBean){
					ProspectoAccionistaBean prospectoAccionistaBean = (ProspectoAccionistaBean) accesorio;

					if (AperturaConstantes.ACTIVO.equals(datosGeneralesForm.getCboCargoPublico())){
						prospectoAccionistaBean.getProspectoAccionista().setCargoPublico(datosGeneralesForm.getTxtCargoPublico());	
					} else{
						prospectoAccionistaBean.getProspectoAccionista().setCargoPublico(null);
					}
					
					prospectoAccionistaBean.getProspectoAccionista().setParticipacionPorcentaje(Parser.mkLong(datosGeneralesForm.getTxtParticipacionPropor()));
//					prospectoAccionistaBean.getProspectoAccionista().setParticipacionMonto(participacionMonto); Pro definir si se incluye o no
				}
			}
		} catch(Exception e){
			log.error("Error en al parsear los datos de la forma a los modelos: " + e.getMessage().toString());
			throw e;
		}
	}
	
	/**
	 * Actualiza los los objetos de la lista con los del valueObject
	 * 
	 * @param fisica
	 * @param accesoriosList
	 * @param objeto
	 */
	public void actualizarForma(Fisicas fisica, List accesoriosList, DatosGeneralesAccionistaForm datosGeneralesForm) throws Exception{
		SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
		try {
			if (fisica != null) {
				if (fisica.getIdPersona() != null){
					datosGeneralesForm.setIdPersonaAccionista(fisica.getIdPersona().toString());
				}
				datosGeneralesForm.setTxtCliRfc(fisica.getRfc());
				datosGeneralesForm.setTxtNombre(fisica.getNombre());
				datosGeneralesForm.setTxtPaterno(fisica.getPaterno());
				datosGeneralesForm.setTxtMaterno(fisica.getMaterno());
				datosGeneralesForm.setTxtFechaNacimiento(fecha.format(fisica.getFechaNacimiento()));
			}
			for(Object accesorio:accesoriosList){
				if (accesorio instanceof ProspectoAccionistaBean){
					ProspectoAccionistaBean prospectoAccionistaBean = (ProspectoAccionistaBean) accesorio;
					
					if (Str.tieneValor(prospectoAccionistaBean.getProspectoAccionista().getCargoPublico())){
						datosGeneralesForm.setTxtCargoPublico(prospectoAccionistaBean.getProspectoAccionista().getCargoPublico());
						datosGeneralesForm.setCboCargoPublico(AperturaConstantes.ACTIVO);
					} else {
						datosGeneralesForm.setCboCargoPublico(AperturaConstantes.NO_ACTIVO);
					}
					
					datosGeneralesForm.setTxtParticipacionPropor(prospectoAccionistaBean.getProspectoAccionista().getParticipacionPorcentaje().toString());
//					prospectoAccionistaBean.getProspectoAccionista().setParticipacionMonto(participacionMonto); Pro definir si se incluye o no
				}
			}
		} catch(Exception e){
			log.error("Error en al parsear los datos de la forma a los modelos: " + e.getMessage().toString());
			throw e;
		}
	}
	
	
	
	public void actualizarFormaMorales(Morales morales, List accesoriosList, DatosGeneralesAccionistaForm datosGeneralesForm) throws Exception{
		//SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
		try {
			if (morales != null) {
				if (morales.getIdPersona() != null){
					datosGeneralesForm.setIdPersonaAccionista(morales.getIdPersona().toString());
				}
				datosGeneralesForm.setTxtCliRfc(morales.getRfc());
				datosGeneralesForm.setTxtNombre(morales.getRazonSocial());
				//datosGeneralesForm.setTxtPaterno(fisica.getPaterno());
				//datosGeneralesForm.setTxtMaterno(fisica.getMaterno());
				
				FmatfTAccionistaMoral consulta = moralesDao.findUniqueByFmatfTAccionistaMoral(new Long(morales.getIdPersona()));
				if(consulta != null){
					datosGeneralesForm.setTxtFechaNacimiento(Parser.shDate(consulta.getFechaActa()));
				}
				
			
			}
			for(Object accesorio:accesoriosList){
				if (accesorio instanceof ProspectoAccionistaBean){
					ProspectoAccionistaBean prospectoAccionistaBean = (ProspectoAccionistaBean) accesorio;
					
					if (Str.tieneValor(prospectoAccionistaBean.getProspectoAccionista().getCargoPublico())){
						datosGeneralesForm.setTxtCargoPublico(prospectoAccionistaBean.getProspectoAccionista().getCargoPublico());
						datosGeneralesForm.setCboCargoPublico(AperturaConstantes.ACTIVO);
					} else {
						datosGeneralesForm.setCboCargoPublico(AperturaConstantes.NO_ACTIVO);
					}
					
					datosGeneralesForm.setTxtParticipacionPropor(prospectoAccionistaBean.getProspectoAccionista().getParticipacionPorcentaje().toString());
//					prospectoAccionistaBean.getProspectoAccionista().setParticipacionMonto(participacionMonto); Pro definir si se incluye o no
				}
			}
		} catch(Exception e){
			log.error("Error en al parsear los datos de la forma a los modelos: " + e.getMessage().toString());
			throw e;
		}
	}
	
	
	/**
	 * Regresa una Lista de Accionistas filtrado por idProsOper y id de la persona
	 * 
	 * @param prospectoOperacion
	 * @param fisica
	 * @param accesoriosList
	 * @param rol	
	 */
	public List consultarAccionista(ProspectoOperaciones prospectoOperacion, Fisicas fisica, Rol rol) throws Exception{
		log.info("[Iniciando] Consulta de Accesorio");
		List accesoriosList = new ArrayList();
		try {

			Session session = HibernateSessionFactory.getSession();
			/*PROSPECTO ACCIONISTA*/
			ProspectoAccionistaBean prospectoAccionistaBean = new ProspectoAccionistaBean();
			Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperacion, fisica.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.ACCIONISTA.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoDAO.findBy(prospecto).get(0);
			prospectoAccionistaBean.setAccess(prospecto);
			prospectoAccionistaBean.setProspectoAccionista((FmatfTProspectosAccionistas) session.get(FmatfTProspectosAccionistas.class, prospecto.getId().getIdAccesorio()));
			accesoriosList.add(prospectoAccionistaBean);

		} catch (Exception e) {
			log.error(e.getMessage());
		}
		log.info("Consulta de Accesorio [Terminado]");
		return accesoriosList;
	}
	
	

	
	public List consultarAccionistaMorales(ProspectoOperaciones prospectoOperacion, Morales morales, Rol rol) throws Exception{
		log.info("[Iniciando] Consulta de Accesorio");
		List accesoriosList = new ArrayList();
		try {

			Session session = HibernateSessionFactory.getSession();
			/*PROSPECTO ACCIONISTA*/
			ProspectoAccionistaBean prospectoAccionistaBean = new ProspectoAccionistaBean();
			Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperacion, morales.getIdPersona(), TipoPersona.MORAL.getId(), null, TipoAccesorio.ACCIONISTA.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoDAO.findBy(prospecto).get(0);
			prospectoAccionistaBean.setAccess(prospecto);
			prospectoAccionistaBean.setProspectoAccionista((FmatfTProspectosAccionistas) session.get(FmatfTProspectosAccionistas.class, prospecto.getId().getIdAccesorio()));
			accesoriosList.add(prospectoAccionistaBean);

		} catch (Exception e) {
			log.error(e.getMessage());
		}
		log.info("Consulta de Accesorio [Terminado]");
		return accesoriosList;
	}
	
	/**
	 * Valida si el RFC ya existe en la BD, si es asi, recupera el objeto y regresa el id de la persona anterior
	 * 
	 * @param fisica
	 * @return
	 */
	protected Fisicas validarAccionista(Fisicas fisica, DatosGeneralesAccionistaForm datosGeneralesForm) throws Exception{
		SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
		Fisicas fisicaParam = new Fisicas();
		fisicaParam.setRfc(datosGeneralesForm.getTxtCliRfc());
		List<Fisicas> fisicasList = (List<Fisicas>) fisicasDao.findBy(fisicaParam);
		for (Fisicas fis : fisicasList) {
			fisicaParam = fis;
			break;
		}
		// actualizamos campo 
		if (fisicaParam.getIdPersona() == null){
			fisicaParam.setNombre(datosGeneralesForm.getTxtNombre());	
			fisicaParam.setPaterno(datosGeneralesForm.getTxtPaterno());
			fisicaParam.setMaterno(datosGeneralesForm.getTxtMaterno());
			fisicaParam.setFechaNacimiento(fecha.parse(datosGeneralesForm.getTxtFechaNacimiento()));
		}
		return fisicaParam;
	}
	
	
	protected Morales validarAccionistaMorales(Morales morales, DatosGeneralesAccionistaForm datosGeneralesForm) throws Exception{
		//SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
		Morales moralesParam = new Morales();
		moralesParam.setRfc(datosGeneralesForm.getTxtCliRfc());
		
		MoralesExtDAO moralesExtDAO = new MoralesExtDAO();
		
		List<Morales> moralesList = (List<Morales>) moralesExtDAO.findBy(moralesParam);
		for (Morales mor : moralesList) {
			moralesParam = mor;
			break;
		}
		// actualizamos campo 
		if (moralesParam.getIdPersona() == null){
			moralesParam.setRazonSocial(datosGeneralesForm.getTxtNombre());	
			//moralesParam.setPaterno(datosGeneralesForm.getTxtPaterno());
			//moralesParam.setMaterno(datosGeneralesForm.getTxtMaterno());
			//moralesParam.setFechaNacimiento(fecha.parse(datosGeneralesForm.getTxtFechaNacimiento()));
		}
		return moralesParam;
	}
	
	
	
	
}
