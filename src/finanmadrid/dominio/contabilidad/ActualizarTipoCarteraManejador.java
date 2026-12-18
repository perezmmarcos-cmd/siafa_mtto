package finanmadrid.dominio.contabilidad;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

public class ActualizarTipoCarteraManejador extends SiafaManejador implements ActualizarTipoCarteraService {
	private static final Log log = LogFactory.getLog(ActualizarTipoCarteraManejador.class);

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ActualizarTipoCarteraService#guardarTipoCarteraMoral(java.lang.Long, java.lang.Long)
	 */
	public void guardarTipoCarteraMoral(Long idProsOper, Long tipoCartera)throws FinanMadridException{
		log.debug("guardarTipoCarteraMoral en ActualizarTipoCarteraManejador");
		try {
	        Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
	        operaciones.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(tipoCartera));
	        guardar(operaciones);
	        
	 	   } catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarTipoCarteraMoral.");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ActualizarTipoCarteraService#guardarTipoCarteraFisica(java.lang.Long, java.lang.Long)
	 */
	public void guardarTipoCarteraFisica(Long idProsOper, Long tipoCartera)throws FinanMadridException{
		log.debug("guardarTipoCarteraFisica en ActualizarTipoCarteraManejador");
		try {
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", idProsOper);
	        ProspectosFisicos prospectosFisicos = (ProspectosFisicos) findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
	        prospectosFisicos.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(tipoCartera));
	        guardar(prospectosFisicos);
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			operaciones.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(tipoCartera));
	        guardar(operaciones);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarTipoCarteraFisica.");
		}
		
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ActualizarTipoCarteraService#consultarTipoCartera(java.lang.Long)
	 */
	public String consultarTipoCartera(Long idProsOper)throws FinanMadridException{
		log.debug("consultarTipoCartera en ActualizarTipoCarteraManejador");
		try {
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			return operaciones.getFmatfTCatTiposCartera().getIdTipoCartera().toString();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarTipoCartera.");
		}
		
	}
	
	
}
