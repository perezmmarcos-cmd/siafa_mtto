package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.solicitud.moral.ProspectoAccionistaBean;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * Data access object (DAO) aplicado para operación a Datos Generales.
 * 
 * 
 * @author amarroquin
 */
@SuppressWarnings("unchecked")
public class DatosGeneralesFisicasExtDAO extends DatosGeneralesExtDAO {
	private static final Log log = LogFactory.getLog(DatosGeneralesFisicasExtDAO.class);
	// property constants
	public static final String DESCRIPCION = "Operaciones para avales";

	private transient FisicasExtDAO fisicasDAO = new FisicasExtDAO();
	private FmatfTProspectosAccionistasExtDAO prospectosAccionistasDAO = new FmatfTProspectosAccionistasExtDAO();
	
	/**
	 * Inserta en DB una persona fisica con todos sus accesorios
	 * 
	 * @param fisica
	 * @param accesoriosList
	 * @throws Exception
	 */
	public void insertarDb(ProspectoOperaciones prospectoOperacion, Fisicas fisica, List accesoriosList, Rol rol) throws Exception {
		log.debug("Iniciando afectacion a la BD. Modificación de los datos generales de una Persona Fisica");
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			
			// Se agregan los valores de actividad empresarial y cve de banxico para una persona fisica.
			if(fisica.getActividad() == null){
				fisica.setActividad(2);
				CatClavesBanxico cbx = fisicasDAO.getClaveBanxico(0L);
				fisica.setCatClavesBanxico(cbx);
			}
			
			if (fisica.getIdPersona() == null){
				fisicasDAO.attachDirty(fisica);
			}
			
			log.debug("Actualizando información de los accesorios del Aval...");
			for (Object entity : accesoriosList) {
				if 	(entity instanceof ProspectoAccionistaBean) {
					ProspectoAccionistaBean prospectoAccionistaBean = (ProspectoAccionistaBean) entity;
					prospectosAccionistasDAO.attachDirty(prospectoAccionistaBean.getProspectoAccionista());
					Prospecto prospecto = ProspectoExtDAO.construirProspecto(prospectoOperacion, fisica.getIdPersona(), TipoPersona.FISICA.getId(), prospectoAccionistaBean.getProspectoAccionista().getIdProsAccionista(), TipoAccesorio.ACCIONISTA.getIdLong(), rol.getIdLong(), AperturaConstantes.ACTIVO);
					prospectoDao.attachDirty(prospecto);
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
	 * Actualiza la infromación de la persona fisica
	 * 
	 * @param prosOper
	 * @param fisica
	 * @param accesoriosList
	 * @param idPersonaAnterior
	 * @param rol
	 * @throws Exception
	 */
	public void updatedDB(ProspectoOperaciones prosOper, Fisicas fisica, List accesoriosList, Long idPersonaAnterior, Rol rol) throws Exception {
		log.debug("Iniciando afectacion a la BD. Modificación de los datos generales de una Persona Fisica");
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {

			// Evalua si hubo cambio en el RFC de la persona fisica
			if (idPersonaAnterior != fisica.getIdPersona()) {
				log.debug("Actualizando referencias de los accesorios ...");
				// Si la persona fisica no esta registrada end el sistema se crea una nueva
				if (fisica.getIdPersona() == null){
					fisicasDAO.attachDirty(fisica);
				}

				// Borramos los prospectos anteriores
				deleteProspectos(prosOper.getIdProsOper(), idPersonaAnterior, null, rol, SiafaConstantes.TipoPersona.FISICA.getId(),session);
				
			}
			session.flush();
			log.debug("Actualizando información de los accesorios ...");
			for (Object entity : accesoriosList) {
				if (entity instanceof ProspectoAccionistaBean) {
					if (entity instanceof ProspectoAccionistaBean) {
						ProspectoAccionistaBean prospectoAccionistaBean = (ProspectoAccionistaBean) entity;
						prospectosAccionistasDAO.attachDirty(prospectoAccionistaBean.getProspectoAccionista());
						prospectoAccionistaBean.getAccess().getId().setIdAccesorio(prospectoAccionistaBean.getProspectoAccionista().getIdProsAccionista());
						prospectoAccionistaBean.getAccess().getId().setIdPersona(fisica.getIdPersona());
						prospectoDao.attachDirty(prospectoAccionistaBean.getAccess());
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