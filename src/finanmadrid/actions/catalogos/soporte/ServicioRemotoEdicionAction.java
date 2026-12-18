package finanmadrid.actions.catalogos.soporte;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.sc.Ambiente;
import org.fmm.sc.ProveedorServicio;
import org.fmm.sc.Servicio;
import org.fmm.sc.TipoServicio;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.soporte.ServiciosRemotosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.soporte.ServicioRemotoEdicionForm;
import hildebrando.framework.security.CadenaB64;

/**
 * 
 * 
 *  @author AMARROQUIN
 *  @version 20150522 - version inicial
 * 
 */
public class ServicioRemotoEdicionAction extends MenuSiafaAction {
	
	protected ServiciosRemotosService serviciosRemotosManejador;
	
	
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		ServicioRemotoEdicionForm forma = (ServicioRemotoEdicionForm) form;
		serviciosRemotosManejador.guardarServicio(
				forma.getIdServicio()
				, forma.getIdTipoServicio()
				, forma.getIdAmbiente()
				, forma.getIdProveedor()
				, forma.getUri()
				, forma.getPort()
				, forma.getDescripcion()
				, forma.getUsuario()
				, forma.getPassword()
				, forma.getKeyStorePath()
				, forma.getTimeoutConexion()
				, forma.getAlias());
		
	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ServicioRemotoEdicionForm forma = (ServicioRemotoEdicionForm) form;
		
		if (forma.getIdServicio() != null && forma.getIdTipoServicio() != null && forma.getIdProveedor() != null && forma.getIdAmbiente() != null) {
			Servicio servicio = (Servicio) siafaManejador.findUniqueByProperties(Servicio.class, "idServicio = ? and tipoServicio.idTipoServicio = ? and proveedorServicio.idProveedor = ? and ambiente.idAmbiente = ? ", forma.getIdServicio(), forma.getIdTipoServicio(), forma.getIdProveedor(), forma.getIdAmbiente());
			
			forma.setUri(servicio.getUri());
			
			forma.setDescripcion(servicio.getDescripcion());
			CadenaB64 cadena = new CadenaB64();
			forma.setUsuario(servicio.getUsername());
			if(servicio.getPassword()!=null) {
				forma.setPassword(cadena.descifra(servicio.getPassword()));	
			}else {
				forma.setPassword(servicio.getPassword());
			}
			
			forma.setKeyStorePath(servicio.getKeyStorePath());
			forma.setTimeoutConexion(servicio.getTimeoutConexion());
			forma.setPort(servicio.getPort());
			forma.setAlias(servicio.getAlias());
		}
		
		forma.setAmbienteList(catalogosService.getCatalogoComoClaveDescripcion(Ambiente.class, "idAmbiente", "descripcion", Order.asc("descripcion")));
		forma.setProvedoresList(catalogosService.getCatalogoComoClaveDescripcion(ProveedorServicio.class, "idProveedor", "descripcion", Order.asc("descripcion")));
		forma.setTipoServicioList(catalogosService.getCatalogoComoClaveDescripcion(TipoServicio.class, "idTipoServicio", "descripcion", Order.asc("descripcion")));
	}


	public void setServiciosRemotosManejador(ServiciosRemotosService serviciosRemotosManejador) {
		this.serviciosRemotosManejador = serviciosRemotosManejador;
	}

}
