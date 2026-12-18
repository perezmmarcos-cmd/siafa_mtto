package finanmadrid.actions.pld;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.pld.ReporteConfidencialService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.pld.RptResultConfidForm;
import finanmadrid.persistencia.pojo.FmatfTCatCalificaEstatus;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlRptAdminConfid;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class RptResultConfidAction extends SiafaAction {
	ReporteConfidencialService reporteConfidencialManejador;
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		RptResultConfidForm forma=(RptResultConfidForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Reporte Confidencial Score..");
			List <SqlRptAdminConfid> lista = (List <SqlRptAdminConfid>)reporteConfidencialManejador.consultarReporteConfidAdmin(forma.getIdBitacoraConf(), null, null, null,null);
			Long idProsOper = 0L;
			for (SqlRptAdminConfid element : lista) {
				if(element.getRptConfidencial()!=null){
					forma.setTipoReporteTxt(element.getRptConfidencial());
				}
				if(element.getTipoConducta()!=null){
					forma.setInusualPreocupante(element.getTipoConducta());
				}
				if(element.getNumeroContrato()!=null){
					forma.setNumeroContrato(element.getNumeroContrato());
							Operaciones operaciones1 = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", element.getNumeroContrato());
							if(operaciones1!=null){
								if(operaciones1.getProspectoOperaciones()!= null){
									if(operaciones1.getProspectoOperaciones().getIdProsOper() != null){
										idProsOper = operaciones1.getProspectoOperaciones().getIdProsOper();
									}
								}	
							}

							Operaciones operaciones2 = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", Long.parseLong(element.getNumeroContrato()));
							if(operaciones2.getProspectoOperaciones()!= null){
								if(operaciones2.getProspectoOperaciones().getIdProsOper() != null){
									idProsOper = operaciones2.getProspectoOperaciones().getIdProsOper();
								}
							}
							
							
							
				}
				if(element.getSolicitud()!=null){
							ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", element.getSolicitud());
							if(prospectoOperaciones!= null){
								if(prospectoOperaciones.getIdProsOper() != null){
									idProsOper = prospectoOperaciones.getIdProsOper();
								}
							}

					forma.setIdProsOper(element.getSolicitud());
				}
				if(element.getInusualidad()!=null){
					forma.setInusualidadPrincipalTxt(element.getInusualidad());
				}
				if(element.getDescripcion()!=null){
					forma.setDescripcion(element.getDescripcion());
				}
				if(element.getIdCalificaEstatus()!=null){
					forma.setComboEstatus(element.getIdCalificaEstatus());
				}
				if(element.getDictamenResultado()!=null){
					forma.setDictamenResultTxt(element.getDictamenResultado());
				}
				
				if(!new Long(0L).equals(idProsOper)){
					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
					forma.setNombreTitular(vwClientesProspecto.getNombreCompletoN());
				}
				
				
			}
			forma.setMensajeReporte("");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla AutorizacionPldAction, " + e.getMessage());			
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
	public ActionForward guardarDictamen(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		RptResultConfidForm forma=(RptResultConfidForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Guardar Dictamen RptResultConfidAction..");
			reporteConfidencialManejador.guardarDictamen(forma.getIdBitacoraConf(), forma.getComboEstatus(),forma.getDictamenResultTxt(),obtenerUsuario(request.getSession()).getUsuario(),new Date());
			forma.setMensajeReporte("Se Guardo Exitosamente");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla AutorizacionPldAction, " + e.getMessage());			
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
	private void cargarCombos(RptResultConfidForm forma)throws FinanMadridException{
		try {
			forma.setEstatusList(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatCalificaEstatus.class,"idCalificaEstatus","descripcion"));
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar combos.");
		}
	}
	
	public void setReporteConfidencialManejador(
			ReporteConfidencialService reporteConfidencialManejador) {
		this.reporteConfidencialManejador = reporteConfidencialManejador;
	}

}
