package finanmadrid.actions.catalogos.logger;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.LoggerNivelesConf;
import org.fmm.logger.LoggerPaquetesConf;
import org.fmm.logger.LoggerProcesosConf;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.logger.LoggerService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.LoggerForm;

/**
 * 
 * @author AMARROQUIN
 * 
 *
 */
@SuppressWarnings("unchecked")
public class LoggerAction extends MenuSiafaAction {
	
	private LoggerService loggerManejador;

	/**
	 * 
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		LoggerForm forma = (LoggerForm) form;
		
		if ("proceso".equals(forma.getSubOp())) {
			forma.setNombrePaquete("");
			List<LoggerProcesosConf> procesosList = (List<LoggerProcesosConf>) siafaManejador.findByProperty("proceso", "%"+forma.getNombreProceso()+"%", LoggerProcesosConf.class,Order.asc("idNivel"));
			forma.setProcesosList(procesosList);			
			
		} else if ("paquete".equals(forma.getSubOp())) {
			forma.setNombreProceso("");
			List<LoggerPaquetesConf> paquetesList = (List<LoggerPaquetesConf>) siafaManejador.findByProperty("nombreCanonico", "%"+forma.getNombrePaquete()+"%", LoggerPaquetesConf.class,Order.asc("idNivel"));
			forma.setPaquetesList(paquetesList);			
		}
	}
	
	/**
	 * 
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		LoggerForm forma = (LoggerForm) form;
		if ("activar".equals(forma.getSubOp())) {
			loggerManejador.activarNivel(forma.getIdNivel());
			
		} else if ("agregarNivel".equals(forma.getSubOp())) {
			loggerManejador.guardarNivel();
		}
		loggerManejador.actualizarLoggerSingleton();
	}

	/**
	 * 
	 */
	@Override
	protected void eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		LoggerForm forma = (LoggerForm) form;
		if ("eliminarNivel".equals(forma.getSubOp())) {
			loggerManejador.eliminarNivel(forma.getUltimoNivel());
		} else if ("paquete".equals(forma.getSubOp())) {
			loggerManejador.eliminarPaquete(forma.getIdPaquete());
		}
		loggerManejador.actualizarLoggerSingleton();
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		LoggerForm forma = (LoggerForm) form;

		forma.setNivelesList((List<LoggerNivelesConf>) catalogosService.findCatalog(LoggerNivelesConf.class, Order.asc("idNivel")));
		
		if (forma.getProcesosList().isEmpty()) {
			forma.setProcesosList((List<LoggerProcesosConf>) catalogosService.findCatalog(LoggerProcesosConf.class, Order.asc("idNivel")));			
		}

		if (forma.getPaquetesList().isEmpty()) {
			forma.setPaquetesList((List<LoggerPaquetesConf>) catalogosService.findCatalog(LoggerPaquetesConf.class, Order.asc("idNivel")));			
		}
		
		Long ultimoNivel = siafaManejador.getMaxID(LoggerNivelesConf.class, "idNivel");
		forma.setUltimoNivel(ultimoNivel -1 );
		
		LoggerNivelesConf nivelActivo = (LoggerNivelesConf) siafaManejador.findUniqueByProperty("activo", true, LoggerNivelesConf.class);
		forma.setIdNivel(nivelActivo.getIdNivel());
		
	}

	public void setLoggerManejador(LoggerService loggerManejador) {
		this.loggerManejador = loggerManejador;
	}

	
}
