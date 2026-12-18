package finanmadrid.actions.cobranza.catalogos.empresasCartera;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.dominio.cobranza.CarteraService;
import finanmadrid.dominio.cobranza.catalogos.EmpresasCobranzaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.cobranza.catalogos.empresasCartera.EmpresasCobranzaAgregarForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.SqlCartera;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * 
 * @author amarroqu - Versión inicial
 * 
 */
@SuppressWarnings("unchecked")
public class EmpresasCobranzaAgregarAction extends SiafaAction {
	private static Log log = LogFactory.getLog(EmpresasCobranzaAgregarAction.class);
	
	public static String FORWARD_CAT_EMPRESAS_AGREGAR = "agregarCatEmpresas";
	public static String FORWARD_CAT_EMPRESAS_AGREGAR_ZONA = "agregarCatEmpresasZona";
	public static String FORWARD_CAT_EMPRESAS_AGREGAR_SUBZONA = "agregarCatEmpresasSubzona";
	
	
	private EmpresasCobranzaService empresasCobranzaManejador;
	private CarteraService carteraManejador;
	private CatalogosService catalogoManejador;
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward initAgregar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaAgregarForm empresasCobranzaAgregarForm = (EmpresasCobranzaAgregarForm) form;
		empresasCobranzaAgregarForm.setForward(FORWARD_CAT_EMPRESAS_AGREGAR);
		empresasCobranzaAgregarForm.setPantallaEdicion(false);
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
	public ActionForward initAgregarZona(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaAgregarForm empresasCobranzaAgregarForm = (EmpresasCobranzaAgregarForm) form;
		empresasCobranzaAgregarForm.setForward(FORWARD_CAT_EMPRESAS_AGREGAR);
		empresasCobranzaAgregarForm.setPantallaEdicion(true);
		try {
			getUsuario(empresasCobranzaAgregarForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",empresasCobranzaAgregarForm.getUser().getUsuario()));
			Cartera car = (Cartera) empresasCobranzaManejador.findById(empresasCobranzaAgregarForm.getIdCartera(), Cartera.class);
			empresasCobranzaAgregarForm.setIdCartera(car.getIdCartera());
			empresasCobranzaAgregarForm.setCartera(car);
			empresasCobranzaAgregarForm.setTipoCartera(car.getCatCartera().getDescripcion());
			empresasCobranzaAgregarForm.getCarteraList().add(car);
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
	public ActionForward initAgregarSubzona(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		EmpresasCobranzaAgregarForm empresasCobranzaAgregarForm = (EmpresasCobranzaAgregarForm) form;
		empresasCobranzaAgregarForm.setForward(FORWARD_CAT_EMPRESAS_AGREGAR_SUBZONA);
		empresasCobranzaAgregarForm.setPantallaEdicion(true);
		try {
			getUsuario(empresasCobranzaAgregarForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",empresasCobranzaAgregarForm.getUser().getUsuario()));
			empresasCobranzaManejador.findById(empresasCobranzaAgregarForm.getIdCartera(), Cartera.class);
			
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
		 EmpresasCobranzaAgregarForm empresasCobranzaAgregarForm = (EmpresasCobranzaAgregarForm) form;
		 empresasCobranzaAgregarForm.setForward(FORWARD_CAT_EMPRESAS_AGREGAR);
		 empresasCobranzaAgregarForm.setGuardarExito(false);
		try {
			getUsuario(empresasCobranzaAgregarForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",empresasCobranzaAgregarForm.getUser().getUsuario()));
			
			if (empresasCobranzaAgregarForm.getZonasAsgList() != null && empresasCobranzaAgregarForm.getZonasAsgList().length > 0){
				List<Long> clavesSelecionadasList = convertir(empresasCobranzaAgregarForm.getZonasAsgList());
				List<Long> clavesActualesList = empresasCobranzaManejador.consultarClavesDeZonas(empresasCobranzaAgregarForm.getIdEmpresaCartera(),empresasCobranzaAgregarForm.getIdCartera());
				empresasCobranzaManejador.guardarCartera(empresasCobranzaAgregarForm.getIdEmpresaCartera(),empresasCobranzaAgregarForm.getIdCartera(),obtenerZonasAGuardar(clavesSelecionadasList, clavesActualesList),obtenerZonasAEliminar(clavesSelecionadasList, clavesActualesList));
			} else {
				empresasCobranzaManejador.guardarCartera(empresasCobranzaAgregarForm.getIdEmpresaCartera(),empresasCobranzaAgregarForm.getIdCartera());
			}
			
			empresasCobranzaAgregarForm.setGuardarExito(true);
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
	 * Metodo privado que convierte un arreglo de String´s a una Lista de Long´s. Auxiliar en el manejo de claves provenientes de el tag select
	 * 
	 * @param clavesArray
	 * @return
	 */
	private List<Long> convertir(final String[] clavesArray){
		List<Long> clavesList = new ArrayList<Long>();
		for (String claveString : clavesArray) {
			clavesList.add(new Long(claveString));
		}
		return clavesList;
	}
	
	/**
	 * 
	 * @param empresasCobranzaAgregarForm
	 * @throws FinanMadridException
	 */
	private void cargarPaginaConsulta(EmpresasCobranzaAgregarForm empresasCobranzaAgregarForm) throws FinanMadridException{
		try {
			List<SqlCartera> carterasAsignadasList =  carteraManejador.consutlarCarterasByEmpresa(empresasCobranzaAgregarForm.getIdEmpresaCartera());
			Short[] carterasIdsArray = new Short[carterasAsignadasList.size()];
			int cont = 0;
			for (SqlCartera cartera : carterasAsignadasList) {
				carterasIdsArray[cont] = cartera.getId().getCartera().getIdCartera();
				cont++;
			}
			empresasCobranzaAgregarForm.setCarteraList((List<Cartera>)catalogoManejador.findCatalog(Cartera.class, Order.asc("descripcion"),false,"idCartera",carterasIdsArray));
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error los datos en la pántalla");
		}
	}

	public void setEmpresasCobranzaManejador(EmpresasCobranzaService empresasCobranzaManejador) {
		this.empresasCobranzaManejador = empresasCobranzaManejador;
	}

	public void setCarteraManejador(CarteraService carteraManejador) {
		this.carteraManejador = carteraManejador;
	}

	public void setCatalogoManejador(CatalogosService catalogoManejador) {
		this.catalogoManejador = catalogoManejador;
	}

	
}
