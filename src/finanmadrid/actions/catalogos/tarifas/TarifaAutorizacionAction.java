package finanmadrid.actions.catalogos.tarifas;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

import finanmadrid.constantes.AperturaConstantes.EstatusTarifa;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.tarifas.TarifaAutorizacionForm;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20170913 - version inicial
 * 
 */
public class TarifaAutorizacionAction extends TarifaAction {
	private static Log log = LogFactory.getLog(TarifaAutorizacionAction.class);
	
	
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		TarifaAutorizacionForm forma = (TarifaAutorizacionForm) form;		
		log.info(forma.getUser().getUsuario()+": Guardando esatus tarifa...");
		
		if ("autorizar".equals(forma.getSubOp())) {
			
			tarifasManejador.guardarEstatus(forma.getIdEntidad(), EstatusTarifa.AUTORIZADA, forma.getUsuario(), forma.getContrasenia());
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("catalog.tarifas.autorizada"));
		} else if ("suspender".equals(forma.getSubOp())) {
			
			tarifasManejador.guardarEstatus(forma.getIdEntidad(), EstatusTarifa.SUSPENDIDA, forma.getUsuario(), forma.getContrasenia());
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("catalog.tarifas.suspendida"));
		}
		
		forma.setUsuario("");
		forma.setContrasenia("");
	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		log.debug("Cargando datos iniciales pantalla tarifa autorización...");
		TarifaAutorizacionForm forma = (TarifaAutorizacionForm) form;
		
//		forma.setEstatusList(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatEstatusTarifa.class, "idEstatus", "descripcion", Order.asc("descripcion")));
		
		if (forma.getIdEntidad() != null) {
			super.cargarDatosTarifa(forma.getIdEntidad(), forma);
			forma.setIdEstatusBoton(validarEstatus(forma.getIdEstatusTarifa()));
		}
	}
	
	
	private Long validarEstatus(Long idEstatusTarifa) {
			
		if (EstatusTarifa.SUSPENDIDA.getId().equals(idEstatusTarifa) || EstatusTarifa.PENDIENTE.getId().equals(idEstatusTarifa)) {
			return 1l;
		} else if (EstatusTarifa.AUTORIZADA.getId().equals(idEstatusTarifa)) {
			return 2l;
		} else {
			return 3l;
		}
		
	}

}
