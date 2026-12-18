package finanmadrid.actions.autorizaciones.buro;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.buro.PasswordBuroDeCreditoForm;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * 
 * @author amarroqu
 */
public class PasswordBuroDeCreditoAction extends AutorizacionBaseAction {

	private BuroCreditoService buroCreditoManejador;
	

	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_PASSWORD_BURO","CONSULTAR");
		tiempo.start();
		PasswordBuroDeCreditoForm passwordBuroDeCreditoForm = (PasswordBuroDeCreditoForm) autorizacionBaseForm;
		passwordBuroDeCreditoForm.setNuevaContrasenia((CatParametros) catalogosService.findUniqueFromCatalog(CatParametros.class, ParametrosBD.BURO_PASSWORD.getId()));
		tiempo.detener();
		tiempo.imprimir();
		passwordBuroDeCreditoForm.setAction("passwordBuroDeCredito");
		passwordBuroDeCreditoForm.setForward("passwordBuroDeCredito");

		switch (AutorizacionOperaciones.getIdByDescription(passwordBuroDeCreditoForm.getOp())) {
		case GUARDAR:
			RegistroTiempos tiempog = new RegistroTiempos("AUTORIZACIONES_PASSWORD_BURO","GUARDAR");
			tiempog.start();
			buroCreditoManejador.guardarPasswordBuro(passwordBuroDeCreditoForm.getNuevaContrasenia(), passwordBuroDeCreditoForm.getContrasenaActual());
			tiempog.detener();
			tiempog.imprimir();
			passwordBuroDeCreditoForm.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo", "El password de Buro"));
		}
	}

	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		PasswordBuroDeCreditoForm consultasForm = (PasswordBuroDeCreditoForm) autorizacionBaseForm;
		consultasForm.setContrasenaAnterior(consultasForm.getNuevaContrasenia().getValor());
	}

	public void setBuroCreditoManejador(BuroCreditoService buroCreditoManejador) {
		this.buroCreditoManejador = buroCreditoManejador;
	}
}
