package finanmadrid.actions.cobranza.catalogos.empresasCartera;

import hildebrando.framework.util.StringUtils;

import java.util.ArrayList;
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
import finanmadrid.forms.cobranza.catalogos.empresasCartera.EmpresasCobranzaAgregarSubzonaForm;
import finanmadrid.persistencia.pojo.Cartera;

/**
 * 
 * 
 * @author amarroqu - Versión inicial
 * 
 */
public class EmpresasCobranzaAgregarSubzonaAction extends SiafaAction {
	private static Log log = LogFactory.getLog(EmpresasCobranzaAgregarSubzonaAction.class);
	
	public static String FORWARD_CAT_EMPRESAS_AGREGAR = "agregarCatEmpresas";
	public static String FORWARD_CAT_EMPRESAS_AGREGAR_ZONA = "agregarCatEmpresasZona";
	public static String FORWARD_CAT_EMPRESAS_AGREGAR_SUBZONA = "agregarSubzonaCatEmpresas";
	
	
	private EmpresasCobranzaService empresasCobranzaManejador;
	/*private CarteraService carteraManejador;
	private CatalogosService catalogoManejador;*/
	
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaAgregarSubzonaForm empresasCobranzaAgregarForm = (EmpresasCobranzaAgregarSubzonaForm) form;
		empresasCobranzaAgregarForm.setForward(FORWARD_CAT_EMPRESAS_AGREGAR_SUBZONA);
		empresasCobranzaAgregarForm.setPantallaEdicion(true);
		try {
			getUsuario(empresasCobranzaAgregarForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",empresasCobranzaAgregarForm.getUser().getUsuario()));
			cargarPaginaConsulta(empresasCobranzaAgregarForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,empresasCobranzaAgregarForm.getErrores());
		}
		return mapping.findForward(empresasCobranzaAgregarForm.getForward());
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		 EmpresasCobranzaAgregarSubzonaForm empresasCobranzaAgregarForm = (EmpresasCobranzaAgregarSubzonaForm) form;
		 empresasCobranzaAgregarForm.setForward(FORWARD_CAT_EMPRESAS_AGREGAR_SUBZONA);
		try {
			getUsuario(empresasCobranzaAgregarForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",empresasCobranzaAgregarForm.getUser().getUsuario()));
//			if (empresasCobranzaAgregarForm.getSubzonasAsgList() != null && empresasCobranzaAgregarForm.getSubzonasAsgList().length > 0){
				List<Long> clavesSelecionadasList = StringUtils.convertir(empresasCobranzaAgregarForm.getSubzonasAsgList());
				List<Long> clavesActualesList = empresasCobranzaManejador.consultarClavesDeSubzonas(empresasCobranzaAgregarForm.getIdEmpresaCartera(),empresasCobranzaAgregarForm.getIdCartera(),empresasCobranzaAgregarForm.getCveZona());
				empresasCobranzaManejador.guardarSubzonas(empresasCobranzaAgregarForm.getIdEmpresaCartera(),empresasCobranzaAgregarForm.getIdCartera(),empresasCobranzaAgregarForm.getCveZona(),obtenerZonasAGuardar(clavesSelecionadasList, clavesActualesList),obtenerZonasAEliminar(clavesSelecionadasList, clavesActualesList));
//			}
			registrarMensajes(request, SiafaMessageFactory.createActionMessages("cobranza.catEmpresas.msg.guardar.subzona"));
			cargarPaginaConsulta(empresasCobranzaAgregarForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,empresasCobranzaAgregarForm.getErrores());
		}
		return mapping.findForward(empresasCobranzaAgregarForm.getForward());
	}
	
	
	private List<Long> obtenerZonasAEliminar(List<Long> clavesSelecionadasList, final List<Long> clavesActualesList){
		List<Long> clavesList = new ArrayList<Long>();
		clavesList.addAll(clavesActualesList);
		clavesList.removeAll(clavesSelecionadasList);
		return clavesList;
	}
	
	private List<Long> obtenerZonasAGuardar(List<Long> clavesSelecionadasList, final List<Long> clavesActualesList){
		List<Long> clavesList = new ArrayList<Long>();
		clavesList.addAll(clavesSelecionadasList);
		clavesList.removeAll(clavesActualesList);
		return clavesList;
	}
	
	
	/**
	 * 
	 * @param empresasCobranzaAgregarForm
	 * @throws FinanMadridException
	 */
	private void cargarPaginaConsulta(EmpresasCobranzaAgregarSubzonaForm empresasCobranzaAgregarForm) throws FinanMadridException{
		try {
			empresasCobranzaAgregarForm.setCartera((Cartera)empresasCobranzaManejador.findById(empresasCobranzaAgregarForm.getIdCartera(), Cartera.class));
			empresasCobranzaAgregarForm.setZonasList(empresasCobranzaManejador.consultarEstadosPorZonas(empresasCobranzaAgregarForm.getIdEmpresaCartera(), empresasCobranzaAgregarForm.getIdCartera()));
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error los datos en la pántalla");
		}
	}

	public void setEmpresasCobranzaManejador(EmpresasCobranzaService empresasCobranzaManejador) {
		this.empresasCobranzaManejador = empresasCobranzaManejador;
	}	
}
