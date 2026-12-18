package finanmadrid.actions.procesos.cobros;

import hildebrando.framework.logging.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.procesos.cobros.CobrosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.CargaCobrosForm;

public class CobrosAction extends SiafaBaseAction {
	private CobrosService cobrosManejador; // = new CobrosManejador();
/**
 * Metodo unico para ejecutar la operacion de Carga de Cobros
 * @author gerflore
 * @since 02/08/2012
 */
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		CargaCobrosForm forma = (CargaCobrosForm) form;
		cobrosManejador.getCatalogaError().setErrores(new ActionErrors());
		forma.setForward("EXITO");
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, CobrosAction.class.getName() + " usr: " + forma.getUsr() + " op " + forma.getOp());
			if (forma.getOp().equals("Cargar")) {
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CARGA_COBROS","GUARDAR");
				tiempo.start();
				cobrosManejador.validaGuarda(forma);	//Cuando presiono Cargar
				tiempo.detener();
				tiempo.imprimir();
			} else if (forma.getOp().equals("Banco")) {
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CARGA_COBROS","CONSULTAR");
				tiempo.start();
				cobrosManejador.verificaBancoTipoArchivo(forma);  // Cuando selecciono un banco cae aqui
				tiempo.detener();
				tiempo.imprimir();
			} else if (forma.getOp().equals("Limpiar")) {
				cobrosManejador.limpiar(forma);
			}
		} else {
			cobrosManejador.cargar(forma);
		}

	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void setCobrosManejador(CobrosService cobrosManejador) {
		this.cobrosManejador = cobrosManejador;
	}
}
