package finanmadrid.dominio.procesos.renovacionSeguros;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.CargaArchivoErrores;
import org.fmm.archivos.excel.ArchivoXlsHoja;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.beans.procesos.renovacionesSeguros.IncrementoRenovacionesBean;
import finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoFinanciamiento;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacion;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.FormaLiquidacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.BitacoraAmortizacionesService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.IncrementosService;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.operacionesFinanmadrid.TarifaService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.dominio.seguros.ConstantesSeguros.OrigenSeguro;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoRenovacion;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.autorizaciones.solicitudesAnteriores.ConsultaAmortizacionesTodoSqlFilter;
import finanmadrid.persistencia.filters.cobros.DatosTablaAmortizacionSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaConteoRecibosTablaSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaDatosPolizasSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaPagosFueraRangoSinSegurosSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaRangosActivosNiveladosSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaRangosCoberturasSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaRangosCoberturasSqlFilter.ModeProcessRangosCoberturas;
import finanmadrid.persistencia.filters.procesos.renovaciones.ReglasRenovacionesSegurosSqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.VencimientoCampaniaSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatFtAmortizaMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatFtNiveladaRangosCoberturas;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionados;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;
import finanmadrid.persistencia.pojo.SqlConsultaConteoTabla;
import finanmadrid.persistencia.pojo.SqlConsultaDatosPoliza;
import finanmadrid.persistencia.pojo.SqlConsultaRangosActivosNivelada;
import finanmadrid.persistencia.pojo.SqlConsultaRangosNivelada;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro2;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;
import finanmadrid.persistencia.pojo.SqlFueraRangoMontosSinSeguros;
import finanmadrid.persistencia.pojo.SqlPoliza;
import finanmadrid.persistencia.pojo.SqlReglasRenovacionesSeguros;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.seguros.FmatfTAvisoRenovaciones;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoraBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTSeguimientoRenSeg;
import finanmadrid.persistencia.servicios.FilterService;


@SuppressWarnings("unchecked")
public class RenovacionesSegurosManejador extends SiafaManejador implements RenovacionesSegurosService {
	
	private static Log log = LogFactory.getLog(RenovacionesSegurosManejador.class);
	
	private FilterService filterService;
	private ContabilidadService contabilidadManejador;	
	private SegurosService segurosManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador; 
	private IncrementosService incrementosManejador;
	private AmortizacionService amortizacionManejador;
	private BitacoraAmortizacionesService bitacoraAmortizacionesManejador;
	private TarifaService tarifaManejador;
	private RenovacionesSegurosService renovacionesSegurosManejador;
	private ArchivosService archivosManejador;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#ejecutarRenovacionSeguro(finanmadrid.persistencia.pojo.seguros.FmatfTCargaArchivo, finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean)
	 */
	@Override
	public void ejecutarRenovacionSeguro(ArchivoCargado cargaArchivo, RenovacionesSegurosBean renovacionesSegurosBean, CatUsuarios usuario, Long IdNiveladaRangos) throws FinanMadridException, ValidationException {
		try {
			
			String contrato = "";
			contrato = Parser.lpad(renovacionesSegurosBean.getContrato().trim(), '0', 13);

			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contrato);
			
			Long idPolizaSegurosAnterior = (Long) findUniqueByProperty(UniqueOperation.max("idPolizaSeguros"), "id.operaciones.idOper", operaciones.getIdOper(), FmatfTPolizaSeguros.class);				
			Long idBroker = TipoBroker.MURGUIA.getId();
			
			FmatfTPolizaSeguros polizaSeguros = guardarRenovacionSeguro(operaciones.getIdOper(), operaciones.getFmatfTCatEstatusCartera().getIdEstatusCartera() ,idBroker, renovacionesSegurosBean, usuario,IdNiveladaRangos);
			
			Long numeroReciboIncremento =  (Long) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? and id.idPolizaSeguros = ?", operaciones.getIdOper(), polizaSeguros.getIdPolizaSeguros());
			
			guardarSeguimientoRenovaciones(operaciones.getIdOper(), operaciones.getFechaFirma(), renovacionesSegurosBean, cargaArchivo.getIdCargaArchivo(), idPolizaSegurosAnterior, polizaSeguros.getIdPolizaSeguros(), numeroReciboIncremento);
			guardarAvisoRenovacion(renovacionesSegurosBean);
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"Error al elecutar renovacion de seguro");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#ejecutarRenovacionSeguro(finanmadrid.persistencia.pojo.seguros.FmatfTCargaArchivo, finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean)
	 */
	@Override
	public void ejecutarRenovacionSeguroRetro(ArchivoCargado cargaArchivo, RenovacionesSegurosBean renovacionesSegurosBean, CatUsuarios usuario, String fechaRetro, Long idNiveladaRangos) throws FinanMadridException, ValidationException {
		try {
			
			String contrato = "";
			contrato = Parser.lpad(renovacionesSegurosBean.getContrato().trim(), '0', 13);

			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contrato);
			
			Long idPolizaSegurosAnterior = (Long) findUniqueByProperty(UniqueOperation.max("idPolizaSeguros"), "id.operaciones.idOper", operaciones.getIdOper(), FmatfTPolizaSeguros.class);				
			Long idBroker = TipoBroker.MURGUIA.getId();
			
			FmatfTPolizaSeguros polizaSeguros = guardarRenovacionSeguroRetro(operaciones.getIdOper(), operaciones.getFmatfTCatEstatusCartera().getIdEstatusCartera() ,idBroker, renovacionesSegurosBean, usuario, fechaRetro,idNiveladaRangos);
			
			Long numeroReciboIncremento =  (Long) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? and id.idPolizaSeguros = ?", operaciones.getIdOper(), polizaSeguros.getIdPolizaSeguros());
			
			guardarSeguimientoRenovaciones(operaciones.getIdOper(), operaciones.getFechaFirma(), renovacionesSegurosBean, cargaArchivo.getIdCargaArchivo(), idPolizaSegurosAnterior, polizaSeguros.getIdPolizaSeguros(), numeroReciboIncremento);
			guardarAvisoRenovacion(renovacionesSegurosBean);
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"Error al elecutar renovacion de seguro retroactivo");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#ejecutarRenovacionSeguro(finanmadrid.persistencia.pojo.seguros.FmatfTCargaArchivo, finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean)
	 */
	@Override
	public void ejecutarRenovacionSeguroRetroactivo(ArchivoCargado cargaArchivo, RenovacionesSegurosBean renovacionesSegurosBean, Long recibo, String fechaAplicacion, CatUsuarios usuario) throws FinanMadridException, ValidationException {
		try {
			
			String contrato = "";
			contrato = Parser.lpad(renovacionesSegurosBean.getContrato().trim(), '0', 13);

			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", contrato);
			
			//Long idPolizaSegurosAnterior = (Long) findUniqueByProperty(UniqueOperation.max("idPolizaSeguros"), "id.operaciones.idOper", operaciones.getIdOper(), FmatfTPolizaSeguros.class);
			Long idPolizaSegurosAnterior = (Long) findUniqueByProperties(FmatfTPolizaSeguros.class, UniqueOperation.max("idPolizaSeguros"), "operaciones.idOper = ? and fmatfTCatEstatusPoliza.idEstatusPoliza = 1", operaciones.getIdOper());
			Long idBroker = TipoBroker.MURGUIA.getId();
			
			FmatfTPolizaSeguros polizaSeguros = guardarRenovacionSeguroRetroactivo(operaciones.getIdOper(), operaciones.getFmatfTCatEstatusCartera().getIdEstatusCartera() ,idBroker, recibo, fechaAplicacion, renovacionesSegurosBean, usuario);
			
			Long numeroReciboIncremento =  (Long) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? and id.idPolizaSeguros = ?", operaciones.getIdOper(), polizaSeguros.getIdPolizaSeguros());
			
			guardarSeguimientoRenovaciones(operaciones.getIdOper(), operaciones.getFechaFirma(), renovacionesSegurosBean, cargaArchivo.getIdCargaArchivo(), idPolizaSegurosAnterior, polizaSeguros.getIdPolizaSeguros(), numeroReciboIncremento);
			guardarAvisoRenovacion(renovacionesSegurosBean);
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"Error al elecutar renovacion de seguro");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#guardarRenovacionSeguro(java.lang.Long, java.lang.Long, java.lang.Long, finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean)
	 */
	@Override
	public FmatfTPolizaSeguros guardarRenovacionSeguro(Long idOper, Long idEstatusCartera, Long idBroker, RenovacionesSegurosBean bean, CatUsuarios usuario,Long IdNiveladaRangos) throws FinanMadridException, ValidationException {
		log.debug("consultarCotizacionesSeguros...");
		try {
			
			Date fechaHoy = DateUtils.truncate(new Date(), Calendar.DATE);
			
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				Date fechaCorrespondienteNivelada = Parser.obtenerFechaRestandoOsumandoMeses(Parser.mkDate(bean.getVigenciaInicial()), -1);
				Timestamp tiempo = new java.sql.Timestamp(fechaCorrespondienteNivelada.getTime());
				fechaHoy = tiempo;
			}
			
			
			SqlRecibo reciboIncremento = incrementosManejador.consultarReciboIncremento(idOper, fechaHoy);
			
			//TODO Revisar si el recibo a incrementar ya fue aplicado para el mismo tipo de Seguro
			
			
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", idOper,idContingencia.shortValue());
			
			Long idTipoSeguro = new Long(bean.getTipoPoliza());
			
			Long reciboArranqueIncrementoContingencia = 0L;
			
			if(fmatfTContingenciaDetalle != null) {
					if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals
							(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
					Long   idNivelada = IdNiveladaRangos;
					
					// 2.- es el ultimo rango de cobertura
					Boolean validacionRango = false;
					Long ultimoIdNiveladaRango = null;
					List<FmatFtNiveladaRangosCoberturas> todosRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
							, "prospectoOperaciones.idProsOper = ? order by idNiveladaRangos desc ", prospectoOperaciones.getIdProsOper());
					if(!todosRangosCoberturasList.isEmpty()) {
						for (FmatFtNiveladaRangosCoberturas element : todosRangosCoberturasList) {
							ultimoIdNiveladaRango = element.getIdNiveladaRangos();
							break;
						}
					}
					if(idNivelada.equals(ultimoIdNiveladaRango)) {
						validacionRango = true;
					}
				
					// 3.- autorizacion de seguros
					Boolean validacionPolizaExterna = false;
					List<FmatFtNiveladaRangosCoberturas> buscarUltimoRangoList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
							, "prospectoOperaciones.idProsOper = ? order by idNiveladaRangos desc ", prospectoOperaciones.getIdProsOper());
					if(!buscarUltimoRangoList.isEmpty()) {
						for (FmatFtNiveladaRangosCoberturas element : buscarUltimoRangoList) {
							
							if(TipoSeguro.AUTO.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {

								if(element.getPolizaExtraAuto() == null) {
									validacionPolizaExterna = false;
									break;
								}else if(element.getPolizaExtraAuto().equals("N")) {
									validacionPolizaExterna = false;
									break;
								}else if(element.getPolizaExtraAuto().equals("S")) {
									validacionPolizaExterna = true;
									break;
								}
							}else if(TipoSeguro.VIDA.getId().equals(Parser.mkLong(bean.getTipoPoliza().trim()))) {

								if(element.getPolizaExtraVida() == null) {
									validacionPolizaExterna = false;
									break;
								}else if(element.getPolizaExtraVida().equals("N")) {
									validacionPolizaExterna = false;
									break;
								}else if(element.getPolizaExtraVida().equals("S")) {
									validacionPolizaExterna = true;
									break;
								}
							}
						}
					}
					
					if(validacionRango = true && validacionPolizaExterna == true  ) {
						
						System.out.println("se respeta la fecha sysdate");

				   }else {
					   
					   
						Long conteoEjecucion = SiafaConstantes.CERO_LONG;
						
						List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class
								, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",idOper);
						if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
							for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
									if(element.getConteoEjecucion() != null){
										conteoEjecucion = element.getConteoEjecucion();
										break;
								}
							}
						}
						
						
						FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturas = (FmatFtNiveladaRangosCoberturas) findUniqueByProperties(FmatFtNiveladaRangosCoberturas.class, 
								"operaciones.idOper = ? and idNiveladaRangos = ? ",idOper, IdNiveladaRangos);
						
						if (TipoSeguro.AUTO.getId().equals(idTipoSeguro)) {
							
							List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaAutoList = (List<FmatFtAmortizaMensualidadNivelada>)
									findByProperties(FmatFtAmortizaMensualidadNivelada.class
											, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
													//+ "and insoluto = 0.0 and amortizacion = 0.0 and interes = 0.0 and iva = 0.0 "
													+ "and fechaInicio = ? "
													+ "order by idAmortizaMensualidadNivelada asc"
									,idOper,conteoEjecucion,AccesoriosAmortizacion.SEGURO_AUTO.getId(),fmatFtNiveladaRangosCoberturas.getFechaInicialRangoArranque());
							if(!FmatFtAmortizaMensualidadNiveladaAutoList.isEmpty()) {
								
								for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaAutoList) {
									reciboArranqueIncrementoContingencia = element.getNumeroRecibo();
									break;
								}
							}
							
							
							
							
						} else if (TipoSeguro.VIDA.getId().equals(idTipoSeguro)) {
							List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaVidaList = (List<FmatFtAmortizaMensualidadNivelada>)
									findByProperties(FmatFtAmortizaMensualidadNivelada.class
											, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
													//+ "and insoluto = 0.0 and amortizacion = 0.0 and interes = 0.0 and iva = 0.0 "
													+ "and fechaInicio = ? "
													+ "order by idAmortizaMensualidadNivelada asc"
									,idOper,conteoEjecucion,AccesoriosAmortizacion.SEGURO_VIDA.getId(),fmatFtNiveladaRangosCoberturas.getFechaInicialRangoArranque());
							if(!FmatFtAmortizaMensualidadNiveladaVidaList.isEmpty()) {
								
								for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaVidaList) {
									reciboArranqueIncrementoContingencia = element.getNumeroRecibo();
									break;
								}
							}
						}
						
