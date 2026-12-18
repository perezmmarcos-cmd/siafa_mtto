package finanmadrid.txt.comisiones;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.fmm.sc.ftp.FTPUtil;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.comisiones.ConsultaPagoComisionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * 
 * @author jbalderas
 * @author amarroqu
 * 
 */
public class PagoComisionistaText extends SiafaAction {
	private static final Log log = LogFactory.getLog(PagoComisionistaText.class);
	
	private ConsultaPagoComisionesService consultaPagoComisionesManejador;
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward generarTxtBancomer(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		BaseForm baseForm = (BaseForm) form;
		HttpSession session = request.getSession(true);
		StringBuilder registros = new StringBuilder();
		String patron = "dd-MM-yyyy";
		String patHor = "hhmmss";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		SimpleDateFormat formHor = new SimpleDateFormat(patHor);
		String hora = formHor.format(new Date());
		String nombreArchivo = "_Transferencia_BBVA_Comisionistas";
		try {
			getUsuario(baseForm, request.getSession());
			log.info(baseForm.getUser().getUsuario() + ": Generando arhivo txt de pagos comisionistas BANCOMER...");
			//subirResponseTxt("PagoComisionistaText", response);
			//String fechaIni = request.getParameter("fechaInicio")+request.getParameter("cboHoraIni")+request.getParameter("cboMinIni");
			String dini = Parser.formatoFechaHoraMinuto(request.getParameter("fechaInicio"), session.getAttribute("val2").toString(), session.getAttribute("val3").toString());
			//String dini = Parser.formatoFechaHoraMinuto(baseForm.getFechaInicio(), baseForm.getCboHoraIni(), baseForm.getCboMinIni());
			Date din = Parser.mkDate(dini,"dd/MM/yyyy HH:mm");
			String dfin = Parser.formatoFechaHoraMinuto(request.getParameter("fechaFin"), session.getAttribute("val5").toString(), session.getAttribute("val6").toString());
			//String dfin = Parser.formatoFechaHoraMinuto(baseForm.getFechaFin(), baseForm.getCboHoraFin(), baseForm.getCboMinFin());
			Date dfi = Parser.mkDate(dfin,"dd/MM/yyyy HH:mm");
			List<String> lineas = consultaPagoComisionesManejador.generarTxtPagoComisionistasBancomer(din, dfi);
			
			for (String linea : lineas) {
				registros.append(linea+"\r\n");
			}
			try{
				String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_COMISIONISTAS);
				ArchivoUtil.generarArchivoTxt(pathParam, formato.format(new Date())+hora+nombreArchivo, registros);
				FTPUtil.enviarArchivoFTP(pathParam, formato.format(new Date())+hora+nombreArchivo, 2);
			}catch(Exception e){
				e.printStackTrace();
				throw new FinanMadridException(e);
			}
			//PrintWriter out = response.getWriter();
			/*for (String linea : lineas) {
				out.println(linea);
			}
			out.close();*/
			((BaseForm) form).setForward("COMISIONBBVA");
		} catch (Exception e) {
			SiafaHandlerException.handler(e, baseForm);
			baseForm.setForward("PRNTERROR");
		}
		return mapping.findForward(baseForm.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward generarTxtInterbancario(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		BaseForm baseForm = (BaseForm) form;
		HttpSession session = request.getSession(true);
		StringBuilder registros = new StringBuilder();
		String patron = "dd-MM-yyyy";
		String patHor = "hhmmss";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		SimpleDateFormat formHor = new SimpleDateFormat(patHor);
		String hora = formHor.format(new Date());
		String nombreArchivo = "_Transferencia_Interbancario_Comisionista";
		try {
			getUsuario(baseForm, request.getSession());
			log.info(baseForm.getUser().getUsuario() + ": Generando arhivo txt de pagos comisionistas INTERBANCARIO...");
			//subirResponseTxt("PagoComisionistaInter", response);
			
			//String fechaIni = request.getParameter("fechaInicio")+request.getParameter("cboHoraIni")+request.getParameter("cboMinIni");
			String dini = Parser.formatoFechaHoraMinuto(request.getParameter("fechaInicio"), session.getAttribute("val2").toString(), session.getAttribute("val3").toString());
			//String dini = Parser.formatoFechaHoraMinuto(baseForm.getFechaInicio(), baseForm.getCboHoraIni(), baseForm.getCboMinIni());
			Date din = Parser.mkDate(dini,"dd/MM/yyyy HH:mm");
			String dfin = Parser.formatoFechaHoraMinuto(request.getParameter("fechaFin"), session.getAttribute("val5").toString(), session.getAttribute("val6").toString());
			//String dfin = Parser.formatoFechaHoraMinuto(baseForm.getFechaFin(), baseForm.getCboHoraFin(), baseForm.getCboMinFin());
			Date dfi = Parser.mkDate(dfin,"dd/MM/yyyy HH:mm");
			
			List<String> lineas = consultaPagoComisionesManejador.generarTxtPagoComisionistasInterbancario(din, dfi);
			//PrintWriter out = response.getWriter();
			
			for (String linea : lineas) {
				registros.append(linea+"\r\n");
			}
			try {
				String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_COMISIONISTAS);
				ArchivoUtil.generarArchivoTxt(pathParam, formato.format(new Date())+hora+nombreArchivo, registros);
				FTPUtil.enviarArchivoFTP(pathParam, formato.format(new Date())+hora+nombreArchivo, 2);
				//FileUtil.borrarArchivoTxt(cp.getValor()+formato.format(new Date())+nombreArchivo+".txt");
				
			}catch(Exception e){
				e.printStackTrace();
				throw new FinanMadridException(e);
			}
			/*for (String linea : lineas) {
				out.println(linea);
			}
			out.close();*/
			((BaseForm) form).setForward("COMISIONINTB");
		} catch (Exception e) {
			SiafaHandlerException.handler(e, baseForm);
			baseForm.setForward("PRNTERROR");
		}
		return mapping.findForward(baseForm.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward generarTxtCib(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		BaseForm baseForm = (BaseForm) form;
		HttpSession session = request.getSession(true);
		StringBuilder registros = new StringBuilder();
		String patron = "dd-MM-yyyy";
		String patHor = "hhmmss";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		SimpleDateFormat formHor = new SimpleDateFormat(patHor);
		String hora = formHor.format(new Date());
		String nombreArchivo = "O_1000038268";;
		try {
			getUsuario(baseForm, request.getSession());
			log.info(baseForm.getUser().getUsuario() + ": Generando arhivo txt de pagos comisionistas CIBANCO...");
			//subirResponseTxt("PagoComisionistaText", response);
			//String fechaIni = request.getParameter("fechaInicio")+request.getParameter("cboHoraIni")+request.getParameter("cboMinIni");
			String dini = Parser.formatoFechaHoraMinuto(request.getParameter("fechaInicio"), session.getAttribute("val2").toString(), session.getAttribute("val3").toString());
//			String dini = Parser.formatoFechaHoraMinuto(request.getParameter("fechaInicio"), session.getAttribute("val2").toString(), session.getAttribute("val3").toString());
			
			Date din = Parser.mkDate(dini,"dd/MM/yyyy HH:mm");
			String dfin = Parser.formatoFechaHoraMinuto(request.getParameter("fechaFin"), session.getAttribute("val5").toString(), session.getAttribute("val6").toString());
			//String dfin = Parser.formatoFechaHoraMinuto(baseForm.getFechaFin(), baseForm.getCboHoraFin(), baseForm.getCboMinFin());
			Date dfi = Parser.mkDate(dfin,"dd/MM/yyyy HH:mm");
			List<String> lineas = consultaPagoComisionesManejador.generarTxtPagoComisionistasCib(din, dfi);
			
			
			for (String linea : lineas) {
				registros.append(linea);
			}
			
			try{
				String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_COMISIONISTAS);
				ArchivoUtil.generarArchivoCsv(pathParam, nombreArchivo, registros);
				FTPUtil.enviarArchivoFTPCsv(pathParam, nombreArchivo, 2);
			}catch(Exception e){
				e.printStackTrace();
				throw new FinanMadridException(e);
			}
			//PrintWriter out = response.getWriter();
			/*for (String linea : lineas) {
				out.println(linea);
			}
			out.close();*/
			((BaseForm) form).setForward("COMISIONBBVA");
		} catch (Exception e) {
			SiafaHandlerException.handler(e, baseForm);
			baseForm.setForward("PRNTERROR");
		}
		return mapping.findForward(baseForm.getForward());
	}
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward generarTxtStp(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		BaseForm baseForm = (BaseForm) form;
		HttpSession session = request.getSession(true);
		StringBuilder registros = new StringBuilder();
		String patron = "dd-MM-yyyy";
		String patHor = "hhmmss";
		SimpleDateFormat formato = new SimpleDateFormat(patron);
		SimpleDateFormat formHor = new SimpleDateFormat(patHor);
		String hora = formHor.format(new Date());
		String nombreArchivo = "pagos_stp";
		String encabezado = "INSTITUCION_CONTRAPARTE\tCLAVE_RASTREO\tNOMBRE_BENEFICIARIO\tRFC_CURP_BENEFICIARIO\tTIPO_PAGO\tTIPO_CUENTA_BENEFICIARIO\tMONTO\tCUENTA_BENEFICIARIO\tCONCEPTO_PAGO\tREFERENCIA_NUMERICA\tINSTITUCION_OPERANTE\tEMPRESA\r\n";
		try {
			getUsuario(baseForm, request.getSession());
			log.info(baseForm.getUser().getUsuario() + ": Generando arhivo txt de pagos comisionistas CIBANCO...");
			//subirResponseTxt("PagoComisionistaText", response);
			//String fechaIni = request.getParameter("fechaInicio")+request.getParameter("cboHoraIni")+request.getParameter("cboMinIni");
			String dini = Parser.formatoFechaHoraMinuto(request.getParameter("fechaInicio"), session.getAttribute("val2").toString(), session.getAttribute("val3").toString());
			//String dini = Parser.formatoFechaHoraMinuto(baseForm.getFechaInicio(), baseForm.getCboHoraIni(), baseForm.getCboMinIni());
			Date din = Parser.mkDate(dini,"dd/MM/yyyy HH:mm");
			String dfin = Parser.formatoFechaHoraMinuto(request.getParameter("fechaFin"), session.getAttribute("val5").toString(), session.getAttribute("val6").toString());
			//String dfin = Parser.formatoFechaHoraMinuto(baseForm.getFechaFin(), baseForm.getCboHoraFin(), baseForm.getCboMinFin());
			Date dfi = Parser.mkDate(dfin,"dd/MM/yyyy HH:mm");
			List<String> lineas = consultaPagoComisionesManejador.generarTxtPagoComisionistasStpCib(din, dfi);
			
			registros.append(encabezado);
			
			for (String linea : lineas) {
				registros.append(linea+"\r\n");
			}
			try{
				String pathParam = ParametrosSistema.obtenerValor(IndiceParametros.PATH_ARCHIVOS_PAGOS_COMISIONISTAS);
				ArchivoUtil.generarArchivoTxt(pathParam, formato.format(new Date())+hora+nombreArchivo, registros);
				FTPUtil.enviarArchivoFTP(pathParam, formato.format(new Date())+hora+nombreArchivo, 2);
			}catch(Exception e){
				e.printStackTrace();
				throw new FinanMadridException(e);
			}
			//PrintWriter out = response.getWriter();
			/*for (String linea : lineas) {
				out.println(linea);
			}
			out.close();*/
			((BaseForm) form).setForward("COMISIONBBVA");
		} catch (Exception e) {
			SiafaHandlerException.handler(e, baseForm);
			baseForm.setForward("PRNTERROR");
		}
		return mapping.findForward(baseForm.getForward());
	}
	public void setConsultaPagoComisionesManejador(ConsultaPagoComisionesService consultaPagoComisionesManejador) {
		this.consultaPagoComisionesManejador = consultaPagoComisionesManejador;
	}
	
}
