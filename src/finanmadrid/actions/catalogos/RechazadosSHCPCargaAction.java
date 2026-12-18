/**
 * 
 */
package finanmadrid.actions.catalogos;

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
import finanmadrid.dominio.catalogos.BatchRechazadosSHCPService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.RechazadosSHCPForm;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20/07/2015 - version inicial
 * 
 */
public class RechazadosSHCPCargaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(RechazadosSHCPCargaAction.class);
	
	private BatchRechazadosSHCPService batchRechazadosSHCPManejador;
	private ArchivosService archivosManejador;
	
	/**
	 * Carga archivo de rechazado por hacienda
	 * 
	 */
	@Override
	protected void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RechazadosSHCPForm forma = (RechazadosSHCPForm) form;
			
		log.info(forma.getUser().getUsuario()+": Cargando personas rechazadas por SHCP...");
		try {
			batchRechazadosSHCPManejador.cargarRechazadosSHCP(forma.getArchivoRechazados().getFileName(), forma.getArchivoRechazados().getInputStream(), forma.getUser().getIdUsuario());
		} catch (IOException e) {
			throw new FinanMadridException("error.general","Al abrir archivo");
		}
		forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.RECHAZADOS_SHCP));		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Los comisionistas"));
	}
	

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RechazadosSHCPForm forma = (RechazadosSHCPForm) form;
		forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.RECHAZADOS_SHCP));
	}



	public void setBatchRechazadosSHCPManejador(BatchRechazadosSHCPService batchRechazadosSHCPManejador) {
		this.batchRechazadosSHCPManejador = batchRechazadosSHCPManejador;
	}


	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

}
