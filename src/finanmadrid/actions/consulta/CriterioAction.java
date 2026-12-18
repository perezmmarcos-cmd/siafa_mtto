package finanmadrid.actions.consulta;

import org.apache.struts.action.Action;


public class CriterioAction extends Action 
{
/*	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
	throws IOException, ServletException{
		
		String forward = "NOSES";
		ActionErrors errores = new ActionErrors();
		ConsultaForm forma = (ConsultaForm) form;
		ConsultaManejador manejador = new ConsultaManejador();

		HttpSession session = request.getSession(true);
		String suid = (String) session.getAttribute("user");
		Logger.log(Logger.INFO, "USUARIO: " + suid + " FECHA: " + new Date() + " consultaCriterios.action");
		if(suid == null)
			return mapping.findForward(forward);

		manejador.cargaCombos(forma);
		
		forward = "EXITO";
		if (forma.getOp() != null) 
		{	
			if (forma.getOp().equals("CONSULTAR"))
				manejador.consultar(forma);
		}


		if (!errores.isEmpty()) 
		{
			saveErrors(request, errores);
			forward = "FALLA";
		}
		 request.setAttribute("lstDatos", forma.getLsConsulta());
		
		return mapping.findForward(forward);
	}
*/
}
