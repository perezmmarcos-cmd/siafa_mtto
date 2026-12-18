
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

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.ModuloCredito;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.calidad.CalidadCalendarioForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.calidad.CalidadDatosSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTCalidadBitacora;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlCalidadDatos;
import finanmadrid.persistencia.servicios.FilterService;

public class CalidadCalendarioAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(CalidadCalendarioAction.class);
	protected FilterService filterService;

	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		CalidadCalendarioForm forma = (CalidadCalendarioForm) form;
		log.info(forma.getUsr() +": CalidadCalendarioAction..");

	}
	
	public void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		CalidadCalendarioForm forma = (CalidadCalendarioForm) form;
		log.info(forma.getUsr() +": CalidadCalendarioAction..");
		
		FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) getSiafaManejador().findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
		if(fmatfTCalidadBitacora == null){
			FmatfTCalidadBitacora calidad =  new FmatfTCalidadBitacora();
			calidad.setFechaProgramacion(Parser.mkDate(forma.getFechaCapturaCalendario()));
			calidad.setProspectoOperaciones(new ProspectoOperaciones(forma.getIdProsOper()));
			getSiafaManejador().guardar(calidad);
		}else{
			fmatfTCalidadBitacora.setProspectoOperaciones(new ProspectoOperaciones(forma.getIdProsOper()));
			fmatfTCalidadBitacora.setFechaProgramacion(Parser.mkDate(forma.getFechaCapturaCalendario()));
			getSiafaManejador().guardar(fmatfTCalidadBitacora);
		}
		
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","CalidadEstatusAction"));

	
		
		
		
	}	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		CalidadCalendarioForm forma = (CalidadCalendarioForm) form;
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
		SqlFilter filter = new CalidadDatosSqlFilter(forma.getIdProsOper(),null, null, null, null,ModuloCredito.CALIDAD.getDescripcion(),catParametros.getValor());
		List<SqlCalidadDatos> datosConsultaLista = (List<SqlCalidadDatos>) filterService.findBySqlFilter(filter/*, paginador.getCurrentIndex(), paginador.getPageSize()*/);
		request.setAttribute("calidadList", datosConsultaLista);

	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	
}