package finanmadrid.actions.cobranza.catalogos.empresasCartera;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.dominio.cobranza.CarteraService;
import finanmadrid.dominio.cobranza.catalogos.EmpresasCobranzaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.cobranza.catalogos.empresasCartera.EmpresasCobranzaEdicionForm;
import finanmadrid.persistencia.pojo.EmpresasCartera;

/**
 * 
 * @author cchora - Versión inicial
 * @author amarroqu - Versión inicial
 * 
 */
public class EmpresasCobranzaEdicionAction extends SiafaAction {
	private static Log log = LogFactory.getLog(EmpresasCobranzaEdicionAction.class);
	
	public static String FORWARD_CAT_EMPRESAS_EDICION = "edicionCatEmpresas";
	public static String FORWARD_CAT_EMPRESAS_AGREGAR = "agregarCatEmpresas";
	public static String FORWARD_CAT_EMPRESAS_ZONA = "zonaCatEmpresas";
	
	
	private EmpresasCobranzaService empresasCobranzaManejador;
	private CarteraService carteraManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaEdicionForm catEmpresasCobranzaEdicionForm = (EmpresasCobranzaEdicionForm) form;
		catEmpresasCobranzaEdicionForm.setForward(FORWARD_CAT_EMPRESAS_EDICION);
		try {
			getUsuario(catEmpresasCobranzaEdicionForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",catEmpresasCobranzaEdicionForm.getUser().getUsuario()));			
			cargarPaginaEdicion(catEmpresasCobranzaEdicionForm);
		} catch (Exception e) {			
			SiafaHandlerException.handler(e,catEmpresasCobranzaEdicionForm.getErrores());
		}
		return mapping.findForward(catEmpresasCobranzaEdicionForm.getForward());
	}
	
	public ActionForward initEdicion(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaEdicionForm catEmpresasCobranzaEdicionForm = (EmpresasCobranzaEdicionForm) form;
		catEmpresasCobranzaEdicionForm.setForward(FORWARD_CAT_EMPRESAS_EDICION);
		try {
			getUsuario(catEmpresasCobranzaEdicionForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",catEmpresasCobranzaEdicionForm.getUser().getUsuario()));
			cargarPaginaEdicion(catEmpresasCobranzaEdicionForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,catEmpresasCobranzaEdicionForm.getErrores());
		}
		return mapping.findForward(catEmpresasCobranzaEdicionForm.getForward());
	}
	
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaEdicionForm catEmpresasCobranzaEdicionForm = (EmpresasCobranzaEdicionForm) form;
		catEmpresasCobranzaEdicionForm.setForward(FORWARD_CAT_EMPRESAS_EDICION);
		try {
			getUsuario(catEmpresasCobranzaEdicionForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"cobranza.catEmpresas.op.guardar",catEmpresasCobranzaEdicionForm.getUser().getUsuario()));
			empresasCobranzaManejador.guardarEmpresa(catEmpresasCobranzaEdicionForm.getEmpresasCartera());
			registrarMensajes(request, SiafaMessageFactory.createActionMessages("cobranza.catEmpresas.msg.guardado"));
			cargarPaginaEdicion(catEmpresasCobranzaEdicionForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,catEmpresasCobranzaEdicionForm.getErrores());
		}
		return mapping.findForward(catEmpresasCobranzaEdicionForm.getForward());
	}
	
	public ActionForward eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaEdicionForm catEmpresasCobranzaEdicionForm = (EmpresasCobranzaEdicionForm) form;
		catEmpresasCobranzaEdicionForm.setForward(FORWARD_CAT_EMPRESAS_EDICION);
		try {
			getUsuario(catEmpresasCobranzaEdicionForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"cobranza.catEmpresas.op.eliminado.cartera",catEmpresasCobranzaEdicionForm.getUser().getUsuario(),catEmpresasCobranzaEdicionForm.getIdCartera().toString(),catEmpresasCobranzaEdicionForm.getIdEmpresaCartera().toString()));
			empresasCobranzaManejador.eliminarRelCartera(catEmpresasCobranzaEdicionForm.getIdEmpresaCartera(),catEmpresasCobranzaEdicionForm.getIdCartera());			
			registrarMensajes(request, SiafaMessageFactory.createActionMessages("cobranza.catEmpresas.msg.eliminado.cartera"));
			cargarPaginaEdicion(catEmpresasCobranzaEdicionForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,catEmpresasCobranzaEdicionForm.getErrores());
		}	
		return mapping.findForward(catEmpresasCobranzaEdicionForm.getForward());
	}
	
	private void cargarPaginaEdicion(EmpresasCobranzaEdicionForm catEmpresasCobranzaEdicionForm) throws FinanMadridException{
		try {
			catEmpresasCobranzaEdicionForm.setEmpresasCartera((EmpresasCartera)carteraManejador.findById(catEmpresasCobranzaEdicionForm.getIdEmpresaCartera(), EmpresasCartera.class));
			catEmpresasCobranzaEdicionForm.getAttPagEmpresas().setElementList(carteraManejador.consutlarCarterasByEmpresa(catEmpresasCobranzaEdicionForm.getIdEmpresaCartera()));
		} catch (Exception e) {
			throw new FinanMadridException("error.general","Error los datos en la pántalla");
		}
				
	}
	
	public void setEmpresasCobranzaManejador(EmpresasCobranzaService empresasCobranzaManejador) {
		this.empresasCobranzaManejador = empresasCobranzaManejador;
	}

	public void setCarteraManejador(CarteraService carteraManejador) {
		this.carteraManejador = carteraManejador;
	}

	
}
