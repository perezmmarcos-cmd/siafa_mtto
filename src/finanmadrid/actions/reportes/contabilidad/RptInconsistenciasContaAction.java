package finanmadrid.actions.reportes.contabilidad;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.contabilidad.ReporteInconsistenciasContaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.ReporteInconsistenciasConta;
import finanmadrid.xls.procesos.reportes.ReporteInconsistenciasContaXLS;


/**
 * Controlador de pantalla "Reporte Inconsistencias Contabilidad"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author jeanvega
 *
 */
public class RptInconsistenciasContaAction extends MenuSiafaAction {
	
	private ReportesContabilidadService reportesContabilidadManejador;
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteInconsistenciasContaForm forma = (ReporteInconsistenciasContaForm) form;

			List<ReporteInconsistenciasConta> lista = reportesContabilidadManejador.consultarInconsistenciasConta(forma.getPeriodo(), forma.getPropietario());
			
			if (lista == null || lista.isEmpty()){
				throw new ValidationException("msg.rpt.noRegistros");
			}
				
			String nameArchivo = "INCONSISTENCIAS CONTABILIDAD";
			ReporteInconsistenciasContaXLS xls = new ReporteInconsistenciasContaXLS(lista);
			xls.setSubirRespons(true);
			xls.setContCol(42);
			xls.generarExcel(request, response, "", "",nameArchivo);
			
			forma.setForward(null);			
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteInconsistenciasContaForm forma = (ReporteInconsistenciasContaForm) form;

		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setCmbPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.desc("idPropietario")));
	}

	public void setReportesContabilidadManejador(ReportesContabilidadService reportesContabilidadManejador) {
		this.reportesContabilidadManejador = reportesContabilidadManejador;
	}
	
}
