package finanmadrid.actions.reportes.comerciales;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.comercial.ReportesDiarioService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.comerciales.ReportesDiarioForm;

public class ReportesDiarioAction extends MenuSiafaAction {

	private ReportesDiarioService reportesDiarioManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesDiarioForm forma = (ReportesDiarioForm) form;
		String fechaFormateada = forma.getFechaInicial().replace("/", "");
		String nombreArchivo = "SeguimientoComercialDiario_"+fechaFormateada;
		
		Map<String,List<?>>  contenidoMap =  reportesDiarioManejador.consultarReportesDiario(Parser.obtenerFechaFormatoDiagonales(forma.getFechaInicial()));
		
		if (contenidoMap == null || contenidoMap.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO,nombreArchivo,response, contenidoMap);
		forma.setForward(null);
	}
	
	

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) {
		ReportesDiarioForm forma = (ReportesDiarioForm) form;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.add(Calendar.DAY_OF_YEAR, -1);
		String fechaActual = sdf.format(calendar.getTime());
		
		forma.setFechaInicial(fechaActual);
		
	}
	
	public void setReportesDiarioManejador(ReportesDiarioService reportesDiarioManejador) {
		this.reportesDiarioManejador = reportesDiarioManejador;
	}


}
