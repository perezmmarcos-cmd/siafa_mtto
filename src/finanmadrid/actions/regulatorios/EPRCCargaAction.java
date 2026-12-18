/**
 * 
 */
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
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.regulatorios.eprc.carga.BatchCargaEPRCService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.regulatorios.CargaEPRCForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 03/08/2016 - version inicial
 * 
 */
public class EPRCCargaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(EPRCCargaAction.class);
	
	private BatchCargaEPRCService batchCargaEPRCManejador;
	private ArchivosService archivosManejador;
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CargaEPRCForm forma = (CargaEPRCForm) form;
		
		
		
		
		TipoCartera tipoCartera = TipoCartera.getById(forma.getTipoCartera());
		forma.setCarteraDescripcion(tipoCartera.name());
		
		if (TipoCartera.CONSUMO.equals(tipoCartera)) {
			forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.EPRC_CONSUMO_CARGA));
		} else if (TipoCartera.COMERCIAL.equals(tipoCartera)) {
			forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.EPRC_COMERCIAL_CARGA));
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
		CargaEPRCForm forma = (CargaEPRCForm) form;
			
		log.info(forma.getUser().getUsuario()+": Cargando EPRC...");
		try {
			if (TipoCartera.CONSUMO.getId().equals(forma.getTipoCartera())) {

				batchCargaEPRCManejador.cargaBatchConsumo(forma.getPeriodo(), forma.getTheFileErp().getFileName(), forma.getTheFileErp().getInputStream(), forma.getUser().getIdUsuario());
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.EPRC_CONSUMO_CARGA));
				
			} else if (TipoCartera.COMERCIAL.getId().equals(forma.getTipoCartera())) {
				
				batchCargaEPRCManejador.cargaBatchComercial(forma.getPeriodo(), forma.getTheFileErp().getFileName(), forma.getTheFileErp().getInputStream(), forma.getUser().getIdUsuario());
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.EPRC_COMERCIAL_CARGA));
			}
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.proceso"));
			
		} catch (IOException e) {
			throw new FinanMadridException("error.general","Al abrir archivo");
		}
		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Los comisionistas"));
	}
	
	public void setBatchCargaEPRCManejador(BatchCargaEPRCService batchCargaEPRCManejador) {
		this.batchCargaEPRCManejador = batchCargaEPRCManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

}
