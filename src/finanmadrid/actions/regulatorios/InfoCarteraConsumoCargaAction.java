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
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.regulatorios.cargaInfoCarteraConsumo.BatchCalificaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.regulatorios.InfoCarteraConsumoForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/**
 * @author MCHAVEZ 
 * @version 16/03/2017 - Versión Inicial
 */
public class InfoCarteraConsumoCargaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(InfoCarteraConsumoCargaAction.class);
	
	private BatchCalificaService batchCalificaManejador;
	private ArchivosService archivosManejador;
	
	/**
	 * Carga archivo 
	 * 
	 */
	@Override
	protected void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		InfoCarteraConsumoForm forma = (InfoCarteraConsumoForm) form;
		
		CatPeriodosContables periodo = (CatPeriodosContables)siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "periodo = ?", forma.getPeriodo());
		forma.setCboPeriodo(periodo.getIdPeriodo());
		
		if(forma.getArchivo().equals(SiafaConstantes.CALIFICACONSUMO)){
			forma.setComboArchivos(SiafaConstantes.CALCONSUMOL);
		}
		
		log.info(forma.getUser().getUsuario()+": Cargando archivo...");
		
		try {
			if(forma.getComboArchivos().equals(SiafaConstantes.CALCONSUMOL)){
				batchCalificaManejador.cargarCalifica(forma.getCboPeriodo(), forma.getArchivoCarteraConsumo().getFileName(), forma.getArchivoCarteraConsumo().getInputStream(), forma.getUser().getIdUsuario());
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.CALIFICA_CONSUMO));		
				
				forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Los registros"));
			}
		} catch (IOException e) {
			throw new FinanMadridException("error.general","Al abrir archivo");
		}

	}
	

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		InfoCarteraConsumoForm forma = (InfoCarteraConsumoForm) form;
		
		if(forma.getCboPeriodo() != null){
			CatPeriodosContables periodosContable = (CatPeriodosContables) siafaManejador.findById(forma.getCboPeriodo(), CatPeriodosContables.class);
			forma.setPeriodo(periodosContable.getPeriodo());			
		}

		if(forma.getComboArchivos() != null){
			if(forma.getComboArchivos().equals(SiafaConstantes.CALCONSUMOL)){
				forma.setArchivo(SiafaConstantes.CALIFICACONSUMO);
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.CALIFICA_CONSUMO));
			}
			else{
				forma.setArchivo("No hay archivo");
			}
		}
	}

	public void setBatchCalificaManejador(BatchCalificaService batchCalificaManejador) {
		this.batchCalificaManejador = batchCalificaManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

}