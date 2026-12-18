package finanmadrid.actions.comercial.localizadores;



import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.usuarios.LocalizaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.comercial.EnvioInstalaLocalizaForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.reportes.RptInstLocalizadores;

/**
 * 
 * @author Marcos Perez - Versión inicial
 * 
 */
public class EnvioInstalaLocalizaAction extends SiafaAction {
	private LocalizaService localizaManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) {
		EnvioInstalaLocalizaForm  forma = (EnvioInstalaLocalizaForm) form;
		forma.setForward("inicio");
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		Date today = Calendar.getInstance().getTime();        
		
		forma.setFechaActual(df.format(today));
		//para pruebas
		forma.setFechaCaptura(df.format(today));
		
		
		HttpSession session = request.getSession(true);
		forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		try{
			forma.setMsg(" ");
			
		}catch(Exception e){
			registrarErrores(request, SiafaHandlerException.handler(e));
		}

		return mapping.findForward(forma.getForward());
	}
	public ActionForward procesaContratos(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ArchivoException{
		EnvioInstalaLocalizaForm  forma = (EnvioInstalaLocalizaForm) form;
		forma.setForward("inicio");
		
		HttpSession session = request.getSession(true);
		forma.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		

		//por fecha actual		
		List<RptInstLocalizadores> lista  = localizaManejador.consultaContratos(forma.getFechaCaptura());
		HSSFWorkbook wb = new HSSFWorkbook();
		if(lista.size()!=0){
			wb  = generadorExcel.generarArchivo(Archivos.INSTALA_LOCALIZADORES,lista);		
			String nvaFecha[] = forma.getFechaCaptura().split("/"); 
			String nombreArchivo = "Req_localizadores_"+ nvaFecha[0]+"-"+nvaFecha[1]+"-"+nvaFecha[2]+ ".xls";
			localizaManejador.enviarCorreo(wb, nombreArchivo);			

			response.setContentType("application/octet-stream");
			response.setHeader("Content-disposition", "attachment;filename=\"" + nombreArchivo +"\"");
			response.addHeader("Content-description", "Event Attendees");
			
			try {
				ServletOutputStream stream = response.getOutputStream();
				response.setBufferSize(8192 * 16);
				stream = response.getOutputStream();
				wb.write(stream);
				stream.flush();
				stream.close();
				forma.setMsg(" ");	
				return mapping.findForward(null);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				forma.setMsg("Error al construir el reporte en Excel.");
				throw new ArchivoException("Error al construir el reporte en Excel.");
			}
			
		}else{
			forma.setMsg("No se encontraron registros para la fecha indicada");
			return mapping.findForward(forma.getForward());
		}
	}
	
	public void setLocalizaManejador(LocalizaService localizaManejador) {
		this.localizaManejador = localizaManejador;
	}
	
}
