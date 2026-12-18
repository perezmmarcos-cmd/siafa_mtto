package finanmadrid.dominio.amortizador;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.amortizaciones.PlazosSqlFilter;
import finanmadrid.persistencia.filters.cobros.DatosTablaAmortizacionSqlFilter;
import finanmadrid.persistencia.filters.cobros.PagosExtraordinariosSqlFilter;
import finanmadrid.persistencia.filters.cobros.ReciboIncrementoHqlFilter;
import finanmadrid.persistencia.filters.cobros.ReciboParcialAdelantadoHqlFilter;
import finanmadrid.persistencia.filters.cobros.RecibosImpagadosDetalleHqlFilter;
import finanmadrid.persistencia.filters.cobros.RecibosImpagadosHqlFilter;
import finanmadrid.persistencia.filters.cobros.RecibosPorAdelantarDetalleHqlFilter;
import finanmadrid.persistencia.filters.cobros.RecibosPorAdelantarHqlFilter;
import finanmadrid.persistencia.filters.cobros.SaldoCapitalHqlFilter;
import finanmadrid.persistencia.filters.procesos.renovaciones.ConsultaPrimerReciboSegurosEnCerosSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatFtNiveladaRangosCoberturas;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaRecibosSegurosEnCeros;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;
import finanmadrid.persistencia.pojo.SqlPagoExtraordinario;
import finanmadrid.persistencia.pojo.amortizacion.SqlPlazos;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

