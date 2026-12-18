package finanmadrid.actions.catalogos.logger;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.LoggerNivelesConf;
import org.fmm.logger.LoggerPaquetesConf;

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
public class LoggerPaqutesAction extends MenuSiafaAction {
	
	private LoggerService loggerManejador;
	
	/**
	 * 
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		LoggerForm forma = (LoggerForm) form;
		loggerManejador.guardarPaquete(forma.getPaquete().getNombreCanonico(), forma.getPaquete().getDescripcion(), forma.getPaquete().getIdNivel());
		loggerManejador.actualizarLoggerSingleton();
		forma.setGuardarExito(true);
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		LoggerForm forma = (LoggerForm) form;
		if (forma.getIdPaquete() != null) {
			LoggerPaquetesConf paquete = (LoggerPaquetesConf) siafaManejador.findById(forma.getIdPaquete(), LoggerPaquetesConf.class);
			forma.setPaquete(paquete);	
		}
		
		
		forma.setNivelesList((List<LoggerNivelesConf>) siafaManejador.findAll(LoggerNivelesConf.class));
	}



	public void setLoggerManejador(LoggerService loggerManejador) {
		this.loggerManejador = loggerManejador;
	}

}
