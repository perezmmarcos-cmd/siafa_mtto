package finanmadrid.actions.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.CobranzaMultivaForm;
import finanmadrid.persistencia.filters.cobranza.ReporteCobranzaMultivaSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlReporteCobranzaMultiva;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.cobranza.ReporteCobranzaMultivaXLS;

public class ReporteCobranzaMultivaAction extends SiafaBaseAction{
	private   FilterService filterService;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		ActionMessages messages = new ActionMessages();
		CobranzaMultivaForm forma = (CobranzaMultivaForm) form;
		if(Parser.isCad(forma.getOp())){
			if("consultar".equals(forma.getOp())){
				Logger.log(Logger.INFO, ReporteCobranzaMultivaAction.class.getName());
				RegistroTiempos tiempo = new RegistroTiempos("CONSULTAR_ReporteDesgloseSaldos","CONSULTA");
				tiempo.start();
				
				CatPeriodosContables numeroPeriodo = (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, " abierto = ? ",SiafaConstantes.ACTIVO);
				
				ReporteCobranzaMultivaSqlFilter filter = new ReporteCobranzaMultivaSqlFilter(numeroPeriodo.getIdPeriodo());
				
				List<SqlReporteCobranzaMultiva> listaCobranzaMultiva = (List<SqlReporteCobranzaMultiva>)filterService.findBySqlFilter(filter);
				ReporteCobranzaMultivaXLS xls = new ReporteCobranzaMultivaXLS(listaCobranzaMultiva);
				xls.generarExcel(request, response, "", "", "ReporteDesgloseSaldos");
				
				tiempo.detener();
				tiempo.imprimirConTiempos();
				
				forma.setOp("");
				forma.setForward(null);
			}
		}
		if (!errores.isEmpty()){
			saveErrors(request, errores);
		}
		if (!messages.isEmpty()){
			saveMessages(request, messages);
		}
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}