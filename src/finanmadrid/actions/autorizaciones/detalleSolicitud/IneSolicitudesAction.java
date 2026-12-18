package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.SolicitantesForm;
import finanmadrid.persistencia.filters.autorizaciones.IneConsultaSqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaIne;
import finanmadrid.persistencia.servicios.FilterService;

public class IneSolicitudesAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(IneSolicitudesAction.class);
	protected FilterService filterService;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		
		SolicitantesForm form = (SolicitantesForm) baseForm;	
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de IneSolicitudesAction  ...");		
				RegistroTiempos tiempo = new RegistroTiempos("IneSolicitudesAction","CONSULTAR");
				tiempo.start();
			
				IneConsultaSqlFilter filter = new IneConsultaSqlFilter(form.getNumeroIdentificacionF(),form.getIdProsOper(),"RIO");
				List<SqlConsultaIne> lista = (List<SqlConsultaIne>) filterService.findBySqlFilter(filter);
				form.setListaIne(lista);				
			
				tiempo.detener();
				tiempo.imprimir();
	}

	
	
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
	}


}
