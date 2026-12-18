package finanmadrid.dominio.solicitud;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.ext.dao.FmatfTBitacoraTxnsExtDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraTxns;
import finanmadrid.persistencia.pojo.FmatfTTipoTxn;

public class BitacoraSolicitudesManejador extends SiafaManejador implements BitacoraSolicitudesService{
	private static final Log log = LogFactory.getLog(ProspectoOperacionesDAO.class);
	
	private final transient FmatfTBitacoraTxnsExtDAO fmatfTBitacoraTxnsExtDAO = new FmatfTBitacoraTxnsExtDAO();
	
	/**
	 * Guarda en la Bitacora FmatfTTipoTxn el cambio de estatus
	 * 
	 *  Este metodo es utilizado en la arquitectura vieja
	 * 
	 * @param idUsuario
	 * @param idProsOper
	 * @param estatusAnterior
	 * @param estatusNuevo
	 */	
	public void logEstatusSolicitud(Long idUsuario, Long idProsOper, String estatusAnterior, String estatusNuevo){
		log.debug("Registrando estatus de solicitud en Bitacora;");
		try {
			//Construir registro de bitacora
			FmatfTBitacoraTxns fmatfTBitacoraTxns= new FmatfTBitacoraTxns();
			fmatfTBitacoraTxns.setFechaTxn(new Date());
			fmatfTBitacoraTxns.setDescripcion("prosOper-"+idProsOper);
			fmatfTBitacoraTxns.setComportamientoInicial(estatusAnterior);
			fmatfTBitacoraTxns.setComportamientoFinal(estatusNuevo);
			
			if(idUsuario != null) {
				fmatfTBitacoraTxns.setCatUsuarios(new CatUsuarios(idUsuario));
				fmatfTBitacoraTxns.setFmatfTTipoTxn(new FmatfTTipoTxn(1l));
				fmatfTBitacoraTxnsExtDAO.save(fmatfTBitacoraTxns);
			}
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.BitacoraSolicitudesService#guardarBitacoraCambioEstatusSolicitud(java.lang.Long, java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override	
	public void guardarBitacoraCambioEstatusSolicitud(Long idUsuario, Long idProsOper, String estatusAnterior, String estatusNuevo) throws FinanMadridException {
		log.debug("Registrando el cambio de estatus...");
		try {
			// Construir registro de bitacora
			FmatfTBitacoraTxns fmatfTBitacoraTxns = new FmatfTBitacoraTxns();
			fmatfTBitacoraTxns.setFechaTxn(new Date());
			fmatfTBitacoraTxns.setDescripcion("prosOper-" + idProsOper);
			fmatfTBitacoraTxns.setComportamientoInicial(estatusAnterior);
			fmatfTBitacoraTxns.setComportamientoFinal(estatusNuevo);

			if (idUsuario != null) {
				fmatfTBitacoraTxns.setCatUsuarios(new CatUsuarios(idUsuario));
				fmatfTBitacoraTxns.setFmatfTTipoTxn(new FmatfTTipoTxn(1l));
				guardar(fmatfTBitacoraTxns);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al bitarorar el cambio de estatus.");
		}
	}
	
}
