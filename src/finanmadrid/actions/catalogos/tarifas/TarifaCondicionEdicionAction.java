/**
 * 
 */
package finanmadrid.actions.catalogos.tarifas;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService;
import finanmadrid.dominio.catalogos.tarifas.TarifasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaCondicionEdicionForm;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170921 - version inicial
 * 
 */
public class TarifaCondicionEdicionAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(TarifaCondicionEdicionAction.class);
	
	private TarifasService tarifasManejador;
	private ConsultasTarifasService consultasTarifasManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#guardar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		TarifaCondicionEdicionForm forma = (TarifaCondicionEdicionForm) form;		
		log.info(forma.getUser().getUsuario()+": Guardando condicion Tarifa...");
		
		tarifasManejador.guardarCondicion(
					  forma.getIdCondicion()
					, forma.getIdEntidad() 
					, forma.getPlazoInicial()
					, forma.getPlazoFinal()
					, forma.getCboTasa()
					, forma.getComisionApertura() 
					, forma.getComisionPrescriptor()
					, forma.getComisionUDI()
					, forma.getEnganche()
					, forma.getSobreTasa()
					, forma.getTasaBase()
				);
		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","La condición "));
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		TarifaCondicionEdicionForm forma = (TarifaCondicionEdicionForm) form;
		
		if (forma.getIdCondicion() != null && "init".equals(forma.getOp())) {
			cargarDatosTarifa(forma.getIdCondicion(), forma);
		} 
	}
	
	private void cargarDatosTarifa(Long idCondicion, TarifaCondicionEdicionForm forma) throws FinanMadridException {
		try {
			CondicionesTarifa condicionesTarifa = (CondicionesTarifa) siafaManejador.findById(idCondicion,CondicionesTarifa.class);
		
			if (condicionesTarifa != null) {
				forma.setIdCondicion(idCondicion);
				forma.setPlazoInicial(condicionesTarifa.getPlazoInicial());
				forma.setPlazoFinal(condicionesTarifa.getPlazoFinal());
				forma.setTasaBase(condicionesTarifa.getTasaBase());
				forma.setSobreTasa(condicionesTarifa.getSobreTasa());
				forma.setEnganche(condicionesTarifa.getEnganche());
				forma.setComisionPrescriptor(condicionesTarifa.getComisionPrescriptor());
				forma.setComisionApertura(condicionesTarifa.getComisionApertura());
				forma.setComisionUDI(condicionesTarifa.getComisionUDI());
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al cargar datos de tarifa");
		}
	}

	public void setTarifasManejador(TarifasService tarifasManejador) {
		this.tarifasManejador = tarifasManejador;
	}

	public void setConsultasTarifasManejador(ConsultasTarifasService consultasTarifasManejador) {
		this.consultasTarifasManejador = consultasTarifasManejador;
	}

	
}
