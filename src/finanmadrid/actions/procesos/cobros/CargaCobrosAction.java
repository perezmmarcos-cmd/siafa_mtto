package finanmadrid.actions.procesos.cobros;

import hildebrando.framework.logging.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.cobros.CargaCobrosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.CargaCobrosForm;

public class CargaCobrosAction extends SiafaBaseAction {
	
	private CargaCobrosService cargaCobrosManejador; 

	/**
 * Metodo unico para ejecutar la operacion de Carga de Cobros
 * @author gerflore
 * @since 02/08/2012
 */
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		CargaCobrosForm forma = (CargaCobrosForm) form;
		cargaCobrosManejador.getCatalogaError().setErrores(new ActionErrors());
		forma.setForward("EXITO");
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, CargaCobrosAction.class.getName() + " usr: " + forma.getUsr() + " op " + forma.getOp());
			if (forma.getOp().equals("Cargar")) {
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CARGA_COBROS","GUARDAR");
				tiempo.start();
				cargaCobrosManejador.validaGuarda(forma);	//Cuando presiono Cargar
				tiempo.detener();
				tiempo.imprimir();
			} else if (forma.getOp().equals("Banco")) {
				RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CARGA_COBROS","CONSULTAR");
				tiempo.start();
				cargaCobrosManejador.verificaBancoTipoArchivo(forma);  // Cuando selecciono un banco cae aqui
				tiempo.detener();
				tiempo.imprimir();
			} else if (forma.getOp().equals("Limpiar")) {
				cargaCobrosManejador.limpiar(forma);
			}
		} else {
			cargaCobrosManejador.cargar(forma);
		}

	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void setCargaCobrosManejador(CargaCobrosService cargaCobrosManejador) {
		this.cargaCobrosManejador = cargaCobrosManejador;
	}

}
