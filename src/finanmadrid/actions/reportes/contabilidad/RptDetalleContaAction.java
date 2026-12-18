package finanmadrid.actions.reportes.contabilidad;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.contabilidad.ReporteDetalleContaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.ReporteDetalleConta;
import finanmadrid.xls.procesos.reportes.ReporteDetalleContaXLS;

/**
 * Controlador de pantalla "Reporte Detalle Contabilidad"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author jeanvega
 *
 */
public class RptDetalleContaAction extends MenuSiafaAction {
	
	private ReportesContabilidadService reportesContabilidadManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteDetalleContaForm forma = (ReporteDetalleContaForm) form;
			
		String cadenaOpers = forma.getIdOperaciones();
		Parser.validarCadenaOpers(cadenaOpers);
			
		List<ReporteDetalleConta> lista = reportesContabilidadManejador.consultarDetalleContabilidad(forma.getPeriodo(), forma.getIdOperaciones());
		
		if (lista == null || lista.isEmpty()){
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		String nameArchivo = "DETALLE_CONTABILIDAD";
		ReporteDetalleContaXLS xls = new ReporteDetalleContaXLS(lista);
		xls.setSubirRespons(true);
		xls.setContCol(30);
		xls.generarExcel(request, response, "", "",nameArchivo);
		
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteDetalleContaForm forma = (ReporteDetalleContaForm) form;
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
	}

	public void setReportesContabilidadManejador(ReportesContabilidadService reportesContabilidadManejador) {
		this.reportesContabilidadManejador = reportesContabilidadManejador;
	}
	
}
