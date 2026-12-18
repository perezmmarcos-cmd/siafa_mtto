package finanmadrid.actions.reportes.multiva;

import hildebrando.framework.util.FechaUtil;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.reportes.finanzas.ReporteMultivaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.multiva.ReporteMultivaPagosForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.ReporteMultivaPagos;

/**
 * Controlador de pantalla "Reportes Pagos a Multiva" 
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author MCHAVEZ
 * @author AMARROQUIN
 * @version 1.0 28/01/2015 - Version inicial
 * 
 */
public class RptMultivaPagosAction extends MenuSiafaAction {

	private ReporteMultivaService reporteMultivaManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteMultivaPagosForm forma = (ReporteMultivaPagosForm) form;
		
		if ("MultivaPagosXLS".equals(forma.getSubOp())) {
			generaReporteXLS(mapping, forma, request, response);
		} else if ("MultivaPagosTXT".equals(forma.getSubOp())) {
			generaReporteTXT(mapping, forma, request, response);
		}
	}

	/***
	 * Metodo para generar reporte Multiva Pagos formato xls.
	 * 
	 */
	private void generaReporteXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReporteMultivaPagosForm forma = (ReporteMultivaPagosForm) form;
			
		Map<String,List<?>>  contenidoMap =  reporteMultivaManejador.constularMultivaPagos(forma.getPeriodo(), Parser.mkDate(forma.getFechaInicio()), Parser.mkDate(forma.getFechaFin()));
		
		generadorExcel.generarArchivo(Archivos.MULTIVA_PAGOS, response, contenidoMap);
		
		forma.setForward(null);

	}

	/***
	 * Metodo para generar reporte Multiva Pagos formato txt.
	 * 
	 */
	private void generaReporteTXT(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReporteMultivaPagosForm forma = (ReporteMultivaPagosForm) form;
			
			ArchivosExcelHoja archivosExcelHoja = ArchivosExcelHoja.getByTitulo(forma.getCboTipoReporte());
			List<ReporteMultivaPagos> lista = null;
			if(ArchivosExcelHoja.INCREMENTOS.equals(archivosExcelHoja)){
				lista = reporteMultivaManejador.constularMultivaPagos(archivosExcelHoja, forma.getPeriodo(), Parser.mkDate(forma.getFechaInicio()), Parser.mkDate(forma.getFechaFin()));
			} else {			
				lista = reporteMultivaManejador.constularMultivaPagos(archivosExcelHoja, forma.getPeriodo(), Parser.mkDate(forma.getFechaInicio()), Parser.mkDate(forma.getFechaFin()));			
			}
			
			if (lista.isEmpty()) {
				throw new ValidationException("error.validacion","No hay información para los filtros seleccionados");		
			}
			
			StringBuilder nameArchivo = new StringBuilder("FMM_"); 
			nameArchivo.append(archivosExcelHoja.name());
			
			StringBuilder linea = new StringBuilder();
			for (ReporteMultivaPagos registro : lista) {
				switch(archivosExcelHoja) {
				case PAGOS:
					linea.append(registro.layoutTxtPagos());
					break;
				case ADELANTADOS:
					linea.append(registro.layoutTxtAdelantados());
					break;
				case ANTICPADOS:
					linea.append(registro.layoutTxtAnticipados());
					break;
				case LIQUIDACIONES_ADELANTADAS:
					linea.append(registro.layoutTxtLiquidacionesAdeltantadas());
					break;
				case LIQUIDACIONES_ANTICIPADAS:
					linea.append(registro.layoutTxtLiquidacionesAnticipadas());
					break;
				case LIQUIDACIONES_TOTALES:
					linea.append(registro.layoutTxtLiquidacionesTotales());
					break;
				case INCREMENTOS:
					linea.append(registro.layoutTxtIncrementos());
					break;
				default:
					break;
				}
			}
			
			nameArchivo.append("_"+FechaUtil.getFechaFormateada("yyyyMMdd")+".txt");
			
			response.setHeader("Content-disposition", "attachment;filename=\"" + nameArchivo + "\"");
			response.setContentType("text/html");
			try {
				PrintWriter out = response.getWriter();
				out.println(linea);
				out.close();
				
			} catch (Exception e) {
				throw new FinanMadridException("error.general","Al escribir archivo txt");
			}
			forma.setForward(null);
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteMultivaPagosForm forma = (ReporteMultivaPagosForm) form;
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		
		List<NombreValor> tipoRerpoteList = new ArrayList<NombreValor>();			
		for(ArchivosExcelHoja dx : ArchivosExcelHoja.values()) {
			if (Archivos.MULTIVA_PAGOS.equals(dx.getArchivo())) {
				if (!ArchivosExcelHoja.GENERAL.equals(dx)){
					tipoRerpoteList.add(new NombreValor(dx.name(), dx.getTitulo()));
				}
			}
		}
		forma.setTipoRerpoteList(tipoRerpoteList);

		List<ClaveDescripcion> formatoList = new ArrayList<ClaveDescripcion>();			
		formatoList.add(new ClaveDescripcion(Long.valueOf(1), "TXT"));
		formatoList.add(new ClaveDescripcion(Long.valueOf(2), "XLS"));
		forma.setFormatoList(formatoList);
		
	}
	
	public void setReporteMultivaManejador(ReporteMultivaService reporteMultivaManejador) {
		this.reporteMultivaManejador = reporteMultivaManejador;
	}

}
