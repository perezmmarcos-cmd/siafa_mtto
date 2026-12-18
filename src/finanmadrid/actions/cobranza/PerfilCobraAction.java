package finanmadrid.actions.cobranza;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.cobranza.PerfilCobraManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.PerfilCobraForm;

/**
 * 
 * @author jbaldera
 * Perfiles de cobranza accion,
 * administracion de los usuarios y las empresas de la cobranza interna y externa, 
 */
public class PerfilCobraAction extends SiafaBaseAction
{
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception 
	{
		ActionErrors errores = new ActionErrors();
		ActionMessages messages = new ActionMessages();
		PerfilCobraForm iform = (PerfilCobraForm)form;
		PerfilCobraManejador handler = new PerfilCobraManejador();
		handler.getCatError().setErrores(errores);
		handler.getCatMensaje().setMensajes(messages);
		if(Parser.isCad(iform.getOp()))
		{
			if(iform.getOp().equals("search"))
			{
				handler.search(iform);
			}else if(iform.getOp().equals("save")){
				handler.save(iform);
				handler.search(iform);
			}
		}
		handler.mkCombos(iform);
		if (!errores.isEmpty())
		{
			saveErrors(request, errores);
		}
		if (!messages.isEmpty())
		{
			saveMessages(request, messages);
		}

	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}
}