						reciboIncremento.setNumeroRecibo(reciboArranqueIncrementoContingencia);
					   
					   
					   
					   
				   }
				}
			}
			
			
			SqlCotizacionSeguro2 cotizacionSeguro = new SqlCotizacionSeguro2();
			
			cotizacionSeguro.setIdTipoSeguro(idTipoSeguro);					
			cotizacionSeguro.setIdOrigenSeguro(OrigenSeguro.INTERNO.getId());
			cotizacionSeguro.setIdTipoBroker(idBroker);
			cotizacionSeguro.setIdFormaLiquidacion(FormaLiquidacion.FINANCIADO.getId());
			
			cotizacionSeguro.setAseguradora(bean.getAseguradora());			
			
			cotizacionSeguro.setFechaInicioVig(Parser.mkDate(bean.getVigenciaInicial()));
			cotizacionSeguro.setFechaFinVig(Parser.mkDate(bean.getVigenciaFinal()));			
			cotizacionSeguro.setIdTipoFinanciamiento(TipoFinanciamiento.MULTIANUAL.getId());
			
			cotizacionSeguro.setDerechoPoliza(bean.getDerechoPoliza());			
			cotizacionSeguro.setMontoTotal(bean.getMontoTotalPrima());
			
//			cotizacionSeguro.setMontoAnual(montoAnual);
			
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro =  segurosManejador.guardarCotizacionSeguro(cotizacionSeguro);
			
			SqlPoliza sqlPoliza = new SqlPoliza();
			sqlPoliza.setIdOper(idOper);
			sqlPoliza.setFechaAplicacion(new Date());
			sqlPoliza.setIdTipoBroker(idBroker);
			sqlPoliza.setIdTipoSeguro(idTipoSeguro);
			sqlPoliza.setPoliza(bean.getPoliza());
			sqlPoliza.setIdCotizacionSeguro(fmatfTCotizacionSeguro.getIdCotizacionSeguro());
			
			FmatfTPolizaSeguros fmatfTPolizaSeguros = segurosManejador.guardarPolizaSeguro(sqlPoliza);
			
			// Eliminando relaciones anteriores
				List<FmatfTRelAmortizaSeguro> relAmortizaSeguroList = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
				//eliminar(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
				
				List<FmatfTBitAmortizaModifica> bitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
				//eliminar(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
				
			//Se deja el objeto operaciones para estandarizar la generacion de la bitacora en el aspecto AmortizacionModificacionesAOP
			incrementosManejador.guardarIncremento(idOper, idTipoSeguro,reciboIncremento.getNumeroRecibo(), fmatfTCotizacionSeguro.getPrimaTotal(),usuario,IdNiveladaRangos);
			guardarContabilidadIncremento(idOper, idEstatusCartera, reciboIncremento.getNumeroRecibo(), fmatfTPolizaSeguros.getIdPolizaSeguros(), fmatfTCotizacionSeguro.getPrimaTotal(), idTipoSeguro);
			insertar(new FmatfTRelAmortizaSeguro(idOper, reciboIncremento.getNumeroRecibo(), fmatfTPolizaSeguros.getIdPolizaSeguros()));

			
			// Guardando relaciones anteriores
				for (FmatfTBitAmortizaModifica fmatfTBitAmortizaModifica : bitAmortizaModificaList) {
					//insertar(fmatfTBitAmortizaModifica);
				}
				
				for (FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro : relAmortizaSeguroList) {
					//insertar(fmatfTRelAmortizaSeguro);
				}
				
			return fmatfTPolizaSeguros;
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general", "Al consultar: consultarCotizacionesSeguros.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#guardarRenovacionSeguro(java.lang.Long, java.lang.Long, java.lang.Long, finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean)
	 */
	@Override
	public FmatfTPolizaSeguros guardarRenovacionSeguroRetro(Long idOper, Long idEstatusCartera, Long idBroker, RenovacionesSegurosBean bean, CatUsuarios usuario, String fechaRetro, Long idNiveladaRangos) throws FinanMadridException, ValidationException {
		log.debug("consultarCotizacionesSeguros...");
		try {
			
			Long idTipoSeguro = new Long(bean.getTipoPoliza());
			
			SqlCotizacionSeguro2 cotizacionSeguro = new SqlCotizacionSeguro2();
			
			cotizacionSeguro.setIdTipoSeguro(idTipoSeguro);					
			cotizacionSeguro.setIdOrigenSeguro(OrigenSeguro.INTERNO.getId());
			cotizacionSeguro.setIdTipoBroker(idBroker);
			cotizacionSeguro.setIdFormaLiquidacion(FormaLiquidacion.FINANCIADO.getId());
			
			cotizacionSeguro.setAseguradora(bean.getAseguradora());			
			
			cotizacionSeguro.setFechaInicioVig(Parser.mkDate(bean.getVigenciaInicial()));
			cotizacionSeguro.setFechaFinVig(Parser.mkDate(bean.getVigenciaFinal()));			
			cotizacionSeguro.setIdTipoFinanciamiento(TipoFinanciamiento.MULTIANUAL.getId());
			
			cotizacionSeguro.setDerechoPoliza(bean.getDerechoPoliza());			
			cotizacionSeguro.setMontoTotal(bean.getMontoTotalPrima());
			
//			cotizacionSeguro.setMontoAnual(montoAnual);
			
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro =  segurosManejador.guardarCotizacionSeguro(cotizacionSeguro);
			
			SqlPoliza sqlPoliza = new SqlPoliza();
			sqlPoliza.setIdOper(idOper);
			sqlPoliza.setFechaAplicacion(new SimpleDateFormat("dd/MM/yyyy").parse(fechaRetro));
			sqlPoliza.setIdTipoBroker(idBroker);
			sqlPoliza.setIdTipoSeguro(idTipoSeguro);
			sqlPoliza.setPoliza(bean.getPoliza());
			sqlPoliza.setIdCotizacionSeguro(fmatfTCotizacionSeguro.getIdCotizacionSeguro());
			
			FmatfTPolizaSeguros fmatfTPolizaSeguros = segurosManejador.guardarPolizaSeguroRetroactivo(sqlPoliza);
			
			//Date fechaHoy = DateUtils.truncate(new Date(), Calendar.DATE);
			//SqlRecibo reciboIncremento = incrementosManejador.consultarReciboIncremento(idOper, fechaHoy);
			Date fechaRetroactivo = DateUtils.truncate(new SimpleDateFormat("dd/MM/yyyy").parse(fechaRetro), Calendar.DATE);
			SqlRecibo reciboIncremento = incrementosManejador.consultarReciboIncremento(idOper, fechaRetroactivo);			
			
			// Eliminando relaciones anteriores
			List<FmatfTRelAmortizaSeguro> relAmortizaSeguroList = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
			//eliminar(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
				
			List<FmatfTBitAmortizaModifica> bitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
			//eliminar(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());

			/** CODIGO PARA CONSIDERAR CALCULO DE LA COMISION PARA CONTRATOS COVID O CARENCIA - INICIO // Se considera el código incluido en el Aspecto **/

			Double mensualidadAnterior = amortizacionManejador.obtenerMensualidadActual(idOper);
			List<SqlRecibo> reciosNoExigibleList = consultasAmortizacionesManejador.consultarNoExigiblesSinCobro(idOper, fechaRetroactivo);
			
			//Elemento de código I
			ConsultaAmortizacionesTodoSqlFilter sqlfilter = new ConsultaAmortizacionesTodoSqlFilter(idOper);
			List<SqlConsultaAmortizaciones> listaAmortizacionAnterior = (List<SqlConsultaAmortizaciones>) filterService.findBySqlFilter(sqlfilter);
			Double comisionAnterior =0.0;	
			Double interesAnterior = 0.0;
			if (!reciosNoExigibleList.isEmpty()) {
				if(!listaAmortizacionAnterior.isEmpty()){
					for (SqlConsultaAmortizaciones element : listaAmortizacionAnterior) {
						if(reciosNoExigibleList.get(0).getNumeroRecibo().equals(element.getNumeroRecibo())){

									interesAnterior = element.getCobroInteres();
									comisionAnterior = tarifaManejador.consultarComisionXRecibo(idOper,reciosNoExigibleList.get(0).getNumeroRecibo());
									break;

						}
					}
				}
			} 
			//Fin Elemento de código I
			
			//ESPECIAL ATENCION//
			incrementosManejador.guardarIncrementoRetroactivo(idOper, idTipoSeguro, fmatfTCotizacionSeguro.getPrimaTotal(), fechaRetroactivo, usuario,idNiveladaRangos);
				
			if (!reciosNoExigibleList.isEmpty()) {
				SqlRecibo reciboPivote = reciosNoExigibleList.get(0);
				
				Double comisionTotal = 0.0;
				if(tarifaManejador.consultaCovidOcarencia(idOper)){
					comisionTotal = tarifaManejador.guardarCovidReCalculoPrevia(idOper, reciboPivote.getNumeroRecibo(),new Date(),interesAnterior,null);
				}else{
					comisionTotal = tarifaManejador.guardarComisionInteresReCalculoPrevia(idOper, reciboPivote.getNumeroRecibo(),new Date(),interesAnterior,null);
				}
				
				bitacoraAmortizacionesManejador.guardarBitacoraRetro(idOper, fechaRetroactivo, reciboPivote.getNumeroRecibo(), (long) reciosNoExigibleList.size(), mensualidadAnterior, usuario.getIdUsuario(), comisionTotal, comisionAnterior);
				
				FmatfTBitAmortizaModifica bita = tarifaManejador.consultaBitacoraAmortiza(idOper, reciboPivote.getNumeroRecibo());
				
				tarifaManejador.guardarComisionInteresReCalculo(idOper, reciboPivote.getNumeroRecibo(), bita.getIdBitacora(),new Date(),interesAnterior,null);
				tarifaManejador.guardarCovidReCalculo(idOper, reciboPivote.getNumeroRecibo(), bita.getIdBitacora(),new Date(),interesAnterior,null);
			}			

			
			
			/** CODIGO PARA CONSIDERAR CALCULO DE LA COMISION PARA CONTRATOS COVID O CARENCIA - FIN **/
			
			guardarContabilidadIncremento(idOper, idEstatusCartera, reciboIncremento.getNumeroRecibo(), fmatfTPolizaSeguros.getIdPolizaSeguros(), fmatfTCotizacionSeguro.getPrimaTotal(), idTipoSeguro);
			insertar(new FmatfTRelAmortizaSeguro(idOper, reciboIncremento.getNumeroRecibo(), fmatfTPolizaSeguros.getIdPolizaSeguros()));

			// Guardando relaciones anteriores
				for (FmatfTBitAmortizaModifica fmatfTBitAmortizaModifica : bitAmortizaModificaList) {
					//insertar(fmatfTBitAmortizaModifica);
				}
				
				for (FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro : relAmortizaSeguroList) {
					//insertar(fmatfTRelAmortizaSeguro);
				}
				
			return fmatfTPolizaSeguros;
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general", "Al consultar: consultarCotizacionesSeguros.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#guardarRenovacionSeguro(java.lang.Long, java.lang.Long, java.lang.Long, finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean)
	 */
	@Override
	public FmatfTPolizaSeguros guardarRenovacionSeguroRetroactivo(Long idOper, Long idEstatusCartera, Long idBroker, Long recibo, String fechaAplicacion, RenovacionesSegurosBean bean, CatUsuarios usuario) throws FinanMadridException, ValidationException {
		log.debug("consultarCotizacionesSeguros...");
		try {
			
			Long idTipoSeguro = new Long(bean.getTipoPoliza());
			
			SqlCotizacionSeguro2 cotizacionSeguro = new SqlCotizacionSeguro2();
			
			cotizacionSeguro.setIdTipoSeguro(idTipoSeguro);					
			cotizacionSeguro.setIdOrigenSeguro(OrigenSeguro.INTERNO.getId());
			cotizacionSeguro.setIdTipoBroker(idBroker);
			cotizacionSeguro.setIdFormaLiquidacion(FormaLiquidacion.FINANCIADO.getId());
			
			cotizacionSeguro.setAseguradora(bean.getAseguradora());			
			
			cotizacionSeguro.setFechaInicioVig(Parser.mkDate(bean.getVigenciaInicial()));
			cotizacionSeguro.setFechaFinVig(Parser.mkDate(bean.getVigenciaFinal()));			
			cotizacionSeguro.setIdTipoFinanciamiento(TipoFinanciamiento.MULTIANUAL.getId());
			
			cotizacionSeguro.setDerechoPoliza(bean.getDerechoPoliza());			
			cotizacionSeguro.setMontoTotal(bean.getMontoTotalPrima());
			
//			cotizacionSeguro.setMontoAnual(montoAnual);
			
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro =  segurosManejador.guardarCotizacionSeguro(cotizacionSeguro);
			
			SqlPoliza sqlPoliza = new SqlPoliza();
			sqlPoliza.setIdOper(idOper);
			//sqlPoliza.setFechaAplicacion(new Date());
			sqlPoliza.setFechaAplicacion(new SimpleDateFormat("dd/MM/yyyy").parse(fechaAplicacion));
			sqlPoliza.setIdTipoBroker(idBroker);
			sqlPoliza.setIdTipoSeguro(idTipoSeguro);
			sqlPoliza.setPoliza(bean.getPoliza());
			sqlPoliza.setIdCotizacionSeguro(fmatfTCotizacionSeguro.getIdCotizacionSeguro());
			
			FmatfTPolizaSeguros fmatfTPolizaSeguros = segurosManejador.guardarPolizaSeguroRetroactivo(sqlPoliza);
			
			//Date fechaHoy = DateUtils.truncate(new Date(), Calendar.DATE);
			//SqlRecibo reciboIncremento = incrementosManejador.consultarReciboIncremento(idOper, fechaHoy);
			
			Date fechaRetroactivo = DateUtils.truncate(new SimpleDateFormat("dd/MM/yyyy").parse(fechaAplicacion), Calendar.DATE);
			SqlRecibo reciboIncremento = incrementosManejador.consultarReciboIncremento(idOper, fechaRetroactivo);
			
			/*// Eliminando relaciones anteriores
				List<FmatfTRelAmortizaSeguro> relAmortizaSeguroList = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", idOper, recibo);
				eliminar(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", idOper, recibo);
				
				List<FmatfTBitAmortizaModifica> bitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", idOper, recibo);
				eliminar(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", idOper, recibo);
				
			//Se deja el objeto operaciones para estandarizar la generacion de la bitacora en el aspecto AmortizacionModificacionesAOP
			incrementosManejador.guardarIncremento(idOper, idTipoSeguro, fmatfTCotizacionSeguro.getPrimaTotal(),usuario);
			guardarContabilidadIncremento(idOper, idEstatusCartera, recibo, fmatfTPolizaSeguros.getIdPolizaSeguros(), fmatfTCotizacionSeguro.getPrimaTotal());
			insertar(new FmatfTRelAmortizaSeguro(idOper, recibo, fmatfTPolizaSeguros.getIdPolizaSeguros())); */
			
			// Eliminando relaciones anteriores
			List<FmatfTRelAmortizaSeguro> relAmortizaSeguroList = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
			eliminar(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
			
			List<FmatfTBitAmortizaModifica> bitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
			eliminar(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", reciboIncremento.getIdOper(), reciboIncremento.getNumeroRecibo());
			
		//Se deja el objeto operaciones para estandarizar la generacion de la bitacora en el aspecto AmortizacionModificacionesAOP
		incrementosManejador.guardarIncrementoRetroactivo(idOper, idTipoSeguro, fmatfTCotizacionSeguro.getPrimaTotal(), fechaRetroactivo, usuario,null);
		guardarContabilidadIncremento(idOper, idEstatusCartera, reciboIncremento.getNumeroRecibo(), fmatfTPolizaSeguros.getIdPolizaSeguros(), fmatfTCotizacionSeguro.getPrimaTotal(), idTipoSeguro);
		insertar(new FmatfTRelAmortizaSeguro(idOper, reciboIncremento.getNumeroRecibo(), fmatfTPolizaSeguros.getIdPolizaSeguros()));
		

			
			// Guardando relaciones anteriores
				for (FmatfTBitAmortizaModifica fmatfTBitAmortizaModifica : bitAmortizaModificaList) {
					insertar(fmatfTBitAmortizaModifica);
				}
				
				for (FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro : relAmortizaSeguroList) {
					insertar(fmatfTRelAmortizaSeguro);
				}
				
			return fmatfTPolizaSeguros;
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general", "Al consultar: consultarCotizacionesSeguros.");
		}
	}	
	
	/**
	 * 
	 * Genera registro contable para  
	 * 
	 * @param idOper
	 * @param idEstatusCartera
	 * @param numeroRecibo
	 * @param idPolizaSeguro
	 * @param primaTotal
	 * @throws FinanMadridException
	 */
	private void guardarContabilidadIncremento(Long idOper, Long idEstatusCartera, Long numeroRecibo,Long idPolizaSeguro, Double primaTotal, Long tipoSeguro) throws FinanMadridException, ValidationException {
		log.debug("Generando registro contable de incremneto de capital...");
		try {
			if(tipoSeguro.equals(1L)){
				Transaccion transaccion =  Transaccion.RENOVACION_VIGENTE;
				if(EstatusCartera.VENCIDO.getId().equals(idEstatusCartera)) {
					transaccion =  Transaccion.RENOVACION_VENCIDO;
				}
				IncrementoRenovacionesBean incrementoRenovacionesBean = new IncrementoRenovacionesBean(idOper, numeroRecibo, primaTotal,  idPolizaSeguro);
				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)incrementoRenovacionesBean , DireccionContable.ORDINARIO, transaccion.getId());
			}else{
				Transaccion transaccion =  Transaccion.RENOVACION_VIGENTE_VIDA;
				Transaccion transaccionAsis = Transaccion.RENOVACION_VIGENTE_ASISFUN;
				Double montoAsisFun = 0.0;
				if(EstatusCartera.VENCIDO.getId().equals(idEstatusCartera)) {
					transaccion =  Transaccion.RENOVACION_VENCIDO_VIDA;
					transaccionAsis = Transaccion.RENOVACION_VENCIDO_ASISFUN;
				}
				
				Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
				List<FmatfTSeguroAccFusionados> asis = new ArrayList<FmatfTSeguroAccFusionados>();
				asis = (List<FmatfTSeguroAccFusionados>) findByProperties(FmatfTSeguroAccFusionados.class, "id.idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
				if(!asis.isEmpty()) {
					for (FmatfTSeguroAccFusionados fmatfTSeguroAccFusionados : asis) {
						if(fmatfTSeguroAccFusionados != null) {
							montoAsisFun = fmatfTSeguroAccFusionados.getMontoTotal();
							IncrementoRenovacionesBean incrementoRenovacionesAsisFunBean = new IncrementoRenovacionesBean(idOper, numeroRecibo, montoAsisFun,  idPolizaSeguro);
							contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)incrementoRenovacionesAsisFunBean , DireccionContable.ORDINARIO, transaccionAsis.getId());						
						}				
					}	
				}
				IncrementoRenovacionesBean incrementoRenovacionesBean = new IncrementoRenovacionesBean(idOper, numeroRecibo, primaTotal,  idPolizaSeguro);
				contabilidadManejador.ejecutarGeneradorContabilidad((GuiableOperacion)incrementoRenovacionesBean , DireccionContable.ORDINARIO, transaccion.getId());
			}


			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar registro contable para incremento de capital");
		}
		
	}
	
	/**
	 * 
	 * @param idOper
	 * @param fechaInicioCredito
	 * @param bean
	 * @param idCargaArchivo
	 * @param idPolizaSegurosAnterior
	 * @param idPolizaSeguro
	 * @param numeroReciboIncremento
	 * @throws FinanMadridException
	 */
	private void guardarSeguimientoRenovaciones(Long idOper, Date fechaInicioCredito, RenovacionesSegurosBean bean, Long idCargaArchivo, Long idPolizaSegurosAnterior, Long idPolizaSeguro, Long numeroReciboIncremento) throws FinanMadridException, ValidationException {
		log.debug("Guardando seguimiento renovaciones...");
		try {
			
			FmatfTSeguimientoRenSeg fmatfTSeguimientoRenSeg = new FmatfTSeguimientoRenSeg(idPolizaSeguro);
			
			fmatfTSeguimientoRenSeg.setFmatfTCargaArchivo(new ArchivoCargado(idCargaArchivo));
			fmatfTSeguimientoRenSeg.setIdPolizaAnterior(idPolizaSegurosAnterior);
			
			SqlDatosTablaAmortizacion plazosBean = consultasAmortizacionesManejador.consultarPlazoActual(idOper);
		
			fmatfTSeguimientoRenSeg.setPlazoTotal(plazosBean.getPlazoActual());
			fmatfTSeguimientoRenSeg.setPlazoRemanente(plazosBean.getPlazoRemanente());
			fmatfTSeguimientoRenSeg.setFechaInicialCredito(fechaInicioCredito);
			fmatfTSeguimientoRenSeg.setFechaFinalCredito(plazosBean.getUltimoExigible());
			
			/////3.-MENSUALIDAD_ANTERIOR
			Long reciboOrdAnterior = (Long) findUniqueByProperties(Amortizaciones.class, UniqueOperation.max("id.numeroRecibo"), "id.operaciones.idOper = ? and catTiposAmortizacion.idTipoAmortizacion  = ? and id.numeroRecibo < ? ", idOper, TipoAmortizacion.ORDINARIO.getId(), numeroReciboIncremento);			
			Double mensualidadAnterior = (Double) findUniqueByProperties(Amortizaciones.class, UniqueOperation.sum("amortizacion + interes + iva"), "id.operaciones.idOper = ? and id.numeroRecibo = ? ", idOper, reciboOrdAnterior);
			fmatfTSeguimientoRenSeg.setMensualidadAnterior((mensualidadAnterior==null)?0.0:mensualidadAnterior);
			
			/////MENSUALIDAD_ACTUAL
			Long reciboOrdPosterior = (Long) findUniqueByProperties(Amortizaciones.class, UniqueOperation.min("id.numeroRecibo"), "id.operaciones.idOper = ? and catTiposAmortizacion.idTipoAmortizacion  = ? and id.numeroRecibo >= ? ", idOper, TipoAmortizacion.ORDINARIO.getId(), numeroReciboIncremento);
			Double mensualidadPosterior = (Double) findUniqueByProperties(Amortizaciones.class, UniqueOperation.sum("amortizacion + interes + iva"), "id.operaciones.idOper = ? and id.numeroRecibo = ? ", idOper, reciboOrdPosterior);
			fmatfTSeguimientoRenSeg.setMensualidadNueva((mensualidadPosterior==null)?0.0:mensualidadPosterior);
			
			fmatfTSeguimientoRenSeg.setStatusEnvioCorreo("N");
			
//			fmatfTSeguimientoRenSeg.setIdContactado(null);
//			fmatfTSeguimientoRenSeg.setIdTipoContacto(null);
//			fmatfTSeguimientoRenSeg.setIdEstatusSeguimiento(null);
//			fmatfTSeguimientoRenSeg.setIdMotivoRechazo(null);
//			fmatfTSeguimientoRenSeg.setObservaciones(null);
//			fmatfTSeguimientoRenSeg.setCorreoSeguimiento(null);
//			fmatfTSeguimientoRenSeg.setIdEstatusSeguimiento(null);
			
			guardar(fmatfTSeguimientoRenSeg);
	
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar seguimiento renovaciones.");
		}
	}
	
	/**
	 * 
	 * @param bean
	 * @throws FinanMadridException
	 */
	private void guardarAvisoRenovacion(RenovacionesSegurosBean bean) throws FinanMadridException, ValidationException {
		log.debug("Guardando aviso renovaciones...");
		Long periodo = null;
		periodo = getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
		Long idAviso = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MMM");
		
		try {
			// Guardar datos en la tabla 
			FmatfTAvisoRenovaciones aviso = new FmatfTAvisoRenovaciones();
			idAviso = getMaxID(FmatfTAvisoRenovaciones.class, "idAviso");
			aviso.setIdAviso(idAviso);
			aviso.setIdPeriodo(periodo + 1);
			aviso.setContrato(bean.getContrato());
			aviso.setTipoPoliza(bean.getTipoPoliza());
			aviso.setTipoAviso(2L);
			aviso.setMontoTotalPrima(bean.getMontoTotalPrima());
			aviso.setFechaAplicacion(sdf.format(new Date()));
			guardar(aviso);
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar seguimiento renovaciones.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService#consultaVencimientoCampania()
	 */
	@Override
	public void consultaVencimientoCampania() throws FinanMadridException {
		CatParametros param = (CatParametros) findById(SiafaConstantes.DIFERENCIA_DIAS, CatParametros.class);
		VencimientoCampaniaSqlFilter filter = new VencimientoCampaniaSqlFilter(Long.parseLong(param.getValor()));
		List <FmatfTSeguimientoRenSeg> list = (List<FmatfTSeguimientoRenSeg>) filterService.findBySqlFilter(filter);
		
		for(FmatfTSeguimientoRenSeg elemento : list){
			FmatfTSeguimientoRenSeg renSeg = new FmatfTSeguimientoRenSeg();
			renSeg = elemento;
			if(elemento.getIdContactado() != null){
				if(elemento.getIdContactado().equals(2L) && elemento.getIdEstatusSeguimiento().equals(1L)){
					renSeg.setIdStatusEfectivo(2L);
				}else if(elemento.getIdContactado().equals(2L) && elemento.getIdEstatusSeguimiento().equals(2L)){
					renSeg.setIdStatusEfectivo(2L);
				}else if(elemento.getIdContactado().equals(3L) && elemento.getIdEstatusSeguimiento().equals(1L)){
					renSeg.setIdStatusEfectivo(2L);
				}else if(elemento.getIdContactado().equals(3L) && elemento.getIdEstatusSeguimiento().equals(2L)){
					renSeg.setIdStatusEfectivo(2L);
				}else if(elemento.getIdContactado().equals(2L) && elemento.getIdEstatusSeguimiento() == null){
					renSeg.setIdStatusEfectivo(2L);
				}else if(elemento.getIdContactado().equals(3L) && elemento.getIdEstatusSeguimiento() == null){
					renSeg.setIdStatusEfectivo(2L);
				}else if(elemento.getIdContactado().equals(1L) && elemento.getIdEstatusSeguimiento().equals(2L)){
					renSeg.setIdStatusEfectivo(1L);
				}
				guardar(renSeg);
			}else{
				// Cuando no tiene registro en Contactado 
				renSeg.setIdStatusEfectivo(2L);
				guardar(renSeg);
			}
		}
		
	}
	
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaContrato(String numeroContrato) throws FinanMadridException {
		log.debug("consultaRangosRenovacionNiveladaContrato...");
		try {
			
			ConsultaRangosCoberturasSqlFilter sqlfilter = new ConsultaRangosCoberturasSqlFilter(ModeProcessRangosCoberturas.CONTRATO_COBERTURAS,numeroContrato);
			List<SqlConsultaRangosNivelada> listaAmortizacionAnterior = (List<SqlConsultaRangosNivelada>) filterService.findBySqlFilter(sqlfilter);
			return listaAmortizacionAnterior;
			
		} catch (Exception e) {
			throw e;
		}
	}
	
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaCandidatosVida() throws FinanMadridException {
		log.debug("consultaRangosRenovacionNiveladaCandidatosVida...");
		try {
			
			Long diasControlRenovacionLimiteInferior = SiafaConstantes.CERO_LONG;
			Long diasControlRenovacionLimiteSuperior = SiafaConstantes.CERO_LONG;
						
			CatParametros catParametrosLimiteInferior = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA);
			diasControlRenovacionLimiteInferior = Parser.mkLong(catParametrosLimiteInferior.getValor()); 
			CatParametros catParametrosLimiteSuperior = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA);
			diasControlRenovacionLimiteSuperior = Parser.mkLong(catParametrosLimiteSuperior.getValor()); 
			
			ConsultaRangosCoberturasSqlFilter sqlfilter = new ConsultaRangosCoberturasSqlFilter(ModeProcessRangosCoberturas.CANDIDATOS_RENOVAR_VIDA,diasControlRenovacionLimiteInferior,diasControlRenovacionLimiteSuperior);
			List<SqlConsultaRangosNivelada> listaAmortizacionAnterior = (List<SqlConsultaRangosNivelada>) filterService.findBySqlFilter(sqlfilter);
			return listaAmortizacionAnterior;
			
		} catch (Exception e) {
			throw e;
		}
	}
	
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaRetroactivosVida() throws FinanMadridException {
		log.debug("consultaRangosRenovacionNiveladaRetroactivosVida...");
		try {
			
			Long diasControlRenovacionLimiteInferior = SiafaConstantes.CERO_LONG;
			Long diasControlRenovacionLimiteSuperior = SiafaConstantes.CERO_LONG;
						
			CatParametros catParametrosLimiteInferior = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA_RETRO);
			diasControlRenovacionLimiteInferior = Parser.mkLong(catParametrosLimiteInferior.getValor()); 
			CatParametros catParametrosLimiteSuperior = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA_RETRO);
			diasControlRenovacionLimiteSuperior = Parser.mkLong(catParametrosLimiteSuperior.getValor()); 

			ConsultaRangosCoberturasSqlFilter sqlfilter = new ConsultaRangosCoberturasSqlFilter(ModeProcessRangosCoberturas.CANDIDATOS_RENOVAR_RETROACTIVO_VIDA,diasControlRenovacionLimiteInferior,diasControlRenovacionLimiteSuperior);
			List<SqlConsultaRangosNivelada> listaAmortizacionAnterior = (List<SqlConsultaRangosNivelada>) filterService.findBySqlFilter(sqlfilter);
			return listaAmortizacionAnterior;
			
		} catch (Exception e) {
			throw e;
		}
	}
	
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaCandidatosAuto() throws FinanMadridException {
		log.debug("consultaRangosRenovacionNiveladaCandidatosAuto...");
		try {
			
			Long diasControlRenovacionLimiteInferior = SiafaConstantes.CERO_LONG;
			Long diasControlRenovacionLimiteSuperior = SiafaConstantes.CERO_LONG;
						
			CatParametros catParametrosLimiteInferior = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA);
			diasControlRenovacionLimiteInferior = Parser.mkLong(catParametrosLimiteInferior.getValor()); 
			CatParametros catParametrosLimiteSuperior = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA);
			diasControlRenovacionLimiteSuperior = Parser.mkLong(catParametrosLimiteSuperior.getValor()); 
			
			ConsultaRangosCoberturasSqlFilter sqlfilter = new ConsultaRangosCoberturasSqlFilter(ModeProcessRangosCoberturas.CANDIDATOS_RENOVAR_AUTO,diasControlRenovacionLimiteInferior,diasControlRenovacionLimiteSuperior);
			List<SqlConsultaRangosNivelada> listaAmortizacionAnterior = (List<SqlConsultaRangosNivelada>) filterService.findBySqlFilter(sqlfilter);
			return listaAmortizacionAnterior;
			
		} catch (Exception e) {
			throw e;
		}
	}
	
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaRetroactivosAuto() throws FinanMadridException {
		log.debug("consultaRangosRenovacionNiveladaRetroactivosAuto...");
		try {
			
			Long diasControlRenovacionLimiteInferior = SiafaConstantes.CERO_LONG;
			Long diasControlRenovacionLimiteSuperior = SiafaConstantes.CERO_LONG;
						
			CatParametros catParametrosLimiteInferior = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_INFERIOR_DIAS_RENOVACION_NIVELADA_RETRO);
			diasControlRenovacionLimiteInferior = Parser.mkLong(catParametrosLimiteInferior.getValor()); 
			CatParametros catParametrosLimiteSuperior = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.LIMITE_SUPERIOR_DIAS_RENOVACION_NIVELADA_RETRO);
			diasControlRenovacionLimiteSuperior = Parser.mkLong(catParametrosLimiteSuperior.getValor()); 

			ConsultaRangosCoberturasSqlFilter sqlfilter = new ConsultaRangosCoberturasSqlFilter(ModeProcessRangosCoberturas.CANDIDATOS_RENOVAR_RETROACTIVO_AUTO,diasControlRenovacionLimiteInferior,diasControlRenovacionLimiteSuperior);
			List<SqlConsultaRangosNivelada> listaAmortizacionAnterior = (List<SqlConsultaRangosNivelada>) filterService.findBySqlFilter(sqlfilter);
			return listaAmortizacionAnterior;
			
		} catch (Exception e) {
			throw e;
		}
	}
	
	public void ejecutarRenovacionNiveladaVida(Long idOper, Long idNiveladaRangos,List<SqlConsultaRangosNivelada> lista,TipoRenovacion tipoRenovacion) throws FinanMadridException, ValidationException {
		log.debug("ejecutarRenovacionVida...");
		try {
			
			List<RenovacionesSegurosBean> list = new ArrayList<RenovacionesSegurosBean>();
			
			if(!lista.isEmpty()) {
				
				for (SqlConsultaRangosNivelada element : lista) {
					RenovacionesSegurosBean bean = new RenovacionesSegurosBean();
					
					Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", element.getIdOper());
					
//					Date fechaVigenciaInicial = Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFinRangoArranque(),1);
//					Date fechaVigenciaFinal = 	Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFinRangoTermino(),1);
					
					Date fechaVigenciaInicial = element.getFechaExigibleRangoArranque();
					Date fechaVigenciaFinal = 	element.getFechaExigibleRangoTermino();
					
					bean.setContrato(operaciones.getNumeroContrato());
						
					if(TipoSeguro.VIDA.getId().equals(element.getIdTipoSeguro())){
						
						ConsultaDatosPolizasSqlFilter sqlfiltervida = new ConsultaDatosPolizasSqlFilter(element.getIdOper(),TipoSeguro.VIDA.getId());
						sqlfiltervida.setUniqueOperation(UniqueOperation.single());
						SqlConsultaDatosPoliza vida = (SqlConsultaDatosPoliza) filterService.getUniqueResultBySqlFilter(sqlfiltervida);
						if(vida != null) {
								bean.setAseguradora(vida.getAseguradora());
								//bean.setPoliza(vida.getPoliza()+"-"+element.getIdNiveladaRangos());
								bean.setPoliza(vida.getPoliza()+"-"+Parser.convertirDateFormatoCompleto(new Date()));
								bean.setDerechoPoliza(vida.getDerechoPoliza());
								bean.setIva(vida.getIva());
								bean.setMontoTotalPrima(vida.getPrimaTotal());
								bean.setPrimaNeta(vida.getPrimaNeta());
								bean.setTipoPoliza(TipoSeguro.VIDA.getId().toString());
						}
					}
					
					bean.setUrlPoliza(null);
					bean.setVigenciaFinal(Parser.shDate(fechaVigenciaFinal));
					bean.setVigenciaInicial(Parser.shDate(fechaVigenciaInicial));
					bean.setIdNiveladaRangos(element.getIdNiveladaRangos());
					list.add(bean);
				}
			}	
			
			String nombreArchivo = "RENOVACIONES_NIVELADAS_"+Parser.shDateFormato(new Date(),"dd/MM/yyyy hh:mm:ss");
			ArchivoXlsHoja conf = (ArchivoXlsHoja) findUniqueByProperties(ArchivoXlsHoja.class, "titulo = ?  ", ArchivosExcelHoja.RENOVACIONES_NIVELADO.getTitulo());
			ArchivoCargado cargaArchivo = archivosManejador.guardarCargaArchivo(nombreArchivo, 0L, 0L, conf.getIdArchivo(), 2686L);
				
			Long conteo = SiafaConstantes.CERO_LONG;
			String campoError = "";
			String campoDescripcion = "";
			Long cuenta =0L;
			for (RenovacionesSegurosBean element : list) {
				cuenta++;
					System.out.println(cuenta+ "solicitud >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> "+element.getContrato());		
					CatParametros catParametrosCierre = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.INDICADOR_CIERRE_ACTIVO_PARA_RENOVACIONES );
					
					if("ACTIVO".equals(catParametrosCierre.getValor())) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** Se esta operando el cierre contable"+" intenta renovar el siguiente dia habil "+element.getContrato();
					}
				
					Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", element.getContrato());

					if(operaciones.getIdOper() == null) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +"** contrato "+element.getContrato().trim()+" Invalido "+element.getContrato();
					}
		
					Long idProsOper = (Long) findUniqueByProperties(Operaciones.class, UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper = ? and prospectoOperaciones.catStatusOperacion.cveStatus in (7,8,19,20,23,25,31) ", operaciones.getIdOper());
					if(idProsOper == null) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  + "** No pertenece a la cartera viva "+element.getContrato();
						
					}
					
					FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", operaciones.getProspectoOperaciones().getIdProsOper());
					if(fmatftMensualidadNivelada != null) {
						if(fmatftMensualidadNivelada.getModoAutomaticoVida() != null) {
								if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
									conteo++;
									campoError = "RENOVACION_VIDA ";
									campoDescripcion = campoDescripcion  + "** No se renueva porque el modo automatico esta apagado "+element.getContrato();
							}	
						}
					}
		
					//Validación para Reestructuras
					ProspectoOperaciones prospecto = (ProspectoOperaciones) findUniqueByProperty("idProsOper", idProsOper, ProspectoOperaciones.class);
					if(prospecto != null){
						if(prospecto.getCatStatusOperacion().getCveStatus().equals(31L)){
							FmatFtRelReestructurados rees = (FmatFtRelReestructurados) findUniqueByProperty("operaciones.idOper", operaciones.getIdOper(), FmatFtRelReestructurados.class);
							if(rees != null){
								ProspectoOperaciones prosOp = (ProspectoOperaciones)findUniqueByProperty("idProsOper", rees.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
								if(prosOp != null){
									Operaciones oper = (Operaciones)findUniqueByProperty("prospectoOperaciones.idProsOper", prosOp.getIdProsOper(), Operaciones.class);
									if(oper != null){
										conteo++;
										campoError = "RENOVACION_VIDA ";
										campoDescripcion = campoDescripcion  + "** Se encuentra reestructurado, su nuevo contrato es "+oper.getNumeroContrato().trim() +". ";
									}
								}
							}
						}
					}
		
					CatParametros catParametrosA = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_REESTRUCTURAS_RENOVACION_SEGUROS);
					if("ACTIVO".equals(catParametrosA.getValor())){
						FmatFtRelReestructurados rees = (FmatFtRelReestructurados) findUniqueByProperty("operaciones.idOper", operaciones.getIdOper(), FmatFtRelReestructurados.class);
						if(rees != null){
							VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
							conteo++;
							campoError = "RENOVACION_VIDA ";
							campoDescripcion = campoDescripcion  +" ** contrato "+rees.getOperaciones().getNumeroContrato()+" es candidato a reestructura, de la persona "+vwClientesProspecto.getNombreCompletoN()+" Comunicarse con el area de cobranza ";
						}
					}
					
					ReglasRenovacionesSegurosSqlFilter filter1 = new ReglasRenovacionesSegurosSqlFilter(operaciones.getIdOper());
					filter1.setUniqueOperation(UniqueOperation.single());
					SqlReglasRenovacionesSeguros listaRecibosImpagos = (SqlReglasRenovacionesSeguros) filterService.getUniqueResultBySqlFilter(filter1);
					
		
					CatParametros catParametros = (CatParametros) findUniqueByProperty("descripcion", "RENOVACION_SEGUROS_IMPAGADOS", CatParametros.class);
					Long umbralImpagos = Parser.mkLong(catParametros.getValor());						
					if(listaRecibosImpagos != null && listaRecibosImpagos.getNumeroRecibo() > umbralImpagos) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +"** contrato "+ "Mas de " + umbralImpagos+ " impagados "+element.getContrato();
					}
					
					SqlFilter filter = new DatosTablaAmortizacionSqlFilter(operaciones.getIdOper());
					filter.setUniqueOperation(UniqueOperation.single());
					SqlDatosTablaAmortizacion plazoActualBean = (SqlDatosTablaAmortizacion) filterService.getUniqueResultBySqlFilter(filter);
					CatParametros plazoRemanente = (CatParametros) findUniqueByProperty("descripcion", "MESES_PLAZO_REMANENTE", CatParametros.class);
					if(plazoActualBean.getPlazoRemanente() < Long.parseLong(plazoRemanente.getValor())){
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  + "** Menos de "+Long.parseLong(plazoRemanente.getValor())+" meses "+element.getContrato();
					}
					
					if(StringUtils.isBlank(element.getPoliza())) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** poliza "+element.getContrato().trim()+" es requerida "+element.getContrato();
					}
					
					if(!"1".equals(element.getTipoPoliza()) && !"2".equals(element.getTipoPoliza())) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** tipo poliza "+element.getTipoPoliza().trim()+" No Valida "+element.getContrato();
					}
					
					Long idAseguradora = (Long)findUniqueByProperties(FmatfTCatAseguradoraBroker.class, UniqueOperation.max("id.fmatfTCatAseguradoras.idAseguradora"), "descripcionBroker = ? and id.fmatfTCatTipoBroker.idTipoBroker = ? ", element.getAseguradora().trim(), TipoBroker.MURGUIA.getId());
					if(idAseguradora == null) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** aseguradora "+element.getAseguradora().trim()+" "+element.getContrato();
					}
					
