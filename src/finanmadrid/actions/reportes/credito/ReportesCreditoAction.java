package finanmadrid.actions.reportes.credito;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.reportes.ReportesSiafaAction;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.reportes.credito.ReportesCreditoForm;

/**
 * 
 * @author amarroqu
 *
 */
public class ReportesCreditoAction extends ReportesSiafaAction {
	private static Log log = LogFactory.getLog(ReportesCreditoAction.class);

	public ActionForward generarRptInsolvencias(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesCreditoForm forma = (ReportesCreditoForm) form;
		log.info("Generando reportes de insolvencias...");
		try {
			 
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} finally {
			actualizarMenu(forma,request.getSession());
		}
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward generarRptImpagados(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesCreditoForm forma = (ReportesCreditoForm) form;
		log.info("Generando reportes de impagados...");
		try {
			 
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} finally {
			actualizarMenu(forma,request.getSession());
		}
		return mapping.findForward(forma.getForward());
	}

}
