package finanmadrid.actions.catalogos;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class CatNivelesAction extends Action {

	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
		throws IOException, ServletException
	{	
		String forward = "NOSES";
//		ActionErrors errores = new ActionErrors();
//		CatNivelesForm forma = (CatNivelesForm) form;		
//		CatNivelesManejador catNivelesManejador = new CatNivelesManejador();
//		catNivelesManejador.getCatalogaError().setErrores(errores);
//		HttpSession session = request.getSession(true);
//		if(session.getAttribute("ctUsr") == null)
//			return mapping.findForward(forward);
//		CatUsuarios cu = (CatUsuarios)session.getAttribute("ctUsr");
//		forma.setUsr(cu.getUsuario());	
//		forma.setIdUsr(cu.getIdUsuario().toString());
//		Logger.log(Logger.INFO, CatNivelesAction.class.getName() + " USUARIO: " + forma.getUsr() + " FECHA: " + new Date());
//		
//		forward = "EXITO";
//		if (forma.getOp() != null)
//		{			
//			if (forma.getOp().equals("Limpiar")){
//				catNivelesManejador.limpiaDatos(forma);
//			}else if (forma.getOp().equals("Mostrar")){
//				catNivelesManejador.mostrarTextos(forma);
//			}else if (forma.getOp().equals("Registrar")){
//				catNivelesManejador.guardarDatos(forma);
//			}
//		}else{
//			catNivelesManejador.cargaTxtCbo(forma);
//		}
//		
//		catNivelesManejador.cargaDatos(forma);
//		
//		if (!errores.isEmpty()) {
//			saveErrors(request, errores);
//			forward = "FALLA";
//		}
		
		return mapping.findForward(forward);		
	}
}
