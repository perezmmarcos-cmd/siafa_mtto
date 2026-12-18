package finanmadrid.actions.autorizaciones.reportes;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ReporteConsultaBuroForm;
import finanmadrid.persistencia.pojo.SqlReporteBuroAutorizaciones;
import finanmadrid.xls.ReporteConsultaBuroXLS;
/**
 * 
 * @author flagunas
 *
 */
public class ReporteConsultaBuroAction extends AutorizacionBaseAction {
	private static final Log log = LogFactory.getLog(ReporteConsultaBuroAction.class);

	private BuroCreditoService buroCreditoManejador;
	


	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,
			ValidationException {
		log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario() + "  Pantalla Reporte Buro ");
		ReporteConsultaBuroForm reporteConsultaBuroForm = (ReporteConsultaBuroForm) autorizacionBaseForm;
		reporteConsultaBuroForm.setAction("reporteConsultaBuro");
		reporteConsultaBuroForm.setForward("reporteConsultaBuro");
		switch (AutorizacionOperaciones.getIdByDescription(reporteConsultaBuroForm.getOp())) {
		case CONSULTAR:
			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario() + " - Consultar)...");
			RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_REPORTE_BURO","CONSULTAR");
			tiempo.start();
			consultarHistorialesBuroDeCredito(reporteConsultaBuroForm,session,request);
			tiempo.detener();
			tiempo.imprimir();
			break;
		case EDITAR:
			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario() + " - Editar)...");
			reporteConsultaBuroForm.setAction("reporteConsultaBuro");
			reporteConsultaBuroForm.setForward("reporteConsultaBuro");
			break;
		case CONSULTA_EXCEL:
			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario() + " - Xls)...");
			//reporteConsultaBuroForm.setAction("reporteConsultaBuro");
			//reporteConsultaBuroForm.setForward("reporteConsultaBuro");
			
			consultarBuroDeCreditoXLS(reporteConsultaBuroForm, session, request,response);
			
			break;
		default:
			break;
		}
	}
	
	/**
	 * 
	 * @param reporteConsultaBuroForm
	 * @throws FinanMadridException 
	 */
	private void consultarHistorialesBuroDeCredito(ReporteConsultaBuroForm reporteConsultaBuroForm, HttpSession session, HttpServletRequest request) throws FinanMadridException{
		log.info("Usuario: " + reporteConsultaBuroForm.getUser().getUsuario() + " - Consultar Reporte Buro...");

		Date fechaInicio = Parser.mkDate(reporteConsultaBuroForm.getFechaInicial());
		Date fechaFin = Parser.mkDate(reporteConsultaBuroForm.getFechaFinal());

		if (fechaInicio != null && fechaFin != null) {
			reporteConsultaBuroForm.setMaxRows(buroCreditoManejador.consultaTotal(fechaInicio, fechaFin));
			reporteConsultaBuroForm.setVwBuroCliente(buroCreditoManejador.consultaHistorico(fechaInicio, fechaFin));
			request.setAttribute("lstBuroCliente", reporteConsultaBuroForm.getVwBuroCliente());
			session.setAttribute("lstBuroCliente", reporteConsultaBuroForm.getVwBuroCliente());
		}
	}

	
	
	private void consultarBuroDeCreditoXLS(ReporteConsultaBuroForm reporteConsultaBuroForm, HttpSession session
			, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		log.info("Usuario: " + reporteConsultaBuroForm.getUser().getUsuario() + " - Consultar Reporte Buro XLS...");

		Date fechaInicio = Parser.mkDate(reporteConsultaBuroForm.getFechaInicial());
		Date fechaFin = Parser.mkDate(reporteConsultaBuroForm.getFechaFinal());

		if (fechaInicio != null && fechaFin != null) {
			List<SqlReporteBuroAutorizaciones> lista = buroCreditoManejador.consultaHistorico(fechaInicio, fechaFin);
			ReporteConsultaBuroXLS xls = new ReporteConsultaBuroXLS(lista);
			try {
				xls.generarExcel(request,response , "", "","Buro Reporte");
			} catch (Exception e) {
				//e.printStackTrace();
			}	
			
		}
	}
	
	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
	}

	public void setBuroCreditoManejador(BuroCreditoService buroCreditoManejador) {
		this.buroCreditoManejador = buroCreditoManejador;
	}

}
