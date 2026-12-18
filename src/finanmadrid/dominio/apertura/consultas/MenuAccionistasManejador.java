package finanmadrid.dominio.apertura.consultas;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.apertura.pmorales.accionistas.MenuAccionistaWrapper;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.AperturaBaseManejador;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.apertura.consultas.MenuAccionistasForm;
import finanmadrid.persistencia.ext.dao.FmatfTProspectosAccionistasExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 * 
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 18/07/2007
 */
@SuppressWarnings("unchecked")
public class MenuAccionistasManejador extends AperturaBaseManejador {
	private static final Log log = LogFactory.getLog(MenuAccionistasManejador.class);	
	
	private transient FmatfTProspectosAccionistasExtDAO prospectosAccionistasDAO = new FmatfTProspectosAccionistasExtDAO();	
	
	
	public void guardarRegimen(FmatfTProspectosAccionistas fmatfTProspectosAccionistas) throws Exception {
		prospectosAccionistasDAO.attachDirty(fmatfTProspectosAccionistas);
	}
	
	/**
	 * Elimina un accionista de la BD
	 * 
	 * @param prospectoOperaciones
	 * @param fisica
	 */	
	public void elimina(ProspectoOperaciones prospectoOperaciones, Fisicas fisica) throws Exception {
		log.debug("Eliminación de Accionista: " + fisica.getIdPersona());
		Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperaciones, fisica.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.ACCIONISTA.getIdLong(), Rol.ACCIONISTA.getIdLong(), AperturaConstantes.ACTIVO);
		List<Prospecto> prospectos = (List<Prospecto>) prospectoDAO.findBy(prospecto);
		for (Prospecto prospectoAccionista:prospectos){
			prospectosAccionistasDAO.eliminaDB(prospectoAccionista);
		}
		
//		ProspectoOperacionesDAO prospectoOperacionesDAO = new ProspectoOperacionesDAO(); 
//		List<FmatfTFormatoUnicoMoral> listaFmatfTFormatoUnicoMoral = prospectosAccionistasDAO.getFormatoUnico(prospectoOperaciones.getIdProsOper(), fisica.getIdPersona());
//		if(!listaFmatfTFormatoUnicoMoral.isEmpty()){
//			for (FmatfTFormatoUnicoMoral elemento : listaFmatfTFormatoUnicoMoral) {
//				prospectoOperacionesDAO.deleteFmatfTFormatoUnicoMoral(elemento);
//			}
//		}
//		
//		
//		List<FmatfTSoliciExtranjero> listaFmatfTSoliciExtranjero = prospectosAccionistasDAO.getFormatoUnicoExtranjero(prospectoOperaciones.getIdProsOper(), fisica.getIdPersona());
//		if(!listaFmatfTSoliciExtranjero.isEmpty()){
//			for (FmatfTSoliciExtranjero element : listaFmatfTSoliciExtranjero) {
//				prospectoOperacionesDAO.deleteFmatfTSoliciExtranjero(element);
//			}
//		}
		
		
		log.debug("Eliminación de Accionista [TERMINADA]");
	}
	
	public void eliminaMorales(ProspectoOperaciones prospectoOperaciones, Fisicas moral) throws Exception {
		log.debug("Eliminación de Accionista: " + moral.getIdPersona());
		Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperaciones, moral.getIdPersona(), TipoPersona.MORAL.getId(), null, TipoAccesorio.ACCIONISTA.getIdLong(), Rol.ACCIONISTA.getIdLong(), AperturaConstantes.ACTIVO);
		List<Prospecto> prospectos = (List<Prospecto>) prospectoDAO.findBy(prospecto);
		for (Prospecto prospectoAccionista:prospectos){
			prospectosAccionistasDAO.eliminaDB(prospectoAccionista);
		}
		
