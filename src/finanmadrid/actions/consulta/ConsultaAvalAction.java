package finanmadrid.actions.consulta;

import hildebrando.framework.logging.Logger;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.consultas.ConsultaAvalManejador;
import finanmadrid.forms.consulta.ConsultaAvalForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class ConsultaAvalAction extends Action {	
	
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	
		String forward = "NOSES";
		ActionErrors errores = new ActionErrors();
		ConsultaAvalForm forma = (ConsultaAvalForm)form;
		ConsultaAvalManejador consultaAvalManejador = new ConsultaAvalManejador(); 
		consultaAvalManejador.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		CatUsuarios usr = (CatUsuarios)session.getAttribute("ctUsr");
		
		if(usr == null) {
			return mapping.findForward(forward);
		}
		
		forma.setUsr(usr.getUsuario());	
		forma.setIdUser(usr.getIdUsuario().toString());
		forward = "EXITO";
		forma.setIdProsOper(Parser.mkLong((String)request.getParameter("idProsOper")));
		Logger.log(Logger.INFO, "USUARIO: " + forma.getUsr() + " " + getClass().getName() + " id: " + forma.getIdProsOper());
		
		try {
			RegistroTiempos tiempo = new RegistroTiempos("DETALLE_CONSULTA_AVAL","CONSULTAR");
			tiempo.start();
			
			consultaAvalManejador.cargarDatos(forma);
			
			tiempo.detener();
			tiempo.imprimir();

		} catch(Exception e) {
			consultaAvalManejador.catalogaSiafaErrorParam(e, "msg.errLoadData");
		}
		if (!errores.isEmpty()) {
			saveErrors(request, errores);
			forward = "FALLA";
		}
		request.setAttribute("arrayAva", forma.getArrayAva2());																					
		return mapping.findForward(forward);
	}	
}	