package finanmadrid.actions.catalogos.logger;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.LoggerNivelesConf;
import org.fmm.logger.LoggerProcesosConf;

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
 */
public class LoggerProcesosAction extends MenuSiafaAction { 
	
	private LoggerService loggerManejador;
	
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		LoggerForm forma = (LoggerForm) form;
		forma.getProceso().setIdProceso(forma.getIdProceso());
		loggerManejador.guardarProceso(forma.getProceso().getProceso(), forma.getProceso().getDescripcion(), forma.getProceso().getPrefijo(), forma.getProceso().getIdNivel());
		loggerManejador.actualizarLoggerSingleton();
		forma.setGuardarExito(true);
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		LoggerForm forma = (LoggerForm) form;
		if (forma.getIdProceso() != null) {
			LoggerProcesosConf proceso = (LoggerProcesosConf) siafaManejador.findById(forma.getIdProceso(), LoggerProcesosConf.class);
			forma.setProceso(proceso);
		}

		forma.setNivelesList((List<LoggerNivelesConf>) siafaManejador.findAll(LoggerNivelesConf.class));
	}

	public void setLoggerManejador(LoggerService loggerManejador) {
		this.loggerManejador = loggerManejador;
	}

}
