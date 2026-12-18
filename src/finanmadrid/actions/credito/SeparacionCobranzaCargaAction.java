
package finanmadrid.actions.credito;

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
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.credito.BatchCobranzaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.credito.SeparacionCobranzaCargaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 08/08/2016 - version inicial
 * 
 */
public class SeparacionCobranzaCargaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(SeparacionCobranzaCargaAction.class);
	
	private BatchCobranzaService batchCobranzaManejador;
	private ArchivosService archivosManejador;
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		SeparacionCobranzaCargaForm forma = (SeparacionCobranzaCargaForm) form;
		
		Propietario propietario = Propietario.getById(forma.getIdPropietario());
		forma.setPropietarioDescripcion(propietario.name());
		
		if (Propietario.FINANMADRID.equals(propietario)) {
			
			forma.getCargaArchivosList().addAll(archivosManejador.consultarCargaArchivos(Archivos.COBRANZA_FMM_COSNUMO));
			forma.getCargaArchivosList().addAll(archivosManejador.consultarCargaArchivos(Archivos.COBRANZA_FMM_COMERCIAL));
			
		} else if (Propietario.CIBANCO.equals(propietario)) {
			forma.getCargaArchivosList().addAll(archivosManejador.consultarCargaArchivos(Archivos.COBRANZA_CIBANCO_CONSUMO));
			forma.getCargaArchivosList().addAll(archivosManejador.consultarCargaArchivos(Archivos.COBRANZA_CIBANCO_COMERCIAL));
		}
		
		CatPeriodosContables periodosContable = (CatPeriodosContables) siafaManejador.findById(forma.getPeriodo(), CatPeriodosContables.class);
		forma.setPeriodoDescripcion(periodosContable.getPeriodo());
	}
	
	/**
	 * Carga archivo de rechazado por hacienda
	 * 
	 */
	@Override
	protected void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		SeparacionCobranzaCargaForm forma = (SeparacionCobranzaCargaForm) form;
			
		log.info(forma.getUser().getUsuario()+": Cargando Cobranza...");
		try {
			
			
			batchCobranzaManejador.cargarArchivo(forma.getIdPropietario(), forma.getPeriodo(), forma.getTheFileErp().getFileName(), forma.getTheFileErp().getInputStream(), forma.getUser().getIdUsuario());
			
			Propietario propietario = Propietario.getById(forma.getIdPropietario());
			forma.setPropietarioDescripcion(propietario.name());
			
			if (Propietario.FINANMADRID.equals(propietario)) {
				forma.getCargaArchivosList().addAll(archivosManejador.consultarCargaArchivos(Archivos.COBRANZA_FMM_COSNUMO));
				forma.getCargaArchivosList().addAll(archivosManejador.consultarCargaArchivos(Archivos.COBRANZA_FMM_COMERCIAL));
			} else if (Propietario.CIBANCO.equals(propietario)) {
				forma.getCargaArchivosList().addAll(archivosManejador.consultarCargaArchivos(Archivos.COBRANZA_CIBANCO_CONSUMO));
				forma.getCargaArchivosList().addAll(archivosManejador.consultarCargaArchivos(Archivos.COBRANZA_CIBANCO_COMERCIAL));
			}
							
			
		} catch (IOException e) {
			throw new FinanMadridException("error.general","Al abrir archivo");
		}
		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Los comisionistas"));
	}
	

	public void setBatchCobranzaManejador(BatchCobranzaService batchCobranzaManejador) {
		this.batchCobranzaManejador = batchCobranzaManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

}


