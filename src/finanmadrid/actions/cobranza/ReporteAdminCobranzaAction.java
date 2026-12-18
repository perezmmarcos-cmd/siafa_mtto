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
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.ReporteAdminCobranzaForm;
import finanmadrid.persistencia.filters.cobranza.ReporteAdminCobranzaSqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteAdminCobranza;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class ReporteAdminCobranzaAction extends SiafaBaseAction{
	protected FilterService filterService;
	@SuppressWarnings("unused")
	private CatalogosService catalogoManejador;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		ActionMessages messages = new ActionMessages();
		ReporteAdminCobranzaForm forma = (ReporteAdminCobranzaForm) form;
		if(Parser.isCad(forma.getOp())){
			if("generarArchivo".equals(forma.getOp())){
				Logger.log(Logger.INFO, ReporteAdminCobranzaAction.class.getName());
				
				ReporteAdminCobranzaSqlFilter filter = new ReporteAdminCobranzaSqlFilter(forma.isTipoReporte());
				List<SqlReporteAdminCobranza> reporteAdminList = (List<SqlReporteAdminCobranza>) filterService.findBySqlFilter(filter);
				
				generadorExcel.generarArchivo(Archivos.ADMIN_COBRANZA,response, reporteAdminList);
				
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

	public void setCatalogoManejador(CatalogosService catalogoManejador) {
		this.catalogoManejador = catalogoManejador;
	}
	
	
}