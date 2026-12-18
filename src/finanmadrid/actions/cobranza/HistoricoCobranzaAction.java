package finanmadrid.actions.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.HistoricoCobranzaForm;
import finanmadrid.persistencia.filters.cobranza.HistoricoCobranzaSqlFilter;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.SqlHistoricoCobranza;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.cobranza.DetalleCobranzaXLS;

public class HistoricoCobranzaAction extends SiafaBaseAction{
	protected FilterService filterService;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		ActionMessages messages = new ActionMessages();
		HistoricoCobranzaForm forma = (HistoricoCobranzaForm) form;
		if(Parser.isCad(forma.getOp())){
			Logger.log(Logger.INFO, HistoricoCobranzaAction.class.getName());
			if(forma.getOp().equals("exportar")){
				HistoricoCobranzaSqlFilter filter = new HistoricoCobranzaSqlFilter(forma.getPeriodoTxt(),forma.getComboCartera());
				List<SqlHistoricoCobranza> detalleList = (List<SqlHistoricoCobranza>) filterService.findBySqlFilter(filter);
				DetalleCobranzaXLS xls = new DetalleCobranzaXLS(detalleList);
				xls.generarExcel(request, response, "", "", "HistoricoCobranzaAction");
			}
			forma.setOp("");
			
			forma.setForward(null);
			
		}
		
		List<FmatfTHistoricoCartera> list = (List<FmatfTHistoricoCartera>) siafaManejador.findByProperties(FmatfTHistoricoCartera.class, "idCobranza != ? order by idCobranza desc",0L);
		request.setAttribute("historicoCarteraList", list);
		if (!errores.isEmpty()){
			saveErrors(request, errores);
		}
		if (!messages.isEmpty()){
			saveMessages(request, messages);
		}
	}

	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		HistoricoCobranzaForm form = (HistoricoCobranzaForm) baseForm;
		List<Cartera> list = (List<Cartera>) siafaManejador.findByProperties(Cartera.class, "idCartera != ? ",(short)0);
		form.setCarteraList(list);
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}