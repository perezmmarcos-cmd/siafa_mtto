package finanmadrid.actions.procesos.contables;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.TraspasosContablesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.procesos.traspasos.TraspasosManualesForm;
import finanmadrid.persistencia.pojo.CatStatusOperacion;

/**
 * Ejecuta trasasos manuales de contabilidad los cuales incluyen cambio de
 * estatus
 * 
 * @author amarroqu
 * 
 */
@SuppressWarnings("unchecked")
public class TraspasosManualesAction extends SiafaAction {

	public TraspasosContablesService traspasosContablesManejador;
	public ContabilidadService contabilidadManejador;

	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Iniciando Traspasos");
		TraspasosManualesForm traspasosManualesForm = (TraspasosManualesForm) form;
		try {
			cargarCatalogos(traspasosManualesForm);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, traspasosManualesForm.getErrores());
		}
		return mapping.findForward("traspasosManuales");
	}


	public ActionForward guardarTraspaso(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		TraspasosManualesForm TraspasosManualesForm = (TraspasosManualesForm) form;
		try {
			TraspasosManualesForm.setUser(obtenerUsuario(request.getSession()));
			log.info(TraspasosManualesForm.getUser().getUsuario() + ": Guardando Traspaso...");
			TraspasosManualesForm.setMensajes(SiafaMessageFactory.createActionMessages("procesos.cambioEstatus.msg.guardado"));
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, TraspasosManualesForm.getErrores());
		}
		try {
			init(mapping, TraspasosManualesForm, request, response);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, TraspasosManualesForm.getErrores());
		}

		return mapping.findForward("traspasosManuales");
	}

	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		TraspasosManualesForm traspasosManualesForm = (TraspasosManualesForm) form;
		log.info(traspasosManualesForm.getUsr() + ": Consultando operaciones para hacer traspaso manual");
		try {
			traspasosManualesForm.setCuentasContabilidadList(contabilidadManejador.consultarOperacionesInconsistentes(traspasosManualesForm.getStatusOperacion().getCveStatus()));
		} catch (Exception e) {
			SiafaHandlerException.handler(e, traspasosManualesForm.getErrores());
		}
		try {
			cargarCatalogos(traspasosManualesForm);
		} catch (Exception e) {
			SiafaHandlerException.handler(e, traspasosManualesForm.getErrores());
		}
		return mapping.findForward("traspasosManuales");
	}
	
	private void cargarCatalogos(TraspasosManualesForm form) throws FinanMadridException {
		form.setStatusOperacionList((List<CatStatusOperacion>) getCatalogosService().findCatalog(CatStatusOperacion.class, Order.asc("descripcion"), true, "cveStatus", EstatusOperacion.VIGENTE.getClave(), EstatusOperacion.VENCIDO.getClave(), EstatusOperacion.LIQUIDADO.getClave(), EstatusOperacion.PAGO_PARCIAL_SINIESTRO.getClave(), EstatusOperacion.LIQUIDADO_POR_SINIESTRO.getClave(), EstatusOperacion.JURIDICO.getClave(),
			EstatusOperacion.SINIESTRO.getClave(), EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO.getClave(), EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave(), EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave(), EstatusOperacion.ANULADO.getClave(), EstatusOperacion.VEHICULO_RETIRADO.getClave(),
			EstatusOperacion.FALLIDO.getClave()));
	}

	public void setTraspasosContablesManejador(TraspasosContablesService traspasosContablesManejador) {
		this.traspasosContablesManejador = traspasosContablesManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

}