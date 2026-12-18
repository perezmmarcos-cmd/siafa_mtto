package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.time.DateUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.amortizador.DiferimientoBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.ConceptoCobro;
import finanmadrid.constantes.CobrosConstantes.EstadoRecibo;
import finanmadrid.constantes.CobrosConstantes.TipoConceptoCobro;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.contabilidad.ContabilidadUtil;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.dml.Updater;
import finanmadrid.persistencia.dml.cobros.CobrosAmortizacionDetalleUpdater;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.procesos.cierre.ProvisionInteresesSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosAmortizacionId;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlProvisionIntereses;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;
import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalle;
import finanmadrid.persistencia.pojo.cobros.FmatfTPrelacionCobro;
import finanmadrid.persistencia.pojo.cobros.SqlCobros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
public abstract class CobrosManejador extends SiafaManejador {
	private static Log log = LogFactory.getLog(CobrosManejador.class);
	
	protected final Integer PRESICION_DETALLE = 6;
	protected final Integer PRESICION_MONEDA = 2;
	
	protected ContabilidadService contabilidadManejador;
	protected Penalizaciones2Service penalizacionesManejador;	
	protected PrelacionCobrosService prelacionCobrosSingleton;	
	protected FilterService filterService;
	
	
	
	
	/**
	 * 
	 * @param operacion
	 * @param detCobro
	 * @param importePago
	 * @param reciboImpagado
	 * @param detalleList
	 * @param contabilidad
	 * @return
	 * @throws FinanMadridException
	 */
	protected BigDecimal aplicarCobroOrdinario(Long cveEstatusOperativo, Long idEstatusCartera, DetCobros detCobro, BigDecimal importePago, SqlRecibo reciboImpagado, List<SqlReciboDetalle> detalleList, Contabilidad contabilidad) throws FinanMadridException {

		if (importePago.setScale(PRESICION_MONEDA, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) > 0) {
			if (!detalleList.isEmpty()) {
				
				Map<SqlReciboDetalle, FmatfTCobroAmortizaDetalle> recibosPendientesMap = new HashMap<SqlReciboDetalle, FmatfTCobroAmortizaDetalle>();
				
				for (SqlReciboDetalle reciboPendiente : detalleList) {
					recibosPendientesMap.put(reciboPendiente, new FmatfTCobroAmortizaDetalle(reciboPendiente.getIdOper(), reciboPendiente.getNumeroRecibo(), reciboPendiente.getIdAccesorio(), detCobro.getIdDetCobro()));
				}
			
				importePago = aplicarPrelacion(contabilidad, reciboImpagado, detCobro, importePago, recibosPendientesMap);
				SqlCobros cobroAmortizacion = guardarCobroOrdinario(detCobro, reciboImpagado, recibosPendientesMap);
	
				if (cobroAmortizacion != null) {
					Transaccion transaccionCobro = ContabilidadUtil.obtenerTransaccion(cveEstatusOperativo, idEstatusCartera, reciboImpagado.getFechaFin(), detCobro.getCobros().getFechaCobro());
					generarProvisionInteres(contabilidad, transaccionCobro, cobroAmortizacion.getIdOper(), cobroAmortizacion.getNumeroRecibo(), cobroAmortizacion.getIdDetCobro());
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad,cobroAmortizacion, DireccionContable.ORDINARIO,transaccionCobro.getId());
				}
			}
		}
		
