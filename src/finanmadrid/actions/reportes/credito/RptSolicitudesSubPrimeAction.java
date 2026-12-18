package finanmadrid.actions.reportes.credito;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.RptProductividadCreditoForm;
import finanmadrid.persistencia.filters.autorizaciones.RptSolicitudesSubPrimeSqlFilter;
import finanmadrid.persistencia.pojo.SqlSolicitudesSubPrime;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class RptSolicitudesSubPrimeAction extends MenuSiafaAction {

	private FilterService filterService;
	
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptProductividadCreditoForm forma = (RptProductividadCreditoForm) form;
		
		if("solicitudesPrime".equals(forma.getSubOp())){
			List<SqlSolicitudesSubPrime> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- solicitudesPrime...");
			
			RptSolicitudesSubPrimeSqlFilter filterRiesgo= new RptSolicitudesSubPrimeSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlSolicitudesSubPrime>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.SOLICITUDES_SUBPRIME, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}
		
		
	}


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	

}
