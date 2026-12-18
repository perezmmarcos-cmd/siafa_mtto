package finanmadrid.actions.catalogos.soporte;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.sc.Ambiente;
import org.fmm.sc.ProveedorServicio;
import org.fmm.sc.TipoServicio;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.soporte.ServiciosRemotosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.soporte.ServiciosRemotosForm;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20150522 - version inicial
 * 
 */
public class ServiciosRemotosAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ServiciosRemotosAction.class);
	
	protected ServiciosRemotosService serviciosRemotosManejador;
	
	
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		ServiciosRemotosForm forma = (ServiciosRemotosForm) form;
		
		forma.setServiciosList(serviciosRemotosManejador.consultarServicios(forma.getIdTipoServicio(), forma.getIdAmbiente(), forma.getIdProveedor(), forma.getUri(), forma.getDescripcion()));
		
		
	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ServiciosRemotosForm forma = (ServiciosRemotosForm) form;
		
		forma.setAmbienteList(catalogosService.getCatalogoComoClaveDescripcion(Ambiente.class, "idAmbiente", "descripcion", Order.asc("descripcion")));
		forma.setProvedoresList(catalogosService.getCatalogoComoClaveDescripcion(ProveedorServicio.class, "idProveedor", "descripcion", Order.asc("descripcion")));
		forma.setTipoServicioList(catalogosService.getCatalogoComoClaveDescripcion(TipoServicio.class, "idTipoServicio", "descripcion", Order.asc("descripcion")));
		
	}


	public void setServiciosRemotosManejador(ServiciosRemotosService serviciosRemotosManejador) {
		this.serviciosRemotosManejador = serviciosRemotosManejador;
	}

}
