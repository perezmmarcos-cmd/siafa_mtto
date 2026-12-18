package finanmadrid.actions.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.reportes.credito.ReporteCarterasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.ReportesCarteraForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlCarteraDatos;
import finanmadrid.xls.cartera.ReporteCarteraDatosXLS;


/**
 * Controlador de pantalla "Reporte Cartera de Datos"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author RDIAZ
 *
 */
@SuppressWarnings("unchecked")
public class ReporteCarteraDatosAction extends MenuSiafaAction {
	
	private ReporteCarterasService reporteCarterasManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesCarteraForm forma = (ReportesCarteraForm) form;

		CatPeriodosContables catPeriodCont = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
		List<SqlCarteraDatos> carteraDatosList = reporteCarterasManejador.generarReporteCarteraDatos(catPeriodCont,forma.getCboPropietario(), forma.getCboEstatusGrupo());

		if (carteraDatosList == null || carteraDatosList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		ReporteCarteraDatosXLS xls = new ReporteCarteraDatosXLS(carteraDatosList);
		xls.setSubirRespons(true);
		xls.generarExcel(request, response, "", "", "Cartera de Datos_"+catPeriodCont.getPeriodo());		
		forma.setForward(null);
			
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReportesCarteraForm forma = (ReportesCarteraForm) form;
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		
		List<ClaveDescripcion> estatusGruposList = new ArrayList<ClaveDescripcion>();
		for (EstatusOperacionGrupos estatusOperacionGrupo : EstatusOperacionGrupos.values()) {
			estatusGruposList.add(new ClaveDescripcion(estatusOperacionGrupo.getClave(),estatusOperacionGrupo.getDescripcion()));
		}
		forma.setEstatusGruposList(estatusGruposList);
		
		for (Propietario propietario : Propietario.values()) {
			forma.getPropietariosList().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		}
			
	}
	
	
	public void setReporteCarterasManejador(ReporteCarterasService reporteCarterasManejador) {
		this.reporteCarterasManejador = reporteCarterasManejador;
	}


}
