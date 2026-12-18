package finanmadrid.actions.comision;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.comisionistas.ReportePagoComisionistasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.comision.ReportePagoComisionistaForm;
import finanmadrid.persistencia.pojo.SqlReportePagoComisionistas;

public class ReportePagoComisionistaAction extends SiafaAction {
	ReportePagoComisionistasService reportePagoComisionistasService;

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportePagoComisionistaForm rptPagoComisionistaForm = (ReportePagoComisionistaForm) form;
		try {
			cargaCombos(rptPagoComisionistaForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e, rptPagoComisionistaForm);
		}
		return mapping.findForward("EXITO");
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward fillGrid(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		ReportePagoComisionistaForm rptPagoComisionistaForm = (ReportePagoComisionistaForm) form;
		try {
			HttpSession session = request.getSession(true);
			session.setAttribute("val1", rptPagoComisionistaForm.getFechaInicio());
			session.setAttribute("val2", rptPagoComisionistaForm.getCboHoraIni());
			session.setAttribute("val3", rptPagoComisionistaForm.getCboMinIni());
			session.setAttribute("val4", rptPagoComisionistaForm.getFechaFin());
			session.setAttribute("val5", rptPagoComisionistaForm.getCboHoraFin());
			session.setAttribute("val6", rptPagoComisionistaForm.getCboMinFin());
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_LAYOUT_COMISIONISTAS","CONSULTAR");
			tiempo.start();
			List<SqlReportePagoComisionistas> list;
			list = (List<SqlReportePagoComisionistas>) reportePagoComisionistasService.consultarPagoComisionistas(Parser.formatoFechaHoraMinuto(rptPagoComisionistaForm.getFechaInicio(), rptPagoComisionistaForm.getCboHoraIni(), rptPagoComisionistaForm.getCboMinIni()), Parser.formatoFechaHoraMinuto(
					rptPagoComisionistaForm.getFechaFin(), rptPagoComisionistaForm.getCboHoraFin(), rptPagoComisionistaForm.getCboMinFin()), rptPagoComisionistaForm.getNombreComi(), rptPagoComisionistaForm.getPaternoComisionista(), rptPagoComisionistaForm.getMaternoComisionista(), rptPagoComisionistaForm.getRfcComisionista());
			request.setAttribute("lstPagosComis", list);
			cargaCombos(rptPagoComisionistaForm);
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			SiafaHandlerException.handler(e, rptPagoComisionistaForm);
		}
		return mapping.findForward("EXITO");
	}
	
	
	public void reporteXls(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		ReportePagoComisionistaForm rptPagoComisionistaForm = (ReportePagoComisionistaForm) form;
		try {
			HttpSession session = request.getSession(true);
			session.setAttribute("val1", rptPagoComisionistaForm.getFechaInicio());
			session.setAttribute("val2", rptPagoComisionistaForm.getCboHoraIni());
			session.setAttribute("val3", rptPagoComisionistaForm.getCboMinIni());
			session.setAttribute("val4", rptPagoComisionistaForm.getFechaFin());
			session.setAttribute("val5", rptPagoComisionistaForm.getCboHoraFin());
			session.setAttribute("val6", rptPagoComisionistaForm.getCboMinFin());
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_LAYOUT_COMISIONISTAS","CONSULTAR");
			tiempo.start();
			
			
			Map<String,List<?>>  contenidoMap =  reportePagoComisionistasService.consultarReportesPagoComisionistas(
					rptPagoComisionistaForm.getFechaInicio(),
					rptPagoComisionistaForm.getCboHoraIni(),
					rptPagoComisionistaForm.getCboMinIni(),
					rptPagoComisionistaForm.getFechaFin(),
					rptPagoComisionistaForm.getCboHoraFin(),
					rptPagoComisionistaForm.getCboMinFin()
			
			);
			
			generadorExcel.generarArchivo(Archivos.PAGO_COMISIONES_DETALLE_LO,"archivo_detalle_comisionistas",response, contenidoMap);

			cargaCombos(rptPagoComisionistaForm);
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			SiafaHandlerException.handler(e, rptPagoComisionistaForm);
		}
	}
	
	
	/**
	 *Carga de las listas en pantalla de reporte
	 */
	private void cargaCombos(ReportePagoComisionistaForm rptPagoComisionistaForm) {
		try {
			rptPagoComisionistaForm.setLstHoraIni(SiafaConstantes.llenaHoraMinutos(24));
			rptPagoComisionistaForm.setLstHoraFin(SiafaConstantes.llenaHoraMinutos(24));
			rptPagoComisionistaForm.setLstMinIni(SiafaConstantes.llenaHoraMinutos(60));
			rptPagoComisionistaForm.setLstMinFin(SiafaConstantes.llenaHoraMinutos(60));
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, rptPagoComisionistaForm);
		}
	}

	
	public void setReportePagoComisionistasService(ReportePagoComisionistasService reportePagoComisionistasService) {
		this.reportePagoComisionistasService = reportePagoComisionistasService;
	}

}
