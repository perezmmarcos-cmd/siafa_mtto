package finanmadrid.actions.regulatorios;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.regulatorios.calificacion.BatchCalificacionCarteraService;
import finanmadrid.dominio.regulatorios.calificacion.ConsultasCalificacionCarteraService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.regulatorios.cargaCalificacionCartera.CargaCalificacionCarteraForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;

/**
 * @author MCHAVEZ 
 * @version 25/07/2016 - Versión Inicial
 */
public class CalificacionCarteraAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CalificacionCarteraAction.class);
	
	
	private BatchCalificacionCarteraService batchCalificacionCarteraManejador;
	private ConsultasCalificacionCarteraService consultasCalificacionCarteraManejador;
	
	/**
	 * Consulta datos Calificación Cartera registrados 
	 * 
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CargaCalificacionCarteraForm forma = (CargaCalificacionCarteraForm) form;
		log.info(forma.getUser().getUsuario()+": Consultando Datos Calificación de Cartera...");
		forma.setResumenCarteraList(consultasCalificacionCarteraManejador.consultarResumenCalificacion( forma.getCboPeriodo(), forma.getComboCartera(), forma.getPropietario()));
	}
	
	/**
	 * Guarda datos de la Calificación Cartera por periodo y cartera 
	 * 
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CargaCalificacionCarteraForm forma = (CargaCalificacionCarteraForm) form;
		log.info(forma.getUser().getUsuario()+": Calculando Calificación de Cartera...");
		
		batchCalificacionCarteraManejador.generarCalificacionCartera(forma.getCboPeriodo(), forma.getComboCartera(), forma.getIdUsr(), forma.getPropietario());
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","Los datos"));
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CargaCalificacionCarteraForm forma = (CargaCalificacionCarteraForm) form;
		
		List<FmatfTCatTiposCartera> catTiposCartera = (List<FmatfTCatTiposCartera>) getCatalogosService().findCatalog(FmatfTCatTiposCartera.class, Order.desc("descripcion"));
		forma.setTipoCarteraList(catTiposCartera);
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		
		List<ClaveDescripcion> propietariosSiafa = new ArrayList<ClaveDescripcion>();
		propietariosSiafa.add(new ClaveDescripcion(41L, "IPANEMA CI"));
		propietariosSiafa.add(new ClaveDescripcion(42L, "IPANEMA FNM"));
		propietariosSiafa.add(new ClaveDescripcion(43L, "STANDARD OIL"));
		propietariosSiafa.add(new ClaveDescripcion(44L, "IPANEMA T24"));		
		forma.setPropietariosList(propietariosSiafa);
	}

	
	public void setBatchCalificacionCarteraManejador(BatchCalificacionCarteraService batchCalificacionCarteraManejador) {
		this.batchCalificacionCarteraManejador = batchCalificacionCarteraManejador;
	}

	public void setConsultasCalificacionCarteraManejador(ConsultasCalificacionCarteraService consultasCalificacionCarteraManejador) {
		this.consultasCalificacionCarteraManejador = consultasCalificacionCarteraManejador;
	}
}