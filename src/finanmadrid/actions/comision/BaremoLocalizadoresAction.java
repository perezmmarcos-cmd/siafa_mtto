package finanmadrid.actions.comision;

import hildebrando.framework.security.CadenaB64;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.comisionistas.BaremoComisionistasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.comision.BaremoForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class BaremoLocalizadoresAction extends MenuSiafaAction{
	private static Log log = LogFactory.getLog(BaremoLocalizadoresAction.class);
	BaremoComisionistasService baremoComisionistasManejador;

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,
			HttpServletRequest request) throws FinanMadridException,
			ValidationException {
		@SuppressWarnings("unused")
		BaremoForm forma = (BaremoForm) form;
		request.setAttribute("listaBaremoLocalizadores", baremoComisionistasManejador.consultarBaremoLocalizadores());
	}

	@Override
	protected void guardar(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, ValidationException {
		super.guardar(mapping, form, request, response);
		BaremoForm forma = (BaremoForm) form;
		
		log.info(forma.getUser().getUsuario()+": Guardando baremo localizadores...");
		
		validarAutenticacion(forma.getUsuario(), forma.getPassword());
		
		baremoComisionistasManejador.guardarBaremoLocalizadores(
				forma.getDesde1(),forma.getDesde2(),forma.getDesde3(),forma.getDesde4(),forma.getDesde5(),
				forma.getHasta1(),forma.getHasta2(),forma.getHasta3(),forma.getHasta4(),forma.getHasta5(),
				forma.getPorcentaje1(),forma.getPorcentaje2(),forma.getPorcentaje3(),forma.getPorcentaje4(),forma.getPorcentaje5()
		);
	
		forma.setMensajeExitoPantalla("Se guardo el nuevo periodo para Baremo Localizadores");
	}
	
	
	@SuppressWarnings("unchecked")
	void validarAutenticacion(String usuario, String password)throws ValidationException{
		String GERENTE_CONTABILIDAD = "FM0093";
		String PASSWORD_CONTABILIDAD = "";
		
		List<CatUsuarios> catUsuariosLista = (List<CatUsuarios>) siafaManejador.findByProperties(CatUsuarios.class, "usuario = ? ",GERENTE_CONTABILIDAD);
		for (CatUsuarios catUsuarios : catUsuariosLista) {
			PASSWORD_CONTABILIDAD =	 catUsuarios.getPassword();
		} 
		
		CadenaB64 cadena = new CadenaB64();
		String cadenaPassword = cadena.descifra(PASSWORD_CONTABILIDAD); 
		
		if(!GERENTE_CONTABILIDAD.equals(usuario) || !cadenaPassword.equals(password)){
			throw new ValidationException("error.validacion","Las credenciales son invalidas.");
		}
	}
	
	public void setBaremoComisionistasManejador(
			BaremoComisionistasService baremoComisionistasManejador) {
		this.baremoComisionistasManejador = baremoComisionistasManejador;
	}	
	
}
