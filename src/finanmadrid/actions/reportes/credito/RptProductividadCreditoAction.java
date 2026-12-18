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
import finanmadrid.persistencia.filters.autorizaciones.RepProductividadAnalisisSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.RepProductividadCalidadSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.RepProductividadFormaSqlFilter;
import finanmadrid.persistencia.pojo.SqlRepProductividadAnalisis;
import finanmadrid.persistencia.pojo.SqlRepProductividadCalidad;
import finanmadrid.persistencia.pojo.SqlRepProductividadForma;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class RptProductividadCreditoAction extends MenuSiafaAction {

	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptProductividadCreditoForm forma = (RptProductividadCreditoForm) form;
		
		if("analisis".equals(forma.getSubOp())){
			List<SqlRepProductividadAnalisis> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- analisis...");
			RepProductividadAnalisisSqlFilter filterRiesgo= new RepProductividadAnalisisSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlRepProductividadAnalisis>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}else if("calidad".equals(forma.getSubOp())){
			List<SqlRepProductividadCalidad> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- calidad...");
			RepProductividadCalidadSqlFilter filterRiesgo= new RepProductividadCalidadSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlRepProductividadCalidad>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO_AVAL, response, reporteRiesgosOperacionList);
			
			if ( reporteRiesgosOperacionList == null || reporteRiesgosOperacionList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		}else if("formalizacion".equals(forma.getSubOp())){
			List<SqlRepProductividadForma> reporteRiesgosOperacionList = null;
			log.info("-Usuario: "+forma.getUser().getUsuario()+"- formalizacion...");
			RepProductividadFormaSqlFilter filterRiesgo= new RepProductividadFormaSqlFilter(forma.getFechaInicioreporteRiesgo(),forma.getFechaFinreporteRiesgo());
					reporteRiesgosOperacionList = (List<SqlRepProductividadForma>) filterService.findBySqlFilter(filterRiesgo);
					generadorExcel.generarArchivo(Archivos.OPERACIONES_RIESGO_OPERA, response, reporteRiesgosOperacionList);
			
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
