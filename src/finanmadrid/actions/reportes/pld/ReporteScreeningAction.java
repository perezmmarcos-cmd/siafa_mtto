package finanmadrid.actions.reportes.pld;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.pld.RptScreeningService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.pld.RptScreeningForm;
import finanmadrid.persistencia.pojo.CatRelacionesComerciales;
import finanmadrid.persistencia.pojo.CatStatusOperacion;

/** 
 * @author MCHAVEZ
 * @since 08/02/2018
 * @version 1.0 
 * Clase que implementa la funcionalidad para generar el Reporte de Screening
 */

public class ReporteScreeningAction extends MenuSiafaAction{

	private static Log log = LogFactory.getLog(ReporteScreeningAction.class);
	private RptScreeningService rptScreeningManejador;
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{

		RptScreeningForm forma = (RptScreeningForm) form;
		log.info(forma.getUser().getUsuario()+": Generando reporte Screening ");
	
		if(verificarDiasFechas(forma.getTxtFechaIni(), forma.getTxtFechaEnd())){
			forma.setLstScreening(rptScreeningManejador.listaScreening(forma.getTxtFechaIni(), forma.getTxtFechaEnd(),forma.getIdEstatus(),forma.getTipoRelacion()));
			
			generadorExcel.generarArchivo(Archivos.SCREENING, response, forma.getLstScreening());
			forma.setForward(null);			
		}else{
			forma.setMensajeError("No se puede generar el reporte con más de 32 días naturales de diferencia.");
			forma.setForward("FALLA");
		}

	}
	
	@SuppressWarnings("unchecked")
	public void cargaCombos(Object obj){
		RptScreeningForm forma = (RptScreeningForm)obj;
		try {
			CatRelacionesComerciales a1 = new CatRelacionesComerciales(1L, "TITULAR");
			CatRelacionesComerciales a2 = new CatRelacionesComerciales(2L, "AVAL");
			CatRelacionesComerciales a3 = new CatRelacionesComerciales(3L, "BENEFICIARIO");
			List<CatRelacionesComerciales> lstRelacion = new ArrayList<CatRelacionesComerciales>();
			lstRelacion.add(a1);
			lstRelacion.add(a2);
			lstRelacion.add(a3);
			forma.setLstRelacion(lstRelacion);
			
			
			List<CatStatusOperacion> lstEstatus = (List<CatStatusOperacion>) getCatalogosService().findCatalog(CatStatusOperacion.class, Order.asc("cveStatus"));
			forma.setLstEstatus(lstEstatus);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
		}
	}
	
	protected boolean verificarDiasFechas(String fechaInicial, String fechaFinal){
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		try {
			Date fechaIni = sdf.parse(fechaInicial);
			Date fechaFin = sdf.parse(fechaFinal);
			
			int dias = (int)((fechaFin.getTime() - fechaIni.getTime())/86400000);
			
			if(dias <= 32){
				return true;
			}else{
				return false;
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		return false;
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		cargaCombos(form);	
	}

	public void setRptScreeningManejador(RptScreeningService rptScreeningManejador) {
		this.rptScreeningManejador = rptScreeningManejador;
	}
	
}
