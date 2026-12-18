package finanmadrid.actions.procesos.renovacionSeguros;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.activacion.ActivacionService;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.procesos.renovacionSeguros.BatchRenovacionesSegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.renovacionSeguros.RenovacionesSegurosForm;

public class RenovacionesSegurosAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(RenovacionesSegurosAction.class);
	
//	private RenovacionesSegurosService renovacionesSegurosManejador;
	private BatchRenovacionesSegurosService batchRenovacionesSegurosManejador;
	private ActivacionService  activacionManejador;
	private ArchivosService archivosManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		RenovacionesSegurosForm forma = (RenovacionesSegurosForm) baseForm;
		log.info(forma.getUser().getUsuario()+": Cargando RenovacionesSegurosAction...");
		
		if (forma.getOp() != null) { 
			if ("bitacoraArchivo".equals(forma.getOp())) {
				batchRenovacionesSegurosManejador.cargaRenovacionesSeguros(forma.getArchivoRenovaciones().getFileName(), forma.getArchivoRenovaciones().getInputStream(), forma.getUser().getIdUsuario());
				forma.setMensajeExitoCarga("Archivo procesado.");
			}
			else if("bitacoraArchivoRetro".equals(forma.getOp())){
				batchRenovacionesSegurosManejador.cargaRenovacionesSegurosRetroactivo(forma.getArchivoRenovacionesRetro().getFileName(), forma.getArchivoRenovacionesRetro().getInputStream(), forma.getUser().getIdUsuario(), forma.getFechaCreacionRetro());
				forma.setMensajeExitoCarga("Archivo procesado.");	
			}
			else if ("consultarArchivo".equals(forma.getOp())) { 
				request.setAttribute("cargaArchivoList", archivosManejador.consultarCargaArchivos(Archivos.RENOVACIONES_SEGUROS, forma.getNombreArchivoEntrada(), forma.getFechaCreacionInicio(), forma.getFechaCreacionFinal()));
			}
			else if("enviarAccion".equals(forma.getOp())) { 
				baseForm.setForward("CONSULTA");		
			}
		}else{//entra por primera vez
			boolean res = activacionManejador.determinarActivacionValidaXPeriodo();
			forma.setValidaPeriodo(res);
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void setBatchRenovacionesSegurosManejador(
			BatchRenovacionesSegurosService batchRenovacionesSegurosManejador) {
		this.batchRenovacionesSegurosManejador = batchRenovacionesSegurosManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setActivacionManejador(ActivacionService activacionManejador) {
		this.activacionManejador = activacionManejador;
	}
	
}
