package finanmadrid.actions.procesos.cobros;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.CargaArchivoErrores;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.procesos.cobros.VentaCarteraErroresBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.reportes.credito.ReporteCarterasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.VentaCarteraForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.proceso.pagos.ConsultaIndicadorVentasSqlFilter;
import finanmadrid.persistencia.filters.proceso.pagos.ConsultaMontosVentaCarteraSqlFilter;
import finanmadrid.persistencia.filters.proceso.pagos.ConsultaVentaCarteraIndividualSqlFilter;
import finanmadrid.persistencia.filters.proceso.pagos.ConsultaVentaCarteraSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfCatSubEstatus;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfThistoricoMensualReporte;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaIndicadorVenta;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaVentaCartera;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaVentaCarteraIndividual;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaVentaCarteraMontos;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class VentaCarteraAction extends SiafaBaseAction {	
	private static Log log = LogFactory.getLog(VentaCarteraAction.class);	
	
	private FilterService filterService;
	private ContabilidadService contabilidadManejador; 
	private CatalogosService catalogosService; 
	private ArchivosService archivosManejador;
	private ReporteCarterasService reporteCarterasManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		VentaCarteraForm forma = (VentaCarteraForm) baseForm;
		forma.setLstPeriodos((List<ClaveDescripcion>)catalogosService.getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setLstSubEstatus((List<ClaveDescripcion>)catalogosService.getCatalogoComoClaveDescripcion(FmatfCatSubEstatus.class, "idSubEstatus", "descripcion", Order.desc("idSubEstatus")));
	
		Long idPeriodoUltimo = siafaManejador.getMaxID(FmatfThistoricoMensualReporte.class, "id.catPeriodosContables.idPeriodo");
		if(idPeriodoUltimo != null) {
			idPeriodoUltimo = idPeriodoUltimo -1L;
			Long idOperUltimo = (Long) siafaManejador.getMax(FmatfThistoricoMensualReporte.class,"id.operaciones.idOper","id.catPeriodosContables.idPeriodo = "+idPeriodoUltimo);
			if(idOperUltimo != null) {
				FmatfThistoricoMensualReporte fmatfThistoricoMensualReporte = (FmatfThistoricoMensualReporte) siafaManejador.findUniqueByProperties
						(FmatfThistoricoMensualReporte.class, "id.catPeriodosContables.idPeriodo = ? and id.operaciones.idOper = ? ",idPeriodoUltimo, idOperUltimo);
				if(fmatfThistoricoMensualReporte != null) {
					SimpleDateFormat formatoCompleto = new SimpleDateFormat("dd/MM/yyyy HH:mm");
					String fechaHora = formatoCompleto.format(fmatfThistoricoMensualReporte.getFecha());
					forma.setHorarioCongelado(fechaHora);
				}
			}
		}
		
		
		ConsultaIndicadorVentasSqlFilter  filter =new ConsultaIndicadorVentasSqlFilter();
		@SuppressWarnings("unchecked")
		List <SqlConsultaIndicadorVenta> list = (List <SqlConsultaIndicadorVenta>) filterService.findBySqlFilter(filter);
		if(!list.isEmpty()) {
			forma.setListaIndicador(list);
		}
	}
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		VentaCarteraForm forma = (VentaCarteraForm) baseForm;
		
		if (Str.tieneValor(forma.getOp())) {
			
		if ("ventaCarteraArchivo".equals(forma.getOp())) {
			log.info(forma.getUsr()+": ventaCarteraArchivo...");
			
			if(forma.getArchivoVentaCartera()!=null){
				contabilidadManejador.guardarVentaCarteraConfiguracionGeneral(forma.getArchivoVentaCartera().getFileName(), 
						forma.getArchivoVentaCartera().getInputStream(), forma.getUser().getIdUsuario());
				forma.setMensajeExitoCarga("Termino el proceso");
				request.setAttribute("ventaCarteraList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_VENTA_CARTERA));
			}
			
		}else if("agregarPropietario".equals(forma.getOp())) {
			log.info(forma.getUsr()+": agregarPropietario...");
			
			Long nuevoIdPropietario = SiafaConstantes.CERO_LONG;
			
			@SuppressWarnings("unchecked")
			List<FmatfTCatPropietario> fmatfTCatPropietarioList = (List<FmatfTCatPropietario>) siafaManejador.findByProperties(FmatfTCatPropietario.class, "idPropietario != ?  order by idPropietario desc ",SiafaConstantes.PropietarioMULTIVA);
			if(!fmatfTCatPropietarioList.isEmpty()) {
				for (FmatfTCatPropietario element : fmatfTCatPropietarioList) {
					if(element.getIdPropietario() != null) {
						nuevoIdPropietario = element.getIdPropietario();
						nuevoIdPropietario = nuevoIdPropietario + SiafaConstantes.UNO_LONG;
					}
					break;
				}
			}
			
			if(SiafaConstantes.PropietarioMULTIVA.equals(nuevoIdPropietario)) {
				nuevoIdPropietario = nuevoIdPropietario + SiafaConstantes.UNO_LONG;
			}
			
			Long revisaPropietarioAnterior = nuevoIdPropietario-SiafaConstantes.UNO_LONG;
			Long conteoOperacionesPropiAnterior = (Long) siafaManejador.findUniqueByProperty(UniqueOperation.count(),"fmatfTCatPropietario.idPropietario", revisaPropietarioAnterior, Operaciones.class);

			//if(conteoOperacionesPropiAnterior > SiafaConstantes.CERO_LONG) {
				contabilidadManejador.guardarPropietarioVentaCartera(nuevoIdPropietario, forma.getNombrePropietario());
				contabilidadManejador.guardarPropietarioParametros(nuevoIdPropietario);
				forma.setMensajeExito("Se genero nuevo propietario");
//			}else {
//				forma.setMensajeExito("No se genero debido a que el propietario anterior no tiene operaciones");
//			}
			
			
		}else if("exportar".equals(forma.getOp())){
			log.info("Usuario:"+forma.getUser().getUsuario()+" - Exportar CSV Errores Carga de venta de cartera ...");
			
			try {
			@SuppressWarnings("unchecked")
			List<CargaArchivoErrores> cargaArchivoErrores = (List<CargaArchivoErrores>) siafaManejador.findByProperties(CargaArchivoErrores.class, "archivoCargado.idCargaArchivo = ? ", forma.getIdCargaArchivo());
				List<VentaCarteraErroresBean> salidaList = (List<VentaCarteraErroresBean>)new ArrayList<VentaCarteraErroresBean>(); 
				for (CargaArchivoErrores cargaArchivoErrores2 : cargaArchivoErrores) {
					final String[] fragmento = cargaArchivoErrores2.getCampo().toString().split("@");
					
					for (int i = 1; i < fragmento.length; i++) {
						VentaCarteraErroresBean bean= new VentaCarteraErroresBean();
						
						final String[] fragmento2 = fragmento[i].split("---");
						if(cargaArchivoErrores2.getFila()!=null){
							bean.setNumero(cargaArchivoErrores2.getFila().toString());
						}
						
						if(fragmento2[0].equals("NO_EXISTEN_DATOS")){
							bean.setNoExistenDatos(fragmento2[1]);
						}else if(fragmento2[0].equals("CONTRATO_NO_EXISTE")){
							bean.setContratoNoExiste(fragmento2[1]);
						}else if(fragmento2[0].equals("PROPIETARIO_NO_FINANMADRID")){
							bean.setPropietarioNoFinanmadrid(fragmento2[1]);
						}else if(fragmento2[0].equals("NO_CONGELADO")){
							bean.setCongelamientoInexistente(fragmento2[1]);
						}
						
						if(!fragmento2[0].equals("PROVISIONAL")){
							salidaList.add(bean);
						}
					}
				}
				response.setHeader("Content-Disposition", "attachment; filename=" + "errores_venta_cartera.csv");
				response.setContentType("text/plain");//application/CSV
				PrintWriter out = response.getWriter();
				out.println("RENGLON,ERROR,Descripcion del Error");				
				for (VentaCarteraErroresBean conta : salidaList) {
						out.println(mkRegisterVentaCarteraErrores(conta));
				}
				out.close();
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			forma.setMensajeExito("");
			forma.setForward("EXITO");
		}else if("editarNombre".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": editarNombre...");
			
			Long conteoOperacionesPropi = (Long) siafaManejador.findUniqueByProperty(UniqueOperation.count(),"fmatfTCatPropietario.idPropietario", forma.getIdPropietario(), Operaciones.class);

			if(conteoOperacionesPropi.equals(SiafaConstantes.CERO_LONG)) {
				contabilidadManejador.guardarEditarNombrePropietario(forma.getIdPropietario(), forma.getNombrePropietario());
				forma.setMensajeExito("se edito el nombre del propietario");
			}else {
				forma.setMensajeExito("el propietario no se puede editar al tener contratos vinculados");
			}
			
		}else if ("activarReverso".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": activarReverso...");
			
			contabilidadManejador.guardarReversoVentaCartera();
			forma.setMensajeExito("");
			
		}else if ("congelar".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": congelar...");
			
			contabilidadManejador.eliminarCongeladoHistoricoReportesVentaCartera();
			
			Long determinaBusquedaReportea = 1L;
			determinaBusquedaReportea	= EstatusOperacionGrupos.CARTERA_VIVA.getClave();
			Long[ ] propietario = {SiafaConstantes.PropietarioFNM};
			
			CatParametros catParametrosReportea = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.REPORTEA_Y_APERTURA_RESTAR_MESES_VENTA_CARTERA);
			
			Long idPeriodoMaximo =(Long) siafaManejador.getMax(CatPeriodosContables.class,"idPeriodo","idPeriodo != 0 ");
			
			CatPeriodosContables catPeriodosContablesActivo = (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "idPeriodo = ? ", idPeriodoMaximo-Parser.mkLong(catParametrosReportea.getValor()));
			
			List<SqlCarteraContable2> cuentasContratoList = reporteCarterasManejador.generaReporteCarteraDiarioCompleto(catPeriodosContablesActivo.getPeriodo(), SiafaConstantes.PropietarioFNM,determinaBusquedaReportea);
			
			List<SqlCarteraContable2> listaSinReestructurados = new ArrayList<SqlCarteraContable2>();
			
			if(!cuentasContratoList.isEmpty()) {
				for (SqlCarteraContable2 element : cuentasContratoList) {
					 if(!"REESTRUCTURADO".equals(element.getEstatus())) {
						 listaSinReestructurados.add(element);
					 }
				}
			}
			
			contabilidadManejador.guardarCongeladoHistoricoReportesVentaCarterafinal(listaSinReestructurados,catPeriodosContablesActivo.getIdPeriodo(),propietario);
			
			System.out.println("Finalizo el congelamiento de reportes");
			forma.setMensajeExito("Finalizo el congelamiento de reportes");
			
		}else if ("consultarIndividual".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": consultarIndividual...");
			
			
			ConsultaVentaCarteraIndividualSqlFilter  filter =new ConsultaVentaCarteraIndividualSqlFilter(forma.getCboSubEstatus(),forma.getCboPeriodo());
			@SuppressWarnings("unchecked")
			List <SqlConsultaVentaCarteraIndividual> list = (List <SqlConsultaVentaCarteraIndividual>) filterService.findBySqlFilter(filter);
			
			if(list.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "venta_cartera_individual.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("contrato,cliente,rfc,fecha_activacion,fecha_firma,cartera,etapa,capital,interes,total_cartera,importe_reserva,comision_apertura_por_cobrar_mas_comision_apertura,iva_comision_apertura_por_cobrar_mas_iva_comision_apertura,iva_de_interes,vencimiento,plazo,tasa,atrasos,propietario,vendido,estatus");				
			for (SqlConsultaVentaCarteraIndividual conta : list) {
					out.println(mkRegisterIndividual(conta));
			}
			out.close();
			
		}else if ("consultarAgrupado".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": consultarAgrupado...");

			ConsultaVentaCarteraSqlFilter  filterConsumo =new ConsultaVentaCarteraSqlFilter(forma.getCboSubEstatus(),forma.getCboPeriodo(),TipoCartera.CONSUMO.getId());
			@SuppressWarnings("unchecked")
			List <SqlConsultaVentaCartera> listConsumo = (List <SqlConsultaVentaCartera>) filterService.findBySqlFilter(filterConsumo);
			
			if(!listConsumo.isEmpty()) {
				for (SqlConsultaVentaCartera element : listConsumo) {
					if(element != null) {
						element.setTipoCartera("Consumo");
					}
				}
			}
			
			ConsultaVentaCarteraSqlFilter  filterComercial =new ConsultaVentaCarteraSqlFilter(forma.getCboSubEstatus(),forma.getCboPeriodo(),TipoCartera.COMERCIAL.getId());
			@SuppressWarnings("unchecked")
			List <SqlConsultaVentaCartera> listComercial = (List <SqlConsultaVentaCartera>) filterService.findBySqlFilter(filterComercial);

			if(!listComercial.isEmpty()) {
				for (SqlConsultaVentaCartera element : listComercial) {
					if(element != null) {
						element.setTipoCartera("Comercial");
					}
				}
			}
			
			List<SqlConsultaVentaCartera> listaCombinada = new ArrayList<>(listConsumo);
			listaCombinada.addAll(listComercial);
			
			if(listaCombinada.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "venta_cartera_agrupado.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("etapa,comisionApertura,ivaComisionApertura,capitalVigenteNoExigible,capitalVigenteExigible,capitalVencidoNoExigible,capitalVencidoExigible,interesVigenteNoExigible,interesVigenteExigible,interesVencidoNoExigible,interesVencidoExigible,ivaVigenteNoExigible,ivaVigenteExigible,ivaVencidoNoExigible,ivaVencidoExigible,comisionInteresDiferidoVigenteNoExigible,comisionInteresDiferidoVigenteExigible,comisionInteresDiferidoVencidoNoExigible,comisionInteresDiferidoVencidoExigible,comisionIvaDiferidoVigenteNoExigible,comisionIvaDiferidoVigenteExigible,comisionIvaDiferidoVencidoNoExigible,comisionIvaDiferidoVencidoExigible,comisionPorCobrar,ivaComisionPorCobrar,montoReserva,tipoCartera,capital,interes,total_cartera,iva");				
			for (SqlConsultaVentaCartera conta : listaCombinada) {
					out.println(mkRegisterAgrupado(conta));
			}
			out.close();
			
		}else if ("consultarPolizaConsumo".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": consultarPoliza...");

			ConsultaMontosVentaCarteraSqlFilter  filter =new ConsultaMontosVentaCarteraSqlFilter(forma.getCboPeriodo(),TipoCartera.CONSUMO.getId());
			@SuppressWarnings("unchecked")
			List <SqlConsultaVentaCarteraMontos> list = (List <SqlConsultaVentaCarteraMontos>) filterService.findBySqlFilter(filter);
			
			//Collections.sort(list);
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "venta_cartera_poliza_consumo.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("Cuenta ORACLE,Descripcion Cuenta,CARGO,ABONO,DATO");				
			for (SqlConsultaVentaCarteraMontos conta : list) {
					out.println(mkRegisterPolizaVentaCartera(conta,TipoCartera.CONSUMO));
			}
			out.close();
			
		}else if ("consultarPolizaComercial".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": consultarPoliza...");

			ConsultaMontosVentaCarteraSqlFilter  filter =new ConsultaMontosVentaCarteraSqlFilter(forma.getCboPeriodo(),TipoCartera.COMERCIAL.getId());
			@SuppressWarnings("unchecked")
			List <SqlConsultaVentaCarteraMontos> list = (List <SqlConsultaVentaCarteraMontos>) filterService.findBySqlFilter(filter);
			
			//Collections.sort(list);
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "venta_cartera_poliza_comercial.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("Cuenta ORACLE,Descripcion Cuenta,CARGO,ABONO,DATO");				
			for (SqlConsultaVentaCarteraMontos conta : list) {
					out.println(mkRegisterPolizaVentaCartera(conta,TipoCartera.COMERCIAL));
			}
			out.close();
			
		}else if ("eliminarPropietario".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": eliminarPropietario...");

			Long conteoOperacionesPropi = (Long) siafaManejador.findUniqueByProperty(UniqueOperation.count(),"fmatfTCatPropietario.idPropietario", forma.getIdPropietario(), Operaciones.class);

			if(conteoOperacionesPropi.equals(SiafaConstantes.CERO_LONG)) {
				contabilidadManejador.eliminarPropietario(forma.getIdPropietario());
				forma.setMensajeExito("se elimino el propietario");
			}else {
				forma.setMensajeExito("el propietario no se puede eliminar al tener contratos vinculados");
			}
			
		}else if ("consultarResumen".equals(forma.getOp())) {
			
			log.info(forma.getUsr()+": consultarResumen...");
			
			Double sumaCapitalTotalEtapa1 = 0.0;
			Double sumaInteresTotalEtapa1 = 0.0;
			Double sumaCapitalTotalEtapa2 = 0.0;
			Double sumaInteresTotalEtapa2 = 0.0;
			Double sumaCapitalTotalEtapa3 = 0.0;
			Double sumaInteresTotalEtapa3 = 0.0;
			
			Double sumaTotal = 0.0;
			Double estimacionesPreventivas = 0.0;
			Double derechosCobros = 0.0;
			Long   conteoComercial = 0L;
			Long   conteoConsumo = 0L;
			Long   conteoTotal = 0L;
			
			Double sumaCapitalTotalConsumo1 = 0.0;
			Double sumaInteresTotalConsumo1 = 0.0;
			Double sumaCapitalTotalComercial1 = 0.0;
			Double sumaInteresTotalComercial1 = 0.0;
			Double sumaCapitalTotalConsumo2 = 0.0;
			Double sumaInteresTotalConsumo2 = 0.0;
			Double sumaCapitalTotalComercial2 = 0.0;
			Double sumaInteresTotalComercial2 = 0.0;
			Double sumaCapitalTotalConsumo3 = 0.0;
			Double sumaInteresTotalConsumo3 = 0.0;
			Double sumaCapitalTotalComercial3 = 0.0;
			Double sumaInteresTotalComercial3 = 0.0;
			
			Double reservaConsumo = 0.0;
			Double reservaComercial = 0.0;
			
			@SuppressWarnings("unchecked")
			List<FmatfThistoricoMensualReporte> list = (List<FmatfThistoricoMensualReporte>) siafaManejador.findByProperties
					(FmatfThistoricoMensualReporte.class, "id.catPeriodosContables.idPeriodo = ? ",forma.getCboPeriodo());
			
			
			if(!list.isEmpty()) {
				for (FmatfThistoricoMensualReporte element : list) {
					
					if(element.getFmatfCatSubEstatus() != null) {
						if(element.getFmatfCatSubEstatus().getIdSubEstatus() != null) {
							
							if(new Long(1L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
								    
							    sumaCapitalTotalEtapa1 = sumaCapitalTotalEtapa1 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
							    sumaInteresTotalEtapa1 = sumaInteresTotalEtapa1 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));
									
								estimacionesPreventivas = estimacionesPreventivas + (element.getMontoReserva()==null?0.0:element.getMontoReserva());
							}else if(new Long(2L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
							    
							    sumaCapitalTotalEtapa2 = sumaCapitalTotalEtapa2 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
							    sumaInteresTotalEtapa2 = sumaInteresTotalEtapa2 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));
								
								estimacionesPreventivas = estimacionesPreventivas + (element.getMontoReserva()==null?0.0:element.getMontoReserva());
						   }else if(new Long(3L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
							    
							    sumaCapitalTotalEtapa3 = sumaCapitalTotalEtapa3 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
							    sumaInteresTotalEtapa3 = sumaInteresTotalEtapa3 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));
								
								estimacionesPreventivas = estimacionesPreventivas + (element.getMontoReserva()==null?0.0:element.getMontoReserva());
						   }
							
							
						
						}
					}
				}
			}
			
			sumaTotal = (sumaCapitalTotalEtapa1==null?0.0:sumaCapitalTotalEtapa1) + (sumaInteresTotalEtapa1==null?0.0:sumaInteresTotalEtapa1)+
					(sumaCapitalTotalEtapa2==null?0.0:sumaCapitalTotalEtapa2) + (sumaInteresTotalEtapa2==null?0.0:sumaInteresTotalEtapa2)+
					(sumaCapitalTotalEtapa3==null?0.0:sumaCapitalTotalEtapa3) + (sumaInteresTotalEtapa3==null?0.0:sumaInteresTotalEtapa3);
			
			derechosCobros = sumaTotal - (estimacionesPreventivas==null?0.0:estimacionesPreventivas);
			
			if(!list.isEmpty()) {
				for (FmatfThistoricoMensualReporte element : list) {

					Operaciones operacion = (Operaciones) siafaManejador.findById(element.getId().getOperaciones().getIdOper(), Operaciones.class);
					
					if(element.getFmatfCatSubEstatus() != null) {
						if(TipoCartera.CONSUMO.getId().equals(operacion.getFmatfTCatTiposCartera().getIdTipoCartera())) {
							
							
							if(new Long(1L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
								
								sumaCapitalTotalConsumo1 = sumaCapitalTotalConsumo1 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
								sumaInteresTotalConsumo1 = sumaInteresTotalConsumo1 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));

							}else if(new Long(2L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
								
								sumaCapitalTotalConsumo2 = sumaCapitalTotalConsumo2 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
								sumaInteresTotalConsumo2 = sumaInteresTotalConsumo2 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));
								
							}else if(new Long(3L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
								
								sumaCapitalTotalConsumo3 = sumaCapitalTotalConsumo3 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
								sumaInteresTotalConsumo3 = sumaInteresTotalConsumo3 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));
								
							}
							
							reservaConsumo = reservaConsumo + (element.getMontoReserva()==null?0.0:element.getMontoReserva());
							conteoConsumo++;
							
						}else if(TipoCartera.COMERCIAL.getId().equals(operacion.getFmatfTCatTiposCartera().getIdTipoCartera())) {
							
							
							if(new Long(1L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
								
								sumaCapitalTotalComercial1 = sumaCapitalTotalComercial1 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
								sumaInteresTotalComercial1 = sumaInteresTotalComercial1 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));

							}if(new Long(2L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
								
								sumaCapitalTotalComercial2 = sumaCapitalTotalComercial2 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
								sumaInteresTotalComercial2 = sumaInteresTotalComercial2 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));

								
							}if(new Long(3L).equals(element.getFmatfCatSubEstatus().getIdSubEstatus())) {
								
								sumaCapitalTotalComercial3 = sumaCapitalTotalComercial3 + ((element.getCapitalVencidoExigible()==null?0.0:element.getCapitalVencidoExigible())+(element.getCapitalVencidoNoExigible()==null?0.0:element.getCapitalVencidoNoExigible())+(element.getCapitalVigenteExigible()==null?0.0:element.getCapitalVigenteExigible())+(element.getCapitalVigenteNoExigible()==null?0.0:element.getCapitalVigenteNoExigible())
								+(element.getComisionApertura()==null?0.0:element.getComisionApertura())+(element.getIvaComisionApertura()==null?0.0:element.getIvaComisionApertura())+(element.getComisionPorCobrar()==null?0.0:element.getComisionPorCobrar())+(element.getIvaComisionPorCobrar()==null?0.0:element.getIvaComisionPorCobrar()));
								
								sumaInteresTotalComercial3 = sumaInteresTotalComercial3 + ((element.getInteresVencidoExigible()==null?0.0:element.getInteresVencidoExigible())+(element.getInteresVencidoNoExigible()==null?0.0:element.getInteresVencidoNoExigible())+(element.getInteresVigenteExigible()==null?0.0:element.getInteresVigenteExigible())+(element.getInteresVigenteNoExigible()==null?0.0:element.getInteresVigenteNoExigible())
								+(element.getComisionInteresDiferidoVencidoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoExigible())+(element.getComisionInteresDiferidoVencidoNoExigible()==null?0.0:element.getComisionInteresDiferidoVencidoNoExigible())+(element.getComisionInteresDiferidoVigenteExigible()==null?0.0:element.getComisionInteresDiferidoVigenteExigible())+
								(element.getComisionInteresDiferidoVigenteNoExigible()==null?0.0:element.getComisionInteresDiferidoVigenteNoExigible()));

								
							}
							
							reservaComercial = reservaComercial + (element.getMontoReserva()==null?0.0:element.getMontoReserva());
							conteoComercial++;
						}
					}
				}
			}
			
			conteoTotal = (conteoConsumo==null?0L:conteoConsumo) + (conteoComercial==null?0L:conteoComercial);
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "venta_cartera_resumen.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			
			out.println("VENTA DE CARTERA");
			out.println("\n");
			out.println("Cartera Etapa 1 Capital,"+sumaCapitalTotalEtapa1);	
			out.println("Cartera Etapa 1 Intereses devengados no cobrados,"+sumaInteresTotalEtapa1);
			out.println("Cartera Etapa 2 Capital,"+sumaCapitalTotalEtapa2);
			out.println("Cartera Etapa 2 Intereses devengados no cobrados,"+sumaInteresTotalEtapa2);
			out.println("Cartera Etapa 3 Capital,"+sumaCapitalTotalEtapa3);
			out.println("Cartera Etapa 3 Intereses devengados no cobrados,"+sumaInteresTotalEtapa3);
			
			out.println("Total de Derechos de cobro,"+sumaTotal);
			out.println("Estimaciones Preventivas para riesgos crediticios,"+estimacionesPreventivas);
			out.println("Derechos de cobro ajustados por riesgos crediticios,"+derechosCobros);
			
			out.println("\n");
			out.println("Monto de la contraprestación,"+derechosCobros);
			out.println("Datos operativos,Comercial,Consumo,Total");
			out.println("Número,"+conteoComercial+","+conteoConsumo+","+conteoTotal+"");
			
			out.println("Cartera Etapa 1, "+((sumaCapitalTotalComercial1==null?0.0:sumaCapitalTotalComercial1)+(sumaInteresTotalComercial1==null?0.0:sumaInteresTotalComercial1))+","+((sumaCapitalTotalConsumo1==null?0.0:sumaCapitalTotalConsumo1)+(sumaInteresTotalConsumo1==null?0.0:sumaInteresTotalConsumo1))+","+((sumaCapitalTotalComercial1==null?0.0:sumaCapitalTotalComercial1)+(sumaInteresTotalComercial1==null?0.0:sumaInteresTotalComercial1)+(sumaCapitalTotalConsumo1==null?0.0:sumaCapitalTotalConsumo1)+(sumaInteresTotalConsumo1==null?0.0:sumaInteresTotalConsumo1))+"");
			out.println("Cartera Etapa 2, "+((sumaCapitalTotalComercial2==null?0.0:sumaCapitalTotalComercial2)+(sumaInteresTotalComercial2==null?0.0:sumaInteresTotalComercial2))+","+((sumaCapitalTotalConsumo2==null?0.0:sumaCapitalTotalConsumo2)+(sumaInteresTotalConsumo2==null?0.0:sumaInteresTotalConsumo2))+","+((sumaCapitalTotalComercial2==null?0.0:sumaCapitalTotalComercial2)+(sumaInteresTotalComercial2==null?0.0:sumaInteresTotalComercial2)+(sumaCapitalTotalConsumo2==null?0.0:sumaCapitalTotalConsumo2)+(sumaInteresTotalConsumo2==null?0.0:sumaInteresTotalConsumo2))+"");
			out.println("Cartera Etapa 3, "+((sumaCapitalTotalComercial3==null?0.0:sumaCapitalTotalComercial3)+(sumaInteresTotalComercial3==null?0.0:sumaInteresTotalComercial3))+","+((sumaCapitalTotalConsumo3==null?0.0:sumaCapitalTotalConsumo3)+(sumaInteresTotalConsumo3==null?0.0:sumaInteresTotalConsumo3))+","+((sumaCapitalTotalComercial3==null?0.0:sumaCapitalTotalComercial3)+(sumaInteresTotalComercial3==null?0.0:sumaInteresTotalComercial3)+(sumaCapitalTotalConsumo3==null?0.0:sumaCapitalTotalConsumo3)+(sumaInteresTotalConsumo3==null?0.0:sumaInteresTotalConsumo3))+"");
			
			out.println("Reservas,"+(reservaComercial==null?0.0:reservaComercial)+","+(reservaConsumo==null?0.0:reservaConsumo)+","+((reservaComercial==null?0.0:reservaComercial)+(reservaConsumo==null?0.0:reservaConsumo))+"");
			
			out.close();
				
		}
		
		
	}
}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		VentaCarteraForm forma = (VentaCarteraForm) baseForm;
		
		@SuppressWarnings("unchecked")
		List<FmatfTCatPropietario> fmatfTCatPropietarioList = (List<FmatfTCatPropietario>) siafaManejador.findByProperties(FmatfTCatPropietario.class, "idPropietario != ?  order by idPropietario desc ",SiafaConstantes.CERO_LONG);
		if(!fmatfTCatPropietarioList.isEmpty()) {
			forma.setListaPropietario(fmatfTCatPropietarioList);
		}
		
		request.setAttribute("ventaCarteraList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_VENTA_CARTERA));
	
		CatParametros catParametrosReverso = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.ACTIVAR_REVERSO_VENTA_CARTERA);
		if("ACTIVO".equals(catParametrosReverso.getValor())) {
			forma.setMensajeModoReverso("Modo Reverso, se aplicaran contratos a propietario FINANMADRID");
		}else if("INACTIVO".equals(catParametrosReverso.getValor())) {
			forma.setMensajeModoReverso("Modo Normal Activo");
		}
	}
	
	public String mkRegisterVentaCarteraErrores(VentaCarteraErroresBean registro) throws FinanMadridException {
		System.out.println("Generar Reporte de Errores mkRegisterVentaCarteraErrores...");
		try {
			StringBuilder contableTxt = new StringBuilder();
			
			if(registro.getNumero() != null){
				if(registro.getNumero()!=null){
					contableTxt.append(registro.getNumero().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
			}
			
			if(registro.getNoExistenDatos() != null){
				contableTxt.append("NO_EXISTEN_DATOS");
				contableTxt.append(",");
				
				if(registro.getNoExistenDatos()!=null){
					contableTxt.append(registro.getNoExistenDatos().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getContratoNoExiste() != null){
				contableTxt.append("CONTRATO_NO_EXISTE");
				contableTxt.append(",");
				
				if(registro.getContratoNoExiste()!=null){
					contableTxt.append(registro.getContratoNoExiste().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getPropietarioNoFinanmadrid() != null){
				contableTxt.append("PROPIETARIO_NO_FINANMADRID");
				contableTxt.append(",");
				
				if(registro.getPropietarioNoFinanmadrid()!=null){
					contableTxt.append(registro.getPropietarioNoFinanmadrid().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }else if(registro.getPropietarioNoFinanmadrid() != null){
				contableTxt.append("NO_CONGELADO");
				contableTxt.append(",");
				
				if(registro.getCongelamientoInexistente()!=null){
					contableTxt.append(registro.getCongelamientoInexistente().replace (",", ""));
				}else{
					contableTxt.append("");
				}
				contableTxt.append(",");
		
		    }
		    
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar csv de mkRegisterVentaCarteraErrores");
		}
	}
	
	public String mkRegisterIndividual(SqlConsultaVentaCarteraIndividual conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Cobros Aplicados...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getNumeroContrato()!=null){
				contableTxt.append(conta.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCliente()!=null){
				contableTxt.append(conta.getCliente());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getRfc()!=null){
				contableTxt.append(conta.getRfc());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaActivacion()!=null){
				String cadenaA = conta.getFechaActivacion().substring(0, 2);
				String cadenaB = conta.getFechaActivacion().substring(3, 5);
				String cadenaC = conta.getFechaActivacion().substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getFechaFirma()!=null){
				String cadenaA = conta.getFechaFirma().substring(0, 2);
				String cadenaB = conta.getFechaFirma().substring(3, 5);
				String cadenaC = conta.getFechaFirma().substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			
			if(conta.getTipoCartera()!=null){
				contableTxt.append(conta.getTipoCartera());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEtapa()!=null){
				contableTxt.append(conta.getEtapa());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCapital()!=null){
				contableTxt.append(conta.getCapital());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getInteres()!=null){
				contableTxt.append(conta.getInteres());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTotalCartera()!=null){
				contableTxt.append(conta.getTotalCartera());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getMontoReserva()!=null){
				contableTxt.append(conta.getMontoReserva());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			contableTxt.append((conta.getComisionPorCobrar()==null?0.0:conta.getComisionPorCobrar())+(conta.getComisionApertura()==null?0.0:conta.getComisionApertura()));
			contableTxt.append(",");
			
			contableTxt.append((conta.getIvaComisionPorCobrar()==null?0.0:conta.getIvaComisionPorCobrar())+(conta.getIvaComisionApertura()==null?0.0:conta.getIvaComisionApertura()));
			contableTxt.append(",");
			
//			if(conta.getComisionApertura()!=null){
//				contableTxt.append(conta.getComisionApertura());
//			}else{
//				contableTxt.append("");
//			}
//			contableTxt.append(",");
//			
//			if(conta.getIvaComisionApertura()!=null){
//				contableTxt.append(conta.getIvaComisionApertura());
//			}else{
//				contableTxt.append("");
//			}
//			contableTxt.append(",");
			
			if(conta.getIva()!=null){
				contableTxt.append(conta.getIva());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getFechaVencimiento()!=null){
				String cadenaA = conta.getFechaVencimiento().substring(0, 2);
				String cadenaB = conta.getFechaVencimiento().substring(3, 5);
				String cadenaC = conta.getFechaVencimiento().substring(6, 10);
				String cadenaFecha  = cadenaA+"/"+cadenaB+"/"+cadenaC;
				contableTxt.append(cadenaFecha);
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getTotalRecibos()!=null){
				contableTxt.append(conta.getTotalRecibos());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTasaBase()!=null){
				contableTxt.append(conta.getTasaBase());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getDiasAtraso()!=null){
				contableTxt.append(conta.getDiasAtraso());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPropietario()!=null){
				contableTxt.append(conta.getPropietario());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getVentaCarteraEstatus()!=null){
				contableTxt.append(conta.getVentaCarteraEstatus());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getEstatus()!=null){
				contableTxt.append(conta.getEstatus());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de mkRegisterIndividual");
		}
	}
	
	public String mkRegisterAgrupado(SqlConsultaVentaCartera conta) throws FinanMadridException {
		System.out.println("Generar Reporte de Cobros Aplicados...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getIdSubEstatus()!=null){
				contableTxt.append(conta.getIdSubEstatus());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionApertura()!=null){
				contableTxt.append(conta.getComisionApertura());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIvaComisionApertura()!=null){
				contableTxt.append(conta.getIvaComisionApertura());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCapitalVigenteNoExigible()!=null){
				contableTxt.append(conta.getCapitalVigenteNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCapitalVigenteExigible()!=null){
				contableTxt.append(conta.getCapitalVigenteExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCapitalVencidoNoExigible()!=null){
				contableTxt.append(conta.getCapitalVencidoNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCapitalVencidoExigible()!=null){
				contableTxt.append(conta.getCapitalVencidoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getInteresVigenteNoExigible()!=null){
				contableTxt.append(conta.getInteresVigenteNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getInteresVigenteExigible()!=null){
				contableTxt.append(conta.getInteresVigenteExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getInteresVencidoNoExigible()!=null){
				contableTxt.append(conta.getInteresVencidoNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getInteresVencidoExigible()!=null){
				contableTxt.append(conta.getInteresVencidoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getIvaVigenteNoExigible()!=null){
				contableTxt.append(conta.getIvaVigenteNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getIvaVigenteExigible()!=null){
				contableTxt.append(conta.getIvaVigenteExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			if(conta.getIvaVencidoNoExigible()!=null){
				contableTxt.append(conta.getIvaVencidoNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIvaVencidoExigible()!=null){
				contableTxt.append(conta.getIvaVencidoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionInteresDiferidoVigenteNoExigible()!=null){
				contableTxt.append(conta.getComisionInteresDiferidoVigenteNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionInteresDiferidoVigenteExigible()!=null){
				contableTxt.append(conta.getComisionInteresDiferidoVigenteExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionInteresDiferidoVencidoNoExigible()!=null){
				contableTxt.append(conta.getComisionInteresDiferidoVencidoNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionInteresDiferidoVencidoExigible()!=null){
				contableTxt.append(conta.getComisionInteresDiferidoVencidoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionIvaDiferidoVigenteNoExigible()!=null){
				contableTxt.append(conta.getComisionIvaDiferidoVigenteNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionIvaDiferidoVigenteExigible()!=null){
				contableTxt.append(conta.getComisionIvaDiferidoVigenteExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionIvaDiferidoVencidoNoExigible()!=null){
				contableTxt.append(conta.getComisionIvaDiferidoVencidoNoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionIvaDiferidoVencidoExigible()!=null){
				contableTxt.append(conta.getComisionIvaDiferidoVencidoExigible());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getComisionPorCobrar()!=null){
				contableTxt.append(conta.getComisionPorCobrar());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIvaComisionPorCobrar()!=null){
				contableTxt.append(conta.getIvaComisionPorCobrar());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getMontoReserva()!=null){
				contableTxt.append(conta.getMontoReserva());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTipoCartera()!=null){
				contableTxt.append(conta.getTipoCartera());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getCapital()!=null){
				contableTxt.append(conta.getCapital());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getInteres()!=null){
				contableTxt.append(conta.getInteres());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getTotalCartera()!=null){
				contableTxt.append(conta.getTotalCartera());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIva()!=null){
				contableTxt.append(conta.getIva());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");

			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de mkRegisterAgrupado");
		}
	}
	
	public String mkRegisterPolizaVentaCartera(SqlConsultaVentaCarteraMontos conta, TipoCartera tipoCartera) throws FinanMadridException {
		System.out.println("Generar mkRegisterPolizaVentaCartera...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(TipoCartera.CONSUMO.getId().equals(tipoCartera.getId())) {
				
				if("D3".equals(conta.getCargo())){
					contableTxt.append("13110703010100");
				}else if("D4".equals(conta.getCargo())) {
					contableTxt.append("13110703020100");
				}else if("D5".equals(conta.getCargo())) {
					contableTxt.append("13506103010100");
				}else if("D6".equals(conta.getCargo())) {
					contableTxt.append("13506103020100");
				}else if("D7".equals(conta.getCargo())) {
					contableTxt.append("13600210100100");
				}else if("D8".equals(conta.getCargo())) {
					contableTxt.append("13600210200100");
				}else if("D9".equals(conta.getCargo())) {
					contableTxt.append("14010303010000");
				}else if("D10".equals(conta.getCargo())) {
					contableTxt.append("14010304010000");
				}else if("D11".equals(conta.getCargo())) {
					contableTxt.append("14010307010000");
				}else if("D12".equals(conta.getCargo())) {
					contableTxt.append("14019001030100");
				}else if("D13".equals(conta.getCargo())) {
					contableTxt.append("50500501010000");
				}else if("D14".equals(conta.getCargo())) {
					contableTxt.append("13916703010100");
				}else if("D15".equals(conta.getCargo())) {
					contableTxt.append("13915203100100");
				}else if("D16".equals(conta.getCargo())) {
					contableTxt.append("13916203100100");
				}else if("D17".equals(conta.getCargo())) {
					contableTxt.append("62916107030101");
				}else if("D18".equals(conta.getCargo())) {
					contableTxt.append("62917024010100");
				}else if("D19".equals(conta.getCargo())) {
					contableTxt.append("62918204010100");
				}else if("D20".equals(conta.getCargo())) {
					contableTxt.append("24019005030100");
				}else if("D21".equals(conta.getCargo())) {
					contableTxt.append("51066103010000");
				}else if("D22".equals(conta.getCargo())) {
					contableTxt.append("24060101020100");
				}else if("D23".equals(conta.getCargo())) {
					contableTxt.append("11020201010100");
				}
				
			}else if(TipoCartera.COMERCIAL.getId().equals(tipoCartera.getId())){
				
				if("D3".equals(conta.getCargo())){
					contableTxt.append("13010701900101");
				}else if("D4".equals(conta.getCargo())) {
					contableTxt.append("13010701900201");
				}else if("D5".equals(conta.getCargo())) {
					contableTxt.append("13505101900101");
				}else if("D6".equals(conta.getCargo())) {
					contableTxt.append("13505101900201");
				}else if("D7".equals(conta.getCargo())) {
					contableTxt.append("13600101100101");
				}else if("D8".equals(conta.getCargo())) {
					contableTxt.append("13600101100102");
				}else if("D9".equals(conta.getCargo())) {
					contableTxt.append("14010303010000");
				}else if("D10".equals(conta.getCargo())) {
					contableTxt.append("14010304010000");
				}else if("D11".equals(conta.getCargo())) {
					contableTxt.append("14010307010000");
				}else if("D12".equals(conta.getCargo())) {
					contableTxt.append("14019001030100");
				}else if("D13".equals(conta.getCargo())) {
					contableTxt.append("13915701900101");
				}else if("D14".equals(conta.getCargo())) {
					contableTxt.append("13915101100101");
				}else if("D15".equals(conta.getCargo())) {
					contableTxt.append("13916101100101");
				}else if("D16".equals(conta.getCargo())) {
					contableTxt.append("62915701900101");
				}else if("D17".equals(conta.getCargo())) {
					contableTxt.append("62917011090101");
				}else if("D18".equals(conta.getCargo())) {
					contableTxt.append("62918101090101");
				}else if("D19".equals(conta.getCargo())) {
					contableTxt.append("50500501010000");
				}else if("D20".equals(conta.getCargo())) {
					contableTxt.append("24019005030100");
				}else if("D21".equals(conta.getCargo())) {
					contableTxt.append("51065101900101");
				}else if("D22".equals(conta.getCargo())) {
					contableTxt.append("24060101020100");
				}else if("D23".equals(conta.getCargo())) {
					contableTxt.append("11020201010100");
				}
				
			}
				
			contableTxt.append(",");
			
			if(TipoCartera.CONSUMO.getId().equals(tipoCartera.getId())) {
				
				if("D3".equals(conta.getCargo())){
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 1");
				}else if("D4".equals(conta.getCargo())) {
					contableTxt.append("INTERESES CREDITO CONSUMO ETAPA 1");
				}else if("D5".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 2");
				}else if("D6".equals(conta.getCargo())) {
					contableTxt.append("INTERESES CREDITO CONSUMO ETAPA 2");
				}else if("D7".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 3");
				}else if("D8".equals(conta.getCargo())) {
					contableTxt.append("INTERESES CREDITO CONSUMO ETAPA 3");
				}else if("D9".equals(conta.getCargo())) {
					contableTxt.append("IVA DEL INTERES CARTERA ETAPA 1");
				}else if("D10".equals(conta.getCargo())) {
					contableTxt.append("IVA DEL INTERES CARTERA ETAPA 2");
				}else if("D11".equals(conta.getCargo())) {
					contableTxt.append("IVA DEL INTERES CARTERA ETAPA 3");
				}else if("D12".equals(conta.getCargo())) {
					contableTxt.append("DEUDORES DIVERSOS (IVA VTA CARTERA)");
				}else if("D13".equals(conta.getCargo())) {
					contableTxt.append("PERDIDA POR CESION DE CARTERA DE CREDITO");
				}else if("D14".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 1 CONSUMO");
				}else if("D15".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 2 CONSUMO");
				}else if("D16".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 3 CONSUMO");
				}else if("D17".equals(conta.getCargo())) {
					contableTxt.append("EPRC PROVISION CONSUMO ETAPA 1");
				}else if("D18".equals(conta.getCargo())) {
					contableTxt.append("EPRC PROVISION CONSUMO ETAPA 2");
				}else if("D19".equals(conta.getCargo())) {
					contableTxt.append("EPRC PROVISION CONSUMO ETAPA 3");
				}else if("D20".equals(conta.getCargo())) {
					contableTxt.append("ACREEDORES COMISION POR APERTURA");
				}else if("D21".equals(conta.getCargo())) {
					contableTxt.append("PERIODIFICACION COM X APERTURA DE CUENTA CONSUMO");
				}else if("D22".equals(conta.getCargo())) {
					contableTxt.append("IVA X PAGAR PERIODIFICACION COM APERT");
				}else if("D23".equals(conta.getCargo())) {
					contableTxt.append("CI BANCO");
				}
				
			}else if(TipoCartera.COMERCIAL.getId().equals(tipoCartera.getId())){
				
				if("D3".equals(conta.getCargo())){
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 1");
				}else if("D4".equals(conta.getCargo())) {
					contableTxt.append("INTERESES CREDITO COMERCIAL ETAPA 1");
				}else if("D5".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 2");
				}else if("D6".equals(conta.getCargo())) {
					contableTxt.append("INTERESES CREDITO COMERCIAL ETAPA 2");
				}else if("D7".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 3");
				}else if("D8".equals(conta.getCargo())) {
					contableTxt.append("INTERESES CREDITO COMERCIAL ETAPA 3");
				}else if("D9".equals(conta.getCargo())) {
					contableTxt.append("IVA DEL INTERES CARTERA ETAPA 1");
				}else if("D10".equals(conta.getCargo())) {
					contableTxt.append("IVA DEL INTERES CARTERA ETAPA 2");
				}else if("D11".equals(conta.getCargo())) {
					contableTxt.append("IVA DEL INTERES CARTERA ETAPA 3");
				}else if("D12".equals(conta.getCargo())) {
					contableTxt.append("DEUDORES DIVERSOS (IVA VTA CARTERA)");
				}else if("D13".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 1 COMERCIAL");
				}else if("D14".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 2 COMERCIAL");
				}else if("D15".equals(conta.getCargo())) {
					contableTxt.append("CARTERA DE CREDITO CON RIESGO DE CREDITO ETAPA 3 COMERCIAL");
				}else if("D16".equals(conta.getCargo())) {
					contableTxt.append("EPRC PROVISION COMERCIAL ETAPA 1");
				}else if("D17".equals(conta.getCargo())) {
					contableTxt.append("EPRC PROVISION COMERCIAL ETAPA 2");
				}else if("D18".equals(conta.getCargo())) {
					contableTxt.append("EPRC PROVISION COMERCIAL ETAPA 3");
				}else if("D19".equals(conta.getCargo())) {
					contableTxt.append("PERDIDA POR CESION DE CARTERA DE CREDITO");
				}else if("D20".equals(conta.getCargo())) {
					contableTxt.append("ACREEDORES COMISION POR APERTURA");
				}else if("D21".equals(conta.getCargo())) {
					contableTxt.append("PERIODIFICACION COM X APERTURA DE CUENTA COMERCIAL");
				}else if("D22".equals(conta.getCargo())) {
					contableTxt.append("IVA X PAGAR PERIODIFICACION COM APERT");
				}else if("D23".equals(conta.getCargo())) {
					contableTxt.append("CI BANCO");
				}
				
				
			}
						
			contableTxt.append(",");
			
			if(conta.getCargoValor()!=null){
				contableTxt.append(conta.getCargoValor());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			
			if(conta.getAbonoValor()!=null){
				contableTxt.append(conta.getAbonoValor());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
						
			
			if("D3".equals(conta.getCargo())){
				contableTxt.append("Saldo de capital etapa 1 generada en la venta de cartera");
			}else if("D4".equals(conta.getCargo())) {
				contableTxt.append("Saldo de interes etapa 1 generada en la venta de cartera");
			}else if("D5".equals(conta.getCargo())) {
				contableTxt.append("Saldo de capital etapa 2 generada en la venta de cartera");
			}else if("D6".equals(conta.getCargo())) {
				contableTxt.append("Saldo de interes etapa 2 generada en la venta de cartera");
			}else if("D7".equals(conta.getCargo())) {
				contableTxt.append("Saldo de capital etapa 3 generada en la venta de cartera");
			}else if("D8".equals(conta.getCargo())) {
				contableTxt.append("Saldo de interes etapa 3 generada en la venta de cartera");
			}else if("D9".equals(conta.getCargo())) {
				contableTxt.append("Saldo de IVA interes etapa 1 generada en la venta de cartera");
			}else if("D10".equals(conta.getCargo())) {
				contableTxt.append("Saldo de IVA interes etapa 2 generada en la venta de cartera");
			}else if("D11".equals(conta.getCargo())) {
				contableTxt.append("Saldo de IVA interes etapa 3 generada en la venta de cartera");
			}else if("D12".equals(conta.getCargo())) {
				contableTxt.append("Saldo del IVA interes ya sea etapa 1 2 y 3");
			}else if("D13".equals(conta.getCargo())) {
				contableTxt.append("Saldo de la reserva generada ya sea etapa 1 2 y 3");
			}else if("D14".equals(conta.getCargo())) {
				contableTxt.append("Saldo reserva etapa 1 generada en la venta de cartera");
			}else if("D15".equals(conta.getCargo())) {
				contableTxt.append("Saldo reserva etapa 2 generada en la venta de cartera");
			}else if("D16".equals(conta.getCargo())) {
				contableTxt.append("Saldo reserva etapa 3 generada en la venta de cartera");
			}else if("D17".equals(conta.getCargo())) {
				contableTxt.append("Saldo reserva etapa 1 generada en la venta de cartera");
			}else if("D18".equals(conta.getCargo())) {
				contableTxt.append("Saldo reserva etapa 2 generada en la venta de cartera");
			}else if("D19".equals(conta.getCargo())) {
				contableTxt.append("Saldo reserva etapa 3 generada en la venta de cartera");
			}else if("D20".equals(conta.getCargo())) {
				contableTxt.append("Saldo de comision apertura por cobrar e IVA comision apertura por cobrar");
			}else if("D21".equals(conta.getCargo())) {
				contableTxt.append("Saldo de comision apertura por cobrar");
			}else if("D22".equals(conta.getCargo())) {
				contableTxt.append("Saldo de IVA comision apertura por cobrar");
			}else if("D23".equals(conta.getCargo())) {
				contableTxt.append("Neteo suma de capital+interes menos perdida por secion de cartera de credito");
			}
			
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar Reporte de mkRegisterPolizaVentaCartera");
		}
	}
		
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setReporteCarterasManejador(ReporteCarterasService reporteCarterasManejador) {
		this.reporteCarterasManejador = reporteCarterasManejador;
	}
	
	
	
}