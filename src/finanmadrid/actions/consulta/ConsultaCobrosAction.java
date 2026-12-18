package finanmadrid.actions.consulta;

import hildebrando.framework.logging.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.consultas.ConsultaCobrosManejador;
import finanmadrid.forms.consulta.ConsultaCobrosForm;
import finanmadrid.persistencia.ext.dao.CatTarifasExtDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.VwResumenCobros;

public class ConsultaCobrosAction extends Action {
	//private static final String starter = "STARTER";
	//private static String navigation = "";
	
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) 
	{	
		request.removeAttribute("lstRecibos");
		String forward = "NOSES";
		ActionErrors errores = new ActionErrors();
		ConsultaCobrosForm consultaCobrosForm = (ConsultaCobrosForm) form;
		ConsultaCobrosManejador handler = new ConsultaCobrosManejador();
		handler.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		CatUsuarios usr = (CatUsuarios)session.getAttribute("ctUsr");
		if(usr == null)
			return mapping.findForward(forward);
		forward = "EXITO";
		consultaCobrosForm.setUsr(usr.getUsuario());	
		consultaCobrosForm.setIdUsr(usr.getIdUsuario().toString());
		Logger.log(Logger.INFO, getClass().getName() + " USUARIO: " + consultaCobrosForm.getUsr());
		request.setAttribute("lstRecibos", null);
		
		if (Parser.isCad((String)request.getParameter("idProsOper")))
			consultaCobrosForm.setIdPrOper((String)request.getParameter("idProsOper"));	
		RegistroTiempos tiempo = new RegistroTiempos("CRITERIOS_CONSULTA_COBROS","CONSULTAR");
		tiempo.start();
		handler.cargaDatos(consultaCobrosForm);
		
		if (consultaCobrosForm.getOp() != null) 
		{			
			if (consultaCobrosForm.getOp().equals("consulta"))
			{
				handler.doSearch(consultaCobrosForm);
			}			
		}
		tiempo.detener();
		tiempo.imprimir();
		if (!errores.isEmpty())
		{
			saveErrors(request, errores);
			forward = "FALLA";
		}
		
		CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
		
		for (VwResumenCobros element : consultaCobrosForm.getLstRecibos()) {
			for (FmatfTBitComisionInteres comi : catTarifasExtDAO.findByIdBitacoraComision(element.getOperaciones().getIdOper())) {
				if(comi.getRecibo().equals(element.getId().getAmortizaciones().getNumeroRecibo())){
					element.setComisionTotal(comi.getComision()+comi.getIva_comision());
				}
			}
		}
		
		Double comisionTotalPagada = 0.0;
		for (VwResumenCobros element : consultaCobrosForm.getLstRecibos()) {
			for (FmatfTSaldoComisionInteres saldo : catTarifasExtDAO.findByIdSaldoComision(element.getOperaciones().getIdOper())) {
				if(saldo.getRecibo().equals(element.getId().getAmortizaciones().getNumeroRecibo())){
					comisionTotalPagada =  comisionTotalPagada  + (saldo.getComision()==null?0.0:saldo.getComision());
					comisionTotalPagada =  comisionTotalPagada + (saldo.getIva_comision()==null?0.0:saldo.getIva_comision());
				}
			}
			element.setComisionTotalPagada(comisionTotalPagada);
			comisionTotalPagada = 0.0;
		}
		
		request.setAttribute("lstRecibos", consultaCobrosForm.getLstRecibos());	
		
		return mapping.findForward(forward);						
	}
}
