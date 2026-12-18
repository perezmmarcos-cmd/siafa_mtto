package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;

import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * Data access object (DAO) aplicado para operación a Datos Generales.
 * 
 * 
 * @author amarroquin
 */
public class DatosGeneralesExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(DatosGeneralesExtDAO.class);

	protected transient ProspectoExtDAO prospectoDao = new ProspectoExtDAO();
	protected transient DomiciliosExtDAO domicilioDAO = new DomiciliosExtDAO();
	protected transient TelefonosExtDAO telefonosDAO = new TelefonosExtDAO();
	protected transient ProspectoOperacionesExtDAO prospectoOperacionesDAO = new ProspectoOperacionesExtDAO();
	protected transient DatosPerNivelesExtDAO datosPerNivelesDAO = new DatosPerNivelesExtDAO();


	/**
	 * Elimina prospectos de la BD
	 * Nota: éste método debe ser implementado dentro de una transaccion de hibernate
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoAccesorio
	 * @param rol
	 * @param tipoPersona
	 */

	public void deleteProspectos(Long idProsOper, Long idPersona, TipoAccesorio tipoAccesorio, Rol rol, Long tipoPersona,Session session) {
		log.debug("Iniciando borrado de prospectos...");
		// Se construlyen instancias de Prospecto y ProspectoId
		Prospecto prospecto = new Prospecto();
		ProspectoId prospectoId = new ProspectoId();
		prospectoId.setProspectoOperaciones(new ProspectoOperaciones());
		prospectoId.setCatAccesorios(new CatAccesorios());
		prospectoId.setCatRoles(new CatRoles());
		prospectoId.setCatPersonas(new CatPersonas());

		// Se inicializa prospectoId
		prospectoId.getProspectoOperaciones().setIdProsOper(idProsOper);
		prospectoId.setIdPersona(idPersona);
		prospectoId.getCatPersonas().setTipoPersona(tipoPersona);
		if (tipoAccesorio != null) {
			prospectoId.getCatAccesorios().setTipoAccesorio(tipoAccesorio.getIdLong());
		}
		if (rol != null) {
			prospectoId.getCatRoles().setIdRol(rol.getIdLong());
		}

		prospecto.setId(prospectoId);
		List<Prospecto> prospectosList = (List<Prospecto>) prospectoDao.findBy(prospecto);
		if (prospectosList != null) {
			for (Prospecto prospectoPersistente : prospectosList) {
				prospectoDao.delete(prospectoPersistente,session);
			}
		}
		log.debug("Borrado de prospectos terminado.");
	}

	/**
	 * Actualiza un prospecto de la BD Nota: este método debe ser llamado dentro de una transacción
	 * Nota: éste método debe ser implementado dentro de una transaccion de hibernate
	 * 
	 * @param prospectoAnterior
	 * @param prospectoNuevo
	 */
	public void updateProspecto(Prospecto prospectoAnterior, Prospecto prospectoNuevo,Session session) {
		log.debug("Iniciando actualización de prospectos...");
		
		// Se construlyen instancias de Prospecto y ProspectoId
		Prospecto prospectoAnt = prospectoDao.getProspecto(prospectoAnterior);
		if (prospectoAnt == null) {
			prospectoAnt = prospectoDao.loadProspecto(prospectoAnterior.getId());
		}
		prospectoDao.delete(prospectoAnt,session);
		prospectoDao.merge(prospectoNuevo);
		
		log.debug("Actualiación de prospectos terminado.");
	}
	
	/**
	 * Actualiza una lista de TelefonoBean en la tabla Telefono y como accesorio en la tabla Prospecto
	 * Nota: éste método debe ser implementado dentro de una transacción de hibernate
	 * 
	 * @param telefonosList
	 * @param IdPersona
	 */
	public void updateTelefonos(TelefonoBean telefonoBean, Long idPersona, Session session) {
		if (telefonoBean.isSaved()) {
			// Se guarda informacion del telefono en la tabla Telefonos
			telefonosDAO.attachDirty(telefonoBean.getTelefono(), session);

			// Se guarda informacion del telefono como Accesorio en la tabla Prospectos
			telefonoBean.getAccess().getId().setIdPersona(idPersona);
			telefonoBean.getAccess().getId().setIdAccesorio(telefonoBean.getTelefono().getIdTelefono());
			prospectoDao.attachDirty(telefonoBean.getAccess(), session);
		} else {
			// En la actualización el telefono fue eliminado
			prospectoDao.delete(telefonoBean.getAccess(), session);
			telefonosDAO.delete(telefonoBean.getTelefono(), session);
		}
	}

	/**
	 * Actualiza una lista de DomicilioBean en la tabla Domicilio y como accesorio en la tabla Prospecto Nota: éste método debe ser implementado dentro de una transacción de hibernate
	 * 
	 * @param domiciliosList
	 * @param IdPersona
	 */
	public void updateDomicilios(DomicilioBean domicilioBean, Long idPersona, Session session){
		if (domicilioBean.isSaved()) {

			// Agrega un nuevo Domicilio en la tabla Domicilios
			domicilioDAO.attachDirty(domicilioBean.getDom(), session);

			// Actualiza informacion del Domicilio como Accesorio en la tabla Prospectos
			domicilioBean.getPDom().getId().setIdAccesorio(domicilioBean.getDom().getIdDomicilio());
			domicilioBean.getPDom().getId().setIdPersona(idPersona);
			prospectoDao.attachDirty(domicilioBean.getPDom(), session);
		} else {
			// El telefono fue eliminado
			prospectoDao.delete(domicilioBean.getPDom(), session);
			domicilioDAO.delete(domicilioBean.getDom(), session);

		}
	}
}