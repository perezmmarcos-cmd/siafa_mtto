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
import finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial.BatchCalificaBuroService;
import finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial.BatchEstadosFinancierosService;
import finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial.BatchInformacionCualitativaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.regulatorios.InfoCarteraComercialForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/**
 * @author MCHAVEZ 
 * @version 27/07/2016 - Versión Inicial
 */
public class InfoCarteraComercialCargaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(InfoCarteraComercialCargaAction.class);
	
	private BatchCalificaBuroService batchCalificaBuroManejador;
	private BatchInformacionCualitativaService batchInformacionCualitativaManejador;
	private BatchEstadosFinancierosService batchEstadosFinancierosManejador;
	private ArchivosService archivosManejador;
	
	/**
	 * Carga archivo 
	 * 
	 */
	@Override
	protected void cargarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		InfoCarteraComercialForm forma = (InfoCarteraComercialForm) form;
		
		CatPeriodosContables periodo = (CatPeriodosContables)siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "periodo = ?", forma.getPeriodo());
		forma.setCboPeriodo(periodo.getIdPeriodo());
		
		if(forma.getArchivo().equals(SiafaConstantes.CALBUROS)){
			forma.setComboArchivos(SiafaConstantes.CALBUROL);
		}else if(forma.getArchivo().equals(SiafaConstantes.INFCUALITATIVAS)){
			forma.setComboArchivos(SiafaConstantes.INFCUALITATIVAL);
		}else if(forma.getArchivo().equals(SiafaConstantes.EDOSFINANCIEROSS)){
			forma.setComboArchivos(SiafaConstantes.EDOSFINANCIEROSL);
		} 
		
		log.info(forma.getUser().getUsuario()+": Cargando archivo...");
		
		try {
			if(forma.getComboArchivos().equals(SiafaConstantes.CALBUROL)){
				batchCalificaBuroManejador.cargarCalificaBuro(forma.getCboPeriodo(), forma.getArchivoCarteraComercial().getFileName(), forma.getArchivoCarteraComercial().getInputStream(), forma.getUser().getIdUsuario());
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.BURO_CALIFICA));		
				
				forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Los registros"));
			}else if(forma.getComboArchivos().equals(SiafaConstantes.INFCUALITATIVAL)){
				batchInformacionCualitativaManejador.cargarInformacionCualitativa(forma.getCboPeriodo(),forma.getArchivoCarteraComercial().getFileName(), forma.getArchivoCarteraComercial().getInputStream(), forma.getUser().getIdUsuario());
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.INFORMACION_CUALITATIVA));		
				
				forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Los registros"));
			}else if(forma.getComboArchivos().equals(SiafaConstantes.EDOSFINANCIEROSL)){
				batchEstadosFinancierosManejador.cargarEstadosFinancieros(forma.getCboPeriodo(),forma.getArchivoCarteraComercial().getFileName(), forma.getArchivoCarteraComercial().getInputStream(), forma.getUser().getIdUsuario());
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.ESTADOS_FINANCIEROS));		
				
				forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Los registros"));
			}
			
		} catch (IOException e) {
			throw new FinanMadridException("error.general","Al abrir archivo");
		}

	}
	

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		InfoCarteraComercialForm forma = (InfoCarteraComercialForm) form;
		
		if(forma.getCboPeriodo() != null){
			CatPeriodosContables periodosContable = (CatPeriodosContables) siafaManejador.findById(forma.getCboPeriodo(), CatPeriodosContables.class);
			forma.setPeriodo(periodosContable.getPeriodo());			
		}

		if(forma.getComboArchivos() != null){
			if(forma.getComboArchivos().equals(SiafaConstantes.CALBUROL)){
				forma.setArchivo(SiafaConstantes.CALBUROS);
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.BURO_CALIFICA));
			}else if(forma.getComboArchivos().equals(SiafaConstantes.INFCUALITATIVAL)){
				forma.setArchivo(SiafaConstantes.INFCUALITATIVAS);
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.INFORMACION_CUALITATIVA));
			}else if(forma.getComboArchivos().equals(SiafaConstantes.EDOSFINANCIEROSL)){
				forma.setArchivo(SiafaConstantes.EDOSFINANCIEROSS);
				forma.setCargaArchivosList(archivosManejador.consultarCargaArchivos(Archivos.ESTADOS_FINANCIEROS));
			}else{
				forma.setArchivo("No hay archivo");
			}
		}
	}

	public void setBatchCalificaBuroManejador(BatchCalificaBuroService batchCalificaBuroManejador) {
		this.batchCalificaBuroManejador = batchCalificaBuroManejador;
	}

	public void setBatchInformacionCualitativaManejador(BatchInformacionCualitativaService batchInformacionCualitativaManejador) {
		this.batchInformacionCualitativaManejador = batchInformacionCualitativaManejador;
	}

	public void setBatchEstadosFinancierosManejador(BatchEstadosFinancierosService batchEstadosFinancierosManejador) {
		this.batchEstadosFinancierosManejador = batchEstadosFinancierosManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

}