package finanmadrid.actions.consulta;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.fmm.archivos.carga.CargaArchivoErrores;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ConsultaErroresRenovaSegurosForm;

public class ConsultaErroresCargaArchivosAction extends MenuSiafaAction {
	
	private ArchivosService archivosManejador;

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ConsultaErroresRenovaSegurosForm forma = (ConsultaErroresRenovaSegurosForm) form;
		String idCargaArchivo = forma.getIdCargaArchivo();
		 List<CargaArchivoErrores> listado = archivosManejador.consultarErroresArchivoSeguros(idCargaArchivo);
		forma.setSqlResultado(listado);

		
	}
	
//	@Override
//	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
//		ConsultaErroresRenovaSegurosForm forma = (ConsultaErroresRenovaSegurosForm) baseForm;
//
//		if (forma.getOp() != null) {
//			if (forma.getOp().equals("Listar")) {
//				// consulta
//				String idCargaArchivo = forma.getIdCargaArchivo();
//				List<CargaArchivoErrores> listado = new ArrayList<CargaArchivoErrores>();
//				listado = archivosManejador.consultarErroresArchivoSeguros(idCargaArchivo);
//				forma.setSqlResultado(listado);
//			}
//
//		}
//	}
//
//	@Override
//	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
//	}
//
//	@Override
//	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
//	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}
	
	

	

}
