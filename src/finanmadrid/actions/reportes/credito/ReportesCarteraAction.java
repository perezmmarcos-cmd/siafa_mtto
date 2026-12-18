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
import finanmadrid.persistencia.pojo.SqlCarteraContable;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;
import finanmadrid.xls.cartera.ReporteCarteraDiarioXLS;
import finanmadrid.xls.cartera.ReporteCarteraXLS;

/**
 * Controlador de pantalla "Reportes Cartera"
 * 
 * Responsable: Crédito 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ReportesCarteraAction extends MenuSiafaAction {

	private ReporteCarterasService reporteCarterasManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesCarteraForm forma = (ReportesCarteraForm) form;

		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);

		String tituloCartera = "";
		if (forma.getCboFuenteDatos().intValue() == 1) {
			
			tituloCartera = "Amortizaciones";
			List<SqlCarteraContable> cuentasContratoList = reporteCarterasManejador.generaReporteCartera(catPeriodosContables.getPeriodo(), forma.getCboPropietario(),forma.getCboEstatusGrupo(), forma.getCboFuenteDatos());
			if (cuentasContratoList == null || cuentasContratoList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteCarteraXLS xls = new ReporteCarteraXLS(cuentasContratoList);
			xls.generarExcel(request, response, "", "", "Cartera_"+tituloCartera+"_"+catPeriodosContables.getPeriodo());
			
		} else if (forma.getCboFuenteDatos().intValue() == 2) {
			
			tituloCartera = "ContaConsolidada";
			List<SqlCarteraContable> cuentasContratoList = reporteCarterasManejador.generaReporteCartera(catPeriodosContables.getPeriodo(), forma.getCboPropietario(),forma.getCboEstatusGrupo(), forma.getCboFuenteDatos());
			if (cuentasContratoList == null || cuentasContratoList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteCarteraXLS xls = new ReporteCarteraXLS(cuentasContratoList);
			xls.generarExcel(request, response, "", "", "Cartera_"+tituloCartera+"_"+catPeriodosContables.getPeriodo());
			
		} else if (forma.getCboFuenteDatos().intValue() == 3) {
			
			tituloCartera = "ContaDiario";
			List<SqlCarteraContable2> cuentasContratoList = reporteCarterasManejador.generaReporteCarteraDiario(catPeriodosContables.getPeriodo(), forma.getCboPropietario(),forma.getCboEstatusGrupo(),null);
			if (cuentasContratoList == null || cuentasContratoList.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteCarteraDiarioXLS xls = new ReporteCarteraDiarioXLS(cuentasContratoList);
			xls.generarExcel(request, response, "", "", "Cartera_"+tituloCartera+"_"+catPeriodosContables.getPeriodo());
		} 	
		
		forma.setForward(null);
	}


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReportesCarteraForm forma = (ReportesCarteraForm) form;
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		
		List<ClaveDescripcion> fuenteDatosList = new ArrayList<ClaveDescripcion>();
		fuenteDatosList.add(new ClaveDescripcion(1L, "T. Amortizaciones"));
		fuenteDatosList.add(new ClaveDescripcion(2L, "Contabilidad Consolidada"));
		fuenteDatosList.add(new ClaveDescripcion(3L, "Contabilidad Diario"));
		forma.setFuenteDatosList(fuenteDatosList);
		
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
