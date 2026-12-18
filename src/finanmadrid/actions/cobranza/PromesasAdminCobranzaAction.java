package finanmadrid.actions.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.cobranza.CobranzaPromesasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.PromesasAdminCobranzaForm;
import finanmadrid.persistencia.pojo.SqlReportePromesasPagoCobranza;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class PromesasAdminCobranzaAction extends SiafaBaseAction{
	@SuppressWarnings("unused")
	private   FilterService filterService;
	@SuppressWarnings("unused")
	private   CatalogosService catalogoManejador;
	private   CobranzaPromesasService cobranzaPromesasManejador;
	private   CatalogosManejador catalogosManejador = new CatalogosManejador();

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		ActionMessages messages = new ActionMessages();
		PromesasAdminCobranzaForm forma = (PromesasAdminCobranzaForm) form;
		if(Parser.isCad(forma.getOp())){
			if("generarArchivo".equals(forma.getOp())){
				Logger.log(Logger.INFO, PromesasAdminCobranzaAction.class.getName());
				List<SqlReportePromesasPagoCobranza> reporteAdminList = cobranzaPromesasManejador.consultarPromesasCobranza(forma.getNumeroContrato(), forma.getFechaCobroInicial(), forma.getFechaCobroFinal(), Parser.mkLong(forma.getComboCartera()), Parser.mkLong(forma.getComboEmpresa()), Parser.mkLong(forma.getComboCobrador()), forma.getNombreCliente(), forma.getPaternoCliente(), forma.getMaternoCliente(),forma.getFechaPromesaRealInicial(),forma.getFechaPromesaRealFinal());
				
				generadorExcel.generarArchivo(Archivos.PROMESAS_COBRANZA,response, reporteAdminList);

//				ReportePromesasCobranzaXLS xls = new ReportePromesasCobranzaXLS(reporteAdminList);
//				xls.generarExcel(request, response, "", "", "ReportePromesasPagoCobranza");
				
				forma.setOp("");
				forma.setForward(null);
			}
			if("consultar".equals(forma.getOp())){
				Logger.log(Logger.INFO, PromesasAdminCobranzaAction.class.getName());
				List<SqlReportePromesasPagoCobranza> reporteAdminList = cobranzaPromesasManejador.consultarPromesasCobranza(forma.getNumeroContrato(), forma.getFechaCobroInicial(), forma.getFechaCobroFinal(), Parser.mkLong(forma.getComboCartera()), Parser.mkLong(forma.getComboEmpresa()), Parser.mkLong(forma.getComboCobrador()), forma.getNombreCliente(), forma.getPaternoCliente(), forma.getMaternoCliente(),forma.getFechaPromesaRealInicial(),forma.getFechaPromesaRealFinal());
				forma.setListaPromesas(reporteAdminList);
				request.setAttribute("listaPromesas", forma.getListaPromesas());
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
		PromesasAdminCobranzaForm form = (PromesasAdminCobranzaForm) baseForm;
		form.setListaCartera((catalogosManejador.cartesCobra()));
		form.setListaEmpresas((catalogosManejador.empsCobra()));
		form.setListaCobradores(new ArrayList<NombreValor>());
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	public void setCobranzaPromesasManejador(
			CobranzaPromesasService cobranzaPromesasManejador) {
		this.cobranzaPromesasManejador = cobranzaPromesasManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatalogoManejador(CatalogosService catalogoManejador) {
		this.catalogoManejador = catalogoManejador;
	}
	
	
}