		return importePago;
	}
	
	/**
	 * 
	 * @param contabilidad
	 * @param cobroAmortizacion
	 * @param transaccionCobro
	 * @throws FinanMadridException
	 */
	protected void generarProvisionInteres(Contabilidad contabilidad, Transaccion transaccionCobro, Long idOper, Long numeroRecibo, Long referecia) throws FinanMadridException {
		log.debug("Generando provision de intereses...");
		try {
			if (!Transaccion.COBRO_LIQUIDACION_ANTICIPADA.equals(transaccionCobro) && !Transaccion.COBRO_FALLIDO.equals(transaccionCobro)) {
				
				SqlFilter sqlFilter = new ProvisionInteresesSqlFilter(idOper, numeroRecibo);
				sqlFilter.setUniqueOperation(UniqueOperation.single());
				SqlProvisionIntereses consultaProvision = (SqlProvisionIntereses) filterService.getUniqueResultBySqlFilter(sqlFilter);			
				
				if (consultaProvision != null) {
					double interes = Parser.redondear(consultaProvision.getInteres(),PRESICION_DETALLE);
					double iva = Parser.redondear(consultaProvision.getIva(),PRESICION_DETALLE);
					
					if (interes != 0 || iva != 0) {
						
						SqlCobros provision = new SqlCobros();
						provision.setIdOper(idOper);
						provision.setNumeroRecibo(numeroRecibo);
						provision.setIdDetCobro(referecia);
						provision.setInteres(interes);
						provision.setIva(iva);
						
						Transaccion transaccionProvision = null;
						
						switch (transaccionCobro) {
							case COBRO_VIG_NO_EXIGIBLE:
								transaccionProvision = Transaccion.PROV_INT_COBRO_VIG_NOEX;
								contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, provision, DireccionContable.ORDINARIO, transaccionProvision.getId());
								break;
							case COBRO_VIG_EXIGIBLE:
								transaccionProvision = Transaccion.PROV_INT_COBRO_VIG_EX;
								contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, provision, DireccionContable.ORDINARIO, transaccionProvision.getId());
								break;
							case COBRO_VEN_NO_EXIGIBLE:
								transaccionProvision = Transaccion.PROV_INT_COBRO_VEN_NOEX;
								contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, provision, DireccionContable.ORDINARIO, transaccionProvision.getId());
								break;
							case COBRO_VEN_EXIGIBLE:
								transaccionProvision = Transaccion.PROV_INT_COBRO_VEN_EX;
								contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, provision, DireccionContable.ORDINARIO, transaccionProvision.getId());
								break;
							default:
							break;
						}
						
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", " al guardar generar provision de intereses");
		}
	}
	
	/**
	 * 
	 * @param contabilidad
	 * @param reciboImpagado
	 * @param idDetCobro
	 * @param importePago
	 * @param recibosPendientesMap
	 * @return
	 * @throws FinanMadridException
	 */
	private BigDecimal aplicarPrelacion(Contabilidad contabilidad, SqlRecibo reciboImpagado, DetCobros detCobro, BigDecimal importePago, Map<SqlReciboDetalle, ?> recibosPendientesMap) throws FinanMadridException {
		log.debug("Aplicando prelacion de pago...");
		try {					
			Double pagoIva = 0.0;
			Double pagoInteres = 0.0;
			DiferimientoBean diferimientoEntrada= new DiferimientoBean(); 
			
			
			int total = prelacionCobrosSingleton.obtenerTotalConceptos();
			ciclo: 
				for (int i = 1; i <= total; i++) {					
					FmatfTPrelacionCobro guia = prelacionCobrosSingleton.obtenerConcepto(i);					
					ConceptoCobro conceptoCobro = ConceptoCobro.getById(guia.getFmatfTCatConceptoCobros().getIdConcepto());
					log.debug("Descontando "+conceptoCobro.name() +"...");	
					
					if(ConceptoCobro.IVA_INTERES_MORATORIO.equals(conceptoCobro) || ConceptoCobro.INTERES_MORATORIO.equals(conceptoCobro)) {
						importePago = penalizacionesManejador.guardarCobroPenalizacion(contabilidad, detCobro.getIdDetCobro(), importePago, reciboImpagado.getIdOper(), reciboImpagado.getNumeroRecibo(), conceptoCobro);
						
					}else if(ConceptoCobro.COMISION_IVA.equals(conceptoCobro) || ConceptoCobro.COMISION_INTERES.equals(conceptoCobro)){
						
						diferimientoEntrada= penalizacionesManejador.guardarCobroComisionInteres(diferimientoEntrada,contabilidad, detCobro, importePago, reciboImpagado.getIdOper(), reciboImpagado, conceptoCobro);
						importePago  = diferimientoEntrada.getImporte();		
						
						
						if((diferimientoEntrada.getComisionIva()==null?0.0:diferimientoEntrada.getComisionIva()) > 0.0  || 
								(diferimientoEntrada.getComisionInteres()==null?0.0:diferimientoEntrada.getComisionInteres()) > 0.0 ){
							pagoIva = diferimientoEntrada.getComisionIva();
							pagoInteres = diferimientoEntrada.getComisionInteres();

							if(ConceptoCobro.COMISION_INTERES.equals(conceptoCobro)){
								Long idEstatusCartera = null;
								Long estatus = null;
								Operaciones operaciones =(Operaciones)findUniqueByProperties(Operaciones.class, "idOper = ?", reciboImpagado.getIdOper());
								idEstatusCartera = operaciones.getFmatfTCatEstatusCartera().getIdEstatusCartera();
								
								ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
								estatus = prospectoOperaciones.getCatStatusOperacion().getCveStatus();	
								
								Transaccion transaccionCobro = ContabilidadUtil.obtenerTransaccion(estatus, idEstatusCartera, reciboImpagado.getFechaFin(), detCobro.getCobros().getFechaCobro());
									
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperaciones.getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(reciboImpagado.getIdOper()));
								fmatfTBitComisionInteres.setDetCobros(detCobro);
								fmatfTBitComisionInteres.setComision(pagoInteres);
								fmatfTBitComisionInteres.setIva_comision(pagoIva);
								fmatfTBitComisionInteres.setRecibo(reciboImpagado.getNumeroRecibo());
										
								contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, fmatfTBitComisionInteres, 
										DireccionContable.ORDINARIO, transaccionCobro.getId());	
								
								diferimientoEntrada.setComisionIva(0.0);
								diferimientoEntrada.setComisionInteres(0.0);
							}
							
						}
						
						Double importe = importePago.doubleValue();
						if(importe<=0.0){
							importePago = new BigDecimal(0.000001);
						}
						
						
						
					} else {
						for (SqlReciboDetalle accesorioImpagado: recibosPendientesMap.keySet()) {
							if (guia.getFmatfTCatConceptoCobros().getFmatfTCatAccesorioAmortiza().getIdAccesorio().equals(accesorioImpagado.getIdAccesorio())) {
								FmatfTCobroAmortizaDetalle cobroDetalle = (FmatfTCobroAmortizaDetalle) recibosPendientesMap.get(accesorioImpagado);
			 					importePago = dispersarCobro(guia.getFmatfTCatConceptoCobros().getFmatfTCatTipoConceptoCbr().getIdTipoConcepto(), accesorioImpagado, importePago, cobroDetalle);
			 					break;
							}
						}
					}
					
					if (importePago.compareTo(BigDecimal.ZERO) <= 0) {
						break ciclo;
					}
				}
			return importePago;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "al aplicar prelacion de pago.");
		}
	}	
	
	
	
	
	
	/**
	 * 
	 * @param detCobro
	 * @param reciboImpagado
	 * @param recibosPendientesMap
	 * @return
	 * @throws FinanMadridException
	 */
	private SqlCobros guardarCobroOrdinario(DetCobros detCobro, SqlRecibo reciboImpagado, Map<SqlReciboDetalle, FmatfTCobroAmortizaDetalle> recibosPendientesMap) throws FinanMadridException {
		log.debug("Guardando cobro ordinairo...");
		
		try {
			
			Double capital = 0.0;
			Double comisionApertura = 0.0;
			Double ivaComisionApertura = 0.0;
			Double interes = 0.0;
			Double iva = 0.0;
			
			CobrosAmortizacionId id = new CobrosAmortizacionId(detCobro, new Amortizaciones(reciboImpagado.getNumeroRecibo(), reciboImpagado.getIdOper()));
			CobrosAmortizacion cobroAmortizacion = new CobrosAmortizacion(id, capital.doubleValue(), interes.doubleValue(), iva.doubleValue());
			insertar(cobroAmortizacion);
			
			Iterator<SqlReciboDetalle> detalleItera = recibosPendientesMap.keySet().iterator();
			while (detalleItera.hasNext()) {
				
				SqlReciboDetalle pentiente = detalleItera.next();
				FmatfTCobroAmortizaDetalle cobroDetalle = recibosPendientesMap.get(pentiente);
				cobroDetalle.setCobrosAmortizacion(cobroAmortizacion);
				
				if (Parser.redondear(cobroDetalle.getCapital(), PRESICION_DETALLE) > 0 || Parser.redondear(cobroDetalle.getInteres(), PRESICION_DETALLE) > 0 || Parser.redondear(cobroDetalle.getIva(), PRESICION_DETALLE) > 0) {
					
					capital += cobroDetalle.getCapital();
					
					if (AccesoriosAmortizacion.COMISION_APERTURA.getId().equals(pentiente.getIdAccesorio())) {
						comisionApertura += cobroDetalle.getCapital();
					}
					if (AccesoriosAmortizacion.IVA_COMISION_APERTURA.getId().equals(pentiente.getIdAccesorio())) {
						ivaComisionApertura += cobroDetalle.getCapital();
					}
					
					interes += cobroDetalle.getInteres();
					iva += cobroDetalle.getIva();
					
					if (Parser.redondear(cobroDetalle.getCapital(), PRESICION_DETALLE) >= Parser.redondear(pentiente.getCapital(), PRESICION_DETALLE) 
							&& Parser.redondear(cobroDetalle.getInteres(), PRESICION_DETALLE) >= Parser.redondear(pentiente.getInteres(), PRESICION_DETALLE) 
							&& Parser.redondear(cobroDetalle.getIva(), PRESICION_DETALLE) >= Parser.redondear(pentiente.getIva(), PRESICION_DETALLE)) {
						
						Updater updater = new CobrosAmortizacionDetalleUpdater(cobroDetalle.getId().getIdOper(), cobroDetalle.getId().getNumeroRecibo(),  cobroDetalle.getId().getIdAccesorio(), EstadoRecibo.PAGADO.getId());
						filterService.executeBySqlFilter(updater);
					}
					insertar(cobroDetalle);
				}
			}
		
			if (Parser.redondear(capital) > 0 || Parser.redondear(comisionApertura) > 0 || Parser.redondear(ivaComisionApertura) > 0 || Parser.redondear(interes) > 0 || Parser.redondear(iva) > 0) {
				
				cobroAmortizacion.setAmortizacion(Parser.redondear(capital,PRESICION_DETALLE));
				cobroAmortizacion.setInteres(Parser.redondear(interes,PRESICION_DETALLE));
				cobroAmortizacion.setIva(Parser.redondear(iva,PRESICION_DETALLE));
				guardar(cobroAmortizacion);
				
				SqlCobros cobro = new SqlCobros(reciboImpagado.getIdOper(), reciboImpagado.getNumeroRecibo(), detCobro.getIdDetCobro(), detCobro.getCobros().getCatBancos().getIdBanco());				
				cobro.setAmortizacion(capital - comisionApertura - ivaComisionApertura);
				cobro.setComisionApertura(comisionApertura);
				cobro.setIvaComisionApertura(ivaComisionApertura);
				cobro.setInteres(interes);
				cobro.setIva(iva);
				
				return cobro;
			} else {
				return null;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar cobro ordinario");
		}
	}
	

	/**
	 * 
	 * @param guia
	 * @param accesorioImpagado
	 * @param importePago
	 * @param cobroDetalle
	 * @throws FinanMadridException
	 */
	private BigDecimal dispersarCobro(Long idConcepto, SqlReciboDetalle accesorioImpagado, BigDecimal importePago, FmatfTCobroAmortizaDetalle cobroDetalle) throws FinanMadridException {
		try {			
			TipoConceptoCobro tipoConceptoCobro = TipoConceptoCobro.getById(idConcepto);
			switch (tipoConceptoCobro) {
				case CAPITAL:
					if (Parser.redondear(accesorioImpagado.getCapital(),PRESICION_DETALLE) > 0) {
						Double pagoAmortizacion = CobrosUtil.calcularImporteAPagar(accesorioImpagado.getCapital(), importePago.doubleValue());
						cobroDetalle.setCapital(pagoAmortizacion);
						importePago = importePago.subtract(new BigDecimal(pagoAmortizacion));
					}
					break;
				case INTERES:
					if (Parser.redondear(accesorioImpagado.getInteres(),PRESICION_DETALLE) > 0) {
						Double pagoInteres = CobrosUtil.calcularImporteAPagar(accesorioImpagado.getInteres(), importePago.doubleValue());
						cobroDetalle.setInteres(pagoInteres);
						importePago = importePago.subtract(new BigDecimal(pagoInteres));
					}
					break;
				case IVA:
					if (Parser.redondear(accesorioImpagado.getIva(),PRESICION_DETALLE) > 0) {
						Double pagoIva = CobrosUtil.calcularImporteAPagar(accesorioImpagado.getIva(), importePago.doubleValue());
						cobroDetalle.setIva(pagoIva);
						importePago = importePago.subtract(new BigDecimal(pagoIva));
					}
					break;
			}
			return importePago;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al aplicar cobro a recibo..");
		}
	}


	/**
	 * Sumariza los importes del detalle y los consolida en el importe de la tabla original.
	 * 
	 * @param recibosDetalleList
	 * @return
	 * @throws FinanMadridException
	 */
	protected Map<SqlRecibo, List<SqlReciboDetalle>> consolidarDetalleImpagados(List<SqlReciboDetalle> recibosDetalleList) throws FinanMadridException {
		try {

			Map<SqlRecibo, List<SqlReciboDetalle>> recibosMap = new HashMap<SqlRecibo, List<SqlReciboDetalle>>();

			if (!recibosDetalleList.isEmpty()) {

				Long idOper = recibosDetalleList.get(0).getIdOper();
				Long numeroRecibo = recibosDetalleList.get(0).getNumeroRecibo();
				Date fechaInicio = recibosDetalleList.get(0).getFechaInicio();
				Date fechaFin = recibosDetalleList.get(0).getFechaFin();
				Double amortizacion = 0.0;
				Double interes = 0.0;
				Double iva = 0.0;

				List<SqlReciboDetalle> reciboDetalleList = new ArrayList<SqlReciboDetalle>();
				for(SqlReciboDetalle detalle: recibosDetalleList) {
				
					if (numeroRecibo < detalle.getNumeroRecibo()) {

						SqlRecibo recibo = new SqlRecibo(idOper, numeroRecibo);
						recibo.setFechaInicio(fechaInicio);
						recibo.setFechaFin(fechaFin);
						recibo.setCapital(Parser.redondear(amortizacion));
						recibo.setInteres(Parser.redondear(interes));
						recibo.setIva(Parser.redondear(iva));

						recibosMap.put(recibo, reciboDetalleList);

						reciboDetalleList = new ArrayList<SqlReciboDetalle>();
						amortizacion = 0.0;
						interes = 0.0;
						iva = 0.0;

						numeroRecibo = detalle.getNumeroRecibo();

					}

					reciboDetalleList.add(detalle);
					amortizacion += detalle.getCapital();
					interes += detalle.getInteres();
					iva += detalle.getIva();

				}
				
				SqlRecibo recibo = new SqlRecibo(idOper, numeroRecibo);
				recibo.setFechaInicio(fechaInicio);
				recibo.setFechaFin(fechaFin);
				recibo.setCapital(Parser.redondear(amortizacion));
				recibo.setInteres(Parser.redondear(interes));
				recibo.setIva(Parser.redondear(iva));

				recibosMap.put(recibo, reciboDetalleList);
			}

			return recibosMap;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al consolidar recibo.");

		}

	}

	
	public void validarIncrementosPosteriores(final Long idOper, final Long numeroRecibo) throws FinanMadridException, ValidationException {
		log.debug("Validando si existen incremento de capital posteriores...");
		try {
			Long numIncremento = (Long) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? and id.numeroRecibo >= ?", idOper, numeroRecibo);
			if (numIncremento != null){
				throw new ValidationException("error.validacion","El credito tiene un incremento de capital en el recibo "+numeroRecibo);
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			log.error("Error al validar incrementos posteriores",e);
			throw new FinanMadridException("error.general","Al validar si existen incrementos de capital posteriores al recibo "+numeroRecibo);
		}
	}
	
	public void validarDevengados(Date fechaFinRecibo) throws FinanMadridException, ValidationException {
		log.debug("Validando afectaciones a la composicion de un recibo devengado...");
		try {
			CatParametros param =  (CatParametros) findById(ParametrosBD.VALIDACION_REVERSO_REDUCCION_DEVENGADA.getId(), CatParametros.class);
			if (SiafaConstantes.ACTIVO.equals(param.getValor())){ 
				Date fecha = DateUtils.truncate(new Date(), Calendar.DATE);
				Date fechaFinReciboSinHoras = DateUtils.truncate(fechaFinRecibo, Calendar.DATE);
				if (fecha.after(fechaFinReciboSinHoras)) {
					throw new ValidationException("error.validacion", "No se puede alterar la composición de un recibo ya devengado ");
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			log.error("Error al validar afectaciones a la composicion de un recibo devengado",e);
			throw new FinanMadridException("error.general","Al validar afectaciones a la composicion de un recibo devengado ");
		}
	}
	
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setPenalizacionesManejador(Penalizaciones2Service penalizacionesManejador) {
		this.penalizacionesManejador = penalizacionesManejador;
	}

	public void setPrelacionCobrosSingleton(PrelacionCobrosService prelacionCobrosSingleton) {
		this.prelacionCobrosSingleton = prelacionCobrosSingleton;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}