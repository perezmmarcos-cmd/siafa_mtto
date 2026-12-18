package finanmadrid.actions.documentos;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

public class AmortizaAction extends Action 
{
	/**
	* @deprecated
	*/
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException
	{
		String forward = "NOSES";/*
		CotizadorForm forma = (CotizadorForm) form;		
		AmortizadorManejador manage = new AmortizadorManejador();
		CotizadorManejador manejador  = new CotizadorManejador();
		ActionErrors errores = new ActionErrors();
		manejador.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		String req_uid = (String) session.getAttribute("user");
		Logger.log(Logger.INFO, "USUARIO: " + req_uid + " - FECHA: "+ new java.util.Date() + " - apertura - infLaboralAction");	
		forma.setIdProsOper((String) session.getAttribute("idProsOper"));
		forma.setIdPersona((String) session.getAttribute("idPersona"));
		if(forma.getIdProsOper() != null && forma.getIdPersona() != null)
		{
			manejador.mkBean(forma);
			manejador.setCotiza(forma);
			manage.mkPrint(forma);
			DocAmortizacionBean bean = new DocAmortizacionBean();
			bean.setCot(forma);
			SolicitudOperacionBean solBean = new SolicitudOperacionBean();
			solBean.setIdProsOper(request.getParameter("idProsOper"));
			SolicitudManejador solManage = new SolicitudManejador();
			solManage.mkSolOpera(solBean);
			bean.setFis(solBean.getSolFisBean().getTitularBean());
			bean.setMora(solBean.getSolMorBean().getTitular());
			bean.setAvales(solBean.getAvales());
			session.setAttribute("lptAmor", bean);
		}
		if(!errores.isEmpty())
		{
			forward="FALLA";
		}
		*/return mapping.findForward(forward);
	}
}
