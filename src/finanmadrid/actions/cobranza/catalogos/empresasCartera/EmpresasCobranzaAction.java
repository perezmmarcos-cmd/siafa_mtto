package finanmadrid.actions.cobranza.catalogos.empresasCartera;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.dominio.cobranza.catalogos.EmpresasCobranzaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.cobranza.catalogos.empresasCartera.EmpresasCobranzaForm;
import finanmadrid.persistencia.pojo.Cartera;

/**
 * 
 * @author cchora - Versión inicial
 * @author amarroqu - Versión inicial
 * 
 */
@SuppressWarnings("unchecked")
public class EmpresasCobranzaAction extends SiafaAction {
	private static Log log = LogFactory.getLog(EmpresasCobranzaAction.class);
	
	public static String FORWARD_CAT_EMPRESAS_CATALOGO = "catalogoCatEmpresas";
	public static String FORWARD_CAT_EMPRESAS_NUEVO = "nuevoCatEmpresas";
		
	private EmpresasCobranzaService empresasCobranzaManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		 EmpresasCobranzaForm empresasCobranzaForm = (EmpresasCobranzaForm) form;
		 empresasCobranzaForm.setForward(FORWARD_CAT_EMPRESAS_CATALOGO);
		try {
			getUsuario(empresasCobranzaForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",empresasCobranzaForm.getUser().getUsuario()));			
			cargarPaginaConsulta(empresasCobranzaForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,empresasCobranzaForm.getErrores());
		}
		return mapping.findForward(empresasCobranzaForm.getForward());
	}
	
	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaForm empresasCobranzaForm = (EmpresasCobranzaForm) form;
		empresasCobranzaForm.setForward(FORWARD_CAT_EMPRESAS_CATALOGO);
		try {
			getUsuario(empresasCobranzaForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"cobranza.catEmpresas.op.consular",empresasCobranzaForm.getUser().getUsuario()));
			empresasCobranzaForm.getAttPagEmpresas().updateCurrentPage(request);
			empresasCobranzaForm.getAttPagEmpresas().setElementList(empresasCobranzaManejador.consutlarEmpresas(empresasCobranzaForm.getEmpresasCartera(), empresasCobranzaForm.getCarteraCbo().getIdCartera(), empresasCobranzaForm.getAttPagEmpresas().getCurrentIndex(), empresasCobranzaForm.getAttPagEmpresas().getPageSize()));
			empresasCobranzaForm.getAttPagEmpresas().setMaxRows(empresasCobranzaManejador.consutlarTotalEmpresas(empresasCobranzaForm.getEmpresasCartera(), empresasCobranzaForm.getCarteraCbo().getIdCartera()));
			cargarPaginaConsulta(empresasCobranzaForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,empresasCobranzaForm.getErrores());
		}
		return mapping.findForward(empresasCobranzaForm.getForward());
	}
	
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaForm empresasCobranzaForm = (EmpresasCobranzaForm) form;
		empresasCobranzaForm.setForward(FORWARD_CAT_EMPRESAS_NUEVO);
		empresasCobranzaForm.setGuardarExito(false);
		try {
			getUsuario(empresasCobranzaForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"cobranza.catEmpresas.op.guardar",empresasCobranzaForm.getUser().getUsuario()));
			empresasCobranzaManejador.guardarEmpresa(empresasCobranzaForm.getEmpresasCartera());
			empresasCobranzaForm.setGuardarExito(true);
			cargarPaginaConsulta(empresasCobranzaForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,empresasCobranzaForm.getErrores());
		}	
		return mapping.findForward(empresasCobranzaForm.getForward());
	}
	
	public ActionForward eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaForm empresasCobranzaForm = (EmpresasCobranzaForm) form;
		empresasCobranzaForm.setForward(FORWARD_CAT_EMPRESAS_CATALOGO);
		try {
			getUsuario(empresasCobranzaForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"cobranza.catEmpresas.op.eliminar",empresasCobranzaForm.getUser().getUsuario(),empresasCobranzaForm.getEmpresasCartera().getIdEmpresaCartera().toString()));
			empresasCobranzaManejador.eliminarRelCarteras(empresasCobranzaForm.getEmpresasCartera().getIdEmpresaCartera());			
			cargarPaginaConsulta(empresasCobranzaForm);
			registrarMensajes(request, SiafaMessageFactory.createActionMessages("cobranza.catEmpresas.msg.eliminado"));
		} catch (Exception e) {
			SiafaHandlerException.handler(e,empresasCobranzaForm.getErrores());
		}	
		return mapping.findForward(empresasCobranzaForm.getForward());
	}
	
	private void cargarPaginaConsulta(EmpresasCobranzaForm empresasCobranzaForm) throws FinanMadridException{
		try {
			empresasCobranzaForm.getCarteraList().addAll((List<Cartera>)getCatalogosService().findCatalog(Cartera.class));
			empresasCobranzaForm.getAttPagEmpresas().setElementList(empresasCobranzaManejador.consutlarEmpresas(empresasCobranzaForm.getEmpresasCartera(), empresasCobranzaForm.getCarteraCbo().getIdCartera(), empresasCobranzaForm.getAttPagEmpresas().getCurrentIndex(), empresasCobranzaForm.getAttPagEmpresas().getPageSize()));
			empresasCobranzaForm.getAttPagEmpresas().setMaxRows(empresasCobranzaManejador.consutlarTotalEmpresas(empresasCobranzaForm.getEmpresasCartera(), empresasCobranzaForm.getCarteraCbo().getIdCartera()));
		} catch (Exception e) {
			throw new FinanMadridException("error.general","Error los datos en la pántalla");
		}
	}
	
	public ActionForward initEdicion(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaForm empresasCobranzaForm = (EmpresasCobranzaForm) form;
		try {
			getUsuario(empresasCobranzaForm, request.getSession());
			empresasCobranzaForm.setForward(EmpresasCobranzaEdicionAction.FORWARD_CAT_EMPRESAS_EDICION);	
		} catch (Exception e) {
			SiafaHandlerException.handler(e,empresasCobranzaForm.getErrores());
		}
		return mapping.findForward(empresasCobranzaForm.getForward());
	}
	
	public ActionForward initNuevo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaForm empresasCobranzaForm = (EmpresasCobranzaForm) form;
		try {
			getUsuario(empresasCobranzaForm, request.getSession());
			empresasCobranzaForm.setForward(FORWARD_CAT_EMPRESAS_NUEVO);	
		} catch (Exception e) {
			SiafaHandlerException.handler(e,empresasCobranzaForm.getErrores());
		}
		return mapping.findForward(empresasCobranzaForm.getForward());
	}

	public void setEmpresasCobranzaManejador(EmpresasCobranzaService empresasCobranzaManejador) {
		this.empresasCobranzaManejador = empresasCobranzaManejador;
	}
	
}
