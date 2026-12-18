package finanmadrid.actions.apertura.cotizador;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.cotizador.VariantesManejador;
import finanmadrid.forms.apertura.cotizador.VariantesForm;

public class PagosExtraAction extends Action 
{
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
		throws IOException, ServletException
	{
		String forward = "EXITO";
		VariantesForm bean = (VariantesForm)form;
		String pagos = request.getParameter("paysTp");
		if(Parser.isCad(pagos))
		{
			VariantesManejador handler = new VariantesManejador();
			handler.payType(pagos, bean);
		}
		return mapping.findForward(forward);
	}
}
