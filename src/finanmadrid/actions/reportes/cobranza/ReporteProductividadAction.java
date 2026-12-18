package finanmadrid.actions.reportes.cobranza;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.cobranza.RptProductividadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.cobranza.RptProductividadForm;
import finanmadrid.persistencia.pojo.catalogos.SqlGestores;

/** 
 * @author MCHAVEZ
 * @version 1.0 
 * Clase que implementa la funcionalidad para generar el Reporte de Productivida del área de Cobranza
 */

public class ReporteProductividadAction extends MenuSiafaAction {

	private RptProductividadService rptProductividadManejador;

	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{
		
		RptProductividadForm forma = (RptProductividadForm) form;
		String fechaInicio = "";
		String fechaFin = "";
		Long idUsuario = null;
				
		if(!forma.getTxtFechaFin().equals("") && !forma.getTxtFechaInicio().equals("") && forma.getIdUsuario() != null){
			fechaInicio = forma.getTxtFechaInicio() + " " + forma.getCboHoraIni() + ":" + forma.getCboMinIni() + ":00";
			fechaFin = forma.getTxtFechaFin() + " " + forma.getCboHoraFin() + ":" + forma.getCboMinFin() + ":00";
			idUsuario = forma.getIdUsuario();
			forma.setLstProductividad(rptProductividadManejador.listaProductividad(fechaInicio, fechaFin, idUsuario));
		}else if(!forma.getTxtFechaFin().equals("") && !forma.getTxtFechaInicio().equals("")){
			fechaInicio = forma.getTxtFechaInicio() + " " + forma.getCboHoraIni() + ":" + forma.getCboMinIni() + ":00";
			fechaFin = forma.getTxtFechaFin() + " " + forma.getCboHoraFin() + ":" + forma.getCboMinFin() + ":00";
			forma.setLstProductividad(rptProductividadManejador.listaProductividad(fechaInicio, fechaFin));				
		}else{
			//No se ingresaron datos
		}
			
		generadorExcel.generarArchivo(Archivos.PRODUCTIVIDAD, response, forma.getLstProductividad(), fechaInicio, fechaFin);
	}
	
	public void cargaCombos(Object obj){
		RptProductividadForm forma = (RptProductividadForm)obj;
		forma.setLstHoraIni(llenaHoraMinutos(24));
		forma.setLstHoraFin(llenaHoraMinutos(24));
		forma.setLstMinIni(llenaHoraMinutos(60));
		forma.setLstMinFin(llenaHoraMinutos(60));
	}

	private void cargaGestores(BaseForm form) {
		RptProductividadForm forma = (RptProductividadForm) form;
		try {
			List<SqlGestores> lstGestores = (List<SqlGestores>) rptProductividadManejador.listaGestores();
			forma.setLstGestores(lstGestores);
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		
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
		cargaGestores(form);
	}
	
	public void setRptProductividadManejador(RptProductividadService rptProductividadManejador) {
		this.rptProductividadManejador = rptProductividadManejador;
	}

	
}
