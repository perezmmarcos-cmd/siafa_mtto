package finanmadrid.actions.reportes.formatopago;

import hildebrando.framework.util.FechaUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.reportes.ReportesSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.formatopago.RptFormatoPagoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.forms.reportes.formatopago.RptTiemposRevisionForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/** 
 * @author MCHAVEZ
 * @version 1.0 	Clase que implementa la funcionalidad para generar el Reporte Tiempos de Revisión
 */

public class ReporteTiemposRevisionAction extends ReportesSiafaAction{

	private static Log log = LogFactory.getLog(ReporteTiemposRevisionAction.class);
	private RptFormatoPagoService rptFormatoPagoManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response){
		
		RptTiemposRevisionForm forma = (RptTiemposRevisionForm) form;
		
		try {
			getUsuario(forma, request.getSession());			
			log.info(obtenerNombreUsuario(request.getSession())+": Ingresando a pantalla Reporte Tiempos Revisión");
			
			forma.setLstBitacora(rptFormatoPagoManejador.listaBitacora());
			forma.setForward("EXITO");
			
		} catch (Exception e) {
			e.printStackTrace();		
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} finally {
			actualizarMenu(forma,request.getSession());
			llenaCombos(forma, request);
		}
		
		return mapping.findForward(forma.getForward());
	}

	public ActionForward generaReporteTiemposRevision (ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response){
		
		RptTiemposRevisionForm forma = (RptTiemposRevisionForm) form;
		int anio = 0;
		int mes = 0;
		int diaMes = 0;
		Long mesanio = null;
		String separador = "";
		String cada = "";
		String cadm = "";
		String fechaIni = "";
		String fechaFin = "";
		Date dateIni = null;
		Date dateFin = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		try {
			log.info(obtenerNombreUsuario(request.getSession())+": Generando reporte formato de pago");
			
			if(forma.getMes() != null){
				mesanio = forma.getMes();
				separador = mesanio.toString();
				cadm = separador.substring(4, 6);
				cada = separador.substring(0, 4);
				mes = Integer.parseInt(cadm);
				anio = Integer.parseInt(cada);
				diaMes = FechaUtil.obtenerDiaDeMes(mes, anio);
				fechaIni = "01/"+cadm+"/"+cada;
				fechaFin = diaMes+"/"+cadm+"/"+cada;
				
				try {
					dateIni = sdf.parse(fechaIni);
					dateFin = sdf.parse(fechaFin);
				} catch (ParseException e) {
					e.printStackTrace();
				}
				
				forma.setLstBitacora(rptFormatoPagoManejador.listaBitacora(dateIni, dateFin));
			}else{
				forma.setLstBitacora(rptFormatoPagoManejador.listaBitacora());
			}
			
			log.info(obtenerNombreUsuario(request.getSession())+": Registros " +  new Integer(forma.getLstBitacora().size()).toString());
			
			generadorExcel.generarArchivo(Archivos.TIEMPOS_REVISION, response, forma.getLstBitacora());
			forma.setForward(null);
			
		} catch (UserException e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} catch (FinanMadridException e) {
			e.printStackTrace();
		} catch (ArchivoException e) {
			e.printStackTrace();
		} finally {
			actualizarMenu(forma,request.getSession());
			llenaCombos(forma, request);
		}
		
		return mapping.findForward(forma.getForward());
		
	}
	
	@SuppressWarnings("unchecked")
	private void llenaCombos(RptTiemposRevisionForm forma, HttpServletRequest request) {
		try {
			List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
			forma.setPeriodosContables(periodosContables);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
	}
	
	public void setRptFormatoPagoManejador(RptFormatoPagoService rptFormatoPagoManejador) {
		this.rptFormatoPagoManejador = rptFormatoPagoManejador;
	}

}
