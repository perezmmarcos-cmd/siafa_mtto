package finanmadrid.actions.reportes.seguros;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.seguros.RptServicioAsistenciaForm;
import finanmadrid.persistencia.filters.reportes.ReporteServicioAsistenciaSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.ReporteServicioAsistencia;

/**
 * Reporte Servicio Asistencia
 * @version 1.0 14/09/2017
 * @author MCHAVEZ
 *
 */
public class ReporteServicioAsistenciaAction extends MenuSiafaAction {
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptServicioAsistenciaForm forma = (RptServicioAsistenciaForm) form;
		
		ReporteServicioAsistenciaSqlFilter filter = new ReporteServicioAsistenciaSqlFilter(new Date());
		List <ReporteServicioAsistencia> listaServicioAsistencia = (List <ReporteServicioAsistencia>) getFilterService().findBySqlFilter(filter);
		
		if (listaServicioAsistencia == null || listaServicioAsistencia.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.LOCALIZADORES,response, listaServicioAsistencia);
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptServicioAsistenciaForm forma = (RptServicioAsistenciaForm) form;
		
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setCmbPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.desc("idPropietario")));
	}

	
}

