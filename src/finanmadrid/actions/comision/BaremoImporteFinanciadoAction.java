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
import finanmadrid.persistencia.pojo.FmatftBaremoImporteFinan;

public class BaremoImporteFinanciadoAction extends MenuSiafaAction{
	private static Log log = LogFactory.getLog(BaremoImporteFinanciadoAction.class);
	BaremoComisionistasService baremoComisionistasManejador;

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,
			HttpServletRequest request) throws FinanMadridException,
			ValidationException {
		request.setAttribute("listaBaremoImporteFinanciado", baremoComisionistasManejador.consultarBaremoImporteFinanciado());
	}

	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
	}
	
	
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, ValidationException {
		super.guardar(mapping, form, request, response);
		BaremoForm forma = (BaremoForm) form;
		log.info(forma.getUser().getUsuario()+": Guardando baremo importe financiado...");
		
		validarAutenticacion(forma.getUsuario(), forma.getPassword());
		
		Long nuevoPeriodo = siafaManejador.getMaxID(FmatftBaremoImporteFinan.class, "periodo");
		Long nuevoIdImporteFinan = siafaManejador.getMaxID(FmatftBaremoImporteFinan.class, "idImporteFinan");

		
		baremoComisionistasManejador.guardarBaremoImporteFinanciado(
				nuevoPeriodo,
				nuevoIdImporteFinan,
				
				 forma.getDesde1(),forma.getDesde2(),forma.getDesde3(),forma.getDesde4(),forma.getDesde5()
				,forma.getDesde6(),forma.getDesde7(),forma.getDesde8(),forma.getDesde9(),
				
				forma.getHasta1(),forma.getHasta2(),forma.getHasta3(),forma.getHasta4(),forma.getHasta5(),
				forma.getHasta6(),forma.getHasta7(),forma.getHasta8(),forma.getHasta9(),
				
				forma.getPorcentaje1(),forma.getPorcentaje2(),forma.getPorcentaje3(),forma.getPorcentaje4(),forma.getPorcentaje5()
				,forma.getPorcentaje6(),forma.getPorcentaje7(),forma.getPorcentaje8(),forma.getPorcentaje9(),
				
				forma.getSueldoFijoA1(),forma.getSueldoFijoA2(),forma.getSueldoFijoA3(),forma.getSueldoFijoA4(),forma.getSueldoFijoA5(),
				forma.getSueldoFijoA6(),forma.getSueldoFijoA7(),forma.getSueldoFijoA8(),forma.getSueldoFijoA9(),
				
				forma.getSueldoFijoB1(),forma.getSueldoFijoB2(),forma.getSueldoFijoB3(),forma.getSueldoFijoB4(),forma.getSueldoFijoB5(),
				forma.getSueldoFijoB6(),forma.getSueldoFijoB7(),forma.getSueldoFijoB8(),forma.getSueldoFijoB9(),
			
				forma.getComplemento1(),forma.getComplemento2(),forma.getComplemento3(),forma.getComplemento4(),forma.getComplemento5(),
				forma.getComplemento6(),forma.getComplemento7(),forma.getComplemento8(),forma.getComplemento9(),
				
				forma.getGasolina1(),forma.getGasolina2(),forma.getGasolina3(),forma.getGasolina4(),forma.getGasolina5(),
				forma.getGasolina6(),forma.getGasolina7(),forma.getGasolina8(),forma.getGasolina9()
		);
		
		forma.setMensajeExitoPantalla("Se guardo el nuevo periodo para Baremo Importe Financiado");
		
		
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
