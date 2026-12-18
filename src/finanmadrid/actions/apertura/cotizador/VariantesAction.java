package finanmadrid.actions.apertura.cotizador;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.cotizador.VariantesManejador;
import finanmadrid.dominio.operacionesFinanmadrid.VarianteService;
import finanmadrid.forms.apertura.cotizador.VariantesForm;

public class VariantesAction extends Action
{
	private VarianteService varianteManejador;
	
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
		throws IOException, ServletException
	{
		String forward = "EXITO";
		VariantesForm bean = (VariantesForm)form;
		if(!Parser.isCad(bean.getTarifa()))
			bean.setTarifa(request.getParameter("tarifa"));
		if(!Parser.isCad(bean.getTipoPersona()))
			bean.setTipoPersona(request.getParameter("tpPerson"));
		if(!Parser.isCad(bean.getTipoPersona()))
		{
			HttpSession session = request.getSession(true);
			bean.setTipoPersona((String) session.getAttribute("TipoPersona"));
		}
		VariantesManejador handler = new VariantesManejador();
		//if(handler.chgVarias(bean))
		if(varianteManejador.chgVarias(bean))
		{
			if(!Parser.isCad(request.getParameter("plazo")))
				bean.setLPlazo(Parser.mkLong(request.getParameter("plazo")));
			if(!Parser.isCad(bean.getIva()))
				bean.setIva(request.getParameter("iva"));
			if(!Parser.isCad(bean.getMontoFinancia()))
				bean.setMontoFinancia(request.getParameter("montoFinancia"));
			varianteManejador.iniVExtra(bean);
			varianteManejador.iniVConfia(bean);
		}
		return mapping.findForward(forward);
	}

	public void setVarianteManejador(VarianteService varianteManejador) {
		this.varianteManejador = varianteManejador;
	}
	
	
}
