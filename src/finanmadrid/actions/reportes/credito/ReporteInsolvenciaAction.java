package finanmadrid.actions.reportes.credito;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.procesos.cierre.InsolvenciaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.VwInsolvencias;
import finanmadrid.xls.procesos.InsolvenciasXLS;

/**
 * Controlador de pantalla "Reporte Insolvencias"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author AMARROQUIN
 *
 */
public class ReporteInsolvenciaAction extends MenuSiafaAction {
	
	private InsolvenciaService insolvenciasManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesSiafaForm forma = (ReportesSiafaForm) form;
		List<VwInsolvencias> insolvenciasList = insolvenciasManejador.obtenerReporteInsolvencias();
		
		if (insolvenciasList == null || insolvenciasList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		InsolvenciasXLS xls = new InsolvenciasXLS(insolvenciasList);
		xls.generarExcel(request, response, "", "", "Insolvencias");
		
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) {
	}

	public void setInsolvenciasManejador(InsolvenciaService insolvenciasManejador) {
		this.insolvenciasManejador = insolvenciasManejador;
	}
}
