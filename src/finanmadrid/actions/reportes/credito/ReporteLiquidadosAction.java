package finanmadrid.actions.reportes.credito;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.procesos.liquidados.ReporteLiquidadosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.ReporteLiquidadosForm;
import finanmadrid.persistencia.ext.pojo.SQLProximasLiquidaciones;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.RptLiquidadosMes;
import finanmadrid.xls.procesos.reportes.ReporteLiquidadosMesXLS;
import finanmadrid.xls.procesos.reportes.SQLProximasALiquidarXLS;

/**
 * Controlador de pantalla "Reporte Liquidados"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author AMARROQUIN
 * @version 20140114 Mantenimiento estandarizacion
 */
@SuppressWarnings("unchecked")
public class ReporteLiquidadosAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ReporteLiquidadosAction.class);

	private ReporteLiquidadosService reporteLiquidadosManejador;


	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException, ArchivoException {
		ReporteLiquidadosForm forma = (ReporteLiquidadosForm) form;
		switch (forma.getTipoReporte().intValue()) {
		 case 1:
			 getReporteLiqidados(forma, request, response);
			 break;
		 case 2:
			 getProximosALiquidar(forma, request, response);
			 break;
		}
		forma.setForward(null);
	}

	private void getReporteLiqidados(ReporteLiquidadosForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		log.debug(form.getUser().getUsuario() + ": Generando Reporte Liquidados");
		try {
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(form.getPeriodoSelected(), CatPeriodosContables.class);
			List<RptLiquidadosMes> contenido = reporteLiquidadosManejador.ejecutarLiquidados(form.getCboPropietario(), form.getCboCartera(), catPeriodosContables.getPeriodo());
			
			if (contenido == null || contenido.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteLiquidadosMesXLS reporteLiquidadosMesXLS = new ReporteLiquidadosMesXLS(contenido);
			reporteLiquidadosMesXLS.generarExcel(request, response, "", "", "ReporteLiquidados_" + catPeriodosContables.getPeriodo());
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar  Liquidaciones");
		}
	}

	private void getProximosALiquidar(ReporteLiquidadosForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		log.debug(form.getUser().getUsuario() + ": Generando Reporte Proximos a Liquidar");
		try {
		
			List<SQLProximasLiquidaciones> list = reporteLiquidadosManejador.proximosALiquidar(form.getCboPropietario(), form.getCboCartera());
			
			if (list == null || list.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			SQLProximasALiquidarXLS slqproximasALiquidarXLS = new SQLProximasALiquidarXLS(list);
			slqproximasALiquidarXLS.generarExcel(request, response, "", "", "ReporteProximosLiquidados_");
		
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Proximas Liquidaciones");
		}
	}


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteLiquidadosForm forma = (ReporteLiquidadosForm) form;
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		
		for (Propietario propietario : Propietario.values()) {
			forma.getPropietariosList().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		}
		forma.setLstCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario"),true,"idPropietario",Propietario.CIBANCO.getClavesCatalogo()));
		
	}
	
	public void setReporteLiquidadosManejador(ReporteLiquidadosService reporteLiquidadosManejador) {
		this.reporteLiquidadosManejador = reporteLiquidadosManejador;
	}

}
