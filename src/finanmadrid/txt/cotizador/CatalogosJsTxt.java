package finanmadrid.txt.cotizador;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
/**
 * clase de recursos json para alimentar cotizador offline
 * @author JBALDERA
 *
 */
public class CatalogosJsTxt extends SiafaBaseAction 
{
//	private CatalogosJSON handler = new CatalogosJSON();
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{	
//		handler.getCatMensaje().setMensajes(new ActionMessages());
//		handler.getCatError().setErrores(new ActionErrors());
//		Logger.log(Logger.INFO, getClass().getName());
//		response.setContentType("text/plain");
//		response.setHeader("Content-Disposition", "attachment;filename=catalogos.js");
//		try
//		{
//			PrintWriter out = response.getWriter();
//			List<String> catalogs = handler.mkCatalogs(baseForm.getUser());
//			for(String cat : catalogs)
//			{
//				out.println(cat);
//			}
//			out.close();
//			baseForm.setForward(null);
//		} catch(Exception e) {
//			baseForm.setForward("PRNTERROR");
//		}	

	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}
}
