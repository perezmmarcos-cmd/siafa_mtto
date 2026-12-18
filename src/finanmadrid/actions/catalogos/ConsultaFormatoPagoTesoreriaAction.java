package finanmadrid.actions.catalogos;

import hildebrando.framework.logging.Logger;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.catalogos.ConsultaFormatoPagoManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.catalogos.ConsultaFormatoPagoTesoreriaForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlFormatoPagoTesoreria;

public class ConsultaFormatoPagoTesoreriaAction extends SiafaAction {
	private static final Log log = LogFactory.getLog(ConsultaFormatoPagoTesoreriaAction.class);
	
	private ConsultaFormatoPagoManejador formatoPagoManejador;  
	
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException 
	{	    
		String forward = "NOSES";
		ActionErrors errores = new ActionErrors();
		ConsultaFormatoPagoTesoreriaForm forma = (ConsultaFormatoPagoTesoreriaForm) form;
		List<SqlFormatoPagoTesoreria> list = new ArrayList<SqlFormatoPagoTesoreria>();
		
		HttpSession session = request.getSession(true);
		forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		if(forma.getUser() == null)
			return mapping.findForward(forward);
		forward = "EXITO";
		
		forma.setGeneraArchivo(false);
		if (forma.getOp() != null)
		{
			Logger.log(Logger.INFO, getClass().getName() + " user: " + forma.getUsr() + " op: " + forma.getOp());
			if (forma.getOp().equals("Consultar"))
			{
				try {
					list = formatoPagoManejador.lstSolicitudesTesoreria();
				} catch (FinanMadridException e1) {
					e1.printStackTrace();
				}
			
				if(list != null){
					forma.setLstConsultaUsuarios(list);
				}else{
					forma.setLstConsultaUsuarios(new ArrayList<SqlFormatoPagoTesoreria>());
				}
				log.info("-Usuario: "+forma.getUsr()+"- Consultar datos en  Formato Pago Tesoreria...");
			} else if (forma.getOp().equals("Excel")){
				log.info("-Usuario: "+forma.getUsr()+"- Generando Excel para idProsOper "+forma.getIdProsOper()+"...");
				try {
					list = formatoPagoManejador.lstSolicitudesTesoreria(forma.getIdProsOper());
					
					generadorExcel.generarArchivo(Archivos.PENDIENTES_TESORERIA, response, list);
					
					forward = "DETALLE";
				} catch (ArchivoException e1) {
					e1.printStackTrace();
				} catch (FinanMadridException e1) {
					e1.printStackTrace();
				}
				
			} else if (forma.getOp().equals("ExcelTodos")){
				log.info("-Usuario: "+forma.getUsr()+"- Generando Excel ...");
				try {
					list = formatoPagoManejador.lstSolicitudesTesoreria();
					
//					ExcelMultiHojas excel = ExcelFactory.getReporte(ReportesExcel.OPERACIONES_PENDIENTES_T, list);
//					excel.generarExcel(response);
					generadorExcel.generarArchivo(Archivos.PENDIENTES_TESORERIA, response, list);
					
					forward = "DETALLE";
				} catch (ArchivoException e1) {
					e1.printStackTrace();
				} catch (FinanMadridException e1) {
					e1.printStackTrace();
				}
				
			}
//			else if(forma.getOp().equals("Enviar")){
//				try {
//					List<SqlPersona> listaUsuarios = (List<SqlPersona>) session.getAttribute("lstUsuarios");
//					ReporteUsuariosXLS repUsuarios = new ReporteUsuariosXLS(listaUsuarios);
//					repUsuarios.generarExcel(request, response, "", "",nombreArchivoExport );
//					forma.setGeneraArchivo(true);
//					forma.setPathReporte(SiafaConstantes.PATH_ARCHIVOS_SIAFA);
//					forma.setNombreArchivoRepo(nombreArchivoExport+ ".xls");
//				} catch (Exception e) {
//					System.out.println(e.getMessage());
//				}
//			}
			
			try {
				list = formatoPagoManejador.lstSolicitudesTesoreria();
			} catch (FinanMadridException e1) {
				e1.printStackTrace();
			}
		
			if(list != null){
				forma.setLstConsultaUsuarios(list);
			}else{
				forma.setLstConsultaUsuarios(new ArrayList<SqlFormatoPagoTesoreria>());
			}
			
		}
		
		if (!errores.isEmpty()) {
			saveErrors(request, errores);
			forward = "FALLA";
		}

		request.setAttribute("lstConsultaFormatoPagoTesoreria", forma.getLstConsultaUsuarios());	
		request.getSession().setAttribute("lstUsuarios", forma.getLstConsultaUsuarios());
		return mapping.findForward(forward);		
	}

	public void setFormatoPagoManejador(ConsultaFormatoPagoManejador formatoPagoManejador) {
		this.formatoPagoManejador = formatoPagoManejador;
	}

	
}
