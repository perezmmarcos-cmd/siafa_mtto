package finanmadrid.actions.reportes.contabilidad;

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
import finanmadrid.dominio.comisiones.ComisionAperturaService;
import finanmadrid.dominio.comisiones.ComisionCedidaService;
import finanmadrid.dominio.procesos.cierre.ProvisionInteresesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.contabilidad.ProvisionesForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.SqlComisionAperturaReporte;
import finanmadrid.persistencia.pojo.SqlComisionCedidaReporte;
import finanmadrid.persistencia.pojo.reportes.RptProvisionIntereses;
import finanmadrid.xls.procesos.comisiones.apertura.ReporteComisionAperturaXLS;
import finanmadrid.xls.procesos.comisiones.cedida.ReporteComisionCedidaXLS;
import finanmadrid.xls.procesos.reportes.ReporteProvisionInteresXLS;

/**
 * Controlador de pantalla "Reportes Provisiones"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author AMARROQUIN
 * @version 20140114 Mantenimiento estandarizacion
 * 
 */
@SuppressWarnings("unchecked")
public class RptProvisionAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(RptProvisionAction.class);

	private ComisionCedidaService comisionCedidaManejador;
	private ProvisionInteresesService provisionInteresesManejador;
	private ComisionAperturaService comisionAperturaManejador;

	/**
	 * 
	 */
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException, ArchivoException {
		ProvisionesForm forma = (ProvisionesForm) form;

		switch (forma.getTipoReporte().intValue()) {
		 case 1:
			 generarReporteApertura(forma, request, response);
			 break;
		 case 2:
			 generarReporteCedida(forma, request, response);
			 break;
		 case 3:
			 generarReporteIntereses(forma, request, response);
			 break;
		}
		forma.setForward(null);
			
	}
	
	private void generarReporteCedida(ProvisionesForm forma, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		try {
			log.info(forma.getUser().getUsuario()+": Generando reporte Provisión Comisión Cedida...");

			List<SqlComisionCedidaReporte> universo = comisionCedidaManejador.consultarProvisionComisionCedida(forma.getPeriodoSelected(),forma.getCboPropietario(), forma.getCboCartera());
			
			if (universo == null || universo.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteComisionCedidaXLS informe = new ReporteComisionCedidaXLS(universo);
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(Long.valueOf(forma.getPeriodoSelected()), CatPeriodosContables.class);
			informe.generarExcel(request, response, "", "", "ReporteComisionCedida" + catPeriodosContables.getPeriodo());
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Provisión Comisión Cedida");	
		}
	}

	/**
	 * 
	 */
	private void generarReporteIntereses(ProvisionesForm forma, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		try {
			log.info(forma.getUser().getUsuario()+": Generando reporte Provisión de Intereses...");
			
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(Long.valueOf(forma.getPeriodoSelected()), CatPeriodosContables.class);
			List<RptProvisionIntereses> universo = provisionInteresesManejador.reporteProvisionInteres(catPeriodosContables.getPeriodo(),forma.getCboPropietario(), forma.getCboCartera());
			
			if (universo == null || universo.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteProvisionInteresXLS informe = new ReporteProvisionInteresXLS(universo);
			informe.generarExcel(request, response, "", "", "ReporteProvisionInteres_" + catPeriodosContables.getPeriodo());
		
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			log.info("Error generando reporte de provisión de Intereses, " + e.getMessage());
			throw new FinanMadridException(e,"error.general","Al generar reporte Intereses");
		} 
	}

	/**
	 * 
	 */
	private void generarReporteApertura(ProvisionesForm forma, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		try {
			log.info(forma.getUser().getUsuario() + ": Generando reporte de provisión de comisión de apertura");
			
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(Long.valueOf(forma.getPeriodoSelected()), CatPeriodosContables.class);
			List<SqlComisionAperturaReporte> universo = comisionAperturaManejador.consultarProvisionComisionApertura(forma.getPeriodoSelected(),forma.getCboPropietario(),forma.getCboCartera(),null);
			
			if (universo == null || universo.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			ReporteComisionAperturaXLS informe = new ReporteComisionAperturaXLS(universo);
			informe.generarExcel(request, response, "", "", "ReporteComisionApertura" + catPeriodosContables.getPeriodo());
		
		} catch (ValidationException e) {
			throw e;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte Comision Apertura");	
		} 
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ProvisionesForm forma = (ProvisionesForm) form;
		
		forma.setPeriodosContables((List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo")));			
		for (Propietario propietario : Propietario.values()) {
			forma.getPropietariosList().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		}
		forma.setLstCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario"),true,"idPropietario",Propietario.CIBANCO.getClavesCatalogo()));
		
	}
	
	
	public void setComisionCedidaManejador(ComisionCedidaService comisionCedidaManejador) {
		this.comisionCedidaManejador = comisionCedidaManejador;
	}


	public void setProvisionInteresesManejador(ProvisionInteresesService provisionInteresesManejador) {
		this.provisionInteresesManejador = provisionInteresesManejador;
	}

	public void setComisionAperturaManejador(ComisionAperturaService comisionAperturaManejador) {
		this.comisionAperturaManejador = comisionAperturaManejador;
	}

}