//					List<FmatfTPolizaSeguros> fmatfTPolizaSeguros = (List<FmatfTPolizaSeguros>) findByProperties(FmatfTPolizaSeguros.class, "poliza = ? and fmatfTCotizacionSeguro.fmatfTCatAseguradoraBroker.id.fmatfTCatAseguradoras.idAseguradora = ?  and fmatfTCatEstatusPoliza.idEstatusPoliza = ? ", element.getPoliza().trim(), idAseguradora, 1L);
//					
//					if(!fmatfTPolizaSeguros.isEmpty()) {
//						conteo++;
//						campoError = "POLIZA";
//						campoDescripcion  = tipoRenovacion.getDescripcion()+"|" +element.getPoliza()+" ya fue registrado en sistema y esta activa para el credito "+ operaciones.getIdOper();
//					}
					
					if(!Parser.validaFormatoFecha(element.getVigenciaInicial())) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** VigenciaInicial dd/mm/yyyy "+ "Formato de fecha Incorrecto "+element.getContrato();
					}
					
					if(!Parser.validaFormatoFecha(element.getVigenciaFinal())) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** VigenciaFinal dd/mm/yyyy "+ "Formato de fecha Incorrecto "+element.getContrato();
					}
					
					ConsultaPagosFueraRangoSinSegurosSqlFilter  consultaPagosFueraRangoSinSegurosSqlFilter =new ConsultaPagosFueraRangoSinSegurosSqlFilter(operaciones.getIdOper(),element.getIdNiveladaRangos());
					List <SqlFueraRangoMontosSinSeguros> listaPagosFueraRango = (List <SqlFueraRangoMontosSinSeguros>) filterService.findBySqlFilter(consultaPagosFueraRangoSinSegurosSqlFilter);
					
					if(!listaPagosFueraRango.isEmpty()) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** Cobros adelantados "+ "Solicitar a finanzas retirar cobros adelantados desde el recibo "+listaPagosFueraRango.get(0).getNumeroRecibo()+" "+element.getContrato();
					}
					
					
					Long idNiveladaMaximoActivo = 0L;
					
					ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilter =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.VIDA, operaciones.getIdOper(),"S");
					List <SqlConsultaRangosActivosNivelada> rangosLista = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilter);

					if(!rangosLista.isEmpty()) {
						for (SqlConsultaRangosActivosNivelada elementRango : rangosLista) {
							idNiveladaMaximoActivo = elementRango.getIdNiveladaRangos();
							break;
						}
					}

					if(idNiveladaMaximoActivo >= element.getIdNiveladaRangos()) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** Renovacion inviable "+ "Renovacion no corresponde a su tiempo, por delante tiene una activacion de vida "+element.getContrato();
					}
					
					
					Long idNiveladaMaximoContrarioActivo = 0L;
					
					ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterContrario =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.AUTO, operaciones.getIdOper(),"S");
					List <SqlConsultaRangosActivosNivelada> rangosListaContrario = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterContrario);

					if(!rangosListaContrario.isEmpty()) {
						for (SqlConsultaRangosActivosNivelada elementRango : rangosListaContrario) {
							idNiveladaMaximoContrarioActivo = elementRango.getIdNiveladaRangos();
							break;
						}
					}

					if(idNiveladaMaximoContrarioActivo > element.getIdNiveladaRangos()) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** Renovacion inviable "+ "Renovacion no corresponde a su tiempo, por delante tiene una activacion de auto "+element.getContrato();
					}
					
					String polizaExtra = "";				    
					ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterExtra =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.VIDA, operaciones.getIdOper(),"N");
					List <SqlConsultaRangosActivosNivelada> rangosListaExtra = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterExtra);
				    
				    if(!rangosListaExtra.isEmpty()) {
				    	for (SqlConsultaRangosActivosNivelada elementAll : rangosListaExtra) {
				    		polizaExtra = elementAll.getPolizaExtraVida();
				    		break;
						}
				    }
						
					if("S".equals(polizaExtra)) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** Renovacion inviable "+ "Esta activado el ingreso de la poliza extra x contingencia "+element.getContrato();
					}
					
					Date fechaVigenciaInicio = Parser.mkDate(element.getVigenciaInicial());
					fechaVigenciaInicio = Parser.obtenerFechaRestandoOsumandoMeses(fechaVigenciaInicio,-1);;
					String fechaVigenciaInicioCadena = Parser.shDate(fechaVigenciaInicio); 
					
					Date fechaVigenciaFinal = Parser.mkDate(element.getVigenciaFinal());
					fechaVigenciaFinal = Parser.obtenerFechaRestandoOsumandoMeses(fechaVigenciaFinal,-1);;
					String fechaVigenciaFinalCadena = Parser.shDate(fechaVigenciaFinal); 
					
					ConsultaConteoRecibosTablaSqlFilter  conteoSqlFilter =new ConsultaConteoRecibosTablaSqlFilter(TipoSeguro.VIDA, operaciones.getIdOper(),fechaVigenciaInicioCadena,fechaVigenciaFinalCadena);
					List <SqlConsultaConteoTabla> conteoLista = (List <SqlConsultaConteoTabla>) filterService.findBySqlFilter(conteoSqlFilter);

					if(conteoLista.isEmpty()) {
						conteo++;
						campoError = "RENOVACION_VIDA ";
						campoDescripcion = campoDescripcion  +  "** Renovacion inviable "+ "La tabla de amortizacion no tiene registros disponibles "+element.getContrato();

					}
					
					if(conteo.equals(SiafaConstantes.CERO_LONG)){
						
						Date fechaVigenciaMesAnteriorRetro = Parser.mkDate(element.getVigenciaInicial());
						fechaVigenciaMesAnteriorRetro = Parser.obtenerFechaRestandoOsumandoMeses(fechaVigenciaMesAnteriorRetro,-1);;
						String fechaVigenciaMesAnteriorRetroCadena = Parser.shDate(fechaVigenciaMesAnteriorRetro); 
						
						try {
							
							if(TipoRenovacion.NORMAL.getId().equals(tipoRenovacion.getId())) {
								renovacionesSegurosManejador.ejecutarRenovacionSeguro(cargaArchivo, element, new CatUsuarios(2686L),element.getIdNiveladaRangos());
							}else if(TipoRenovacion.RETRO.getId().equals(tipoRenovacion.getId())) {
								renovacionesSegurosManejador.ejecutarRenovacionSeguroRetro(cargaArchivo, element, new CatUsuarios(2686L),fechaVigenciaMesAnteriorRetroCadena,element.getIdNiveladaRangos());
							}
							
						} catch (Exception e) {
							conteo++;
							campoError = tipoRenovacion.getDescripcion()+"_RENOVACION_VIDA ";
							campoDescripcion = campoDescripcion + "inconsistencia en sistema "+element.getContrato()+" "+" notificar a depto de sistemas "+e.getMessage();
							
							CargaArchivoErrores error = new CargaArchivoErrores();
							error.setFila(SiafaConstantes.CERO_LONG);
							error.setCampo(StringUtils.substring(campoError, 0, 3000));
							if (campoDescripcion != null){
								error.setDescripcion(StringUtils.substring(campoDescripcion, 0, 3000));
							}
							error.setArchivoCargado(cargaArchivo);
							guardar(error);
							conteo =SiafaConstantes.CERO_LONG;
						
						}
											
						
					}else{
						CargaArchivoErrores error = new CargaArchivoErrores();
						error.setFila(SiafaConstantes.CERO_LONG);
						error.setCampo(StringUtils.substring(campoError, 0, 3000));
						if (campoDescripcion != null){
							error.setDescripcion(StringUtils.substring(campoDescripcion, 0, 3000));
						}
						error.setArchivoCargado(cargaArchivo);
						guardar(error);
						conteo =SiafaConstantes.CERO_LONG;
						campoDescripcion = "";
					}
			}
			
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar ejecutarRenovacionVida."+e.getMessage());
		}
	}
	
	public void ejecutarRenovacionNiveladaAuto(Long idOper, Long idNiveladaRangos,List<SqlConsultaRangosNivelada> lista,TipoRenovacion tipoRenovacion) throws FinanMadridException,ValidationException {
		log.debug("ejecutarRenovacionAuto...");
		try {
			
			List<RenovacionesSegurosBean> list = new ArrayList<RenovacionesSegurosBean>();
			if(!lista.isEmpty()) {
				
				for (SqlConsultaRangosNivelada element : lista) {
					RenovacionesSegurosBean bean = new RenovacionesSegurosBean();
					
					Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", element.getIdOper());
					
//					Date fechaVigenciaInicial = Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFinRangoArranque(),1);
//					Date fechaVigenciaFinal = 	Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFinRangoTermino(),1);
					
					Date fechaVigenciaInicial = element.getFechaExigibleRangoArranque();
					Date fechaVigenciaFinal = 	element.getFechaExigibleRangoTermino();
					
					bean.setContrato(operaciones.getNumeroContrato());

					if(TipoSeguro.AUTO.getId().equals(element.getIdTipoSeguro())){
						
						ConsultaDatosPolizasSqlFilter sqlfilterAuto = new ConsultaDatosPolizasSqlFilter(element.getIdOper(),TipoSeguro.AUTO.getId());
						sqlfilterAuto.setUniqueOperation(UniqueOperation.single());
						SqlConsultaDatosPoliza auto = (SqlConsultaDatosPoliza) filterService.getUniqueResultBySqlFilter(sqlfilterAuto);
						if(auto != null) {
							bean.setAseguradora(auto.getAseguradora());
							//element.setPoliza(element.getPoliza()+Parser.convertirDateFormatoCompleto(new Date()));
							bean.setPoliza(auto.getPoliza()+"-"+Parser.convertirDateFormatoCompleto(new Date()));
						}
						FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", operaciones.getProspectoOperaciones().getIdProsOper());
						bean.setDerechoPoliza(fmatftMensualidadNivelada.getDerechoPolizaSubsecuentes());
						bean.setIva(fmatftMensualidadNivelada.getIvaPolizaSubsecuentes());
						bean.setMontoTotalPrima(fmatftMensualidadNivelada.getMontoSubsecuentes());
						bean.setPrimaNeta(fmatftMensualidadNivelada.getPrimaNetaPolizaSubsecuentes());
						
						bean.setTipoPoliza(TipoSeguro.AUTO.getId().toString());
						
					}
					
					bean.setUrlPoliza(null);
					bean.setVigenciaFinal(Parser.shDate(fechaVigenciaFinal));
					bean.setVigenciaInicial(Parser.shDate(fechaVigenciaInicial));
					bean.setIdNiveladaRangos(element.getIdNiveladaRangos());
					list.add(bean);
				}
			}	
			
			String nombreArchivo = "RENOVACIONES_NIVELADAS_"+Parser.shDateFormato(new Date(),"dd/MM/yyyy hh:mm:ss");
			ArchivoXlsHoja conf = (ArchivoXlsHoja) findUniqueByProperties(ArchivoXlsHoja.class, "titulo = ?  ", ArchivosExcelHoja.RENOVACIONES_NIVELADO.getTitulo());
			ArchivoCargado cargaArchivo = archivosManejador.guardarCargaArchivo(nombreArchivo, 0L, 0L, conf.getIdArchivo(), 2686L);
				
			Long conteo = SiafaConstantes.CERO_LONG;
			String campoError = "";
			String campoDescripcion = "";
			Long cuenta =0L;
			for (RenovacionesSegurosBean element : list) {
					cuenta++;
					System.out.println(cuenta+ "solicitud >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> "+element.getContrato());
					CatParametros catParametrosCierre = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.INDICADOR_CIERRE_ACTIVO_PARA_RENOVACIONES );
			
					if("ACTIVO".equals(catParametrosCierre.getValor())) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** Se esta operando el cierre contable"+" intenta renovar el siguiente dia habil "+element.getContrato();
					}
				
					Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", element.getContrato());

					if(operaciones.getIdOper() == null) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** contrato "+element.getContrato().trim()+" Invalido "+element.getContrato();
					}
		
					Long idProsOper = (Long) findUniqueByProperties(Operaciones.class, UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper = ? and prospectoOperaciones.catStatusOperacion.cveStatus in (7,8,19,20,23,25,31) ", operaciones.getIdOper());
					if(idProsOper == null) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** contrato "+ "No pertenece a la cartera viva "+element.getContrato();
						
					}
					
					FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", operaciones.getProspectoOperaciones().getIdProsOper());
					if(fmatftMensualidadNivelada != null) {
						if(fmatftMensualidadNivelada.getModoAutomaticoAuto() != null) {
								if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
									conteo++;
									campoError = "RENOVACION_AUTO ";
									campoDescripcion = campoDescripcion  +  "** contrato "+ "No se renueva porque el modo automatico esta apagado "+element.getContrato();
							}	
						}
					}
					
					//Validación para Reestructuras
					ProspectoOperaciones prospecto = (ProspectoOperaciones) findUniqueByProperty("idProsOper", idProsOper, ProspectoOperaciones.class);
					if(prospecto != null){
						if(prospecto.getCatStatusOperacion().getCveStatus().equals(31L)){
							FmatFtRelReestructurados rees = (FmatFtRelReestructurados) findUniqueByProperty("operaciones.idOper", operaciones.getIdOper(), FmatFtRelReestructurados.class);
							if(rees != null){
								ProspectoOperaciones prosOp = (ProspectoOperaciones)findUniqueByProperty("idProsOper", rees.getProspectoOperaciones().getIdProsOper(), ProspectoOperaciones.class);
								if(prosOp != null){
									Operaciones oper = (Operaciones)findUniqueByProperty("prospectoOperaciones.idProsOper", prosOp.getIdProsOper(), Operaciones.class);
									if(oper != null){
										conteo++;
										campoError = "RENOVACION_AUTO ";
										campoDescripcion = campoDescripcion  +  "** contrato "+ "Se encuentra reestructurado, su nuevo contrato es "+oper.getNumeroContrato().trim() +". ";
									}
								}
							}
						}
					}
		
					CatParametros catParametrosA = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_REESTRUCTURAS_RENOVACION_SEGUROS);
					if("ACTIVO".equals(catParametrosA.getValor())){
						FmatFtRelReestructurados rees = (FmatFtRelReestructurados) findUniqueByProperty("operaciones.idOper", operaciones.getIdOper(), FmatFtRelReestructurados.class);
						if(rees != null){
							VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
							conteo++;
							campoError = "RENOVACION_AUTO ";
							campoDescripcion = campoDescripcion  +  "** contrato "+ " "+rees.getOperaciones().getNumeroContrato()+" es candidato a reestructura, de la persona "+vwClientesProspecto.getNombreCompletoN()+" Comunicarse con el area de cobranza ";
						}
					}
					
					ReglasRenovacionesSegurosSqlFilter filter1 = new ReglasRenovacionesSegurosSqlFilter(operaciones.getIdOper());
					filter1.setUniqueOperation(UniqueOperation.single());
					SqlReglasRenovacionesSeguros listaRecibosImpagos = (SqlReglasRenovacionesSeguros) filterService.getUniqueResultBySqlFilter(filter1);
					
		
					CatParametros catParametros = (CatParametros) findUniqueByProperty("descripcion", "RENOVACION_SEGUROS_IMPAGADOS", CatParametros.class);
					Long umbralImpagos = Parser.mkLong(catParametros.getValor());						
					if(listaRecibosImpagos != null && listaRecibosImpagos.getNumeroRecibo() > umbralImpagos) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** recibos impagados "+ "Mas de " + umbralImpagos+ " impagados "+element.getContrato();
					}
					
					SqlFilter filter = new DatosTablaAmortizacionSqlFilter(operaciones.getIdOper());
					filter.setUniqueOperation(UniqueOperation.single());
					SqlDatosTablaAmortizacion plazoActualBean = (SqlDatosTablaAmortizacion) filterService.getUniqueResultBySqlFilter(filter);
					CatParametros plazoRemanente = (CatParametros) findUniqueByProperty("descripcion", "MESES_PLAZO_REMANENTE", CatParametros.class);
					if(plazoActualBean.getPlazoRemanente() < Long.parseLong(plazoRemanente.getValor())){
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** plazo remanente "+ "Menos de "+Long.parseLong(plazoRemanente.getValor())+" meses "+element.getContrato();
					}
					
					if(StringUtils.isBlank(element.getPoliza())) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** poliza " +element.getContrato().trim()+" es requerida "+element.getContrato();
					}
					
					if(!"1".equals(element.getTipoPoliza()) && !"2".equals(element.getTipoPoliza())) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** tipo poliza  "+element.getTipoPoliza().trim()+" No Valida "+element.getContrato();
					}
					
					Long idAseguradora = (Long)findUniqueByProperties(FmatfTCatAseguradoraBroker.class, UniqueOperation.max("id.fmatfTCatAseguradoras.idAseguradora"), "descripcionBroker = ? and id.fmatfTCatTipoBroker.idTipoBroker = ? ", element.getAseguradora().trim(), TipoBroker.MURGUIA.getId());
					if(idAseguradora == null) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** aseguradora "+element.getAseguradora().trim()+" "+element.getContrato();
					}
					
