
package finanmadrid.actions.consulta;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ExpedientesAbiertosForm;
import finanmadrid.persistencia.filters.operaciones.criteriosConsulta.ExpedientesAbiertosSqlFilter;
import finanmadrid.persistencia.pojo.SqlExpedientesAbiertos;
import finanmadrid.persistencia.servicios.FilterService;

public class ExpedientesAbiertosAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ExpedientesAbiertosAction.class);
	private FilterService filterService;

	//@SuppressWarnings("unchecked")
	@SuppressWarnings("unchecked")
	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		ExpedientesAbiertosForm forma = (ExpedientesAbiertosForm) form;
		log.debug(forma.getUsr() + ": ExpedientesAbiertosAction..");
		String operaciones = "";
		Long tamanioTotalLista = 0L; 
		Long cont = 1L;
		List<SqlExpedientesAbiertos> lstExpAbierto = new ArrayList<SqlExpedientesAbiertos>();
		ExpedientesAbiertosSqlFilter sqlFilter = new ExpedientesAbiertosSqlFilter();
		lstExpAbierto = (List<SqlExpedientesAbiertos>) filterService.findBySqlFilter(sqlFilter);
		
		
		if(!lstExpAbierto.isEmpty()){
			tamanioTotalLista =new Long(lstExpAbierto.size());
			for (SqlExpedientesAbiertos element : lstExpAbierto) {
				if(new Long(tamanioTotalLista).equals(cont)){
					operaciones += element.getIdOper();
				}else{
					operaciones += element.getIdOper()+",";
					cont++;
				}
			}

		ExpedientesAbiertosSqlFilter sqlFilterUpdate = new ExpedientesAbiertosSqlFilter(operaciones);
		filterService.executeBySqlFilter(sqlFilterUpdate);
		forma.setMensajeSalida("Los expedientes se cerraron exitosamente.");
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ExpedientesAbiertosForm forma = (ExpedientesAbiertosForm) form;

		List<SqlExpedientesAbiertos> lstExpAbierto = new ArrayList<SqlExpedientesAbiertos>();
		ExpedientesAbiertosSqlFilter sqlFilter = new ExpedientesAbiertosSqlFilter();
		lstExpAbierto = (List<SqlExpedientesAbiertos>) filterService.findBySqlFilter(sqlFilter);
		forma.setListaOperaciones(lstExpAbierto);
		request.setAttribute("listaOperaciones", lstExpAbierto);
	}


	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}