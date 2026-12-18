package finanmadrid.actions.pld;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.pld.ReporteConfidencialBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.pld.ReporteConfidencialService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.pld.RptAdminConfidForm;
import finanmadrid.persistencia.pojo.FmatfTCatCalificaEstatus;
import finanmadrid.persistencia.pojo.FmatfTCatRptConfidencial;
import finanmadrid.persistencia.pojo.SqlRptAdminConfid;

public class RptAdminConfidAction extends SiafaAction {
	ReporteConfidencialService reporteConfidencialManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		RptAdminConfidForm forma=(RptAdminConfidForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Reporte Adm. Confidencial...");
			forma.setMensajeReporte("");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla RptAdminConfidAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		RptAdminConfidForm forma=(RptAdminConfidForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de RptAdminConfidAction..");
			Date fechaInicial = null;
			Date fechaFinal = null;
			
			if(forma.getFechaRecepcionInicial()!=null){
				if(!"".equals( forma.getFechaRecepcionInicial())){
					fechaInicial = Parser.mkDate(forma.getFechaRecepcionInicial());
				}
			}
			
			if(forma.getFechaRecepcionFinal()!=null){
				if(!"".equals( forma.getFechaRecepcionFinal())){
					fechaFinal = Parser.mkDate(forma.getFechaRecepcionFinal());
				}
			}
			
			List <SqlRptAdminConfid> lista = (List <SqlRptAdminConfid>)reporteConfidencialManejador.consultarReporteConfidAdmin(forma.getIdBitacoraConf(),fechaInicial, fechaFinal, forma.getComboTipoReporte(), forma.getComboEstatus());
			setearBitacoraConf(forma,lista);
			request.setAttribute("repoConfiList", forma.getRepoConfiList());
			forma.setMensajeReporte("se consulto la información satisfactoriamente..");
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
	
	
	
	
	private void setearBitacoraConf(RptAdminConfidForm form,List <SqlRptAdminConfid> listaConfidencial)throws FinanMadridException{
		try {
			for (SqlRptAdminConfid elemento : listaConfidencial) {
				ReporteConfidencialBean bean = new ReporteConfidencialBean();
				if(elemento.getIdBitacoraConf()!=null){
					bean.setIdBitacoraConf(elemento.getIdBitacoraConf());
				}
				if(elemento.getFechaRecepcion()!= null){
					if(!"".equals(elemento.getFechaRecepcion())){
						bean.setFechaRecepcion(elemento.getFechaRecepcion());
					}
				}
				if(elemento.getRptConfidencial()!=null){
					bean.setRptConfidencial(elemento.getRptConfidencial());
				}
				if(elemento.getEstatus()!=null){
					bean.setEstatus(elemento.getEstatus());
				}else{
					bean.setEstatus("");
				}
				
				
				
				if(elemento.getFechaDictamen()!=null){
					bean.setFechaDictamen(elemento.getFechaDictamen());
				
					if("PENDIENTE".equals(elemento.getEstatus())){
						bean.setFechaDictamen("");
					}
				
				}else{
					bean.setFechaDictamen("");
				}
				
				
				
				form.getRepoConfiList().add(bean);
			}
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
	}
		
	public void setReporteConfidencialManejador(
			ReporteConfidencialService reporteConfidencialManejador) {
		this.reporteConfidencialManejador = reporteConfidencialManejador;
	}
	
	
	
	private void cargarCombos(RptAdminConfidForm forma)throws FinanMadridException{
		try {
			forma.setTipoReporteList(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatRptConfidencial.class, "idRptConfidencial", "descripcion"));
			forma.setEstatusList(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatCalificaEstatus.class, "idCalificaEstatus", "descripcion"));
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar combos.");
		}
	}
	
}
