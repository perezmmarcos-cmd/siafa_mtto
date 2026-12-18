package hildebrando.framework.util.remote;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.ProcesoNegocio;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * 
 * @author AMARROQUIN
 * @since 2018/11/28 
 *
 */
public class RProcesosActivosBean {
	private static final Log log = LogFactory.getLog(RProcesosActivosBean.class);
	
	private ProcesosActivosService procesosActivosManejador; 
	
	
	
	public Boolean validarProcesoActivo(Long idProceso, Long idUsuario) throws FinanMadridException {
		log.debug("Validando proceso activo descarga de archivo para el usuario "+ idUsuario);
		try {
			return procesosActivosManejador.validarProcesoActivo(idProceso, idUsuario);	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si el proceso "+ProcesoNegocio.DESCARGA_ARCHIVO.name()+" se encuentra activo para el usuario "+idUsuario);
		}
		
	}
	
	
	/**
	 * 
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean validarDescargaArchivos(Long idUsuario) throws FinanMadridException {
		log.debug("Validando proceso activo descarga de archivo para el usuario "+ idUsuario);
		try {
			return procesosActivosManejador.validarProcesoActivo(ProcesoNegocio.DESCARGA_ARCHIVO.getId(),idUsuario);	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si el proceso "+ProcesoNegocio.DESCARGA_ARCHIVO.name()+" se encuentra activo para el usuario "+idUsuario);
		}
		
	}

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean validarAplicacionCobrosLote() throws FinanMadridException {
		log.debug("Validando proceso activo aplicación de cobros bath");
		try {
			return procesosActivosManejador.validarProcesoActivo(ProcesoNegocio.APLICACION_COBROS_LOTE.getId());	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar si el proceso "+ProcesoNegocio.APLICACION_COBROS_LOTE.name()+" se encuentra activo");
		}
		
	}

	public void setProcesosActivosManejador(ProcesosActivosService procesosActivosManejador) {
		this.procesosActivosManejador = procesosActivosManejador;
	}
	

}
