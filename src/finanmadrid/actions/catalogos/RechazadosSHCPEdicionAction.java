/**
 * 
 */
package finanmadrid.actions.catalogos;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.dominio.catalogos.RechazadosSHCPService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.RechazadosSHCPForm;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;

/**
 *  @author AMARROQUIN
 *  @version 20/07/2015 - version inicial
 *
 * 
 */
public class RechazadosSHCPEdicionAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(RechazadosSHCPEdicionAction.class);
	
	private RechazadosSHCPService rechazadosSHCPManejador;
	
	
	
	/**
	 * Guarda la persona capturada como rechazada 
	 * 
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		RechazadosSHCPForm forma = (RechazadosSHCPForm) form;
		log.info(forma.getUser().getUsuario()+": Editando persona rechazada por SHCP...");		
		rechazadosSHCPManejador.guardarRechazado(forma.getIdRechazado(),forma.getRfc(), forma.getNombre(), forma.getUser().getIdUsuario());
		forma.setGuardarExito(true);			
	}
	
	
	/**
	 * 
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RechazadosSHCPForm forma = (RechazadosSHCPForm) form;
		log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",forma.getUser().getUsuario()));
		
		if (forma.getIdRechazado() != null) {
			RechazadosHacienda rechazado = (RechazadosHacienda) getSiafaManejador().findById(forma.getIdRechazado(), RechazadosHacienda.class);
			forma.setRfc(rechazado.getRfc());
			forma.setNombre(rechazado.getNombre());
		}
		
	}

	public void setRechazadosSHCPManejador(RechazadosSHCPService rechazadosSHCPManejador) {
		this.rechazadosSHCPManejador = rechazadosSHCPManejador;
	}



}
