package finanmadrid.actions.consulta;

import hildebrando.framework.logging.Logger;

import java.io.IOException;
import java.util.Date;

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
import finanmadrid.dominio.consultas.ConsultaReferManejador;
import finanmadrid.forms.consulta.ConsultaReferForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class ConsultaReferAction extends Action{

	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
			throws IOException, ServletException   {
		
		String forward = "NOSES";
		ActionErrors errores = new ActionErrors();
		ConsultaReferForm forma = (ConsultaReferForm) form;	
		
		ConsultaReferManejador consultaReferManejador = new ConsultaReferManejador(); 
		consultaReferManejador.getCatalogaError().setErrores(errores);
		
		
		HttpSession session = request.getSession(true);
		CatUsuarios usr = (CatUsuarios)session.getAttribute("ctUsr");
		if(usr == null)
		{
			return mapping.findForward(forward);
		}
		forma.setUsr(usr.getUsuario());	
		forma.setIdUser(usr.getIdUsuario().toString());
		Logger.log(Logger.INFO, "USUARIO: " + forma.getUsr() + " FECHA: " + new Date() + " consultas TablaAmortizacion.Action");
		forward = "EXITO";		
		forma.setIdProsOper(Parser.mkLong((String)request.getParameter("idProsOper")));              
		RegistroTiempos tiempo = new RegistroTiempos("DETALLE_REFERENCIAS","CONSULTAR");
		consultaReferManejador.cargarDatos(forma);
		tiempo.imprimir();
		if (!errores.isEmpty()) 
		{
			saveErrors(request, errores);
			forward = "FALLA";
		}
		request.setAttribute("arrayRefer", forma.getArrayRefer()); 
		return mapping.findForward(forward);
	}
}


















