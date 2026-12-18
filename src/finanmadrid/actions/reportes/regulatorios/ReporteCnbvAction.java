package finanmadrid.actions.reportes.regulatorios;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.regulatorios.cnbv_r04.ConsultasCNBVService;
import finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.regulatorios.ReporteCnbvForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

@SuppressWarnings("unchecked")
public class ReporteCnbvAction extends MenuSiafaAction {
	 
	private ReportesCNBVService reportesCNBVManejador; 
	private ConsultasCNBVService consultasCNBVManejador;
	
	
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReporteCnbvForm forma = (ReporteCnbvForm) form;
		log.info(forma.getUsr()+": Generando reporte CNBV R04 C-0"+forma.getCboReportes().intValue());
		generarReporte(forma.getCboFormato(),forma.getCboReportes().intValue(), forma.getCboPeriodo(), forma.getIdUsr(), response);
	}
	
	private void generarReporte(String formato, int idReporte, Long idPeriodo, Long idUsuario, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
		List<?> contenidoList = null;
		
		switch(idReporte) {
		case 411: 
			if ("validacion".equals(formato)) {
				contenidoList = consultasCNBVManejador.consultarContenido04411(idPeriodo);
			} else if ("cnbv".equals(formato)) {
				contenidoList = reportesCNBVManejador.generarContenido04411(idPeriodo);
			}
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04A0411.getTitulo(), contenidoList);
		break;
		case 415:
			if ("validacion".equals(formato)) {
				contenidoList = consultasCNBVManejador.consultarContenido04415(idPeriodo,true);
			} else if ("cnbv".equals(formato)) {
				contenidoList = reportesCNBVManejador.generarContenido04415(idPeriodo);
			}
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04A0415.getTitulo(), contenidoList);
		break;
		case 417:
			reportesCNBVManejador.validarReporteCalificacion(idPeriodo);
			if ("validacion".equals(formato)) {
				contenidoList = consultasCNBVManejador.consultarContenido04417(idPeriodo);
			} else if ("cnbv".equals(formato)) {
				contenidoList = reportesCNBVManejador.generarContenido04417(idPeriodo);
			}
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04A0417.getTitulo(), contenidoList);
		break;
		case 419:
			reportesCNBVManejador.validarReporteCobranza(idPeriodo);
			if ("validacion".equals(formato)) {
				contenidoList = consultasCNBVManejador.consultarContenido04419T(idPeriodo);
			} else if ("cnbv".equals(formato)) {
				contenidoList = reportesCNBVManejador.generarContenido04419(idPeriodo);
			}
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04A0419.getTitulo(), contenidoList);
		break;
		case 420:
//			reportesCNBVManejador.validarReporteCobranza(idPeriodo);
			if ("validacion".equals(formato)) {
				contenidoList = consultasCNBVManejador.consultarContenido04420(idPeriodo);
			} else if ("cnbv".equals(formato)) {
				contenidoList = reportesCNBVManejador.generarContenido04420(idPeriodo);
			}
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04A0420.getTitulo(), contenidoList);
		break;	
		case 424:
//			reportesCNBVManejador.validarReporteCobranza(idPeriodo);
			if ("validacion".equals(formato)) {
				contenidoList = consultasCNBVManejador.consultarContenido04424(idPeriodo);
			} else if ("cnbv".equals(formato)) {
				contenidoList = reportesCNBVManejador.generarContenido04424(idPeriodo);
			}
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04A0424.getTitulo(), contenidoList);
		break;
		//case 440: //Reporte 440
		//	contenidoList = consultasCNBVManejador.ejecutarConsultaContenido04442(idPeriodo);
		//	contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0440.getTitulo(), contenidoList);
		//break;		
		case 442:
			contenidoList = consultasCNBVManejador.ejecutarConsultaContenido04442(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0442.getTitulo(), contenidoList);
		break;
		case 443:
			reportesCNBVManejador.validarReporteCobranza(idPeriodo);
			contenidoList = consultasCNBVManejador.consultarContenido04443(idPeriodo, idUsuario);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0443.getTitulo(), contenidoList);
		break;
		case 463: //Reporte 430
			contenidoList = consultasCNBVManejador.consultarContenido04463(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0463.getTitulo(), contenidoList);
		break;
		case 464: //Reporte 431
			//reportesCNBVManejador.validarReporteCobranza(idPeriodo);
			contenidoList = consultasCNBVManejador.consultarContenido04464(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0464.getTitulo(), contenidoList);
		break;
		case 465: //Reporte 432
			contenidoList = consultasCNBVManejador.consultarContenido04465(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0465.getTitulo(), contenidoList);
		break;
		case 466: //Reporte 433
			contenidoList = consultasCNBVManejador.consultarContenido04466(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0466.getTitulo(), contenidoList);
		break;
		case 467: //Reporte 434
			reportesCNBVManejador.validarReporteCobranza(idPeriodo);
			contenidoList = consultasCNBVManejador.consultarContenido04467(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0467.getTitulo(), contenidoList);
		break;
		case 468: //Reporte 435
			//NO
		break;
		case 469: //Reporte 436
			//NO
		break;
		case 470: //Reporte 437
			//reportesCNBVManejador.validarReporteEPRC(idPeriodo, TipoCartera.COMERCIAL.getId());
			contenidoList = consultasCNBVManejador.consultarContenido04470(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0470.getTitulo(), contenidoList);
		break;
		case 471: //Reporte 438
			//reportesCNBVManejador.validarReporteEPRC(idPeriodo, TipoCartera.COMERCIAL.getId());
			//reportesCNBVManejador.validarReporteCalificacion(idPeriodo);
			contenidoList = consultasCNBVManejador.consultarContenido04471(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0471.getTitulo(), contenidoList);
		break;
		case 472: //Reporte 439
			//NO
		break;	
		case 440: //Reporte 440
			contenidoList = consultasCNBVManejador.consultarContenido04473(idPeriodo);
			contenidoMap.put(ArchivosExcelHoja.CNBV_R04C0440.getTitulo(), contenidoList);
		break;			
		}
		
		if (contenidoList == null || contenidoList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		switch(idReporte) {
		  case 411:case 415:case 417:case 419:case 420:case 424:
			  if ("validacion".equals(formato)) {
				  generadorExcel.generarArchivo(Archivos.CNBV_R04,response, contenidoMap);
			  } else {
				  generadorExcel.generarArchivo(Archivos.CNBV_R04_LAYOUT, response, contenidoList);
			  }
		  break;
		  default:
			  generadorExcel.generarArchivo(Archivos.CNBV_R04, response, contenidoMap);
		  break;
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteCnbvForm forma = (ReporteCnbvForm) form;
			
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		
	}


	public void setReportesCNBVManejador(ReportesCNBVService reportesCNBVManejador) {
		this.reportesCNBVManejador = reportesCNBVManejador;
	}

	public void setConsultasCNBVManejador(ConsultasCNBVService consultasCNBVManejador) {
		this.consultasCNBVManejador = consultasCNBVManejador;
	}

}
