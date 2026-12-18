package finanmadrid.actions.contabilidad;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.ConstantesContable.MapeoCatProcesos;
import finanmadrid.constantes.ReportesConstantes.PantallasReportes;
import finanmadrid.constantes.ReportesConstantes.TipoArchivo;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.contabilidad.ExtraccionContableService;
import finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.contabilidad.ExtraccionContableForm;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.CatTiposCobro;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.SqlConsultaMapeoFallido;
import finanmadrid.xls.contables.GeneraContablesXLS;
import finanmadrid.xml.xmlContabilidad.com.xml2cpp.config.LineType;
import finanmadrid.xml.xmlContabilidad.com.xml2cpp.config.makeXmlContabilidad;
/**
 * Controla la extraccion de contabilidad en sus diferentes formatos
 * 
 * 
 * @author jbalderas
 * @version inicial
 * 
 * @author amarroqu
 * @version 20130109 - Se modifica de SiafaBaseAction a SiafaAction. Se reestructura la generacion de reportes.
 *
 */
public class ExtraccionContableAction extends SiafaAction {
	private static Log log = LogFactory.getLog(ExtraccionContableAction.class);
	
	protected Propietario propietario;
	protected ExtraccionContableService extraccionContableManejador;
	protected ReportesContabilidadService reportesContabilidadManejador;
	
	/**
	 * Inicializa pantalla 
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("EXTRACCION_CONTABLE","INCIO");
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() +": Ingresando a Generacion de contables");
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
			registrarMensajes(request, forma.getMensajes());
		} 
		tiempo.imprimir();
		return mapping.findForward(forma.getForward()); 
	}
	
	
	
	/**
	 * Genera Reporte Contable en formato XML  
	 */
	public ActionForward generarContableXML(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("EXTRACCION_CONTABLE","CONSULTAR");
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr()+ ": Generando archivo XML contables");
			
