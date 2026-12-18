package finanmadrid.actions.reportes.seguros;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.seguros.RptConciliacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.seguros.RptConciliacionForm;
import finanmadrid.persistencia.pojo.reportes.RptConciliacionSeguros;

public class ReporteConciliacionSegurosAction extends MenuSiafaAction {

	private RptConciliacionService rptConciliacionManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		RptConciliacionForm forma = (RptConciliacionForm) form;
		
		
		Date inicial = Parser.obtenerFechaFormatoDiagonales(forma.getFechaInicial());
		Date fechaFinal = Parser.obtenerFechaFormatoDiagonales(forma.getFechaFinal());
		List<RptConciliacionSeguros> lstConciliacion = rptConciliacionManejador.consultarConciliacionSeguros(inicial,fechaFinal);
		
		if (lstConciliacion == null || lstConciliacion.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		String fechaFormateada = forma.getFechaInicial().replace("/", "");
		String nombreArchivo = "ConciliacionSeguros_"+fechaFormateada;
		generadorExcel.generarArchivo(Archivos.ASISTENCIA_INTEGRAL, response, lstConciliacion, nombreArchivo);
			
		forma.setForward(null);
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) {
		
	}

	public void setRptConciliacionManejador(RptConciliacionService rptConciliacionManejador) {
		this.rptConciliacionManejador = rptConciliacionManejador;
	}
	
	
}
