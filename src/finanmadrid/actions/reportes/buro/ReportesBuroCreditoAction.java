package finanmadrid.actions.reportes.buro;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.FechaUtil;

import java.io.PrintWriter;
import java.util.ArrayList;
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

import finanmadrid.actions.reportes.ReportesSiafaAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.procesos.reportes.ReportesBuroCreditoService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.procesos.reportes.ReportesBuroForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.SpBuroDiarioFisicaIntf;
import finanmadrid.persistencia.pojo.SpBuroDiarioFisicaXls;
import finanmadrid.persistencia.pojo.SpBuroDiarioMoralIntf;
import finanmadrid.persistencia.pojo.SpBuroDiarioMoralXls;
import finanmadrid.persistencia.pojo.SpBuroMensualFisicaCIBIntf;
import finanmadrid.persistencia.pojo.SpBuroMensualFisicaFNMIntf;
import finanmadrid.persistencia.pojo.SpBuroMensualMoralCIBIntf;
import finanmadrid.persistencia.pojo.SpBuroMensualMoralFNMIntf;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author amarroqu
 * 
 */
public class ReportesBuroCreditoAction extends ReportesSiafaAction {
	private static Log log = LogFactory.getLog(ReportesBuroCreditoAction.class);
	private static String forwardExitoDiario = "EXITO_DIARIO";
	private static String forwardExitoMensual = "EXITO_MENSUAL";
	
	public ReportesBuroCreditoService reporteBuroManejador;
	public CatalogosService catalogosManejador;