//					List<FmatfTPolizaSeguros> fmatfTPolizaSeguros = (List<FmatfTPolizaSeguros>) findByProperties(FmatfTPolizaSeguros.class, "poliza = ? and fmatfTCotizacionSeguro.fmatfTCatAseguradoraBroker.id.fmatfTCatAseguradoras.idAseguradora = ?  and fmatfTCatEstatusPoliza.idEstatusPoliza = ? ", element.getPoliza().trim(), idAseguradora, 1L);
//					
//					if(!fmatfTPolizaSeguros.isEmpty()) {
//						conteo++;
//						campoError = "POLIZA";
//						campoDescripcion  = tipoRenovacion.getDescripcion()+"|" +element.getPoliza()+" ya fue registrado en sistema y esta activa para el credito "+ operaciones.getIdOper();
//					}
					
					if(!Parser.validaFormatoFecha(element.getVigenciaInicial())) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** VigenciaInicial dd/mm/yyyy "+ "Formato de fecha Incorrecto "+element.getContrato();
					}
					
					if(!Parser.validaFormatoFecha(element.getVigenciaFinal())) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** VigenciaFinal dd/mm/yyyy "+ "Formato de fecha Incorrecto "+element.getContrato();
					}
					
					ConsultaPagosFueraRangoSinSegurosSqlFilter  consultaPagosFueraRangoSinSegurosSqlFilter =new ConsultaPagosFueraRangoSinSegurosSqlFilter(operaciones.getIdOper(),element.getIdNiveladaRangos());
					List <ConsultaPagosFueraRangoSinSegurosSqlFilter> listaPagosFueraRango = (List <ConsultaPagosFueraRangoSinSegurosSqlFilter>) filterService.findBySqlFilter(consultaPagosFueraRangoSinSegurosSqlFilter);
					
					if(!listaPagosFueraRango.isEmpty()) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** Cobros adelantados "+ "Solicitar a finanzas retirar cobros adelantados "+element.getContrato();
					}
					
					Long idNiveladaMaximoActivo = 0L;
					
					ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilter =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.AUTO, operaciones.getIdOper(),"S");
					List <SqlConsultaRangosActivosNivelada> rangosLista = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilter);
					
					if(!rangosLista.isEmpty()) {
						for (SqlConsultaRangosActivosNivelada elementRango : rangosLista) {
							idNiveladaMaximoActivo = elementRango.getIdNiveladaRangos();
							break;
						}
					}
					
					if(idNiveladaMaximoActivo >= element.getIdNiveladaRangos()) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** Renovacion inviable "+ "Renovacion no corresponde a su tiempo, por delante tiene una activacion de auto "+element.getContrato();
					}
					
					Long idNiveladaMaximoContrarioActivo = 0L;
					
					ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterContrario =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.VIDA, operaciones.getIdOper(),"S");
					List <SqlConsultaRangosActivosNivelada> rangosListaContrario = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterContrario);

					if(!rangosListaContrario.isEmpty()) {
						for (SqlConsultaRangosActivosNivelada elementRango : rangosListaContrario) {
							idNiveladaMaximoContrarioActivo = elementRango.getIdNiveladaRangos();
							break;
						}
					}

					if(idNiveladaMaximoContrarioActivo > element.getIdNiveladaRangos()) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** Renovacion inviable "+ "Renovacion no corresponde a su tiempo, por delante tiene una activacion de vida "+element.getContrato();
					}
					
					
					String polizaExtra = "";				    
					ConsultaRangosActivosNiveladosSqlFilter  rangosSqlFilterExtra =new ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro.AUTO, operaciones.getIdOper(),"N");
					List <SqlConsultaRangosActivosNivelada> rangosListaExtra = (List <SqlConsultaRangosActivosNivelada>) filterService.findBySqlFilter(rangosSqlFilterExtra);
				    
				    if(!rangosListaExtra.isEmpty()) {
				    	for (SqlConsultaRangosActivosNivelada elementAll : rangosListaExtra) {
				    		polizaExtra = elementAll.getPolizaExtraAuto();
				    		break;
						}
				    }
						
					if("S".equals(polizaExtra)) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** Renovacion inviable "+ "Esta activado el ingreso de la poliza extra x contingencia "+element.getContrato();
					}
					
					Date fechaVigenciaInicio = Parser.mkDate(element.getVigenciaInicial());
					fechaVigenciaInicio = Parser.obtenerFechaRestandoOsumandoMeses(fechaVigenciaInicio,-1);;
					String fechaVigenciaInicioCadena = Parser.shDate(fechaVigenciaInicio); 
					
					Date fechaVigenciaFinal = Parser.mkDate(element.getVigenciaFinal());
					fechaVigenciaFinal = Parser.obtenerFechaRestandoOsumandoMeses(fechaVigenciaFinal,-1);;
					String fechaVigenciaFinalCadena = Parser.shDate(fechaVigenciaFinal); 
					
					ConsultaConteoRecibosTablaSqlFilter  conteoSqlFilter =new ConsultaConteoRecibosTablaSqlFilter(TipoSeguro.AUTO, operaciones.getIdOper(),fechaVigenciaInicioCadena,fechaVigenciaFinalCadena);
					List <SqlConsultaConteoTabla> conteoLista = (List <SqlConsultaConteoTabla>) filterService.findBySqlFilter(conteoSqlFilter);

					if(conteoLista.isEmpty()) {
						conteo++;
						campoError = "RENOVACION_AUTO ";
						campoDescripcion = campoDescripcion  +  "** Renovacion inviable "+ "La tabla de amortizacion no tiene registros disponibles "+element.getContrato();

					}
					
					if(conteo.equals(SiafaConstantes.CERO_LONG)){
						
						try {
						
							Date fechaVigenciaMesAnteriorRetro = Parser.mkDate(element.getVigenciaInicial());
							fechaVigenciaMesAnteriorRetro = Parser.obtenerFechaRestandoOsumandoMeses(fechaVigenciaMesAnteriorRetro,-1);
							String fechaVigenciaMesAnteriorRetroCadena = Parser.shDate(fechaVigenciaMesAnteriorRetro); 
							
							if(TipoRenovacion.NORMAL.getId().equals(tipoRenovacion.getId())) {
								renovacionesSegurosManejador.ejecutarRenovacionSeguro(cargaArchivo, element, new CatUsuarios(2686L),element.getIdNiveladaRangos());
							}else if(TipoRenovacion.RETRO.getId().equals(tipoRenovacion.getId())) {
								renovacionesSegurosManejador.ejecutarRenovacionSeguroRetro(cargaArchivo, element, new CatUsuarios(2686L),fechaVigenciaMesAnteriorRetroCadena,element.getIdNiveladaRangos());
							}
						
						} catch (Exception e) {
							conteo++;
							campoError = tipoRenovacion.getDescripcion()+"_RENOVACION_AUTO ";
							campoDescripcion = campoDescripcion  +  "inconsistencia en sistema  "+element.getContrato()+" "+" notificar a depto de sistemas "+e.getMessage();
							
							CargaArchivoErrores error = new CargaArchivoErrores();
							error.setFila(SiafaConstantes.CERO_LONG);
							error.setCampo(StringUtils.substring(campoError, 0, 3000));
							if (campoDescripcion != null){
								error.setDescripcion(StringUtils.substring(campoDescripcion, 0, 3000));
							}
							error.setArchivoCargado(cargaArchivo);
							guardar(error);
							conteo =SiafaConstantes.CERO_LONG;
						}
						
					}else{
						
						CargaArchivoErrores error = new CargaArchivoErrores();
						error.setFila(SiafaConstantes.CERO_LONG);
						error.setCampo(StringUtils.substring(campoError, 0, 3000));
						if (campoDescripcion != null){
							error.setDescripcion(StringUtils.substring(campoDescripcion, 0, 3000));
						}
						error.setArchivoCargado(cargaArchivo);
						guardar(error);
						conteo =SiafaConstantes.CERO_LONG;
						campoDescripcion = "";
					}
			}
			
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar ejecutarRenovacionAuto.");
		}
	}
	
	public String actualizarModoAutomaticoVida(Long idProsOper) throws FinanMadridException {
		log.debug("actualizarModoAutomatico...");
		try {
			String respuesta = "";
			FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
			if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
				fmatftMensualidadNivelada.setModoAutomaticoVida(SiafaConstantes.NO_ACTIVO);
				respuesta = "Modo Manual Aplicado";
			}else if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
				respuesta = "Modo Automatico Aplicado";
				fmatftMensualidadNivelada.setModoAutomaticoVida(SiafaConstantes.ACTIVO);
			}else{
				fmatftMensualidadNivelada.setModoAutomaticoVida(SiafaConstantes.NO_ACTIVO);
				respuesta = "Modo Manual Aplicado";
			}
			
			guardar(fmatftMensualidadNivelada);
			return respuesta;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar actualizarModoAutomatico.");
		}
	}
	
	public String actualizarModoAutomaticoAuto(Long idProsOper) throws FinanMadridException {
		log.debug("actualizarModoAutomatico...");
		try {
			String respuesta = "";
			FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
			if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
				fmatftMensualidadNivelada.setModoAutomaticoAuto(SiafaConstantes.NO_ACTIVO);
				respuesta = "Modo Manual Aplicado";
			}else if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
				respuesta = "Modo Automatico Aplicado";
				fmatftMensualidadNivelada.setModoAutomaticoAuto(SiafaConstantes.ACTIVO);
			}else{
				fmatftMensualidadNivelada.setModoAutomaticoAuto(SiafaConstantes.NO_ACTIVO);
				respuesta = "Modo Manual Aplicado";
			}
			
			guardar(fmatftMensualidadNivelada);
			return respuesta;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar actualizarModoAutomatico.");
		}
	}
	
	public void actualizarEstatusRangoFinalNivelado(Long idOper, Long tipoSeguro) throws FinanMadridException {
		log.debug("actualizarEstatusRangoFinalNivelado...");
		try {
			
			
			List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
					, "operaciones.idOper = ? order by idNiveladaRangos desc  ", idOper);
			
			if(TipoSeguro.AUTO.getId().equals(tipoSeguro)) {
				
				if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
						
						if(TipoSeguro.AUTO.getId().equals(tipoSeguro)) {
							if("S".equals(element.getSeguroAutoActivo())) {
								element.setSeguroAutoActivo("N");
							}else if("N".equals(element.getSeguroAutoActivo())) {
								element.setSeguroAutoActivo("S");
							}
							guardar(element);
							break;
						}
						
					}
				}
			}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro)) {
				
				if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
						
						if(TipoSeguro.VIDA.getId().equals(tipoSeguro)) {
							if("S".equals(element.getSeguroVidaActivo())) {
								element.setSeguroVidaActivo("N");
							}else if("N".equals(element.getSeguroVidaActivo())) {
								element.setSeguroVidaActivo("S");
							}
							guardar(element);
							break;
						}
					}
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al actualizarEstatusRangoFinalNivelado.");
		}
	}
	
	
	public void actualizarPolizaExtraNivelado(Long idOper, Long tipoSeguro) throws FinanMadridException {
		log.debug("actualizarEstatusRangoFinalNivelado...");
		try {
			List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
					, "operaciones.idOper = ? order by idNiveladaRangos desc  ", idOper);
			
			if(TipoSeguro.AUTO.getId().equals(tipoSeguro)) {
				
				if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
						
						if(TipoSeguro.AUTO.getId().equals(tipoSeguro)) {
							
							if(element.getPolizaExtraAuto() == null) {
								element.setPolizaExtraAuto("S");
							}else if("S".equals(element.getPolizaExtraAuto())) {
								element.setPolizaExtraAuto("N");
							}else if("N".equals(element.getPolizaExtraAuto())) {
								element.setPolizaExtraAuto("S");
							}
							guardar(element);
							break;
							
							
						}
						
					}
				}
			}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro)) {
				
				if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
						
						if(TipoSeguro.VIDA.getId().equals(tipoSeguro)) {
							
							if(element.getPolizaExtraVida() == null) {
								element.setPolizaExtraVida("S");
							}else if("S".equals(element.getPolizaExtraVida())) {
								element.setPolizaExtraVida("N");
							}else if("N".equals(element.getPolizaExtraVida())) {
								element.setPolizaExtraVida("S");
							}
							guardar(element);
							break;
						}
					}
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al actualizarPolizaExtraNivelado.");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setIncrementosManejador(IncrementosService incrementosManejador) {
		this.incrementosManejador = incrementosManejador;
	}

	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}

	public void setBitacoraAmortizacionesManejador(BitacoraAmortizacionesService bitacoraAmortizacionesManejador) {
		this.bitacoraAmortizacionesManejador = bitacoraAmortizacionesManejador;
	}

	public void setTarifaManejador(TarifaService tarifaManejador) {
		this.tarifaManejador = tarifaManejador;
	}
	
	public void setRenovacionesSegurosManejador(RenovacionesSegurosService renovacionesSegurosManejador) {
		this.renovacionesSegurosManejador = renovacionesSegurosManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	
}
