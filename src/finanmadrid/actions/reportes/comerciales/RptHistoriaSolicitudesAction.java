package finanmadrid.actions.reportes.comerciales;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.comerciales.RptHistoriaSolicitudesForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.SqlRptHistoriaSolicitudes;

/**
 * Controlador de pantalla "Reportes Historia Solicitudes"
 * 
 * Responsable: Administración y Finanzas
 * 
 * @author AMARROQUIN
 *
 */
public class RptHistoriaSolicitudesAction extends MenuSiafaAction {

	private SolicitudesEstadisticasService solicitudesEstadisticasManejador;
	
	public void generarArchivo(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		RptHistoriaSolicitudesForm forma = (RptHistoriaSolicitudesForm) form;
		
		List<SqlRptHistoriaSolicitudes> contenidoList = solicitudesEstadisticasManejador.consultarHistoriaSolicitudes(forma.getCboPeriodoInicio(),forma.getCboPeriodoFin());
		if (contenidoList == null || contenidoList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		generadorExcel.generarArchivo(Archivos.HISTORIA_SOLICITUDES, response, contenidoList);
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptHistoriaSolicitudesForm forma = (RptHistoriaSolicitudesForm) form;
		forma.setLstPeriodos((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));			
	}


	public void setSolicitudesEstadisticasManejador(SolicitudesEstadisticasService solicitudesEstadisticasManejador) {
		this.solicitudesEstadisticasManejador = solicitudesEstadisticasManejador;
	}

}
