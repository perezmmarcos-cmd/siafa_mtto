package finanmadrid.actions.reportes.credito;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.excel.ArchivoXlsHoja;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.reportes.credito.BajawareService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.BajawareForm;
import finanmadrid.persistencia.filters.Filter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

/**
 * Controlador de pantalla "Reportes Bajaware"
 * 
 * Responsable: Crédito
 * 
 * @author AMARROQUIN
 *
 */
public class BajawareAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(BajawareAction.class);
	
	private BajawareService bajawareManejador;
	
	
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException, ArchivoException {
		BajawareForm forma = (BajawareForm) form;
		
		if ("BajawareAltas".equals(forma.getSubOp())){
			generaAltasXLS(mapping, forma, request, response);
		} else if ("BajawareTransac".equals(forma.getSubOp())) {
			generaTransacXLS(mapping, forma, request, response);
		}
	}
	
	
	/***
	 * Genera reportes sobre información general de clientes y contratos layout sistema Bajaware en formato xls.
	 * 
	 */
	public void generaAltasXLS(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws FinanMadridException,ValidationException, ArchivoException {
		BajawareForm forma = (BajawareForm) form;
			
		log.info(forma.getUsr() +": Generando Reporte Bajaware...");
			
		RptUniverso universo = RptUniverso.getByClave(forma.getCboUniverso());
		Propietario propietario = Propietario.getById(forma.getPropietario());
		
		Map<String,List<?>> contenidoMap = bajawareManejador.generarReportesBajaware(forma.getPeriodo(), propietario, ArchivosExcelHoja.getByTitulo(forma.getCboReporte()), universo);

		if (contenidoMap == null || contenidoMap.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.BAJAWARE,response, contenidoMap);
		
		forma.setForward(null);
	}
	
	/***
	 * Genera reporte de seguimiento y bajas, layout sistema Bajaware en formato xls.
	 * 
	 */
	public void generaTransacXLS(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws FinanMadridException,ValidationException, ArchivoException {
		BajawareForm forma = (BajawareForm) form;
		log.info(forma.getUsr()+": Generando Reporte Bajaware...");
		
		Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();			
		contenidoMap.put(ArchivosExcelHoja.BW_TRANSAC.getTitulo(), bajawareManejador.generarRpt_5_Transac(forma.getPeriodo2(), Propietario.getById(forma.getPropietario2())));			
		
		if (contenidoMap == null || contenidoMap.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.BAJAWARE, response, contenidoMap);
		
		forma.setForward(null);
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		BajawareForm forma = (BajawareForm) form;
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		
		for (Propietario propietario : Propietario.values()) {
			if (!Propietario.MULTIVA.equals(propietario)) {
				forma.getCmbPropietario().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
			}
		}
		forma.setReportesList(getCatalogosService().getCatalogoComoNombreValor(ArchivoXlsHoja.class, "titulo", "titulo", Order.asc("titulo"), true, "titulo"
				, ArchivosExcelHoja.BW_BURO_COMERCIAL.getTitulo()
				, ArchivosExcelHoja.BW_CLIENTES.getTitulo()
				, ArchivosExcelHoja.BW_CREDITO.getTitulo()
				, ArchivosExcelHoja.BW_EF_COMERCIAL.getTitulo()
				, ArchivosExcelHoja.BW_GARANTIAS.getTitulo()
				, ArchivosExcelHoja.BW_LINEA.getTitulo()
				, ArchivosExcelHoja.BW_PERSONAS_FISICAS.getTitulo()
				, ArchivosExcelHoja.BW_PERSONAS_MORALES.getTitulo()
				));
		
		for (RptUniverso universo : RptUniverso.values()) {
			forma.getUniversoList().add(new ClaveDescripcion(universo.getClave(),universo.getDescripcion()));
		}
	}
	
	public void setBajawareManejador(BajawareService bajawareManejador) {
		this.bajawareManejador = bajawareManejador;
	}

	

}
