package finanmadrid.actions.pld;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.criterion.Order;

import edu.emory.mathcs.backport.java.util.Collections;
import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.dominio.pld.ReporteConfidencialService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.pld.ReporteConfidencialForm;
import finanmadrid.persistencia.pojo.FmatfTCatInusualidadPrinci;
import finanmadrid.persistencia.pojo.FmatfTCatRptConfidencial;

public class ReporteConfidencialAction extends SiafaAction {
	ReporteConfidencialService reporteConfidencialManejador;
	private PldService pldManejador;

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReporteConfidencialForm forma=(ReporteConfidencialForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Reporte Confidencial..");
			forma.setMensajeReporte("");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla ReporteConfidencialAdminAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReporteConfidencialForm forma=(ReporteConfidencialForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardar en ReporteConfidencialAdminAction..");
			reporteConfidencialManejador.guardarReporteConfidencial(forma.getComboReporteConfidencial(), forma.getNumeroContrato(), forma.getIdProsOper(), forma.getComboInusualidadPrincipal(), forma.getDescripcion());
			
			if(forma.getIdProsOper() != null){
				pldManejador.envioCorreoOperaciones(forma.getComboReporteConfidencial(), forma.getIdProsOper().toString(), forma.getComboInusualidadPrincipal(), forma.getDescripcion());
			}else if(forma.getNumeroContrato() != null && forma.getNumeroContrato() != ""){
				pldManejador.envioCorreoOperaciones(forma.getComboReporteConfidencial(), forma.getNumeroContrato(), forma.getComboInusualidadPrincipal(), forma.getDescripcion());				
			}else{
				pldManejador.envioCorreoOperaciones(forma.getComboReporteConfidencial(), "", forma.getComboInusualidadPrincipal(), forma.getDescripcion());
			}
			
			forma.setMensajeReporte("Se GUARDO Correctamente el Reporte Confidencial..");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al guardar en la pantalla de ReporteConfidencialAdminAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward ejecutarPrimario(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReporteConfidencialForm forma=(ReporteConfidencialForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": ejecutar combo Primario..");
			
			forma.getInusualidadPrincipalList().add(new ClaveDescripcion("--- Seleccionar ---"));
			forma.getInusualidadPrincipalList().addAll(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatInusualidadPrinci.class,"idInusualidadPrinci","descripcion", Order.asc("descripcion"), false, "idInusualidadPrinci"
					, 8L
					, 9L
					, 10L
					, 11L					
					));
			Collections.sort(forma.getInusualidadPrincipalList());
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al mostrar en la pantalla de ReporteConfidencialAdminAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward ejecutarSecundario(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReporteConfidencialForm forma=(ReporteConfidencialForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": ejecutar combo Secundario..");
			
			forma.getInusualidadPrincipalList().add(new ClaveDescripcion("--- Seleccionar ---"));
			forma.getInusualidadPrincipalList().addAll(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatInusualidadPrinci.class,"idInusualidadPrinci","descripcion", Order.asc("descripcion"), false, "idInusualidadPrinci"
					, 1L
					, 2L
					, 3L
					, 4L
					, 5L
					, 6L
					, 7L
					));	
			Collections.sort(forma.getInusualidadPrincipalList());
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al mostrar en la pantalla de ReporteConfidencialAdminAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	private void cargarCombos(ReporteConfidencialForm forma)throws FinanMadridException{
		try {
			forma.setReporteConfidencialList(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatRptConfidencial.class, "idRptConfidencial", "descripcion"));
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar combos.");
		}
	}
	
	public void setReporteConfidencialManejador(
			ReporteConfidencialService reporteConfidencialManejador) {
		this.reporteConfidencialManejador = reporteConfidencialManejador;
	}

	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}
	
}