	/**
	 * MAR/2014. Implementamos nuevo método para atender las llamadas para la generacion
	 * 			 del Reporte Diario de Buro de Credito.  
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward initDiario(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(obtenerNombreUsuario(request.getSession()) + ": Iniciando pantalla reportes buro de credito...");

		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			saveErrors(request, forma.getErrores());
		} finally {
			forma.setTipoReporte("diario");
			actualizarMenu(forma,request.getSession());
			cargaCombos(forma, request);
			forma.setForward(forwardExitoDiario);
		}
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * MAR/2014. Implementamos nuevo método para atender las llamadas para la generacion
	 * 			 del Reporte Mensual de Buro de Credito.
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward initMensual(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(obtenerNombreUsuario(request.getSession()) + ": Iniciando pantalla reportes buro de credito...");

		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			saveErrors(request, forma.getErrores());
		} finally {
			forma.setTipoReporte("mensual");
			actualizarMenu(forma,request.getSession());
			cargaCombos(forma, request);
			forma.setForward(forwardExitoMensual);
		}
		return mapping.findForward(forma.getForward());
	}

	/**
	 * Método que se ejecuta para la generacion del Reporte Diario de Buro de Credito, en formato Excel (XLS).
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward reporteDiarioXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(obtenerNombreUsuario(request.getSession()) + ": Generando reporte diario de buro de credito formato XLS...");
			forma.setOp("diaXLS");
			String dreporte = forma.getTxtFechaReporte();
			String tpersona = forma.getCboTipoPersona();

			if (TipoPersona.FISICA.getId().toString().equals(tpersona)) {
				List<SpBuroDiarioFisicaXls> xls = reporteBuroManejador.rptBuroFisicasDiario(dreporte, forma.getCboCartera().toString());
				request.getSession().setAttribute("Lista", xls);

			} else if (TipoPersona.MORAL.getId().toString().equals(tpersona)) {
				List<SpBuroDiarioMoralXls> xls = reporteBuroManejador.rptBuroMoralesDiario(dreporte, forma.getCboCartera().toString());
				request.getSession().setAttribute("Lista", xls);
			}
			request.getSession().setAttribute("diaXLS", forma);
			request.getSession().setAttribute("Tpersona", tpersona);
			request.getSession().setAttribute("fecha", dreporte);

		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			saveErrors(request, forma.getErrores());
		} finally {
			actualizarMenu(forma,request.getSession());
			cargaCombos(forma, request);
			forma.setForward(forwardExitoDiario);
		}
		return mapping.findForward(forma.getForward());
	}

	/**
	 * Método que se ejecuta para la generacion del Reporte Diario de Buro de Credito, en formato INTF (txt).
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward reporteDiarioINTF(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(obtenerNombreUsuario(request.getSession()) + ": Generando reporte diario de buro de credito formato INTF...");
			forma.setOp("diaINTF");
			String dreporte = forma.getTxtFechaReporte();
			String tpersona = forma.getCboTipoPersona();

			if (TipoPersona.FISICA.getId().toString().equals(tpersona)) {
				List<SpBuroDiarioFisicaIntf> xls = reporteBuroManejador.rptBuroFisicasDiarioIntf(dreporte, forma.getCboCartera().toString());
				request.getSession().setAttribute("Lista", xls);

			} else if (TipoPersona.MORAL.getId().toString().equals(tpersona)) {
				List<SpBuroDiarioMoralIntf> xls = reporteBuroManejador.rptBuroMoralesDiarioIntf(dreporte, forma.getCboCartera().toString());
				request.getSession().setAttribute("Lista", xls);
			}
			
			request.getSession().setAttribute("diaINTF", forma);
			request.getSession().setAttribute("Tpersona", tpersona);
			request.getSession().setAttribute("fecha", dreporte);

		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			saveErrors(request, forma.getErrores());
		} finally {
			actualizarMenu(forma,request.getSession());
			cargaCombos(forma, request);
			forma.setForward(forwardExitoDiario);
		}
		return mapping.findForward(forma.getForward());
	}

	/**
	 * MAR/2014. Método que se ejecuta para la generacion del Reporte Mensual de Buro de Credito, en formato Excel (XLS).
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public void reporteMensualXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
//		ReportesBuroForm forma = (ReportesBuroForm) form;
//		try {
//			getUsuario(forma, request.getSession());
//			log.info(obtenerNombreUsuario(request.getSession()) + ": Generando reporte mensual de buro de credito formato XLS...");
//			
//			forma.setOp("menXLS");
//			
//			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
//						
//			Date fecReporte = FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo());
//			String tpersona = forma.getCboTipoPersona();
//
//			if (TipoPersona.FISICA.getId().toString().equals(tpersona)) {
//				if(TipoCarteras.FINANMADRID.getIdCartera().compareTo(forma.getCboCartera()) == 0){
//					List<SpBuroMensualFisicaFNMXls> xlsList = reporteBuroManejador.rptBuroMensualFisicasFnmXLS(fecReporte,forma.getCboCartera().toString());
//					ReporteMensualFisicasFnmXLS xls=new ReporteMensualFisicasFnmXLS(xlsList);
//					try {
//						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasFNM");
//					} catch (Exception e) {
//						e.printStackTrace();
//					}	
//				} else{
//					List<SpBuroMensualFisicaCIBXls> xlsList = reporteBuroManejador.rptBuroMensualFisicasCibXLS(fecReporte,forma.getCboCartera().toString());
//					ReporteMensualFisicasCibXLS xls=new ReporteMensualFisicasCibXLS(xlsList);
//					try {
//						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasFisicasCIB");
//					} catch (Exception e) {
//						e.printStackTrace();
//					}	
//				}
//				
//			} else if (TipoPersona.MORAL.getId().toString().equals(tpersona)) {
//				if(TipoCarteras.FINANMADRID.getIdCartera().compareTo(forma.getCboCartera()) == 0){
//					List<SpBuroMensualMoralFNMXls> xlsList = reporteBuroManejador.rptBuroMensualMoralesFnmXLS(fecReporte, forma.getCboCartera().toString());
//					
//					ReporteMensualMoralesFnmXLS xls=new ReporteMensualMoralesFnmXLS(xlsList);
//					try {
//						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasMoralesFNM");
//					} catch (Exception e) {
//						e.printStackTrace();
//					}	
//				} else {
//					List<SpBuroMensualMoralCIBXls> xlsList = reporteBuroManejador.rptBuroMoralesMensualXlsCIB(fecReporte, forma.getCboCartera().toString());
//					
//					ReporteMensualMoralesCibXLS xls=new ReporteMensualMoralesCibXLS(xlsList);
//					try {
//						xls.generarExcel(request, response, "", "","ReporteBuroMensualPersonasMoralesCIB");
//					} catch (Exception e) {
//						e.printStackTrace();
//					}	
//				}				
//
//			}
//			request.getSession().setAttribute("menXLS", forma);
//			request.getSession().setAttribute("Tpersona", tpersona);
//			request.getSession().setAttribute("fecha", fecReporte);
//
//		} catch (Exception e) {
//			SiafaHandlerException.handler(e, forma);
//			saveErrors(request, forma.getErrores());
//		} finally {
//			forma.setTipoReporte("mensual");
//			forma.setForward(forwardExitoMensual);
//			actualizarMenu(forma,request.getSession());
//			cargaCombos(forma, request);			
//	
//		}
		//return mapping.findForward(forma.getForward());
	}

	/**
	 * MAR/2014. Método que se ejecuta para la generacion del Reporte Mensual de Buro de Credito, en formato INTF (txt).
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward reporteMensualINTF(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		
		String cadena = "";
		String linea = "";
		
		try {
			getUsuario(forma, request.getSession());
			log.info(obtenerNombreUsuario(request.getSession()) + ": Generando reporte mensual de buro de credito formato INTF...");

			forma.setOp("menINTF");
			
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
			
			Date fecReporte = FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo());
			String tpersona = forma.getCboTipoPersona();

			if (TipoPersona.FISICA.getId().toString().equals(tpersona)) {
				if(Propietario.FINANMADRID.getId().compareTo(forma.getCboCartera()) == 0){
					List<SpBuroMensualFisicaFNMIntf> intf = reporteBuroManejador.rptBuroFisicasMensualIntfFNM(fecReporte,forma.getCboCartera().toString());
					
					response.setContentType("text/plain");
					response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasFNMIntf.txt");
					
					try {
						PrintWriter out = response.getWriter();

						for (SpBuroMensualFisicaFNMIntf elem : intf) {
							linea = elem.getLinea();
							cadena = cadena.concat(linea);
						}

						out.println(cadena);
						out.close();
					} catch (Exception e) {
						Logger.log(Logger.ERROR, "txt: " + e.toString());
					}
					
				} else{
					List<SpBuroMensualFisicaCIBIntf> intf = reporteBuroManejador.rptBuroFisicasMensualIntfCIB(fecReporte,forma.getCboCartera().toString());

					response.setContentType("text/plain");
					response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasCIBIntf.txt");
					
					try {
						PrintWriter out = response.getWriter();

						for (SpBuroMensualFisicaCIBIntf elem : intf) {
							linea = elem.getLinea();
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
					List<SpBuroMensualMoralFNMIntf> intf = reporteBuroManejador.rptBuroMoralesMensualIntfFNM(fecReporte, forma.getCboCartera().toString());
					//request.getSession().setAttribute("Lista", intf);
					
					response.setContentType("text/plain");
					response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasMoralesFNMIntf.txt");
					
					try{
						PrintWriter out = response.getWriter();

						for (SpBuroMensualMoralFNMIntf elem : intf) {
							linea = elem.getCampo();
							cadena = cadena.concat(linea).concat("\n");
						}

						out.println(cadena);
						out.close();
					} catch(Exception e){
						Logger.log(Logger.ERROR, "txt: " + e.toString());
					}
					
				} else{
					List<SpBuroMensualMoralCIBIntf> intf = reporteBuroManejador.rptBuroMoralesMensualIntfCIB(fecReporte, forma.getCboCartera().toString());
					//request.getSession().setAttribute("Lista", intf);
					
					response.setContentType("text/plain");
					response.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasMoralesCIBIntf.txt");
					
					try{
						PrintWriter out = response.getWriter();

						for (SpBuroMensualMoralCIBIntf elem : intf) {
							linea = elem.getCampo();
							cadena = cadena.concat(linea).concat("\n");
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

		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			saveErrors(request, forma.getErrores());
		} finally {
			forma.setTipoReporte("mensual");
			forma.setForward(forwardExitoMensual);
			actualizarMenu(forma,request.getSession());
			cargaCombos(forma, request);
			
		}
		return mapping.findForward(forma.getForward());
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward limpiar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		try {
			getUsuario(forma, request.getSession());
			forma.setCboTipoPersona("");
		} catch (Exception e) {
			SiafaHandlerException.handler(e, forma);
			saveErrors(request, forma.getErrores());
		} finally {
			actualizarMenu(forma,request.getSession());
			cargaCombos(forma, request);
		}
		return mapping.findForward(forma.getForward());
	}

	/**
	 * 
	 * @param forma
	 * @param request
	 */
	@SuppressWarnings("unchecked")
	private void cargaCombos(ReportesBuroForm forma, HttpServletRequest request) {
		log.debug("Cargando combos de pantalla reportes buro de credito...");
		try {
			
			forma.setLstCartera(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));
			
			
			// Cargamos combos para la vista de Reportes de Buró Diario y Mensual.
			List<NombreValor> listaDatos = new ArrayList<NombreValor>();
			listaDatos.add(new NombreValor(SiafaConstantes.TipoPersona.FISICA.name(), SiafaConstantes.TipoPersona.FISICA.getId()));
			listaDatos.add(new NombreValor(SiafaConstantes.TipoPersona.MORAL.name(), SiafaConstantes.TipoPersona.MORAL.getId()));
			forma.setLstTipoPersona(listaDatos);
			
			if("mensual".equals(forma.getTipoReporte()))
			{
				// Para los reportes mensuales solo se muestran las opciones Finanmadrid y CI Banco
//				forma.setLstCartera(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("descripcion"), true, "idPropietario", TipoCarteras.FINANMADRID.getIdCartera(),TipoCarteras.CIBANCO.getIdCartera()));
				forma.setLstCartera(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("descripcion"), true, "idPropietario", Propietario.FINANMADRID.getId(), Propietario.CIBANCO.getId()));
				

				// Si se tiene que cargar los combos para el Reporte Mensual
				// se debe carga el combo de periodos
				List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
				forma.setPeriodosContables(periodosContables);
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, forma);
			saveErrors(request, forma.getErrores());
		}
	}

	public void setReporteBuroManejador(ReportesBuroCreditoService reporteBuroManejador) {
		this.reporteBuroManejador = reporteBuroManejador;
	}

	public void setCatalogosManejador(CatalogosService catalogosManejador) {
		this.catalogosManejador = catalogosManejador;
	}

}