//		ProspectoOperacionesDAO prospectoOperacionesDAO = new ProspectoOperacionesDAO(); 
//		List<FmatfTFormatoUnicoMoral> listaFmatfTFormatoUnicoMoral = prospectosAccionistasDAO.getFormatoUnico(prospectoOperaciones.getIdProsOper(), moral.getIdPersona());
//		if(!listaFmatfTFormatoUnicoMoral.isEmpty()){
//			for (FmatfTFormatoUnicoMoral elemento : listaFmatfTFormatoUnicoMoral) {
//				prospectoOperacionesDAO.deleteFmatfTFormatoUnicoMoral(elemento);
//			}
//		}
//		
//		
//		List<FmatfTSoliciExtranjero> listaFmatfTSoliciExtranjero = prospectosAccionistasDAO.getFormatoUnicoExtranjero(prospectoOperaciones.getIdProsOper(), moral.getIdPersona());
//		if(!listaFmatfTSoliciExtranjero.isEmpty()){
//			for (FmatfTSoliciExtranjero element : listaFmatfTSoliciExtranjero) {
//				prospectoOperacionesDAO.deleteFmatfTSoliciExtranjero(element);
//			}
//		}
		
		log.debug("Eliminación de Accionista [TERMINADA]");
	}
	
	
	/**
	 * Valida si la cantidad de accionistas asociados a la operacion es la maxima 
	 * 
	 * @param idProsOper
	 * @throws ValidationException
	 * @throws Exception
	 */
	public void validarCantidadMaximaAccionistas(Long idProsOper) throws ValidationException, Exception{
		List accesorioList = consultarAccionistas(idProsOper);
		accesorioList.addAll(consultarAccionistasMorales(idProsOper));
//		if (accesorioList.size() >= AperturaConstantes.MAX_ACCIONISTAS) {
//			throw new ValidationException("validacion.max","Accionistas",AperturaConstantes.MAX_ACCIONISTAS.toString());
//		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @throws ValidationException
	 * @throws Exception
	 */
	public void validarAccionistaNuevo(Long idProsOper) throws ValidationException, Exception{
		List<MenuAccionistaWrapper> accesorioList = consultarAccionistas(idProsOper);
		accesorioList.addAll(consultarAccionistasMorales(idProsOper));
		int particiacionTotal=0;
		for (MenuAccionistaWrapper accionista : accesorioList) {
			particiacionTotal += accionista.getParticipacion();	
		}
		if ( particiacionTotal >= AperturaConstantes.PARTICIPACION_TOTAL) {
			throw new ValidationException("validacion.accionistas.participacion_total");
		}
//		if (accesorioList.size() >= AperturaConstantes.MAX_ACCIONISTAS) {
//			throw new ValidationException("validacion.max", "Accionitas", AperturaConstantes.MAX_ACCIONISTAS.toString());
//		}
	}
	
	
	
	/**
	 * Regresa una lista de accionistas perteneciente a determinada persona moral
	 * 
	 * @param prospectoOperaciones
	 * @param moral
	 * @return
	 */
	public List<MenuAccionistaWrapper> consultarAccionistas(Long idProsOper) throws Exception{
		log.debug("Consulta de Persona Moral...");
		List<MenuAccionistaWrapper> accionistasWrapper = new ArrayList<MenuAccionistaWrapper>();
		try {
			List<Object[]> accinistasList =  prospectosAccionistasDAO.getMenuAccionistas(idProsOper, TipoPersona.FISICA.getId(), TipoAccesorio.ACCIONISTA.getIdLong(), Rol.ACCIONISTA.getIdLong());
			for (Object[] accionista: accinistasList) {
				MenuAccionistaWrapper menuAccionista = new MenuAccionistaWrapper();
				menuAccionista.setIdAccionista(((BigDecimal)accionista[0]).longValue());
				menuAccionista.setNombre((String)accionista[1]);
				menuAccionista.setPaterno((String)accionista[2]);
				menuAccionista.setMaterno((String)accionista[3]);
				menuAccionista.setRfc((String)accionista[4]);
				menuAccionista.setParticipacion(((BigDecimal)accionista[5]).longValue());
				menuAccionista.setCargoPublico((String)accionista[6]);
				menuAccionista.setRegimen((String)accionista[7]);
				accionistasWrapper.add(menuAccionista);
			}
		} catch (Exception e) {
			log.error("Error en consulta menu accionistas");
			throw e;
		}
		log.debug("Consulta de Persona Moral [TERMINADA]");
		return accionistasWrapper;
	}

	public List<MenuAccionistaWrapper> consultarAccionistasMorales(Long idProsOper) throws Exception{
		log.debug("Consulta de Persona Moral...");
		List<MenuAccionistaWrapper> accionistasWrapper = new ArrayList<MenuAccionistaWrapper>();
		try {
			List<Object[]> accinistasList =  prospectosAccionistasDAO.getMenuAccionistasMorales(idProsOper, TipoPersona.MORAL.getId(), TipoAccesorio.ACCIONISTA.getIdLong(), Rol.ACCIONISTA.getIdLong());
			for (Object[] accionista: accinistasList) {
				MenuAccionistaWrapper menuAccionista = new MenuAccionistaWrapper();
				menuAccionista.setIdAccionista(((BigDecimal)accionista[0]).longValue());
				menuAccionista.setNombre((String)accionista[1]);
				menuAccionista.setPaterno((String)accionista[2]);
				menuAccionista.setMaterno((String)accionista[3]);
				menuAccionista.setRfc((String)accionista[4]);
				menuAccionista.setParticipacion(((BigDecimal)accionista[5]).longValue());
				menuAccionista.setCargoPublico((String)accionista[6]);
				menuAccionista.setRegimen((String)accionista[7]);
				accionistasWrapper.add(menuAccionista);
			}
		} catch (Exception e) {
			log.error("Error en consulta menu accionistas");
			throw e;
		}
		log.debug("Consulta de Persona Moral [TERMINADA]");
		return accionistasWrapper;
	}
	
	
	/**
	 * Copia los datos del modelo a la forma
	 * 
	 * @param menuAccionistasForm
	 * @param accionista
	 */
	public void actualizarForma(MenuAccionistasForm menuAccionistasForm, Fisicas accionista) {
		log.debug("Carga de datos en pantalla modificar...");
		menuAccionistasForm.setTxtNombre(accionista.getNombre());
		menuAccionistasForm.setTxtPaterno(accionista.getPaterno());
		menuAccionistasForm.setTxtMaterno(accionista.getMaterno());
		menuAccionistasForm.setTxtRFC(accionista.getRfc());
		menuAccionistasForm.setIdPersonaAccionista(accionista.getIdPersona().toString());
		log.debug("Carga de datos en pantalla modificar [TERMINADA] ");
	}
}
