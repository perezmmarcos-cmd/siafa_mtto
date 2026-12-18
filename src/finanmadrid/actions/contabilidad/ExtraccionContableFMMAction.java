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
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.logger.RegistroTiempos;
import org.fmm.sc.ftp.FTPUtil;

import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ConstantesContable.MapeoCatProcesos;
import finanmadrid.constantes.ReportesConstantes.PantallasReportes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.contabilidad.AsientosTxtService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.contabilidad.ExtraccionContableForm;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.pojo.CatMinimo;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.FmatfTSCI;
import finanmadrid.persistencia.pojo.SqlConsultaMapeoFallido;
import finanmadrid.xls.contables.GeneraValidacionSciXLS;
import finanmadrid.xml.xmlContabilidad.com.xml2cpp.config.LineType;
import finanmadrid.xml.xmlContabilidad.com.xml2cpp.config.makeXmlContabilidad;
import hildebrando.framework.util.FechaUtil;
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
public class ExtraccionContableFMMAction extends ExtraccionContableAction {
	private static Log log = LogFactory.getLog(ExtraccionContableFMMAction.class);
	
	private AsientosTxtService asientosTxtManejador;
	
	{
		propietario = Propietario.FINANMADRID;
	}
	
	/**
	 * Generacion de Archivo TXT para ENVIO FTP
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarArchivoMapeadoSci(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Generando archivo de Mapeo SCI...");
			RegistroTiempos tiempoSCI = new RegistroTiempos("PROCESOS_EXTRACCION_MAPEADA_SCI","CONSULTAR");
			
			Long ultimaPoliza = siafaManejador.getMaxID(FmatfTSCI.class, "idBitacotaSci");
			ultimaPoliza = ultimaPoliza - 1L;
			FmatfTSCI polizaSCI = (FmatfTSCI) siafaManejador.findUniqueByProperties(FmatfTSCI.class, "idBitacotaSci = ? ",ultimaPoliza);

			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "periodo = ? ",polizaSCI.getPeriodoPoliza());			
			polizaSCI.setEstatusGenerar(SiafaConstantes.ACTIVO);
			
			if(polizaSCI.getCatProcesos().getIdProceso().equals(forma.getCboTipoProceso()) && catPeriodosContables.getIdPeriodo().equals(forma.getCboPeriodo())) {
				
				ContableRptBean vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());			
				
				List<SqlConsultaMapeoFallido> lstactividades = extraccionContableManejador.queryLayoutContableMapeo(forma.getCboCartera(), vo,forma.getCveTipoPersnoa(),false ,true,forma.getConsumoComercialCombo());
				
				CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "idParametro = ? ",SiafaConstantes.PATH_ARCHIVOS_SCI_GENERA);
				
				almacenaArchivosMapeadoSCI(polizaSCI.getConsecutivoPoliza(),catParametros.getValor(),obtenerAnioDirectorio(forma.getCboPeriodo()),obtenerMesDirectorio(forma.getCboPeriodo()-1),catProcesos,lstactividades,obtenerFechaFinMes(forma.getCboPeriodo()));
				extraccionContableManejador.guardarEstatusEnviado(polizaSCI);
				forma.setMensaje("se Almaceno correctamente el Archivo: "+catProcesos.getDescripcion());
				tiempoSCI.imprimir();
				forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.proceso"));
				
			} else {
				forma.setMensaje("Para generar el Archivo selecciona el Proceso: "+polizaSCI.getCatProcesos().getDescripcion());
			}
			//forma.setForward(null);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
			registrarMensajes(request, forma.getMensajes());
		}
		

		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		} else {
			return null;
		}
			
	}
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Generando archivo con estatus de envio TXT contables para SCI...");
			RegistroTiempos tiempoSCI = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_SCI","CONSULTAR");
			
			Long ultimaPoliza = siafaManejador.getMaxID(FmatfTSCI.class, "idBitacotaSci");
			ultimaPoliza = ultimaPoliza - 1L;
			FmatfTSCI polizaSCI = (FmatfTSCI) siafaManejador.findUniqueByProperties(FmatfTSCI.class, "idBitacotaSci = ? ",ultimaPoliza);

			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "periodo = ? ",polizaSCI.getPeriodoPoliza());			
			polizaSCI.setEstatusGenerar(SiafaConstantes.ACTIVO);
			
			if(polizaSCI.getCatProcesos().getIdProceso().equals(forma.getCboTipoProceso()) && catPeriodosContables.getIdPeriodo().equals(forma.getCboPeriodo())) {
				
				ContableRptBean vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());			
				List<VwLayoutContables> lstactividades = extraccionContableManejador.queryLayoutContable(forma.getCboCartera(), vo,forma.getCveTipoPersnoa(),false ,true,forma.getConsumoComercialCombo());
				CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());
				CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "idParametro = ? ",SiafaConstantes.PATH_ARCHIVOS_SCI_GENERA);
				
				almacenaArchivosSCI(polizaSCI.getConsecutivoPoliza(),catParametros.getValor(),obtenerAnioDirectorio(forma.getCboPeriodo()),obtenerMesDirectorio(forma.getCboPeriodo()-1),catProcesos,lstactividades,obtenerFechaFinMes(forma.getCboPeriodo()));
				extraccionContableManejador.guardarEstatusEnviado(polizaSCI);
				forma.setMensaje("se Almaceno correctamente el Archivo: "+catProcesos.getDescripcion());
				tiempoSCI.imprimir();
				forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.proceso"));
				
			} else {
				forma.setMensaje("Para generar el Archivo selecciona el Proceso: "+polizaSCI.getCatProcesos().getDescripcion());
			}
			//forma.setForward(null);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e, forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
			registrarMensajes(request, forma.getMensajes());
		}
		

		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		} else {
			return null;
		}
			
	}
	
	
	
	
	
	/**
	 * Guarda el periodo del sci, y guarda la asociación con la tabla de asientos contables
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward guardarPeriodo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Guardando Periodo SCI");
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_SCI","GUARDAR");
			
			Long ultimaPoliza = siafaManejador.getMaxID(FmatfTSCI.class, "idBitacotaSci");
			ultimaPoliza = ultimaPoliza - 1L;
			
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ",forma.getCboPeriodo());

			FmatfTSCI periodo = (FmatfTSCI) siafaManejador.findUniqueByProperties(FmatfTSCI.class, "idBitacotaSci = ? ",ultimaPoliza);

			String periodoNuevo = catPeriodosContables.getPeriodo();//fecha del usuario en combo de periodo
			String periodoActual = periodo.getPeriodoPoliza();//fecha de la bd

			Date dateNuevo = Parser.mkDate(obtenerFecha(periodoNuevo));
			Date dateActual = Parser.mkDate(obtenerFecha(periodoActual));

			Long nuevoIdBitacora =  siafaManejador.getMaxID(FmatfTSCI.class, "idBitacotaSci");

			Long idPeriodoPoliza = null;
			Long consecutivoPoliza = null;
			
			if(dateActual.before(dateNuevo)) {
				idPeriodoPoliza = periodo.getIdPeriodoPoliza() + 1;
				consecutivoPoliza = obtenerConsecutivoXperiodo(false);
			} else if(dateActual.equals(dateNuevo)) {
				idPeriodoPoliza = periodo.getIdPeriodoPoliza();
				consecutivoPoliza = obtenerConsecutivoXperiodo(true);
			}
			
			FmatfTSCI fmatfTSCI= new FmatfTSCI(nuevoIdBitacora, idPeriodoPoliza, periodoNuevo, consecutivoPoliza, obtenerNombreUsuario(request.getSession()), new Date(), SiafaConstantes.NO_ACTIVO, new CatProcesos(forma.getCboTipoProceso()));
			extraccionContableManejador.guardarPeriodoXpoliza(fmatfTSCI);
			
			ContableRptBean vo = null;
			
			boolean procesoContable = true;
			
			if(MapeoCatProcesos.TRASPASO_QUITA.getId().equals(forma.getCboTipoProceso())){
				procesoContable = false;
			}else if(MapeoCatProcesos.TRASPASO_CASTIGO.getId().equals(forma.getCboTipoProceso())){
				procesoContable = false;
			}else if(MapeoCatProcesos.TRASPASO_ELIMINACION.getId().equals(forma.getCboTipoProceso())){
				procesoContable = false;
			}else if(MapeoCatProcesos.TRASPASO_ROBO_IDENTIDAD.getId().equals(forma.getCboTipoProceso())){
				procesoContable = false;
			}
			
			if(procesoContable){
				vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());
				extraccionContableManejador.paginadorBitacoraContabilidad(forma.getCboCartera(), vo,forma.getCveTipoPersnoa(),forma.getConsumoComercialCombo());
			}
			
			CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());
			FmatfTSCI numeroPolizaAlojada = (FmatfTSCI) siafaManejador.findUniqueByProperties(FmatfTSCI.class, "estatusGenerar = ? ","N");

			forma.setMensaje("se guardo correctamente el proceso: "+catProcesos.getDescripcion()+" con el No de poliza: "+numeroPolizaAlojada.getConsecutivoPoliza());
			log.info(obtenerNombreUsuario(request.getSession()) + ": Se guardo correctamente la poliza...");			
			tiempo.imprimir();
	
			if(procesoContable){
				RegistroTiempos tiempoTXT = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_TXT","GUARDAR");
				asientosTxtManejador.guardarAsientosEnTxt(vo, forma.getCboCartera(), forma.getCveTipoPersnoa(), forma.getConsumoComercialCombo(), forma.getUsr());
				tiempoTXT.imprimir();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);	
			
			registrarMensajes(request, forma.getMensajes());
		}
		return mapping.findForward(forma.getForward());		
	}
	
	
	
	/**
	 * genera archivo xls del sci de manera informativa
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @throws FinanMadridException
	 */
	public void generarSciXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		forma.setForward(SiafaConstantes.EXITO);
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr()+ ": Generando archivo XLS para SCI informativo..");
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_SCI_XLS","CONSULTAR");
			
			ContableRptBean contableRptBean = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());
			List<VwLayoutContables> vwLayoutContablesList = extraccionContableManejador.queryLayoutContable(forma.getCboCartera(), contableRptBean,forma.getCveTipoPersnoa(),false,true,forma.getConsumoComercialCombo());

			List<CatMinimo> mapeoList = new ArrayList<CatMinimo>();//51420000
			
			for (VwLayoutContables elemento : vwLayoutContablesList) {
				if(elemento!=null) {
					System.out.println((elemento.getNumCtoCompleto()==null?"":elemento.getNumCtoCompleto()));
					System.out.println("Cuenta Finan:" + elemento.getIdCuenta());
					System.out.println("Decripcion:" + elemento.getDescripcion());
				} 
//				CatMinimo catminimo = (CatMinimo) siafaManejador.findUniqueByProperties(CatMinimo.class, " claveCiBanco = ? ",extraccionContableManejador.obtenerMapeoXcuenta(elemento.getIdCuenta(), elemento.getTipoAsiento(), elemento.getIdTipoCobro()));
				System.out.println("contrato:"+elemento.getNumeroContrato());
				Long idTipoCartera = null;
				if (StringUtils.isNotBlank(elemento.getTipoAsiento())) {
					idTipoCartera = Long.valueOf(elemento.getTipoAsiento());
				}else{System.out.println("No encontro tipo de cartera");}
				Long IdCatMinimo = extraccionContableManejador.obtenerMapeoXcuenta3(elemento.getIdCuenta(), idTipoCartera, elemento.getIdTipoCobro());
				CatMinimo catminimo = (CatMinimo) siafaManejador.findById(IdCatMinimo, CatMinimo.class);
				mapeoList.add(catminimo);
				System.out.println("Clave banco:"+catminimo.getClaveCiBanco());
				System.out.println("Desc clave banco:"+catminimo.getDescripcion());
			}
			
			CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());
	
			if (!vwLayoutContablesList.isEmpty()) {
				GeneraValidacionSciXLS xls = new GeneraValidacionSciXLS(vwLayoutContablesList,mapeoList);
				xls.generarExcel(request, response, "", "",catProcesos.getDescripcion()+"_test");
			} else {
				forma.setMensaje("No hay datos en el EXCEL");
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
			registrarMensajes(request, forma.getMensajes());
		}
		
	}
	
	
	public ActionForward generarSciMapeadoXML(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Generando archivo XML para SCI informativo...");
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_SCI_XML","CONSULTAR");
			ContableRptBean vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());
			
			List<SqlConsultaMapeoFallido> lstactividades = extraccionContableManejador.queryLayoutContableMapeo(forma.getCboCartera(), vo,forma.getCveTipoPersnoa(),false ,true,forma.getConsumoComercialCombo());

			//List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContable(forma.getCboCartera(),vo,forma.getCveTipoPersnoa(), false, true,forma.getConsumoComercialCombo());
			
			
			List<LineType> lines = new ArrayList<LineType>();
			
			for (SqlConsultaMapeoFallido conta : lstactividades) {
				lines.add(conta.parse2LineType());
			}			
			CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());

			response.setHeader("Content-Disposition", "attachment; filename=" + catProcesos.getDescripcion()+"_test.xml");
			response.setContentType("text/plain");
			
			PrintWriter out = response.getWriter();//TODO: Guardar en sistema de archivos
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
			llenaCombos(forma,request);
			registrarMensajes(request, forma.getMensajes());
		}
		
		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		} else {
			return null;
		}	
			
	}
	
	/**
	 * Generacion de Archivo TXT para TESTING
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public void generarSciMapeadoXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		forma.setForward(SiafaConstantes.EXITO);
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr()+ ": Generando archivo XLS para SCI informativo..");
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_SCI_XLS","CONSULTAR");
			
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
			forma.setForward(null);
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
			registrarMensajes(request, forma.getMensajes());
		}
			
	}
	
	
	
	
	public String mkRegister(String conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Generacion contable Mapeada...");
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
			throw new FinanMadridException("Error al Generar Reporte de Generacion contable Mapeada");
		}
	}
	
	
	/**
	 * Generacion de Archivo TXT para TESTING
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarSciMapeadoTXT(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Generando archivo TXT para SCI informativo...");
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_SCI_TXT","CONSULTAR");
			
			ContableRptBean vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());			
			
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
			tiempo.imprimir();
			forma.setForward(null);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "generarSciTXT.");
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
			registrarErrores(request, forma.getErrores());
			registrarMensajes(request, forma.getMensajes());
		}
		
		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		} else {
			return null;
		}			
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarSciTXT(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Generando archivo TXT para SCI informativo...");
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_SCI_TXT","CONSULTAR");
			
			ContableRptBean vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());			
			List<VwLayoutContables> lstactividades = extraccionContableManejador.queryLayoutContable(forma.getCboCartera(), vo,forma.getCveTipoPersnoa(),false ,true,forma.getConsumoComercialCombo());
			CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());

			reportesContabilidadManejador.mkFileName(vo, "txt");
			response.setHeader("Content-Disposition", "attachment; filename=" + (catProcesos.getNomArchivo().substring(0, 4)+"_Test.txt"));
			response.setContentType("text/plain");
			PrintWriter out = response.getWriter();
			String fechaFinMes = obtenerFechaFinMes(forma.getCboPeriodo());
			Long consecutivoRenglon = 1L;
			for (VwLayoutContables conta : lstactividades) {
				System.out.println("contrato:"+conta.getNumeroContrato());
				out.println(extraccionContableManejador.cargarArchivoSCIPrueba(conta,null,consecutivoRenglon,fechaFinMes));
				consecutivoRenglon++;
			}
			out.close();
			tiempo.imprimir();
			
			forma.setForward(null);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "generarSciTXT.");
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
			registrarErrores(request, forma.getErrores());
			registrarMensajes(request, forma.getMensajes());
		}
		
		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		} else {
			return null;
		}			
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward generarSciXML(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Generando archivo XML para SCI informativo...");
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_EXTRACCION_CONTABLE_SCI_XML","CONSULTAR");
			ContableRptBean vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());
			List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContable(forma.getCboCartera(),vo,forma.getCveTipoPersnoa(), false, true,forma.getConsumoComercialCombo());
			List<LineType> lines = new ArrayList<LineType>();
			
			for (VwLayoutContables conta : vwLayoutContables) {
				lines.add(conta.parse2LineType());
			}			
			CatProcesos catProcesos = (CatProcesos) siafaManejador.findUniqueByProperties(CatProcesos.class, "idProceso = ? ",forma.getCboTipoProceso());

			response.setHeader("Content-Disposition", "attachment; filename=" + catProcesos.getDescripcion()+"_test.xml");
			response.setContentType("text/plain");
			
			PrintWriter out = response.getWriter();//TODO: Guardar en sistema de archivos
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
			llenaCombos(forma,request);
			registrarMensajes(request, forma.getMensajes());
		}
		
		if (StringUtils.isNotBlank(forma.getForward())) {
			return mapping.findForward(forma.getForward());	
		} else {
			return null;
		}	
	}
	
	
	/**
	 * se obtiene la fecha a formato 01/MM/YYYY para poder determinar el cambio de periodo de la contabilidad
	 * @param fecha
	 * @return
	 * @throws FinanMadridException
	 */
	private String obtenerFecha(String fecha)throws FinanMadridException{
		try {
			String periodoNuevoAnio = fecha.substring(0,4); 
			String periodoNuevoMes = fecha.substring(4,6);
			return  "01"+"/"+periodoNuevoMes+"/"+periodoNuevoAnio;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "obtenerFecha.");
		}
	}
	
	
	
	/**
	 * determina el reseteo del contador para el nuevo periodo del sci
	 * @param incremento
	 * @return
	 * @throws FinanMadridException
	 */
	private Long obtenerConsecutivoXperiodo(boolean incremento)throws FinanMadridException{
		try {
			Long consecutivoXperiodo = 0L;
			if(!incremento){
				consecutivoXperiodo = 1L;
			} else {
				Long ultimaPoliza = siafaManejador.getMaxID(FmatfTSCI.class, "idBitacotaSci");
				ultimaPoliza = ultimaPoliza - 1L;
				FmatfTSCI periodo = (FmatfTSCI) siafaManejador.findUniqueByProperties(FmatfTSCI.class, "idBitacotaSci = ? ",ultimaPoliza);
				consecutivoXperiodo = periodo.getConsecutivoPoliza()+1;
			}
			return consecutivoXperiodo;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", " obtenerConsecutivoXperiodo.");
		}
	}
	
	public String obtenerMesDirectorio(Long idPeriodoContable)throws FinanMadridException{
		try {
			String periodoContableMes = "";
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", idPeriodoContable);
			periodoContableMes = catPeriodosContables.getPeriodo().substring(4,6);
			return Parser.strMonth(Integer.parseInt(periodoContableMes));

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar obtenerMesDirectorio");
		}
	}
	
	
	public String obtenerAnioDirectorio(Long idPeriodoContable)throws FinanMadridException{
		try {
			CatPeriodosContables catPeriodosContables = (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", idPeriodoContable);
			return catPeriodosContables.getPeriodo().substring(0,4);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar obtenerAnioDirectorio");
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
	
	
	
	private void almacenaArchivosMapeadoSCI(Long poliza, String path,String anioDirectorio,String mesDirectorio, CatProcesos catProcesos, 
			List<SqlConsultaMapeoFallido> lstactividades, String fechaFinMes)throws FinanMadridException{
		try {
			String nombreArchivo = obtenerNombreArchivo(catProcesos.getIdProceso(), mesDirectorio)+FechaUtil.formateaFechas(new Date(), "ddMMMyyyy_HHmm");
			
			ArchivoUtil.generarArchivoTxt(path, nombreArchivo, extraccionContableManejador.cargarArchivoMapeadoSCI(lstactividades,poliza,fechaFinMes));
			FTPUtil.enviarArchivoFTP(path, nombreArchivo, 3);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "almacenaArchivosSCI.");
		}
	}
	
	/**
	 * Genera la estructura de Directorios y Archivos del SCI
	 * @param path
	 * @param anioDirectorio
	 * @param mesDirectorio
	 * @param catProcesos
	 * @param lstactividades
	 * @param fechaFinMes
	 * @throws FinanMadridException
	 */
	private void almacenaArchivosSCI(Long poliza, String path,String anioDirectorio,String mesDirectorio, CatProcesos catProcesos, 
			List<VwLayoutContables> lstactividades, String fechaFinMes)throws FinanMadridException{
		try {
			String nombreArchivo = obtenerNombreArchivo(catProcesos.getIdProceso(), mesDirectorio)+FechaUtil.formateaFechas(new Date(), "ddMMMyyyy_HHmm");
			
			ArchivoUtil.generarArchivoTxt(path, nombreArchivo, extraccionContableManejador.cargarArchivoSCI(lstactividades,poliza,fechaFinMes));
			FTPUtil.enviarArchivoFTP(path, nombreArchivo, 3);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "almacenaArchivosSCI.");
		}
	}
	
	private String obtenerNombreArchivo(Long idProceso,String mes)throws FinanMadridException{
		try {
			String nombreArchivo = "";
			if(new Long(1).equals(idProceso)){
				nombreArchivo = "ALTACREDITO_ ";
			}else if(new Long(7).equals(idProceso)){
				nombreArchivo = "PROVCOMAPER_";
			}else if(new Long(8).equals(idProceso)){
				nombreArchivo = "PROVCOMCEDI_";
			}else if(new Long(12).equals(idProceso)){
				nombreArchivo = "AJUSTCONCED_";
			}else if(new Long(10).equals(idProceso)){
				nombreArchivo = "PAGOCOMISIO_";
			}else if(new Long(4).equals(idProceso)){
				nombreArchivo = "TRAPDIASEIS_";
			}else if(new Long(6).equals(idProceso)){
				nombreArchivo = "PROVINTERES_";
			}else if(new Long(2).equals(idProceso)){
				nombreArchivo = "COBROS_ ";
			}else if(new Long(3).equals(idProceso)){
				nombreArchivo = "TRASPDIAUNO_";
			}
			
			else if(new Long(11).equals(idProceso)){
				nombreArchivo = "SANECARTERA_";
			}else if(new Long(5).equals(idProceso)){
				nombreArchivo = "TRASFALLIDO_";
			}else if(new Long(9).equals(idProceso)){
				nombreArchivo = "PROVINSOLVE_";
			}else if(new Long(13).equals(idProceso)){
				nombreArchivo = "TRASCARTVIG_";
			}
			
			
			else if(new Long(21).equals(idProceso)){
				nombreArchivo = "QUITAAAAAAA_";
			}else if(new Long(22).equals(idProceso)){
				nombreArchivo = "CASTIGOOOOO_";
			}else if(new Long(23).equals(idProceso)){
				nombreArchivo = "ELIMINACION_";
			}else if(new Long(24).equals(idProceso)){
				nombreArchivo = "ROBOIDENTID_";
			}
			
			return nombreArchivo;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "obtenerNombreArchivo.");
		}
	}


	public void setAsientosTxtManejador(AsientosTxtService asientosTxtManejador) {
		this.asientosTxtManejador = asientosTxtManejador;
	}
}