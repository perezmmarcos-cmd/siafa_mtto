package finanmadrid.actions.cobranza.catalogos.carteras;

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
import finanmadrid.dominio.cobranza.CarteraService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.cobranza.catalogos.carteras.CarterasForm;
import finanmadrid.persistencia.filters.cobranza.catalogos.EstatusNuevasCarterasSqlFilter;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.FmatfTCatCartera;

/**
 * 
 * @author cchora - Versión inicial
 * @author amarroqu - Versión inicial
 * 
 */
@SuppressWarnings("unchecked")
public class CarteraAction extends SiafaAction {
	private static Log log = LogFactory.getLog(CarteraAction.class);
	
	public final static String FORWARD_CAT_CARTERAS = "catalogoCarteras";
	public final static String FORWARD_CAT_CARTERA_NUEVO = "nuevoCatCarteras";
		
	private CarteraService carteraManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		 CarterasForm carterasForm = (CarterasForm) form;
		 carterasForm.setForward(FORWARD_CAT_CARTERAS);
		try {
			getUsuario(carterasForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"Accion.init",carterasForm.getUser().getUsuario()));			
			cargarPaginaConsulta(request,carterasForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,carterasForm.getErrores());
		}
		return mapping.findForward(carterasForm.getForward());
	}
	
	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CarterasForm carterasForm = (CarterasForm) form;
		carterasForm.setForward(FORWARD_CAT_CARTERAS);
		try {
			getUsuario(carterasForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"cobranza.catCarteras.op.consular",carterasForm.getUser().getUsuario()));
			cargarPaginaConsulta(request,carterasForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,carterasForm.getErrores());
		}
		return mapping.findForward(carterasForm.getForward());
	}
	
	public ActionForward eliminar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CarterasForm carterasForm = (CarterasForm) form;
		carterasForm.setForward(FORWARD_CAT_CARTERAS);
		try {
			getUsuario(carterasForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"cobranza.catCarteras.op.eliminar",carterasForm.getUser().getUsuario(),carterasForm.getCartera().getIdCartera().toString()));
			carteraManejador.eliminarCartera(carterasForm.getCartera());
			registrarMensajes(request, SiafaMessageFactory.createActionMessages("cobranza.catCarteras.msg.eliminado"));
		} catch (Exception e) {
			SiafaHandlerException.handler(e,carterasForm.getErrores());
		}
		try {
			cargarPaginaConsulta(request,carterasForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,carterasForm.getErrores());
		}
		
		return mapping.findForward(carterasForm.getForward());
	}
	
	public ActionForward guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CarterasForm carterasForm = (CarterasForm) form;
		carterasForm.setForward(FORWARD_CAT_CARTERA_NUEVO);
		try {
			getUsuario(carterasForm, request.getSession());
			log.info( SiafaMessageFactory.getMessageResource(request,"cobranza.catCarteras.op.guardar"));
			carteraManejador.guardarCartera(carterasForm.getCartera());			
			cargarPaginaConsulta(request,carterasForm);
			registrarMensajes(request, SiafaMessageFactory.createActionMessages("cobranza.catCarteras.msg.guardado"));
		} catch (Exception e) {
			SiafaHandlerException.handler(e,carterasForm.getErrores());
		}	
		return mapping.findForward(carterasForm.getForward());
	}
	
	public ActionForward initNuevo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CarterasForm carterasForm = (CarterasForm) form;
		carterasForm.setPantalla("edicion");
		carterasForm.setEditable(true);
		carterasForm.setForward(FORWARD_CAT_CARTERA_NUEVO);
		try {
			getUsuario(carterasForm, request.getSession());
			cargarPaginaConsulta(request, carterasForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,carterasForm.getErrores());
		}
		return mapping.findForward(carterasForm.getForward());
	}
	
	public ActionForward initEdicion(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		CarterasForm carterasForm = (CarterasForm) form;
		carterasForm.setPantalla("edicion");
		carterasForm.setForward(FORWARD_CAT_CARTERA_NUEVO);
		try {
			getUsuario(carterasForm, request.getSession());
			carterasForm.setCartera((Cartera)carteraManejador.findById(carterasForm.getCartera().getIdCartera(),Cartera.class));
			carterasForm.setEditable(!carteraManejador.validarSiHayOperacionesEnCarteras(carterasForm.getCartera().getIdCartera()));
			cargarPaginaConsulta(request, carterasForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,carterasForm.getErrores());
		}
		return mapping.findForward(carterasForm.getForward());
	}
	 
	private void cargarPaginaConsulta(HttpServletRequest request,CarterasForm carterasForm) throws FinanMadridException{
		try {
			
			if ("edicion".equals(carterasForm.getPantalla())){
				carterasForm.getEstatusOperacionesList().addAll((List<CatStatusOperacion>) getFilterService().findBySqlFilter(new EstatusNuevasCarterasSqlFilter(carterasForm.getCartera().getIdCartera())));
				carterasForm.getEstadosList().addAll((List<CatEstados>)getCatalogosService().findCatalog(CatEstados.class));
			}else{
				carterasForm.getAttPagCarteras().setElementList(carteraManejador.consultarCatalogoCarteras(carterasForm.getTipoCartera().getIdTipoCartera(),carterasForm.getCartera().getDescripcion()));
				carterasForm.getAttPagCarteras().setMaxRows(carterasForm.getAttPagCarteras().getElementList().size());
			}
			carterasForm.getTipoCarteraList().addAll((List<FmatfTCatCartera>)getCatalogosService().findCatalog(FmatfTCatCartera.class));
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(SiafaMessageFactory.getMessageResource(request,"Accion.err.cargarPantalla"));
		}
				
	}

	public void setCarteraManejador(CarteraService carteraManejador) {
		this.carteraManejador = carteraManejador;
	}
	
}
