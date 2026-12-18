package finanmadrid.actions.regulatorios;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.regulatorios.calificacion.carga.BatchCargaCalificacionCarteraService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.regulatorios.cargaCalificacionCartera.CargaCalificacionCarteraForm;

/**
 * @author MCHAVEZ 
 * @version 27/07/2016 - Versión Inicial
 */
public class CalificacionCarteraCargaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CalificacionCarteraCargaAction.class);
	
	private BatchCargaCalificacionCarteraService batchCargaCalificacionCarteraManejador;
	private ArchivosService archivosManejador;
	
	/**
	 * Carga archivo Calificación Cartera
	 * 
	 */
	@Override
	protected void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		CargaCalificacionCarteraForm forma = (CargaCalificacionCarteraForm) form;
			
		log.info(forma.getUser().getUsuario()+": Cargando Calificacion Cartera periodo "+forma.getCboPeriodo() +"...");
		try {
			batchCargaCalificacionCarteraManejador.cargarCalificacionCartera(forma.getCboPeriodo(), forma.getComboCartera(),forma.getArchivoCalificacion().getFileName(), forma.getArchivoCalificacion().getInputStream(), forma.getUser().getIdUsuario());
		} catch (IOException e) {
			throw new FinanMadridException("error.general","Al abrir archivo");
		}
		forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.CALIFICACION_CARTERA));		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.proceso"));
	}
	

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CargaCalificacionCarteraForm forma = (CargaCalificacionCarteraForm) form;
		forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.CALIFICACION_CARTERA));
	}


	public void setBatchCargaCalificacionCarteraManejador(BatchCargaCalificacionCarteraService batchCargaCalificacionCarteraManejador) {
		this.batchCargaCalificacionCarteraManejador = batchCargaCalificacionCarteraManejador;
	}


	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

}