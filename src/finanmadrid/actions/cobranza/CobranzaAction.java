package finanmadrid.actions.cobranza;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessages;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.ModoSaldo;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.NuevoIdEstatusOperacion;
import finanmadrid.dominio.cobranza.CarteraService;
import finanmadrid.dominio.cobranza.CatalogosCobranzaService;
import finanmadrid.dominio.procesos.cobros.SaldosImpagadosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.cobranza.CobranzaForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class CobranzaAction extends SiafaAction 
{
	private final String PENDIENTE = "PENDIENTE";
	private CarteraService carteraManejador;
	private CatalogosCobranzaService catalogosCobranza;
	private SaldosImpagadosService saldosImpagadosManejador; 
	
	public ActionForward init(ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response) {
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setForward(SiafaConstantes.EXITO);
		try
		{
//			saldosImpagadosManejador.ejecutarSaldos(DataHard.getParamStr("SALDOS_COBRANZA"),ModoSaldo.ALL);
			saldosImpagadosManejador.ejecutarSaldos(ParametrosSistema.obtenerValor(IndiceParametros.SALDOS_COBRANZA),ModoSaldo.ALL);
			postOperacion(form, request, response); 
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	
	public ActionForward autoCarte (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setErrores(new ActionErrors());
		form.setMensajes(new ActionMessages());
		form.setForward(SiafaConstantes.EXITO);
		try
		{
//			saldosImpagadosManejador.ejecutarSaldos(DataHard.getParamStr("SALDOS_COBRANZA"),ModoSaldo.ALL);
			saldosImpagadosManejador.ejecutarSaldos(ParametrosSistema.obtenerValor(IndiceParametros.SALDOS_COBRANZA),ModoSaldo.ALL);
			carteraManejador.ejecutarAutoAsigna(Parser.mkDate(form.getDtSalidaCarte()));
			carteraManejador.guardarSiniestrosEnRetirados(obtenerPeriodoCobranzaActivo(),obtenerOperacionesSiniestros());
			carteraManejador.guardarFallidos(obtenerPeriodoCobranzaActivo(),obtenerOperacionesFallido());
			postOperacion(form, request, response); 
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	public ActionForward autoPend (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setForward(SiafaConstantes.EXITO);
		form.setErrores(new ActionErrors());
		form.setMensajes(new ActionMessages());
		try
		{
			form.setLstPend(carteraManejador.autoPend());
			postOperacion(form, request, response);
			form.setForward(PENDIENTE);
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	
	public ActionForward manualCarte (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setForward(SiafaConstantes.EXITO);
		form.setErrores(new ActionErrors());
		form.setMensajes(new ActionMessages());
		try
		{
			carteraManejador.manualAsigna(form.getTxtContrato(),Parser.mkInteger(form.getTxtEmpCobra()), Parser.mkInteger(form.getTxtCobra()));
			postOperacion(form, request, response); 
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	
	public ActionForward expExcel (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setForward(SiafaConstantes.EXITO);
		form.setErrores(new ActionErrors());
		form.setMensajes(new ActionMessages());
		HttpSession session = request.getSession(true);
		session.setAttribute("xlsCartera", form);
		form.setForward("XLS");
		return mapping.findForward(form.getForward());
	}

	public ActionForward search (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setForward(SiafaConstantes.EXITO);
		form.setErrores(new ActionErrors());
		form.setMensajes(new ActionMessages());
		try
		{
			carteraManejador.search(form);
			postOperacion(form, request, response); 
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	public ActionForward reaPend (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setForward("PENDIENTE");
		form.setErrores(new ActionErrors());
		form.setMensajes(new ActionMessages());
		try
		{
			carteraManejador.guardarAsignaPend(form.getLstPend());
			carteraManejador.search(form);
			form.setLstPend(carteraManejador.autoPend());
			postOperacion(form, request, response); 
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());

	}
	public ActionForward reaLote (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setForward("RASIGN");
		form.setErrores(new ActionErrors());
		form.setMensajes(new ActionMessages());
		try
		{
			carteraManejador.guardarAsignaLote(form);
			carteraManejador.search(form);
			postOperacion(form, request, response); 
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	public ActionForward reasignar (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response) {
		CobranzaForm form = (CobranzaForm) iform;
		Logger.log(Logger.INFO, CobranzaAction.class.getName() + " usr: " + form.getUsr() + " op: " + form.getOp());
		form.setForward(SiafaConstantes.EXITO);
		form.setErrores(new ActionErrors());
		form.setMensajes(new ActionMessages());
		try
		{
			form.setReasign(true);
			carteraManejador.search(form);
			postOperacion(form, request, response); 
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		form.setForward("RASIGN");
		return mapping.findForward(form.getForward());
	}
	
	
	/**
	 * Obtiene el idOper de las operaciones en estatus de siniestro
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings({"unchecked" })
	private List<Operaciones>  obtenerOperacionesSiniestros()throws FinanMadridException{
		try {
			List<Operaciones> operacionesList = new ArrayList<Operaciones>();
			List<ProspectoOperaciones> prospectoOperaciones = (List<ProspectoOperaciones>) getSiafaManejador().findByProperties(ProspectoOperaciones.class, "catStatusOperacion.cveStatus = ? ", NuevoIdEstatusOperacion.SINIESTRO.getId());
    		for (ProspectoOperaciones elem : prospectoOperaciones) {
    			Operaciones operacion = new Operaciones();
    			operacion = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", elem.getIdProsOper());
    			operacionesList.add(operacion);
    		}
	    		return operacionesList;	

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerOperacionesSiniestros.");
		}
	}
	
	
	/**
	 * Obtiene el idOper de las operaciones en estatus de fallido
	 * @return
	 * @throws FinanMadridException
	 */
	private List<Operaciones>  obtenerOperacionesFallido()throws FinanMadridException{
		try {
			List<Operaciones> operacionesList = new ArrayList<Operaciones>();
			List<ProspectoOperaciones> prospectoOperaciones = (List<ProspectoOperaciones>) getSiafaManejador().findByProperties(ProspectoOperaciones.class, "catStatusOperacion.cveStatus = ? ", NuevoIdEstatusOperacion.FALLIDO.getId());
    		for (ProspectoOperaciones elem : prospectoOperaciones) {
    			Operaciones operacion = new Operaciones();
    			operacion = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", elem.getIdProsOper());
    			operacionesList.add(operacion);
    		}
	    		return operacionesList;	

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerOperacionesSiniestros.");
		}
	}
	
	
	/**
	 * obtiene el periodo de la cobranza activo
	 * @return
	 * @throws FinanMadridException
	 */
	private Long obtenerPeriodoCobranzaActivo()throws FinanMadridException{
		try {
    		FmatfTHistoricoCartera periodo = (FmatfTHistoricoCartera) getSiafaManejador().findUniqueByProperties(FmatfTHistoricoCartera.class, "activa = ? ", "S");
			return periodo.getIdCobranza();			
   	} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerPeriodoCobranzaActivo.");
		}
	}

	protected void postOperacion(CobranzaForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		List<NombreValor> catas[] = catalogosCobranza.getCatasDB();
		form.setLstEdos(catas[0]);
		form.setLstCartes(catas[1]);	
		form.setTipoJuridico(false);
	}

	public ActionForward cambiarFechaPeriodo (ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		form.setForward(SiafaConstantes.EXITO);
		try
		{
//			saldosImpagadosManejador.ejecutarSaldos(DataHard.getParamStr("SALDOS_COBRANZA"),ModoSaldo.ALL);
			saldosImpagadosManejador.ejecutarSaldos(ParametrosSistema.obtenerValor(IndiceParametros.SALDOS_COBRANZA),ModoSaldo.ALL);
			carteraManejador.guardarFechaPeriodoCobranza(Parser.mkDate(form.getFechaCambioPeriodo()));
			postOperacion(form, request, response); 
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}

	/**
	 * 
	 * @param mapping
	 * @param iform
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward moratorioMensual(ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		form.setForward(SiafaConstantes.EXITO);
		try
		{
			//saldosImpagadosManejador.ejecutarSaldos(DataHard.getParamStr("SALDOS_COBRANZA"),ModoSaldo.ALL);
			carteraManejador.guardarMasivoMoratoriosMensual(((CatUsuarios) request.getSession().getAttribute("ctUsr")).getIdUsuario());
			postOperacion(form, request, response); 
			System.out.println("finalizo moratorioMensual...");
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param iform
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward moratorioDiario(ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		form.setForward(SiafaConstantes.EXITO);
		try
		{
			//saldosImpagadosManejador.ejecutarSaldos(DataHard.getParamStr("SALDOS_COBRANZA"),ModoSaldo.ALL);
			carteraManejador.guardarMasivoMoratoriosDiario(((CatUsuarios) request.getSession().getAttribute("ctUsr")).getIdUsuario());
			postOperacion(form, request, response); 
			System.out.println("finalizo moratorioDiario...");
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param iform
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward moratorioEliminar(ActionMapping mapping, ActionForm iform, HttpServletRequest request, HttpServletResponse response){
		CobranzaForm form = (CobranzaForm) iform;
		form.setForward(SiafaConstantes.EXITO);
		try
		{
			//saldosImpagadosManejador.ejecutarSaldos(DataHard.getParamStr("SALDOS_COBRANZA"),ModoSaldo.ALL);
			carteraManejador.guardarCerosMoratorios(((CatUsuarios) request.getSession().getAttribute("ctUsr")).getIdUsuario());
			postOperacion(form, request, response); 
			System.out.println("finalizo moratorioEliminar...");
		}catch(Exception e){
			SiafaHandlerException.handler(e,form.getErrores());
		}
		return mapping.findForward(form.getForward());
	}
	
	public CarteraService getCarteraManejador() {
		return carteraManejador;
	}

	public void setCarteraManejador(CarteraService carteraManejador) {
		this.carteraManejador = carteraManejador;
	}

	public CatalogosCobranzaService getCatalogosCobranza() {
		return catalogosCobranza;
	}

	public void setCatalogosCobranza(CatalogosCobranzaService catalogosCobranza) {
		this.catalogosCobranza = catalogosCobranza;
	}

	public SaldosImpagadosService getSaldosImpagadosManejador() {
		return saldosImpagadosManejador;
	}

	public void setSaldosImpagadosManejador(
			SaldosImpagadosService saldosImpagadosManejador) {
		this.saldosImpagadosManejador = saldosImpagadosManejador;
	}
}