/**
 * Extraccion de información de tablas de amortización
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultasAmortizacionesManejador extends SiafaManejador implements ConsultasAmortizacionesService {
	private static Log log = LogFactory.getLog(ConsultasAmortizacionesManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#consultarRecibosImpagados(java.lang.Long)
	 */
	@Override
	public List<SqlRecibo> consultarImpagados(final Long idOper, final Date fechaCalculo) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			HqlFilter filter = new RecibosImpagadosHqlFilter(idOper, fechaCalculo);
			List<SqlRecibo> recibosPendientesList = (List<SqlRecibo>) filterService.findByHqlFilter(filter);
			return recibosPendientesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	@Override
	public List<SqlReciboDetalle> consultarImpagadosDetalle(final Long idOper, final Date fechaCalculo) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			HqlFilter filter = new RecibosImpagadosDetalleHqlFilter(idOper, fechaCalculo);
			List<SqlReciboDetalle> recibosPendientesList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(filter);
			return recibosPendientesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	@Override
	public List<SqlReciboDetalle> consultarImpagadosDetalle(final Long idOper, final Long numeroRecibo) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			HqlFilter filter = new RecibosImpagadosDetalleHqlFilter(idOper, numeroRecibo);
			List<SqlReciboDetalle> recibosPendientesList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(filter);
			return recibosPendientesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#consultarNoExigibles(java.lang.Long, java.util.Date, java.lang.Integer)
	 */
	@Override
	public List<SqlRecibo> consultarNoExigibles(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			
			HqlFilter filter = new RecibosPorAdelantarHqlFilter(idOper,fechaCalculo, numRecibos);
			List<SqlRecibo> reciosNoExigibleList = (List<SqlRecibo>) filterService.findByHqlFilter(filter);
			return reciosNoExigibleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#consultarNoExigibles(java.lang.Long, java.util.Date, java.lang.Integer)
	 */
	@Override
	public List<SqlReciboDetalle> consultarNoExigiblesDetalle(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
/*		try {

			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", CobrosConstantes.CUATRO_MESES_INCREMENTO);
			Date fechaCalculo2 = null;
			fechaCalculo2= fechaCalculo;

			if("ACTIVO".equals(catParametros.getValor())){
				List<FmatfTContingenciaDetalle> contingencialist = (List<FmatfTContingenciaDetalle>) 
				findByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? ",+idOper);
				if(!contingencialist.isEmpty()){
					fechaCalculo2 = Parser.obtenerFechaRestandoOsumandoMeses(fechaCalculo, 4);
				}else{
					fechaCalculo2= fechaCalculo;
				}
			}

			
			HqlFilter filter = new ReciboIncrementoHqlFilter(idOper,fechaCalculo2);
			
			List<SqlReciboDetalle> reciosNoExigibleList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(filter);
			return reciosNoExigibleList;*/

		try {
//			Date fechaTopeContingencia = null;
//			List<FmatfTContingenciaDetalle> consultalist = (List<FmatfTContingenciaDetalle>) findByProperty("operaciones.idOper", idOper, FmatfTContingenciaDetalle.class);
//			if(!consultalist.isEmpty()){
//				for (FmatfTContingenciaDetalle element : consultalist) {
//					fechaTopeContingencia = element.getFechaFin();
//				}	
//			}
			HqlFilter filter = new RecibosPorAdelantarDetalleHqlFilter(idOper,fechaCalculo, numRecibos/*,fechaTopeContingencia*/);
			List<SqlReciboDetalle> reciosNoExigibleList = (List<SqlReciboDetalle>) filterService.findByHqlFilter(filter);
			return reciosNoExigibleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	
	@Override
	public List<SqlRecibo> consultarNoExigiblesSinCobro(final Long idOper, final Date fechaCalculo) throws FinanMadridException {
		log.debug("Consultar recibos No exigible sin cobro de operacion "+idOper+"...");
		try {
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", CobrosConstantes.CUATRO_MESES_INCREMENTO);
			Date fechaCalculo2 = null;
			fechaCalculo2= fechaCalculo;
			if("ACTIVO".equals(catParametros.getValor())){
				Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

				List<FmatfTContingenciaDetalle> contingencialist = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ?  ",+idOper, idContingencia.shortValue());
				if(!contingencialist.isEmpty()){
					//fechaCalculo2 = Parser.obtenerFechaRestandoOsumandoMeses(fechaCalculo, 4);
					fechaCalculo2= fechaCalculo;
				}else{
					fechaCalculo2= fechaCalculo;
				}	
			}
			
			
			List<SqlRecibo> recibosNoExigibleList = new ArrayList<SqlRecibo>();
			HqlFilter filter = new ReciboIncrementoHqlFilter(idOper,fechaCalculo2);
			//SqlFilter filter = new ReciboIncrementosSqlFilter(idOper,fechaCalculo2);
			List<SqlRecibo> reciosNoExigibleList = (List<SqlRecibo>) filterService.findByHqlFilter(filter);
			recibosNoExigibleList.addAll(reciosNoExigibleList);
			//List<SqlRecibo> reciosNoExigibleList = (List<SqlRecibo>) filterService.findBySqlFilter(filter);
			for (SqlRecibo sqlRecibo : reciosNoExigibleList) {
				List<FmatfTSaldoComisionInteres> lstSci = new ArrayList<FmatfTSaldoComisionInteres>();
				lstSci = (List<FmatfTSaldoComisionInteres>) findByProperties(FmatfTSaldoComisionInteres.class, " recibo = ? and id_oper = ? ", sqlRecibo.getNumeroRecibo(), sqlRecibo.getIdOper());
				for (FmatfTSaldoComisionInteres fmatfTSaldoComisionInteres : lstSci) {
					if(sqlRecibo.getNumeroRecibo().equals(fmatfTSaldoComisionInteres.getRecibo())){
						recibosNoExigibleList.remove(0);
						break;
					}
					
				}
			}
			return recibosNoExigibleList; 
		
		/*try {
//			Date fechaCalculo2 = null;
//			List<FmatfTContingenciaDetalle> contingencialist = (List<FmatfTContingenciaDetalle>) 
//			findByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? ",+idOper);
//			if(!contingencialist.isEmpty()){
//				fechaCalculo2 = Parser.obtenerFechaRestandoOsumandoMeses(fechaCalculo, 4);
//			}else{
//				fechaCalculo2= fechaCalculo;
//			}
			
			HqlFilter filter = new ReciboIncrementoHqlFilter(idOper,fechaCalculo);
			List<SqlRecibo> reciosNoExigibleList = (List<SqlRecibo>) filterService.findByHqlFilter(filter);
			return reciosNoExigibleList;*/
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	@Override
	public List<SqlRecibo> consultarNoExigibles(final Long idOper, final Date fechaCalculo) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			
			HqlFilter filter = new RecibosPorAdelantarHqlFilter(idOper,fechaCalculo);
			List<SqlRecibo> reciosNoExigibleList = (List<SqlRecibo>) filterService.findByHqlFilter(filter);
			return reciosNoExigibleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	
	@Override
	public SqlDatosTablaAmortizacion consultarPlazoActual(final Long idOper) throws FinanMadridException {
		log.debug("Consultando exigibles y plazo actual de "+idOper+"...");
		try {
			SqlFilter filter = new DatosTablaAmortizacionSqlFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlDatosTablaAmortizacion plazoActualBean = (SqlDatosTablaAmortizacion) filterService.getUniqueResultBySqlFilter(filter);
			return plazoActualBean;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar exigibles y plazo actual de "+idOper);
		}
	}
	
	@Override
	public SqlPlazos consultarPlazos(final Long idOper, final Date fecha) throws FinanMadridException {
		try {
		HqlFilter filter = new PlazosSqlFilter(idOper,fecha);
		filter.setUniqueOperation(UniqueOperation.single());
		SqlPlazos plazos = (SqlPlazos) filterService.getUniqueResultByHqlFilter(filter);
		return plazos;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar exigibles y plazo actual de "+idOper);
		}
	}
	
	@Override
	public List<SqlRecibo> consultarReciboParcialAdelantado(final Long idOper, final Date fechaCalculo, final Integer numRecibos) throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			
			HqlFilter hqlFilter = new ReciboParcialAdelantadoHqlFilter(idOper, fechaCalculo, numRecibos);
			List<SqlRecibo> reciosNoExigibleList = (List<SqlRecibo>) filterService.findByHqlFilter(hqlFilter);
			return reciosNoExigibleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	
	public Double consultarSaldoCapital(final Long idOper)  throws FinanMadridException {
		log.debug("Consultar recibos impagados de operacion "+idOper+"...");
		try {
			
			HqlFilter hqlFilter = new SaldoCapitalHqlFilter(idOper);
			hqlFilter.setUniqueOperation(UniqueOperation.single());
			filterService.findByHqlFilter(hqlFilter);
			return 0.0;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar recibos impagados");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#obtenerPagosExtraordinadios(java.lang.Long, java.util.Date)
	 */
	@Override
	public Map<Date,Double> obtenerPagosExtraordinadios(Long idOper, Date fechaCalculo) throws FinanMadridException {
		log.debug("Obteniendo pagos extraordinarios...");
		try {
			Map<Date,Double> extraordinariosMap = new HashMap<Date, Double>();
			
			SqlFilter sqlFilter = new PagosExtraordinariosSqlFilter(idOper,fechaCalculo);
			sqlFilter.setSort("ve.fecha_pago", SortDirection.ASCENDENTE);
			List<SqlPagoExtraordinario> pagosExtraList = (List<SqlPagoExtraordinario>) filterService.findBySqlFilter(sqlFilter);
			for (SqlPagoExtraordinario sqlPagoExtraordinario : pagosExtraList) {
				extraordinariosMap.put(sqlPagoExtraordinario.getFechaPago(), sqlPagoExtraordinario.getMonto());
			}
			return extraordinariosMap;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener pagos extraordinarios");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#obtenerPagosExtraordinadios(java.lang.Long, java.util.Date, java.lang.Double)
	 */
	@Override
	public Map<Date,Double> obtenerPagosExtraordinadios(Long idOper, Date fechaCalculo, Double proporcion) throws FinanMadridException {
		log.debug("Obteniendo pagos extraordinarios...");
		try {
			Map<Date,Double> extraordinariosMap = new HashMap<Date, Double>();
			
			SqlFilter sqlFilter = new PagosExtraordinariosSqlFilter(idOper,fechaCalculo);
			sqlFilter.setSort("ve.fecha_pago", SortDirection.ASCENDENTE);
			List<SqlPagoExtraordinario> pagosExtraList = (List<SqlPagoExtraordinario>) filterService.findBySqlFilter(sqlFilter);
			for (SqlPagoExtraordinario sqlPagoExtraordinario : pagosExtraList) {
				extraordinariosMap.put(sqlPagoExtraordinario.getFechaPago(), sqlPagoExtraordinario.getMonto()*proporcion);
			}
			return extraordinariosMap;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener pagos extraordinarios");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#consultarTotalPagosExtraordinadios(java.lang.Long)
	 */
	@Override
	public BigDecimal consultarTotalPagosExtraordinadios(final Long idOper) throws FinanMadridException {
		log.debug("Obteniendo monto total de  pagos extraordinarios...");
		try {
			BigDecimal monto = BigDecimal.ZERO;
			SqlFilter sqlFilter = new PagosExtraordinariosSqlFilter(idOper);
			sqlFilter.setUniqueOperation(UniqueOperation.sum("ve.importe_pago"));
			BigDecimal montoTotal = (BigDecimal) filterService.getUniqueResultBySqlFilter(sqlFilter);
			if (montoTotal != null) {
				monto = montoTotal;
			}
			return monto;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener monto total de pagos extraordinarios");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#obtenerSiguienteFechaInicio(finanmadrid.persistencia.pojo.Operaciones, java.lang.Long)
	 */
	@Override
	public Date obtenerSiguienteFechaInicio(Operaciones operacion, Long numeroRecibo) throws FinanMadridException {
		log.debug("obteniendo siguiente fecha inicio...");
		try {
			Date fechaInicio = null;
			Date fechaFinUlt = null;
			
			//TODO Validar si es contrato Beneficiado
			//FmatfTContingenciaDetalle contDet = (FmatfTContingenciaDetalle) findByProperty("id.idOper = ?", operacion.getIdOper(), FmatfTContingenciaDetalle.class);
			
			if (numeroRecibo != null) {
				fechaFinUlt = (Date) findUniqueByProperties(Amortizaciones.class, UniqueOperation.max("fechaFin")," interes > 0 and id.operaciones.idOper = ? and id.numeroRecibo <  ? ", operacion.getIdOper(), numeroRecibo);
			}
			
			if (fechaFinUlt != null) {
				fechaInicio = FechaUtil.sumarDias(fechaFinUlt, 1);
				/*if(contDet != null){ 
					if(fechaInicio.after(contDet.getFechaInicio()) && fechaInicio.before(FechaUtil.sumarMeses(contDet.getFechaInicio(), 4))){
						fechaInicio = contDet.getFechaInicio(); 
					}
				}*/

			} else {
				fechaInicio = operacion.getFechaFirma();
			}
			return fechaInicio;
		} catch (Exception e) {
			log.error("Error al borrar cobro y penalizacion",e);
			throw new FinanMadridException("error.general", "Al borrar cobro y penalizacion");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.ConsultasAmortizacionesService#validarDetalleAmortizaciones(java.lang.Long)
	 */
	@Override
	public Long consultarNumRegistrosDetalleAmortizaciones(final Long idOper) throws FinanMadridException {
		log.debug("Validando si la operación tiene detalle de tabla de amortizacion...");
		try {
			Long conteo = (Long) findUniqueByProperty(UniqueOperation.count(),"id.idOper", idOper, FmatfTAmortizacionesDetalle.class);
			if (conteo == null){
				conteo = 0L;
			}
			return conteo;
		} catch (Exception e) {
			log.error("Error al validar si la operación tiene detalle de tabla de amortizacion",e);
			throw new FinanMadridException("error.general", "Al validar si la operación tiene detalle de tabla de amortizacion");
		}
	}
	
	@Override
	public Long consultarPrimerReciboSegurosSinRenovarEnCeros(Long idOper, TipoSeguro tipoSeguro, Long idNivelada) throws FinanMadridException {
		log.debug("consultarPrimerReciboSegurosSinRenovarEnCeros...");
		try {
			Long numeroRecibo = null;
			
			Operaciones operaciones = 
					(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
		    
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ", idOper, idContingencia.shortValue());

			if(fmatfTContingenciaDetalle != null) {
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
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
							
							if(TipoSeguro.AUTO.getId().equals(tipoSeguro.getId())) {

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
							}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro.getId())) {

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
					
					
					if(validacionRango = true && validacionPolizaExterna == true) {

						System.out.println("se respeta la fecha sysdate");

				   }else {
					   
						if(idNivelada != null) {
							ConsultaPrimerReciboSegurosEnCerosSqlFilter  filter = new ConsultaPrimerReciboSegurosEnCerosSqlFilter(tipoSeguro,idOper,idNivelada,"POLIZA_NORMAL");
							List <SqlConsultaRecibosSegurosEnCeros> lista = (List <SqlConsultaRecibosSegurosEnCeros>) filterService.findBySqlFilter(filter);
							if(!lista.isEmpty()) {
								for (SqlConsultaRecibosSegurosEnCeros element : lista) {
									numeroRecibo = element.getNumeroRecibo();
									break;
								}
							}
						}
					   
					   
				   }
					
					
					
				}
			}

			return numeroRecibo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error consultarPrimerReciboSegurosSinRenovarEnCeros");
		}
	}
	
	@Override
	public Date consultarFechaNiveladoParametro(Long idOper, TipoSeguro tipoSeguro, Long idNivelada) throws FinanMadridException {
		log.debug("consultarPrimerReciboSegurosSinRenovarEnCeros...");
		try {
			Date fecha = null;
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					if(TipoSeguro.AUTO.getId().equals(tipoSeguro.getId()) || TipoSeguro.VIDA.getId().equals(tipoSeguro.getId())) {
						if(idNivelada != null) {
						
							List<FmatFtNiveladaRangosCoberturas> rangosTamanioTablaList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
									, "idNiveladaRangos = ? order by idNiveladaRangos desc ", idNivelada);
							if(!rangosTamanioTablaList.isEmpty()) {
								for (FmatFtNiveladaRangosCoberturas element : rangosTamanioTablaList) {
									fecha = element.getFechaInicialRangoArranque();
								}
							}
						}
					}
				}
			return fecha;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error consultarFechaNiveladoParametro");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
