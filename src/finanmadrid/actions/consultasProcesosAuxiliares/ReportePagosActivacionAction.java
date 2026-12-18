package finanmadrid.actions.consultasProcesosAuxiliares;

import hildebrando.framework.logging.Logger;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.beans.consultasProcesosAuxiliares.ReportePagosActivacionBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.dominio.consultasProcesosAuxiliares.ReportePagosActivacionManejador;

public class ReportePagosActivacionAction extends Action {
	
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
	throws IOException, ServletException{
		
		String forward = "EXITO";
		ActionErrors errores = new ActionErrors();
		//ReportePagosActivacionForm forma = (ReportePagosActivacionForm) form;

		ReportePagosActivacionManejador reportePagosActivacionManejador = new ReportePagosActivacionManejador();
		reportePagosActivacionManejador.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		String req_uid = (String) session.getAttribute("user");
		Logger.log(Logger.INFO, "USUARIO: " + req_uid + " FECHA: " + new Date() + " ReportePagosActivacion.Action");
		
		ReportePagosActivacionBean bean = new ReportePagosActivacionBean();
		asignaValorFormaBean(bean, form);		
		session.removeAttribute("listaDatos");
		bean.setNombreArchivo("");
		bean.setArchivoBanco("");
		if (bean.getOp() != null) 
		{			
			if (bean.getOp().equals("Generar")) 
			{
				if (bean.getCboArchivo().equals("1")&&bean.getCboTipo().equals("1"))
				{
					bean.setNombreArchivo(reportePagosActivacionManejador.generaInterbancario());
					bean.setArchivoBanco("1");
				} else if (bean.getCboArchivo().equals("1")&&bean.getCboTipo().equals("2")){
					bean.setNombreArchivo(reportePagosActivacionManejador.generaTerceros());
					bean.setArchivoBanco("1");
				} else if (bean.getCboArchivo().equals("2")){
					session.setAttribute("listaDatos", reportePagosActivacionManejador.generaDatos());
					forward = "AUTO";
				} else if (bean.getCboArchivo().equals("3")){
					session.setAttribute("listaDatos", reportePagosActivacionManejador.generaDatos());
					forward = "VIDA";
				}				
			}
		}
		
		CatalogosManejador catalogosManejador = new CatalogosManejador();
		bean.setListaArchivo(catalogosManejador.listaArchivo());
		bean.setListaTipo(catalogosManejador.listaTipo());
		
		asignaValorFormaBean(form,bean);

		if (!errores.isEmpty()) {
			saveErrors(request, errores);
			forward = "FALLA";

		}
		return mapping.findForward(forward);
	}

	private void asignaValorFormaBean(Object forma, Object bean) {
		try {
			PropertyUtils.copyProperties(forma, bean);
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


}
