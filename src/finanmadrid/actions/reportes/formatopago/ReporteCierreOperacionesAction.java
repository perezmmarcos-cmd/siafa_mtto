package finanmadrid.actions.reportes.formatopago;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.formatopago.RptFormatoPagoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.formatopago.RptCierreOperacionesForm;

/** 
 * @author MCHAVEZ
 * @version 1.0 
 * Clase que implementa la funcionalidad para generar el Reporte Cierre de Operaciones
 */

public class ReporteCierreOperacionesAction extends MenuSiafaAction{

	private static Log log = LogFactory.getLog(ReporteCierreOperacionesAction.class);
	private RptFormatoPagoService rptFormatoPagoManejador;
	

	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{
		log.debug("Generando archivo cierre operaciones...");
		RptCierreOperacionesForm forma = (RptCierreOperacionesForm) form;
		String fechaInicio = "";
		String fechaFin = "";

		if (!forma.getTxtFechaFin().equals("") && !forma.getTxtFechaInicio().equals("")) {
			fechaInicio = forma.getTxtFechaInicio() + " " + forma.getCboHoraIni() + ":" + forma.getCboMinIni() + ":00";
			fechaFin = forma.getTxtFechaFin() + " " + forma.getCboHoraFin() + ":" + forma.getCboMinFin() + ":00";
			forma.setLstCierreOperaciones(rptFormatoPagoManejador.listaCierreOperaciones(fechaInicio, fechaFin));
		} else {
			forma.setLstCierreOperaciones(rptFormatoPagoManejador.listaCierreOperaciones());
		}

		generadorExcel.generarArchivo(Archivos.CIERRE_OPERACIONES, response, forma.getLstCierreOperaciones());
		
		forma.setForward(null);
		
	}
	
	public void cargaCombos(Object obj){
		RptCierreOperacionesForm forma = (RptCierreOperacionesForm)obj;
		forma.setLstHoraIni(llenaHoraMinutos(24));
		forma.setLstHoraFin(llenaHoraMinutos(24));
		forma.setLstMinIni(llenaHoraMinutos(60));
		forma.setLstMinFin(llenaHoraMinutos(60));
	}
	
	private List<NombreValor> llenaHoraMinutos(int i) {
		List<NombreValor> datos = new ArrayList<NombreValor>();
		for (int j = 0; j < i; j++) {
			String.valueOf(j);
			datos.add(new NombreValor(Parser.lpad(String.valueOf(j), '0', 2),
					Parser.lpad(String.valueOf(j), '0', 2)));
		}
		return datos;
	}
	

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		cargaCombos(form);	
	}
	
	public void setRptFormatoPagoManejador(RptFormatoPagoService rptFormatoPagoManejador) {
		this.rptFormatoPagoManejador = rptFormatoPagoManejador;
	}

}
