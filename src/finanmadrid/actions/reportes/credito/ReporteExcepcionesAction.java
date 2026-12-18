package finanmadrid.actions.reportes.credito;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.credito.ReporteExcepcionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.ReporteExcepcionesForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/**
 * Controlador de pantalla "Reportes Cartera"
 * 
 * Responsable: Crédito 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ReporteExcepcionesAction extends MenuSiafaAction {

	private ReporteExcepcionesService reporteExcepcionesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteExcepcionesForm forma = (ReporteExcepcionesForm) form;
			
		int periodo = new Long(forma.getCboPeriodo()).intValue(); 
			
		Map<String,List<?>>  excepcionesMap =reporteExcepcionesManejador.consultarExcepciones(periodo);
		
		if ( excepcionesMap == null || excepcionesMap.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}

		String fechaFormateada = Parser.mkAnioMesDia(new Date());
		fechaFormateada = fechaFormateada.replace("/", "");
		String nombreArchivo = "Excepciones"+fechaFormateada;
		generadorExcel.generarArchivo(Archivos.EXCEPCIONES_AUTORIZA,nombreArchivo,response, excepcionesMap);

		forma.setForward(null);
	}


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteExcepcionesForm forma = (ReporteExcepcionesForm) form;

		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);

	}
	
	public void setReporteExcepcionesManejador(ReporteExcepcionesService reporteExcepcionesManejador) {
		this.reporteExcepcionesManejador = reporteExcepcionesManejador;
	}

	

}
