package finanmadrid.dominio.amortizador;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.time.DateUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoRenovacion;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.amortizaciones.ConsultaRealNiveladaRecibosPorFechaSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.CatTiposAmortizacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.FmatFtAmortizaMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatFtNiveladaRangosCoberturas;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionados;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlPlazos;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibosRealNivelada;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class IncrementosManejador extends SiafaManejador implements IncrementosService {
	private static Log log = LogFactory.getLog(IncrementosManejador.class);
	
	private ImpuestosService impuestosManejador;
	private CotizacionesService cotizacionesManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private AmortizacionDetalleService amortizacionDetalleManejador;
	private AccesoriosFinanService accesoriosFinanManejador;  
	protected FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#guardarIncremento(java.lang.Long, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public SqlRecibo guardarIncremento(Long idOper, Long idTipoSeguro,Long primerReciboApagar, Double incremento, CatUsuarios usuario, Long idNiveladaRangos) throws FinanMadridException {
		log.debug("Generando incremento de capital...");
		try {
			Date fechaHoy = DateUtils.truncate(new Date(), Calendar.DATE);
			
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				Date fechaCorrespondienteVigencia = null; 
				List<FmatFtNiveladaRangosCoberturas> buscarUltimoRangoList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
						, "prospectoOperaciones.idProsOper = ? and idNiveladaRangos = ? order by idNiveladaRangos desc ", prospectoOperaciones.getIdProsOper(),idNiveladaRangos);
				if(!buscarUltimoRangoList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : buscarUltimoRangoList) {
						fechaCorrespondienteVigencia = element.getFechaInicialRangoArranque();
					}
				}
				
				Date fechaCorrespondienteNivelada = fechaCorrespondienteVigencia;
				java.sql.Timestamp tiempo = new java.sql.Timestamp(fechaCorrespondienteNivelada.getTime());
				fechaHoy = tiempo;
			}
			
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", idOper,idContingencia.shortValue());

			Long reciboArranqueIncrementoContingencia = 0L;
			Date fechaInicioArranqueIncrementoContingencia = null;
			Boolean validacionRango = false;
			Boolean validacionPolizaExterna = false;
			Long numeroReciboPolizaExtra = SiafaConstantes.CERO_LONG;
			Date fechaInicioPolizaExtra = null;
			
			if(fmatfTContingenciaDetalle != null) {
				
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
							
							Long   idNivelada = idNiveladaRangos;
							
							// 2.- es el ultimo rango de cobertura
							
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
							
							List<FmatFtNiveladaRangosCoberturas> buscarUltimoRangoList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
									, "prospectoOperaciones.idProsOper = ? order by idNiveladaRangos desc ", prospectoOperaciones.getIdProsOper());
							if(!buscarUltimoRangoList.isEmpty()) {
								for (FmatFtNiveladaRangosCoberturas element : buscarUltimoRangoList) {
									
									if(TipoSeguro.AUTO.getId().equals(idTipoSeguro)) {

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
									}else if(TipoSeguro.VIDA.getId().equals(idTipoSeguro)) {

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
							
							if(validacionRango = true && validacionPolizaExterna ==true  ) {
								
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
										"operaciones.idOper = ? and idNiveladaRangos = ? ",idOper, idNiveladaRangos);

								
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
											fechaInicioArranqueIncrementoContingencia = element.getFechaInicio();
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
											fechaInicioArranqueIncrementoContingencia = element.getFechaInicio();
											break;
										}
									}
								}
							}
				}
			}
			
			SqlRecibo reciboPivote = consultarReciboIncremento(idOper,fechaHoy);
			
			Long numReciboPivote = reciboPivote.getNumeroRecibo();			
			Date fechaInicio = reciboPivote.getFechaInicio();
			
			if(fmatfTContingenciaDetalle != null) {
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){

					if(validacionRango = true && validacionPolizaExterna == true  ) {
						System.out.println("se respeta la fecha sysdate");
					}else {
						
						numReciboPivote = reciboArranqueIncrementoContingencia;			
						fechaInicio = fechaInicioArranqueIncrementoContingencia;
						reciboPivote.setNumeroRecibo(reciboArranqueIncrementoContingencia);	
						reciboPivote.setFechaInicio(fechaInicioArranqueIncrementoContingencia);
					}

				}
			}
			
			//TODO Ajustar fechaInicio cuando es un contrato Beneficiado
			/*List<FmatfTContingenciaDetalle> contingencialist = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? ",+idOper);
			if(!contingencialist.isEmpty()){
				fechaInicio = Parser.obtenerFechaRestandoOsumandoMeses(contingencialist.get(0).getFechaInicio(), 4);
			}*/
			Double montoPrimaAsis = 0.0;
			Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, fechaHoy);
			Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
			SqlPlazos plazos = consultasAmortizacionesManejador.consultarPlazos(idOper,fechaInicio);
			
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, numReciboPivote);			
			datosOperacion.setTasaIva(tasaIva);
			datosOperacion.setTasaInteres(tasaInteres);			
			
			//Se valida que el contrato a Renovar tenga sistencia funeraria en su Seguro de Vida
			List<FmatfTSeguroAccFusionados> asis = new ArrayList<FmatfTSeguroAccFusionados>();
			asis = (List<FmatfTSeguroAccFusionados>) findByProperties(FmatfTSeguroAccFusionados.class, "id.idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
			if(!asis.isEmpty()) {
				for (FmatfTSeguroAccFusionados fmatfTSeguroAccFusionados : asis) {
					if(fmatfTSeguroAccFusionados != null) {
						montoPrimaAsis = fmatfTSeguroAccFusionados.getMontoTotal();
					}				
				}	
			}	
			if(!TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				if (TipoSeguro.AUTO.getId().equals(idTipoSeguro)) {
					datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto() + incremento);	
				} else if (TipoSeguro.VIDA.getId().equals(idTipoSeguro)) {
					datosOperacion.setPrincipal(datosOperacion.getPrincipal() + montoPrimaAsis);
					datosOperacion.setSeguroVida(datosOperacion.getSeguroVida() + incremento);
				}
			}
			
			Long contadorTamanioReal = 0L;
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			
				Date fechaTermino = null;
				
				List<FmatFtNiveladaRangosCoberturas> rangosTamanioTablaList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
						, "idNiveladaRangos = ? order by idNiveladaRangos desc ", idNiveladaRangos);
				if(!rangosTamanioTablaList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : rangosTamanioTablaList) {
						fechaTermino = element.getFechaInicialRangoTermino();
					}
				}
				
				Long tipoTabla = 0L;
				if (TipoSeguro.AUTO.getId().equals(idTipoSeguro)) {
					tipoTabla = 2L;	
				} else if (TipoSeguro.VIDA.getId().equals(idTipoSeguro)) {
					tipoTabla = 3L;
				}
				
				ConsultaRealNiveladaRecibosPorFechaSqlFilter filterReal = new ConsultaRealNiveladaRecibosPorFechaSqlFilter(operaciones.getIdOper(),tipoTabla,Parser.shDate(fechaInicio), Parser.shDate(fechaTermino));
				List <SqlRecibosRealNivelada> listaReal = (List<SqlRecibosRealNivelada>) filterService.findBySqlFilter(filterReal);
				if(!listaReal.isEmpty()) {
					for (SqlRecibosRealNivelada element : listaReal) {
						contadorTamanioReal++;
					}
				}
			}
			
			//TODO Si el Recibo Pivote es el mismo que max numero recibo en relación amortiza-seguro, se tiene que sumar +1
			List<FmatfTRelAmortizaSeguro> lstRelAmorSeg = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", idOper, numReciboPivote);
			
			//Valida si hay registros en ceros en tabla CobrosAmortizacion, usando idOper y Recibo Pivote. En caso de existir datos los elimina.
			List<CobrosAmortizacion> lstCobros = (List<CobrosAmortizacion>) findByProperties(CobrosAmortizacion.class, "id.amortizaciones.id.operaciones.idOper = ? and id.amortizaciones.id.numeroRecibo = ? ", idOper, numReciboPivote);
			if(!lstCobros.isEmpty()){
				for (CobrosAmortizacion cobrosAmortizacion : lstCobros) {
					if(cobrosAmortizacion.getAmortizacion().equals(0.0) && cobrosAmortizacion.getInteres().equals(0.0) && cobrosAmortizacion.getIva().equals(0.0)){
						eliminar(cobrosAmortizacion);
					}
				}
			}
			
			if(!lstRelAmorSeg.isEmpty()){
				if(numReciboPivote.equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
					amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote + 1);
				}else{
					amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
				}
			}else{
				amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
			}			
			
			//amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
						, "operaciones.idOper = ? and idNiveladaRangos = ? ", idOper, idNiveladaRangos);
				
				if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
						if (TipoSeguro.AUTO.getId().equals(idTipoSeguro)) {
							element.setSeguroAutoActivo("S");	
							element.setMontoAuto(incremento);
							guardar(element);
							amortizacionDetalleManejador.guardarTablasAmortizacionNiveladaIncremento(datosOperacion, numReciboPivote, fechaInicio, plazos.getPlazoRemanente()
									,TipoSeguro.AUTO,TipoRenovacion.INCREMENTO_NORMAL,incremento,idNiveladaRangos,contadorTamanioReal);

						} else if (TipoSeguro.VIDA.getId().equals(idTipoSeguro)) {
							element.setSeguroVidaActivo("S");
						    element.setMontoVida(incremento);
							guardar(element);
							amortizacionDetalleManejador.guardarTablasAmortizacionNiveladaIncremento(datosOperacion, numReciboPivote, fechaInicio, plazos.getPlazoRemanente()
									,TipoSeguro.VIDA,TipoRenovacion.INCREMENTO_NORMAL,incremento,idNiveladaRangos,contadorTamanioReal);

						}
					}
				}

			}else {
				amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, numReciboPivote, fechaInicio, plazos.getPlazoRemanente(),false);
			}
			
			Amortizaciones reciboIncremento = (Amortizaciones) findById(new AmortizacionesId(reciboPivote.getNumeroRecibo(), idOper), Amortizaciones.class);
			reciboIncremento.setCatTiposAmortizacion(new CatTiposAmortizacion(TipoAmortizacion.INCREMENTO_CAPITAL.getId()));
			guardar(reciboIncremento);
			
			return reciboPivote;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar incremento");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#guardarIncremento(java.lang.Long, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public SqlRecibo guardarIncrementoRetroactivo(Long idOper, Long idTipoSeguro, Double incremento, Date fechaAplicacion, CatUsuarios usuario, Long idNiveladaRangos) throws FinanMadridException {
		log.debug("Generando incremento de capital...");
		try {
			//Date fechaHoy = DateUtils.truncate(new Date(), Calendar.DATE);
			
			SqlRecibo reciboPivote = consultarReciboIncremento(idOper,fechaAplicacion);
			
			Long numReciboPivote = reciboPivote.getNumeroRecibo();			
			Date fechaInicio = reciboPivote.getFechaInicio();
			
			//TODO Ajustar fechaInicio cuando es un contrato Beneficiado
//			List<FmatfTContingenciaDetalle> contingencialist = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? ",+idOper);
//			if(!contingencialist.isEmpty()){
//				fechaInicio = Parser.obtenerFechaRestandoOsumandoMeses(contingencialist.get(0).getFechaInicio(), 4);
//			}
			Double montoPrimaAsis = 0.0;
			Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, fechaAplicacion);
			Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
			SqlPlazos plazos = consultasAmortizacionesManejador.consultarPlazos(idOper,fechaInicio);
			
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, numReciboPivote);			
			datosOperacion.setTasaIva(tasaIva);
			datosOperacion.setTasaInteres(tasaInteres);			
		
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			//Se valida que el contrato a Renovar tenga sistencia funeraria en su Seguro de Vida
			List<FmatfTSeguroAccFusionados> asis = new ArrayList<FmatfTSeguroAccFusionados>();
			asis = (List<FmatfTSeguroAccFusionados>) findByProperties(FmatfTSeguroAccFusionados.class, "id.idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
			if(!asis.isEmpty()) {
				for (FmatfTSeguroAccFusionados fmatfTSeguroAccFusionados : asis) {
					if(fmatfTSeguroAccFusionados != null) {
						montoPrimaAsis = fmatfTSeguroAccFusionados.getMontoTotal();
					}				
				}				
			}
			if(!TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				if (TipoSeguro.AUTO.getId().equals(idTipoSeguro)) {
					datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto() + incremento);	
				} else if (TipoSeguro.VIDA.getId().equals(idTipoSeguro)) {
					datosOperacion.setPrincipal(datosOperacion.getPrincipal() + montoPrimaAsis);
					datosOperacion.setSeguroVida(datosOperacion.getSeguroVida() + incremento);
				}
			}
			
			Long contadorTamanioReal = 0L;
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			
				Date fechaTermino = null;
				
				List<FmatFtNiveladaRangosCoberturas> rangosTamanioTablaList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
						, "idNiveladaRangos = ? order by idNiveladaRangos desc ", idNiveladaRangos);
				if(!rangosTamanioTablaList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : rangosTamanioTablaList) {
						fechaTermino = element.getFechaInicialRangoTermino();
					}
				}
				
				Long tipoTabla = 0L;
				if (TipoSeguro.AUTO.getId().equals(idTipoSeguro)) {
					tipoTabla = 2L;	
				} else if (TipoSeguro.VIDA.getId().equals(idTipoSeguro)) {
					tipoTabla = 3L;
				}
				
				ConsultaRealNiveladaRecibosPorFechaSqlFilter filterReal = new ConsultaRealNiveladaRecibosPorFechaSqlFilter(operaciones.getIdOper(),tipoTabla,Parser.shDate(fechaInicio), Parser.shDate(fechaTermino));
				List <SqlRecibosRealNivelada> listaReal = (List<SqlRecibosRealNivelada>) filterService.findBySqlFilter(filterReal);
				if(!listaReal.isEmpty()) {
					for (SqlRecibosRealNivelada element : listaReal) {
						contadorTamanioReal++;
					}
				}
			}
			
			//TODO Si el Recibo Pivote es el mismo que max numero recibo en relación amortiza-seguro, se tiene que sumar +1
			List<FmatfTRelAmortizaSeguro> lstRelAmorSeg = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", idOper, numReciboPivote);
			
			//Valida si hay registros en ceros en tabla CobrosAmortizacion, usando idOper y Recibo Pivote. En caso de existir datos los elimina.
			List<CobrosAmortizacion> lstCobros = (List<CobrosAmortizacion>) findByProperties(CobrosAmortizacion.class, "id.amortizaciones.id.operaciones.idOper = ? and id.amortizaciones.id.numeroRecibo = ? ", idOper, numReciboPivote);
			if(!lstCobros.isEmpty()){
				for (CobrosAmortizacion cobrosAmortizacion : lstCobros) {
					if(cobrosAmortizacion.getAmortizacion().equals(0.0) && cobrosAmortizacion.getInteres().equals(0.0) && cobrosAmortizacion.getIva().equals(0.0)){
						eliminar(cobrosAmortizacion);
					}
				}
			}
			
			if(!lstRelAmorSeg.isEmpty()){
				if(numReciboPivote.equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
					amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote + 1);
				}else{
					amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
				}
			}else{
				amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
			}
			
			//amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
			
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
							, "operaciones.idOper = ? and idNiveladaRangos = ? ", idOper, idNiveladaRangos);
					
					if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
						for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
							if (TipoSeguro.AUTO.getId().equals(idTipoSeguro)) {
								element.setSeguroAutoActivo("S");	
								element.setMontoAuto(incremento);
								guardar(element);
								amortizacionDetalleManejador.guardarTablasAmortizacionNiveladaIncremento(datosOperacion, numReciboPivote, fechaInicio, plazos.getPlazoRemanente()
										,TipoSeguro.AUTO,TipoRenovacion.INCREMENTO_NORMAL,incremento,idNiveladaRangos,contadorTamanioReal);

							} else if (TipoSeguro.VIDA.getId().equals(idTipoSeguro)) {
								element.setSeguroVidaActivo("S");
								element.setMontoVida(incremento);
								guardar(element);
								amortizacionDetalleManejador.guardarTablasAmortizacionNiveladaIncremento(datosOperacion, numReciboPivote, fechaInicio, plazos.getPlazoRemanente()
										,TipoSeguro.VIDA,TipoRenovacion.INCREMENTO_NORMAL,incremento,idNiveladaRangos,contadorTamanioReal);

							}
						}
					}
			}else {
				amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, numReciboPivote, fechaInicio, plazos.getPlazoRemanente(),false);

			}
			
			
			Amortizaciones reciboIncremento = (Amortizaciones) findById(new AmortizacionesId(reciboPivote.getNumeroRecibo(), idOper), Amortizaciones.class);
			reciboIncremento.setCatTiposAmortizacion(new CatTiposAmortizacion(TipoAmortizacion.INCREMENTO_CAPITAL.getId()));
			guardar(reciboIncremento);
			
			return reciboPivote;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar incremento");
		}
		
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.IncrementosService#consultarReciboIncremento(java.lang.Long, java.util.Date)
	 */
	@Override
	public SqlRecibo consultarReciboIncremento(Long idOper , Date fechaHoy) throws FinanMadridException {
		log.debug("Consultando recibo incrementos...");
		try {
			
			
			List<SqlRecibo> reciosNoExigibleList = consultasAmortizacionesManejador.consultarNoExigiblesSinCobro(idOper, fechaHoy);
			
			if (reciosNoExigibleList.isEmpty()) {
				throw new ValidationException("error.validacion", "No se puede realizar el incremiento debido a que no existen recibos no exigibles");
			}
			
			return reciosNoExigibleList.get(0);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar recibo incremento");
		
		}
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.IncrementosService#validarIncrementoPosterior(Long, Long)
	 */
	@Override
	public void validarIncrementoPosterior(Long idOper, Long reciboPivote) throws FinanMadridException, ValidationException {
		try {
			Long reciboUltIncremento = (Long) findUniqueByProperties(Amortizaciones.class, UniqueOperation.max("id.numeroRecibo"), "catTiposAmortizacion.idTipoAmortizacion = ? and id.operaciones.idOper = ? ", TipoAmortizacion.INCREMENTO_CAPITAL.getId(), idOper);
			
			if (reciboPivote.compareTo(reciboUltIncremento) <= 0) {
				throw new ValidationException("error.validacion", "No se puede realizar operacion debido a que existe un incremento de capital en una amortizacion posterior.");
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new  FinanMadridException("error.general","Al validar incremento posterior a la reduccion");
		}
		
	}
	
	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setAmortizacionDetalleManejador(AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
