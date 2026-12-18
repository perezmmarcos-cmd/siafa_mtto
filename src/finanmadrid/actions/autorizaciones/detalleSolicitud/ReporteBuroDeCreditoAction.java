package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.io.ByteArrayInputStream;
import java.io.OutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.htmlcleaner.HtmlCleaner;
import org.htmlcleaner.TagNode;
import org.w3c.dom.Document;
import org.xhtmlrenderer.pdf.ITextRenderer;
import org.xml.sax.InputSource;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.comun.dominio.buroCredito.ParserRespuesta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.FmatfTCatExclusionBcs;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.RespuestaReporteVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ScoreVO;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ReporteBuroDeCreditoForm;
import finanmadrid.persistencia.pojo.BurosAutenticados;

/**
 * 
 * @author amarroqu
 * @author cchora
 */
public class ReporteBuroDeCreditoAction extends AutorizacionBaseAction {
	private static final Log log = LogFactory.getLog(ReporteBuroDeCreditoAction.class);

	
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,
			ValidationException {
		ReporteBuroDeCreditoForm reporteBuroDeCreditoForm = (ReporteBuroDeCreditoForm) autorizacionBaseForm;
		autorizacionBaseForm.setAction("respuestaBuroCredito");
		autorizacionBaseForm.setForward("respuestaBuroCredito");
		switch (AutorizacionOperaciones.getIdByDescription(reporteBuroDeCreditoForm.getOp())) {

		case EXPORTAR_PDF:
			log.debug(autorizacionBaseForm.getUser().getUsuario() + ": Exportando reporte de Buró a PDF...");
			reporteBuroDeCreditoForm.setHiddenHtml(reporteBuroDeCreditoForm.getHiddenHtml().replaceAll("7px", "6px"));
			reporteBuroDeCreditoForm.setHiddenHtml(reporteBuroDeCreditoForm.getHiddenHtml().replaceAll("8px", "7px"));
			reporteBuroDeCreditoForm.setHiddenHtml(reporteBuroDeCreditoForm.getHiddenHtml().replaceAll("10px", "9px"));
			exportar(reporteBuroDeCreditoForm.getIdSolicitud() ,reporteBuroDeCreditoForm.getHiddenHtml(), request, response);

			reporteBuroDeCreditoForm.setForward(null);
			break;
			
		default:
			log.debug(autorizacionBaseForm.getUser().getUsuario() + ": Consultando reporte de buró de crédito...");
			reporteBuroDeCreditoForm.setOp("");
			if (reporteBuroDeCreditoForm.getIdSolicitud() != null) {
				reporteBuroDeCreditoForm.setRespuesta(consultarAutenticacion(reporteBuroDeCreditoForm.getIdSolicitud()));			
				reporteBuroDeCreditoForm.setForward("respuestaBuroCredito");
			}
			
			break;
		}
	}

	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
	}

	private void exportar(Long numControl,String html, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		try {

			response.setContentType("application/pdf");
			response.addHeader("Content-Disposition", "attachment; filename=\"HistoricoBuro_"+numControl+".pdf\"");

			StringBuffer buffer = new StringBuffer();
			HtmlCleaner cleaner = new HtmlCleaner();
			TagNode node = cleaner.clean(html);

			buffer.append("<html>");
			buffer.append("<head>");
			buffer.append("</head>");
			buffer.append("<body>");
			buffer.append(cleaner.getInnerHtml(node));
			buffer.append("</body>");
			buffer.append("</html>");

			DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			ByteArrayInputStream bais = new ByteArrayInputStream(buffer.toString().getBytes("UTF-8"));
			Document doc = builder.parse(new InputSource(bais));
			ITextRenderer renderer = new ITextRenderer();
			renderer.setDocument(doc, request.getRequestURL().toString());
			renderer.layout();
			OutputStream os = response.getOutputStream();
			renderer.createPDF(os);
			os.close();
		} catch (Exception e) {
			log.error("Error exportando histórico de buró de crédito a PDF" + e.getMessage());
			throw new FinanMadridException("error.general", "Exportando histórico de buró a documento PDF" + e.getMessage());
		}

	}	

	/**
	 * 
	 * @param idSolicitud
	 *            - Identificador de la autenticación a consultar
	 * @return
	 * @throws ValidationException 
	 */
	private RespuestaReporteVO consultarAutenticacion(Long idSolicitud) throws ValidationException {
			BurosAutenticados burosAutenticados = (BurosAutenticados) siafaManejador.findById(idSolicitud, BurosAutenticados.class);
			RespuestaReporteVO respuesta = ParserRespuesta.parsea(burosAutenticados.getCadRecibida());
			Integer bcScore= null;
			for (ScoreVO score : respuesta.getScores()) {
				if(score.getValordeScore()!=null){
					bcScore = new Integer(score.getValordeScore());
					
					if(bcScore.intValue()<0){
						FmatfTCatExclusionBcs exclusion = (FmatfTCatExclusionBcs) 
								siafaManejador.findById(bcScore.shortValue(), FmatfTCatExclusionBcs.class);
						if(exclusion!=null)
							score.setDescCodigoExclusion(exclusion.getDescripcionExclusion());
					}
				}else{
					if(score.getCodigodeError()!=null){
						Integer codigoError = new Integer(score.getCodigodeError());
						switch (codigoError) {
						case 1:
							score.setDescCodigoError("Solicitud No Autorizada");
							break;
						case 2:
							score.setDescCodigoError("Solicitud de Score invalida ");
							break;
						case 3:
							score.setDescCodigoError("Score No Disponible ");
							break;
						default:
							break;
						}
					}
				}
			}
				
			respuesta.setFechaConsultaBuro(burosAutenticados.getFechaAutenticacion());
		return respuesta;
	}

	

}
