
package finanmadrid.actions.calidad;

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
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.ModuloCredito;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.calidad.CalidadDatosForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.calidad.CalidadDatosSqlFilter;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTCatStatusCalidad;
import finanmadrid.persistencia.pojo.SqlCalidadDatos;
import finanmadrid.persistencia.servicios.FilterService;

public class CalidadDatosAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CalidadDatosAction.class);
	protected FilterService filterService;

	@SuppressWarnings("unchecked")
	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CalidadDatosForm forma = (CalidadDatosForm) form;
		log.info(forma.getUsr() +": CalidadDatosAction..");

		
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
		
		SqlFilter filter = new CalidadDatosSqlFilter(forma.getIdProsOper(),forma.getComboEstatusCalidad(), forma.getComboOficina(), forma.getFechaCapturaInicio(), forma.getFechaCapturaFinal(),ModuloCredito.CALIDAD.getDescripcion(),catParametros.getValor());
		List<SqlCalidadDatos> datosConsultaLista = (List<SqlCalidadDatos>) filterService.findBySqlFilter(filter/*, paginador.getCurrentIndex(), paginador.getPageSize()*/);
		request.setAttribute("calidadList", datosConsultaLista);
		
		
		if("solicitudesPorCriterio".equals(forma.getSubOp())){
			try {
				log.info("Usuario:"+forma.getUser().getUsuario()+": CalidadDatosAction detalle..");
				forma.setForward("autorizaciones");
			} catch (Exception e) {
				log.error("Al consultar autorizaciones en pantalla ConsultaPldAction, " + e.getMessage());			
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			} 
		}
		
		
	}
	
	public void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		CalidadDatosForm forma = (CalidadDatosForm) form;
		log.info(forma.getUsr() +": CalidadDatosAction..");
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","CalidadDatosAction"));
	}	
	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CalidadDatosForm forma = (CalidadDatosForm) form;
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
		SqlFilter filter = new CalidadDatosSqlFilter(forma.getIdProsOper(),forma.getComboEstatusCalidad(), forma.getComboOficina(), forma.getFechaCapturaInicio(), forma.getFechaCapturaFinal(),ModuloCredito.CALIDAD.getDescripcion(),catParametros.getValor());
		List<SqlCalidadDatos> datosConsultaLista = (List<SqlCalidadDatos>) filterService.findBySqlFilter(filter/*, paginador.getCurrentIndex(), paginador.getPageSize()*/);
		request.setAttribute("calidadList", datosConsultaLista);
		
		forma.setListaEstatusCalidad(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatStatusCalidad.class, "idCatStatusCalidad", "descripcion"));
		forma.getListaOficina().addAll(catalogosService.getCatalogoComoClaveDescripcion(CatNivel1.class, "cveNivel1", "descripcion", Order.asc("descripcion")));
		
		forma.setMostrarRepetitivos("");
		CatParametros catParametrosRepe = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
		if("ACTIVO".equals(catParametrosRepe.getValor())) {
			forma.setMostrarRepetitivos(catParametrosRepe.getValor());
		}
		
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}