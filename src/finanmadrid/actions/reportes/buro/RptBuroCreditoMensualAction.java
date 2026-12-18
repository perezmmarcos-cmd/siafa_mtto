package finanmadrid.actions.reportes.buro;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.FechaUtil;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.reportes.comercial.ReportesBuroCreditoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.reportes.ReportesBuroForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcCiIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcCiXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcFmIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenBcFmXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiIntfPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenCiXlsPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmIntfPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenFmXlsPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpCiIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpCiIntfPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpCiXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpCiXlsPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpFmIntfPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpFmIntfPm;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpFmXlsPf;
import finanmadrid.persistencia.pojo.reportes.RptBuroMenIpFmXlsPm;
import finanmadrid.xls.procesos.reportes.ReporteMensualFisicasBcCibXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualFisicasBcFnmXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualFisicasCibXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualFisicasFnmXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualFisicasIpCibXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualFisicasIpFnmXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualMoralesCibXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualMoralesFnmXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualMoralesIpCibXLS;
import finanmadrid.xls.procesos.reportes.ReporteMensualMoralesIpFnmXLS;

/**
 * Controlador de pantalla "Reportes Buro de Credito"
 * 
 * Responsable: Crédito
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class RptBuroCreditoMensualAction extends MenuSiafaAction {
	{log = LogFactory.getLog(RptBuroCreditoDiarioAction.class);}
	
	public ReportesBuroCreditoService reporteBuroManejador;

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		
		if ("reporteMensualXLS".equals(forma.getSubOp())) {
			reporteMensualXLS(mapping, forma, request, response);
		} else if ("reporteMensualINTF".equals(forma.getSubOp())) {
			reporteMensualINTF(mapping, forma, request, response);
		}
	}
	

	/**
	 * MAR/2014. Método que se ejecuta para la generacion del Reporte Mensual de Buro de Credito, en formato Excel (XLS).
	 * 
	 */
	private void reporteMensualXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReportesBuroForm forma = (ReportesBuroForm) form;
			
			forma.setOp("menXLS");
			 
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
						
			Date fecReporte = FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo());
			String tpersona = forma.getCboTipoPersona();

			if (TipoPersona.FISICA.getId().toString().equals(tpersona)) {
				if(Propietario.FINANMADRID.getId().compareTo(forma.getCboCartera()) == 0){
					List<RptBuroMenFmXlsPf> xlsList = reporteBuroManejador.rptBuroMensualFisicasFnmXLS(catPeriodosContables.getIdPeriodo());
//					List<SpBuroMensualFisicaFNMXls> xlsList = reporteBuroManejador.rptBuroMensualFisicasFnmXLS(fecReporte,forma.getCboCartera().toString());
					ReporteMensualFisicasFnmXLS xls=new ReporteMensualFisicasFnmXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasFNM");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				} else if(forma.getCboCartera().equals(40L)){
					List<RptBuroMenBcFmXlsPf> xlsList = reporteBuroManejador.rptBuroMensualFisicasBcFnmXLS(catPeriodosContables.getIdPeriodo());
					ReporteMensualFisicasBcFnmXLS xls=new ReporteMensualFisicasBcFnmXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasBcFNM");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				} else if(forma.getCboCartera().equals(39L)){
					List<RptBuroMenBcCiXlsPf> xlsList = reporteBuroManejador.rptBuroMensualFisicasBcCIXLS(catPeriodosContables.getIdPeriodo());
					ReporteMensualFisicasBcCibXLS xls=new ReporteMensualFisicasBcCibXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasBcCIB");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				} else if(forma.getCboCartera().equals(42L)){
					List<RptBuroMenIpFmXlsPf> xlsList = reporteBuroManejador.rptBuroMensualFisicasIpFnmXLS(catPeriodosContables.getIdPeriodo());
					ReporteMensualFisicasIpFnmXLS xls=new ReporteMensualFisicasIpFnmXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasIpaFNM");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				} else if(forma.getCboCartera().equals(41L)){
					List<RptBuroMenIpCiXlsPf> xlsList = reporteBuroManejador.rptBuroMensualFisicasIpCiXLS(catPeriodosContables.getIdPeriodo());
					ReporteMensualFisicasIpCibXLS xls=new ReporteMensualFisicasIpCibXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasIpaCIB");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				} else{
					List<RptBuroMenCiXlsPf> xlsList = reporteBuroManejador.rptBuroMensualFisicasCIXLS(catPeriodosContables.getIdPeriodo());
					//List<SpBuroMensualFisicaCIBXls> xlsList = reporteBuroManejador.rptBuroMensualFisicasCibXLS(fecReporte,forma.getCboCartera().toString());
					ReporteMensualFisicasCibXLS xls=new ReporteMensualFisicasCibXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasCIB");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				}
				
			} else if (TipoPersona.MORAL.getId().toString().equals(tpersona)) {
				if(Propietario.FINANMADRID.getId().compareTo(forma.getCboCartera()) == 0){
					List<RptBuroMenFmXlsPm> xlsList = reporteBuroManejador.rptBuroMensualMoralesFnmXLS(catPeriodosContables.getIdPeriodo());
					//List<SpBuroMensualMoralFNMXls> xlsList = reporteBuroManejador.rptBuroMensualMoralesFnmXLS(fecReporte, forma.getCboCartera().toString());
					
					ReporteMensualMoralesFnmXLS xls=new ReporteMensualMoralesFnmXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasMoralesFNM");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				} else if(forma.getCboCartera().equals(42L)){
					List<RptBuroMenIpFmXlsPm> xlsList = reporteBuroManejador.rptBuroMensualMoralesIpFnmXLS(catPeriodosContables.getIdPeriodo());
					ReporteMensualMoralesIpFnmXLS xls=new ReporteMensualMoralesIpFnmXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasIpaFNM");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				} else if(forma.getCboCartera().equals(41L)){
					List<RptBuroMenIpCiXlsPm> xlsList = reporteBuroManejador.rptBuroMensualMoralesIpCIXLS(catPeriodosContables.getIdPeriodo());
					ReporteMensualMoralesIpCibXLS xls=new ReporteMensualMoralesIpCibXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasIpaCIB");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				} else {
					List<RptBuroMenCiXlsPm> xlsList = reporteBuroManejador.rptBuroMensualMoralesCIXLS(catPeriodosContables.getIdPeriodo());
					//List<SpBuroMensualMoralCIBXls> xlsList = reporteBuroManejador.rptBuroMoralesMensualXlsCIB(fecReporte, forma.getCboCartera().toString());
					
					ReporteMensualMoralesCibXLS xls = new ReporteMensualMoralesCibXLS(xlsList);
					try {
						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasMoralesCIB");
					} catch (Exception e) {
						e.printStackTrace();
					}	
				}				

			}
			request.getSession().setAttribute("menXLS", forma);
			request.getSession().setAttribute("Tpersona", tpersona);
			request.getSession().setAttribute("fecha", fecReporte);

	}

	/**
	 * MAR/2014. Método que se ejecuta para la generacion del Reporte Mensual de Buro de Credito, en formato INTF (txt).
	 * 
	 */
	public ActionForward reporteMensualINTF(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		
		String cadena = "";
		String linea = "";
		

		forma.setOp("menINTF");
		
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
		
		Date fecReporte = FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo());
		String tpersona = forma.getCboTipoPersona();

		if (TipoPersona.FISICA.getId().toString().equals(tpersona)) {
			if(Propietario.FINANMADRID.getId().compareTo(forma.getCboCartera()) == 0){
				//List<SpBuroMensualFisicaFNMIntf> intf = reporteBuroManejador.rptBuroFisicasMensualIntfFNM(fecReporte,forma.getCboCartera().toString());
				
				List<RptBuroMenFmIntfPf> intf = reporteBuroManejador.rptBuroMensualFisicasFnmIntf(catPeriodosContables.getIdPeriodo());
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasFNMIntf.txt");
				
				try {
					PrintWriter out = response.getWriter();

					for (RptBuroMenFmIntfPf elem : intf) {
						linea = elem.getCadenaIntf();
						cadena = cadena.concat(linea);
					}

					out.println(cadena);
					out.close();
				} catch (Exception e) {
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}
				
			}else if(forma.getCboCartera().equals(40L)){
				
				List<RptBuroMenBcFmIntfPf> intf = reporteBuroManejador.rptBuroMensualFisicasBcFnmIntf(catPeriodosContables.getIdPeriodo());
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasBcFNMIntf.txt");
				
				try {
					PrintWriter out = response.getWriter();

					for (RptBuroMenBcFmIntfPf elem : intf) {
						linea = elem.getCadenaIntf();
						cadena = cadena.concat(linea);
					}

					out.println(cadena);
					out.close();
				} catch (Exception e) {
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}
				
			}else if(forma.getCboCartera().equals(39L)){
				
				List<RptBuroMenBcCiIntfPf> intf = reporteBuroManejador.rptBuroMensualFisicasBcCIIntf(catPeriodosContables.getIdPeriodo());
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasBcCiIntf.txt");
				
				try {
					PrintWriter out = response.getWriter();

					for (RptBuroMenBcCiIntfPf elem : intf) {
						linea = elem.getCadenaIntf();
						cadena = cadena.concat(linea);
					}

					out.println(cadena);
					out.close();
				} catch (Exception e) {
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}
				
			}else if(forma.getCboCartera().equals(42L)){
				
				List<RptBuroMenIpFmIntfPf> intf = reporteBuroManejador.rptBuroMensualFisicasIpFnmIntf(catPeriodosContables.getIdPeriodo());
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasIpFNMIntf.txt");
				
				try {
					PrintWriter out = response.getWriter();

					for (RptBuroMenIpFmIntfPf elem : intf) {
						linea = elem.getCadenaIntf();
						cadena = cadena.concat(linea);
					}

					out.println(cadena);
					out.close();
				} catch (Exception e) {
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}
				
			}else if(forma.getCboCartera().equals(41L)){
				
				List<RptBuroMenIpCiIntfPf> intf = reporteBuroManejador.rptBuroMensualFisicasIpCiIntf(catPeriodosContables.getIdPeriodo());
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasIpCiIntf.txt");
				
				try {
					PrintWriter out = response.getWriter();

					for (RptBuroMenIpCiIntfPf elem : intf) {
						linea = elem.getCadenaIntf();
						cadena = cadena.concat(linea);
					}

					out.println(cadena);
					out.close();
				} catch (Exception e) {
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}
				
			}else{
				//List<SpBuroMensualFisicaCIBIntf> intf = reporteBuroManejador.rptBuroFisicasMensualIntfCIB(fecReporte,forma.getCboCartera().toString());
				List<RptBuroMenCiIntfPf> intf = reporteBuroManejador.rptBuroMensualFisicasCIIntf(catPeriodosContables.getIdPeriodo());

				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasCIBIntf.txt");
				
				try {
					PrintWriter out = response.getWriter();

					for (RptBuroMenCiIntfPf elem : intf) {
						linea = elem.getCadenaIntf();
						cadena = cadena.concat(linea);
					}

					out.println(cadena);
					out.close();
				} catch (Exception e) {
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}

			}				

		} else if (TipoPersona.MORAL.getId().toString().equals(tpersona)) {
			if(Propietario.FINANMADRID.getId().compareTo(forma.getCboCartera()) == 0){
				//List<SpBuroMensualMoralFNMIntf> intf = reporteBuroManejador.rptBuroMoralesMensualIntfFNM(fecReporte, forma.getCboCartera().toString());
				List<RptBuroMenFmIntfPm> intf = reporteBuroManejador.rptBuroMensualMoralesFnmIntf(catPeriodosContables.getIdPeriodo());
				//request.getSession().setAttribute("Lista", intf);
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasMoralesFNMIntf.txt");
				
				try{
					PrintWriter out = response.getWriter();

					for (RptBuroMenFmIntfPm elem : intf) {
						if(elem.getIdOper() == -1){
							linea = elem.getSegmentoInicial();
							cadena = cadena.concat(linea).concat("\r\n");
						}else if(elem.getIdOper() == 999999){
							linea = elem.getSegmentoInicial();
							cadena = cadena.concat(linea);
						}else{
							if(elem.getSegmentoAcc() != null){
								linea = elem.getSegmentoInicial().concat(elem.getSegmentoAcc().concat("\r\n").concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe())));
								cadena = cadena.concat(linea).concat("\r\n");
							}else{
								linea = elem.getSegmentoInicial().concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe()));
								cadena = cadena.concat(linea).concat("\r\n");
							}
						}

					}

					out.println(cadena);
					out.close();
				} catch(Exception e){
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}
				
			} else if(forma.getCboCartera().equals(42L)){
				
				List<RptBuroMenIpFmIntfPm> intf = reporteBuroManejador.rptBuroMensualMoralesIpFnmIntf(catPeriodosContables.getIdPeriodo());
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasMoralesFNMIntf.txt");
				
				try{
					PrintWriter out = response.getWriter();

					for (RptBuroMenIpFmIntfPm elem : intf) {
						if(elem.getIdOper() == -1){
							linea = elem.getSegmentoInicial();
							cadena = cadena.concat(linea).concat("\r\n");
						}else if(elem.getIdOper() == 999999){
							linea = elem.getSegmentoInicial();
							cadena = cadena.concat(linea);
						}else{
							if(elem.getSegmentoAcc() != null){
								linea = elem.getSegmentoInicial().concat(elem.getSegmentoAcc().concat("\r\n").concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe())));
								cadena = cadena.concat(linea).concat("\r\n");
							}else{
								linea = elem.getSegmentoInicial().concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe()));
								cadena = cadena.concat(linea).concat("\r\n");
							}
						}

					}

					out.println(cadena);
					out.close();
				} catch(Exception e){
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}				
				
			} else if(forma.getCboCartera().equals(41L)){
				
				List<RptBuroMenIpCiIntfPm> intf = reporteBuroManejador.rptBuroMensualMoralesIpCiIntf(catPeriodosContables.getIdPeriodo());
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasMoralesFNMIntf.txt");
				
				try{
					PrintWriter out = response.getWriter();

					for (RptBuroMenIpCiIntfPm elem : intf) {
						if(elem.getIdOper() == -1){
							linea = elem.getSegmentoInicial();
							cadena = cadena.concat(linea).concat("\r\n");
						}else if(elem.getIdOper() == 999999){
							linea = elem.getSegmentoInicial();
							cadena = cadena.concat(linea);
						}else{
							if(elem.getSegmentoAcc() != null){
								linea = elem.getSegmentoInicial().concat(elem.getSegmentoAcc().concat("\r\n").concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe())));
								cadena = cadena.concat(linea).concat("\r\n");
							}else{
								linea = elem.getSegmentoInicial().concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe()));
								cadena = cadena.concat(linea).concat("\r\n");
							}
						}

					}

					out.println(cadena);
					out.close();
				} catch(Exception e){
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}					
				
			} else{
				List<RptBuroMenCiIntfPm> intf = reporteBuroManejador.rptBuroMensualMoralesCIIntf(catPeriodosContables.getIdPeriodo());
				//List<SpBuroMensualMoralCIBIntf> intf = reporteBuroManejador.rptBuroMoralesMensualIntfCIB(fecReporte, forma.getCboCartera().toString());
				//request.getSession().setAttribute("Lista", intf);
				
				response.setContentType("text/plain");
				response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasMoralesCIBIntf.txt");
				
				try{
					PrintWriter out = response.getWriter();

					for (RptBuroMenCiIntfPm elem : intf) {
						if(elem.getIdOper() == -1){
							linea = elem.getSegmentoInicial();
							cadena = cadena.concat(linea);
							//cadena = cadena.concat(linea).concat("\r\n");
						}else if(elem.getIdOper() == 999999){
							linea = elem.getSegmentoInicial();
							cadena = cadena.concat(linea);
						}else{
							if(elem.getSegmentoAcc() != null){
								linea = elem.getSegmentoInicial().concat(elem.getSegmentoAcc().concat("\r\n").concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe())));
								cadena = cadena.concat(linea).concat("\r\n");
							}else{
								linea = elem.getSegmentoInicial().concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe()));
								cadena = cadena.concat(linea).concat("\r\n");
							}							
							
							//linea = elem.getSegmentoInicial().concat(elem.getSegmentoAcc().concat(elem.getSegmentoCr().concat(elem.getSegmentoDe())));
							//cadena = cadena.concat(linea);
							
							//linea = elem.getSegmentoInicial().concat(elem.getSegmentoAcc().concat("\r\n").concat(elem.getSegmentoCr().concat("\r\n").concat(elem.getSegmentoDe())));
							//cadena = cadena.concat(linea).concat("\r\n");
						}
					}

					out.println(cadena);
					out.close();
				} catch(Exception e){
					Logger.log(Logger.ERROR, "txt: " + e.toString());
				}
			}
			
		}

		request.getSession().setAttribute("menINTF", forma);
		request.getSession().setAttribute("Tpersona", tpersona);
		request.getSession().setAttribute("fecha", fecReporte);

		return mapping.findForward(forma.getForward());
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#limpiar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void limpiar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException {
		ReportesBuroForm forma = (ReportesBuroForm) form;

		forma.setCboTipoPersona("");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReportesBuroForm forma = (ReportesBuroForm) form;
			forma.setLstCartera(getCatalogosService().
					getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));

			
			// Cargamos combos para la vista de Reportes de Buró Diario y Mensual.
			List<NombreValor> listaDatos = new ArrayList<NombreValor>();
			listaDatos.add(new NombreValor(SiafaConstantes.TipoPersona.FISICA.name(), SiafaConstantes.TipoPersona.FISICA.getId()));
			listaDatos.add(new NombreValor(SiafaConstantes.TipoPersona.MORAL.name(), SiafaConstantes.TipoPersona.MORAL.getId()));
			forma.setLstTipoPersona(listaDatos);
			
//			if("mensual".equals(forma.getTipoReporte())) {
				// Para los reportes mensuales solo se muestran las opciones Finanmadrid y CI Banco
				forma.setLstCartera(getCatalogosService().getCatalogoComoClaveDescripcion(
						FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("descripcion"), 
							true, "idPropietario", Propietario.FINANMADRID.getId(),Propietario.CIBANCO.getId(),39L,40L,41L,42L));
				
				// Si se tiene que cargar los combos para el Reporte Mensual
				// se debe carga el combo de periodos
				List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
				forma.setPeriodosContables(periodosContables);

//			}
	}
	

	public void setReporteBuroManejador(ReportesBuroCreditoService reporteBuroManejador) {
		this.reporteBuroManejador = reporteBuroManejador;
	}


}