			ContableRptBean contableRptBean = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());
			List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContableTXT(forma.getCboCartera(),contableRptBean,forma.getCveTipoPersnoa(),forma.getConsumoComercialCombo());
			List<LineType> lines = new ArrayList<LineType>();
			
			for (VwLayoutContables conta : vwLayoutContables) {
				lines.add(conta.parse2LineType());
			}			
			
			response.setHeader("Content-Disposition", "attachment; filename=" + reportesContabilidadManejador.mkFileName(contableRptBean, "xml"));
			response.setContentType("text/plain");
			
			PrintWriter out = response.getWriter();
			makeXmlContabilidad.makeXml(lines, out);
			out.close();
			forma.setForward(null);
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma, request);
			registrarMensajes(request, forma.getMensajes());
		}
		
		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		}else {
			return null;
		}			
	}
	
	
	/**
	 * Genera Reporte Contable en formato XLS
	 */
	public ActionForward generarContableXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("EXTRACCION_CONTABLE","CONSULTAR");
		try {
			
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr()+ ": Generando archivo XLS contables");
			
			if(MapeoCatProcesos.TRASPASO_QUITA.getId().equals(forma.getCboTipoProceso()) || MapeoCatProcesos.TRASPASO_CASTIGO.getId().equals(forma.getCboTipoProceso()) || 
					MapeoCatProcesos.TRASPASO_ELIMINACION.getId().equals(forma.getCboTipoProceso()) || MapeoCatProcesos.TRASPASO_ROBO_IDENTIDAD.getId().equals(forma.getCboTipoProceso())) {
				

				ContableRptBean contableRptBean = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());
				List<SqlConsultaMapeoFallido> lstactividades = extraccionContableManejador.queryLayoutContableMapeo(forma.getCboCartera(), contableRptBean,forma.getCveTipoPersnoa(),false ,true,forma.getConsumoComercialCombo());

				CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());
		
				String fechaFinMes = obtenerFechaFinMes(forma.getCboPeriodo());
				Long consecutivoRenglon = 1L;
				Long conteoTreceElementos = SiafaConstantes.CERO_LONG;
				String impresionTexto = ""; 
				
				response.setHeader("Content-Disposition", "attachment; filename=" +catProcesos.getDescripcion()+".csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("PERIODO,FECHA_CONTABLE,NUMERO_CONTRATO,CUENTA_CIBANCO,CONCEPTO,IMPORTE,NATURALEZA,DESCRIPCION,FECHA_GESTION");				

				
				for (SqlConsultaMapeoFallido conta : lstactividades) {
					for (Long i = 1L; i <= ConstantesContable.CONCEPTOS_FALLIDOS_TXT_SCI_CONTEO_TOTAL; i++) {
						conteoTreceElementos = i;
						
						impresionTexto = extraccionContableManejador.cargarArchivoSCIPruebaMapeadoParaCsv(conta,null,consecutivoRenglon,fechaFinMes,conteoTreceElementos);
						
						if(impresionTexto !=null) {
							if(!"".equals(impresionTexto)) {
								out.println(mkRegister(impresionTexto));
								consecutivoRenglon++;
							}
						}
					}
				}
				out.close();
				
				
				
			}else{
				
				ContableRptBean contableRptBean = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());
				
				List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContableTXT(forma.getCboCartera(), contableRptBean,forma.getCveTipoPersnoa(),forma.getConsumoComercialCombo());
				if (!vwLayoutContables.isEmpty()) {
					GeneraContablesXLS xls = new GeneraContablesXLS(vwLayoutContables);
					String fileName = reportesContabilidadManejador.mkFileName(contableRptBean, "");
					xls.generarExcel(request, response, "", "",fileName);
				} else {
					throw new ValidationException("error.validacion","No existen registros para generar reporte.");
				}
					
			}
			
			
			
			

			forma.setForward(null);
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
		}
		
		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		} else {
			return null;
		}
		
	}
	
	/**
	 * Genera Reporte Contabl en formato TXT
	 */
	public ActionForward generarContableTXT(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("EXTRACCION_CONTABLE_CIBANCO","CONSULTAR");
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Generando archivo TXT contables");
			
			ContableRptBean vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());			
			
			if(MapeoCatProcesos.TRASPASO_QUITA.getId().equals(forma.getCboTipoProceso()) || MapeoCatProcesos.TRASPASO_CASTIGO.getId().equals(forma.getCboTipoProceso()) || 
					MapeoCatProcesos.TRASPASO_ELIMINACION.getId().equals(forma.getCboTipoProceso()) || MapeoCatProcesos.TRASPASO_ROBO_IDENTIDAD.getId().equals(forma.getCboTipoProceso())) {
				
				List<SqlConsultaMapeoFallido> lstactividades = extraccionContableManejador.queryLayoutContableMapeo(forma.getCboCartera(), vo,forma.getCveTipoPersnoa(),false ,true,forma.getConsumoComercialCombo());

				CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());

				reportesContabilidadManejador.mkFileName(vo, "txt");
				response.setHeader("Content-Disposition", "attachment; filename=" + (catProcesos.getNomArchivo().substring(0, 4)+"_Test.txt"));
				response.setContentType("text/plain");
				PrintWriter out = response.getWriter();
				String fechaFinMes = obtenerFechaFinMes(forma.getCboPeriodo());
				Long consecutivoRenglon = 1L;
				Long conteoTreceElementos = SiafaConstantes.CERO_LONG;
				
				String impresionTexto = ""; 
				for (SqlConsultaMapeoFallido conta : lstactividades) {
					for (Long i = 1L; i <= ConstantesContable.CONCEPTOS_FALLIDOS_TXT_SCI_CONTEO_TOTAL; i++) {
						conteoTreceElementos = i;
						
						impresionTexto = extraccionContableManejador.cargarArchivoSCIPruebaMapeado(conta,null,consecutivoRenglon,fechaFinMes,conteoTreceElementos);
						
						if(impresionTexto !=null) {
							if(!"".equals(impresionTexto)) {
								out.println(impresionTexto);
								consecutivoRenglon++;
							}
						}
						
						
					}
				}
				out.close();
				
				
				
			}else{
				
				List<VwLayoutContables> lstactividades = extraccionContableManejador.queryLayoutContableTXT(forma.getCboCartera(), vo,forma.getCveTipoPersnoa(),forma.getConsumoComercialCombo());
				response.setHeader("Content-Disposition", "attachment; filename=" + reportesContabilidadManejador.mkFileName(vo, "txt"));
				response.setContentType("text/plain");
				PrintWriter out = response.getWriter();
				for (VwLayoutContables conta : lstactividades) {
					out.println(extraccionContableManejador.mkRegister(conta));
				}
				out.close();
					
			}
			
			
			
			forma.setForward(null);
			tiempo.imprimir();
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
			registrarMensajes(request, forma.getMensajes());
		}
		
		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		}else {
			return null;
		}
	}
	
	
	protected void llenaCombos(ExtraccionContableForm forma,HttpServletRequest request) {
		RegistroTiempos tiempo = new RegistroTiempos("EXTRACCION_CONTABLE","CARGAR_COMBOS");
		try {
			if (Propietario.CIBANCO.equals(propietario)) {
//				forma.setLstCartera((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario"), false, "idPropietario", TipoCarteras.FINANMADRID.getIdCartera()));
				forma.setLstCartera((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario"), false, "idPropietario", Propietario.FINANMADRID.getId()));
			}
			
			forma.setConsmoComercialList(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion"));
			forma.setTipoPersonaList(getCatalogosService().getCatalogoComoClaveDescripcion(CatPersonas.class, "tipoPersona", "descripcion"));
			forma.setLstPeriodos((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
			forma.setLstProcesos((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatProcesos.class, "idProceso", "descripcion", Order.asc("descripcion")));			
			if (forma.getCboTipoProceso() != null){
				forma.setLstTransaccion((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatTransacciones.class, "idTransaccion", "descripcion", true, "catProcesos.idProceso", forma.getCboTipoProceso()));	
			}
			forma.setLstTiposCobro((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatTiposCobro.class, "idTipoCobro", "descripcion", Order.asc("descripcion")));
			CatParametros catParametros= (CatParametros) siafaManejador.findUniqueByProperty("idParametro", ParametrosBD.BANCOS_CARGA_COBROS.getId(), CatParametros.class);
			Long[] idsBancosList = finanmadrid.comun.dominio.catalogos.StringUtils.splitStringToLongList(catParametros.getValor(), ",");
			forma.setLstBancos((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatBancos.class, "idBanco", "descripcion", Order.asc("descripcion"), true, "idBanco", idsBancosList));
			forma.setLstTiposCobro((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatTiposCobro.class, "idTipoCobro", "descripcion", Order.asc("descripcion")));
			List<NombreValor> listaDatos = new ArrayList<NombreValor>();
			listaDatos.add(new NombreValor(TipoArchivo.TXT.name(), TipoArchivo.TXT.name()));
			listaDatos.add(new NombreValor(TipoArchivo.XML.name(), TipoArchivo.XML.name()));
			listaDatos.add(new NombreValor(TipoArchivo.XLS.name(), TipoArchivo.XLS.name()));
			forma.setLstTipoArchivo(listaDatos);
			tiempo.imprimir();	
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
		} finally{
			registrarErrores(request, forma.getErrores());
			registrarMensajes(request, forma.getMensajes());
		}
	}
	
	private String obtenerFechaFinMes(Long idPeriodoContable)throws FinanMadridException{
		try {
			String periodoContableAnio = "";
			String periodoContableMes = "";
			Date fechaContable;
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", idPeriodoContable);
			periodoContableMes = catPeriodosContables.getPeriodo().substring(4,6);
			periodoContableAnio = catPeriodosContables.getPeriodo().substring(0,4);
			
			Calendar fechaPeriodoContable = Calendar.getInstance();
			fechaPeriodoContable.set(Integer.parseInt(periodoContableAnio), Integer.parseInt(periodoContableMes)-1,1);
			fechaPeriodoContable.set(fechaPeriodoContable.get(Calendar.YEAR) , fechaPeriodoContable.get(Calendar.MONTH) , fechaPeriodoContable.getActualMaximum(Calendar.DAY_OF_MONTH));
			fechaContable = fechaPeriodoContable.getTime();
			return Parser.shDate(fechaContable);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar obtenerFechaFinMes");
		}
	}
	
	
	public String mkRegister(String conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Cobros Aplicados...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta!=null){
				contableTxt.append(conta);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de Cobros Aplicados");
		}
	}
	
	public void setExtraccionContableManejador(ExtraccionContableService extraccionContableManejador) {
		this.extraccionContableManejador = extraccionContableManejador;
	}

	public void setReportesContabilidadManejador(ReportesContabilidadService reportesContabilidadManejador) {
		this.reportesContabilidadManejador = reportesContabilidadManejador;
	}
}