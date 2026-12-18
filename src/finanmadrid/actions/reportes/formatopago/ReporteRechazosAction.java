package finanmadrid.actions.reportes.formatopago;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.reportes.formatopago.RptFormatoPagoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.UserException;
import finanmadrid.forms.reportes.formatopago.RptRechazosForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.SqlReporteRechazos;
import hildebrando.framework.util.FechaUtil;

public class ReporteRechazosAction extends SiafaAction{

	private static Log log = LogFactory.getLog(ReporteRechazosAction.class);
	private RptFormatoPagoService rptFormatoPagoManejador;
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response){
		RptRechazosForm forma = (RptRechazosForm) form;
		try {
			getUsuario(forma, request.getSession());			
			log.info(obtenerNombreUsuario(request.getSession())+": Ingresando a pantalla Reporte Rechazos");
			forma.setForward("EXITO");
			
		} catch (Exception e) {
			e.printStackTrace();		
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} finally {
			llenaCombos(forma, request);
		}
		
		return mapping.findForward(forma.getForward());
	}

	/**
	 * generador de reporte rechazados
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 * @throws IOException
	 */
	public ActionForward generaReporteRechazos (ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws FinanMadridException, IOException{
		
		RptRechazosForm forma = (RptRechazosForm) form;
		int anio = 0;
		int mes = 0;
		int diaMes = 0;
		Long mesanio = null;
		String separador = "";
		String cada = "";
		String cadm = "";
		String fechaIni = "";
		String fechaFin = "";
		Date dateIni = null;
		Date dateFin = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		try {
			log.info(obtenerNombreUsuario(request.getSession())+": Generando reporte rechazos");
			
			if(forma.getMes() != null){
				mesanio = forma.getMes();
				separador = mesanio.toString();
				cadm = separador.substring(4, 6);
				cada = separador.substring(0, 4);
				mes = Integer.parseInt(cadm);
				anio = Integer.parseInt(cada);
				diaMes = FechaUtil.obtenerDiaDeMes(mes, anio);
				fechaIni = "01/"+cadm+"/"+cada;
				fechaFin = diaMes+"/"+cadm+"/"+cada;

				try {
					dateIni = sdf.parse(fechaIni);
					dateFin = sdf.parse(fechaFin);
				} catch (ParseException e) {
					e.printStackTrace();
				}
				
				
				response.setHeader("Content-Disposition", "attachment; filename=" + "reporte_rechazos.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("CONTRATO,CLIENTE,OFICINA,FECHA_RECHAZO,FECHA_FIN,DURACION,MOTIVO,OBSERVACION,ASESOR,FORMALIZADOR,USUARIO");				
				for (SqlReporteRechazos conta : rptFormatoPagoManejador.listaBitacoraRechazos(dateIni, dateFin)) {
						out.println(mkRegister(conta));
				}
				out.close();
			}
			forma.setForward(null);
			
		} catch (UserException e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}finally {
			llenaCombos(forma, request);
		}
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * 
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegister(SqlReporteRechazos conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Rechazos...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getContrato()!=null){
				contableTxt.append(conta.getContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCliente()!=null){
				contableTxt.append(conta.getCliente().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getOficina()!=null){
				contableTxt.append(conta.getOficina().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaRechazo()!=null){
				contableTxt.append(conta.getFechaRechazo().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaFinal()!=null){
				contableTxt.append(conta.getFechaFinal().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getDuracion()!=null){
				contableTxt.append(conta.getDuracion().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getMotivo()!=null){
				contableTxt.append(conta.getMotivo().replace (",", ""));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getObservacion()!=null){
				String dictamen = conta.getObservacion();
				dictamen = dictamen.replace("("," ");
				dictamen = dictamen.replace(")"," ");
				
				dictamen = dictamen.replace("+"," ");
				dictamen = dictamen.replace("-"," ");
				dictamen = dictamen.replace("/"," ");
				dictamen = dictamen.replace("%"," ");
				dictamen = dictamen.replace("&"," ");
				

				dictamen = dictamen.replace("#"," ");
				dictamen = dictamen.replace("!"," ");
				dictamen = dictamen.replace("?"," ");
				dictamen = dictamen.replace("“"," ");
				dictamen = dictamen.replace("‘"," "); 

				dictamen = dictamen.replace("~"," ");
				dictamen = dictamen.replace("|"," ");
				dictamen = dictamen.replace("<"," ");
				
				dictamen = dictamen.replace(">"," ");
				dictamen = dictamen.replace("["," ");
				dictamen = dictamen.replace("]"," ");
				
				dictamen = dictamen.replace("{"," ");
				dictamen = dictamen.replace("}"," ");
				
				dictamen = dictamen.replace(":"," ");
				dictamen = dictamen.replace(";"," ");
				dictamen = dictamen.replace("."," ");
				
				dictamen = dictamen.replaceAll("\n","");
				dictamen = dictamen.replaceAll("\r","");
				dictamen = dictamen.replace (",", "");
				contableTxt.append(dictamen);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getAsesor()!=null){
				contableTxt.append(conta.getAsesor());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFormalizador()!=null){
				contableTxt.append(conta.getFormalizador());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getUsuario()!=null){
				contableTxt.append(conta.getUsuario());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Rechazos");
		}
	}
	
	
	
	
	@SuppressWarnings("unchecked")
	private void llenaCombos(RptRechazosForm forma, HttpServletRequest request) {
		try {
			List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
			forma.setPeriodosContables(periodosContables);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
	}
	
	public void setRptFormatoPagoManejador(RptFormatoPagoService rptFormatoPagoManejador) {
		this.rptFormatoPagoManejador = rptFormatoPagoManejador;
	}

}
