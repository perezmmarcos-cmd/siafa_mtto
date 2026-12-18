package finanmadrid.actions.procesos.cobros;

import hildebrando.framework.logging.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.procesos.cobros.MoratorioService;
import finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.CalculaMoratoriosForm;

public class CalculaMoratoriosAction extends SiafaBaseAction {
	private MoratorioService moraManejador;
	private CobrosMoratoriosService cobrosMoratoriosManejador;

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		CalculaMoratoriosForm forma = (CalculaMoratoriosForm) form;
		forma.setCondonacionUsuario(cobrosMoratoriosManejador.determinarCondonacionXusuario(forma.getIdUsr()));
		//forma.setMuestraEdicionMoratorio(cobrosMoratoriosManejador.visualizarEdicionMoratorio());
		if (request.getParameter("idCobro") != null)
			forma.setIdCobro((String) request.getParameter("idCobro"));
		if (request.getParameter("idOper") != null){
			Long idOper = Parser.mkLong(request.getParameter("idOper"));
			forma.setIdOper(idOper);
		}
		Logger.log(Logger.INFO, getClass().getName() + " usr: " + forma.getUsr() + " op: " + forma.getOp());
		moraManejador.mkBean(forma);
		if (forma.getOp() != null) {
			if (forma.getOp().equals("Cargar")) {
				moraManejador.mkBean(forma);
				moraManejador.cargaDatos(forma);
			} else if (forma.getOp().equals("Calcular")) {
				moraManejador.calcular(forma);

				moraManejador.mkBean(forma);
			} else if (forma.getOp().equals("Aplicar")) {
				moraManejador.guardar(forma);

				moraManejador.mkBean(forma);
				moraManejador.cargaDatos(forma);
			} else {
				moraManejador.mkBean(forma);
				moraManejador.cargaDatos(forma);
			}
		} else {
			moraManejador.mkBean(forma);
			moraManejador.cargaDatos(forma);
		}
		request.setAttribute("frmMoras", forma);
		if (!errores.isEmpty()) {
			saveErrors(request, errores);
			form.setForward("FALLA");
		}
	}

	@Override
	protected void postOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void setMoraManejador(MoratorioService moraManejador) {
		this.moraManejador = moraManejador;
	}

	public void setCobrosMoratoriosManejador(
			CobrosMoratoriosService cobrosMoratoriosManejador) {
		this.cobrosMoratoriosManejador = cobrosMoratoriosManejador;
	}
	
	
	
}
