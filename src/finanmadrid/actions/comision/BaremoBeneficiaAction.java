package finanmadrid.actions.comision;

import hildebrando.framework.security.CadenaB64;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.comisionistas.BaremoComisionistasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.comision.BaremoForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class BaremoBeneficiaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(BaremoBeneficiaAction.class);
	BaremoComisionistasService baremoComisionistasManejador;

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,
			HttpServletRequest request) throws FinanMadridException,
			ValidationException {
		@SuppressWarnings("unused")
		BaremoForm forma = (BaremoForm) form;
		
		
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
		cadena.cifra(PASSWORD_CONTABILIDAD); 
		
		if(!GERENTE_CONTABILIDAD.equals(usuario) || !cadena.equals(password)){
			throw new ValidationException("error.validacion","Las credenciales on invalidas.");
		}
	}
	
	public void setBaremoComisionistasManejador(
			BaremoComisionistasService baremoComisionistasManejador) {
		this.baremoComisionistasManejador = baremoComisionistasManejador;
	}	
	
	
}
