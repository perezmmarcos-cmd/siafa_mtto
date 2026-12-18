package finanmadrid.dominio.procesos.cobros;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.BitacoraAmortizacionesService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.cobranza.CobranzaConsultasService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.operacionesFinanmadrid.TarifaService;
import finanmadrid.dominio.reportes.credito.SaldosAfavorService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.autorizaciones.solicitudesAnteriores.ConsultaAmortizacionesTodoSqlFilter;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosPenalizacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTSaldosAfavor;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.SqlSaldosAfavorPago;
import finanmadrid.persistencia.pojo.VwCobrosAplicadosExt;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalle;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

/**
 * 
 * @author MCHAVEZ
 * @version 1.0
 */
@SuppressWarnings("unchecked")
public class ReversoDetalleCobrosManejador extends SiafaManejador implements ReversoDetalleCobrosService {
	private static Log log = LogFactory.getLog(ReversoDetalleCobrosManejador.class);
	
	private ContabilidadService contabilidadManejador;
	private AmortizacionDetalleService amortizacionDetalleManejador;
	private AccesoriosFinanService accesoriosFinanManejador; 
	private ImpuestosService impuestosManejador;
	private CotizacionesService cotizacionesManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private BitacoraAmortizacionesService bitacoraAmortizacionesManejador;
	private SaldosAfavorService saldosAfavorManejador;
	private TarifaService tarifaManejador;
	protected FilterService filterService;
	private CobranzaConsultasService cobranzaConsultasManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.ReversoDetalleCobrosService#ejecutarReverso(java.lang.Long, java.lang.Long, finanmadrid.persistencia.pojo.CatUsuarios, java.lang.String)
	 */
	@Override
	public void ejecutarReverso(Long idOper, Long idReverso, CatUsuarios user, String reversoTemporal) throws FinanMadridException, ValidationException {
		log.debug("Ejecutando reverso de cobro al contrato "+idOper+"...");
		try {
			if (idReverso == null) {
				throw new FinanMadridException("error.general", "Identificador de cobro invalido");
			}
			
			DetCobros detCobro = (DetCobros)findById(idReverso, DetCobros.class);
			Operaciones oper = (Operaciones)findById(idOper, Operaciones.class);
			
			CatParametros catParametros1 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_COBROS_GRUPO1_4MESES);
			if("ACTIVO".equals(catParametros1.getValor().trim())){
				validarOperacionesCovidGrupo1Meses4(idOper);
			}
			CatParametros catParametros2 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_COBROS_GRUPO1_6MESES);
			if("ACTIVO".equals(catParametros2.getValor().trim())){
				validarOperacionesCovidGrupo1Meses6(idOper);
			}
			CatParametros catParametros3 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_COBROS_GRUPO2_4MESES);
			if("ACTIVO".equals(catParametros3.getValor().trim())){
				validarOperacionesCovidGrupo2Meses4(idOper);
			}
			CatParametros catParametros4 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_COBROS_GRUPO2_6MESES);
			if("ACTIVO".equals(catParametros4.getValor().trim())){
				validarOperacionesCovidGrupo2Meses6(idOper);
			}
			CatParametros catParametros5 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_COBROS_GRUPO3_4MESES);
			if("ACTIVO".equals(catParametros5.getValor().trim())){
				validarOperacionesCovidGrupo3Meses4(idOper);
			}
			CatParametros catParametros6 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_COBROS_GRUPO3_6MESES);
			if("ACTIVO".equals(catParametros6.getValor().trim())){
				validarOperacionesCovidGrupo3Meses6(idOper);
			}
			CatParametros catParametros7 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PLAN_CARENCIA_STOPER);
			if("ACTIVO".equals(catParametros7.getValor().trim())){
				validarCarencia(idOper,detCobro.getCobros().getFechaCobro());
			}
			CatParametros catParametros8 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PLAN_REESTRUCTURAS_STOPER);
			if("ACTIVO".equals(catParametros8.getValor().trim())){
				validarReestructurados(idOper);
			}
			CatParametros catParametros9 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_COBROS_OTIS_5MESES);
			if("ACTIVO".equals(catParametros9.getValor().trim())){
				validarOperacionesOtis(idOper);
			}

			
			
			if (detCobro == null) {
				throw new FinanMadridException("error.general", "Identificador de cobro invalido");
			}
			
			List<CobrosAmortizacion> cobrosList = (List<CobrosAmortizacion>) findByProperties(CobrosAmortizacion.class, "id.detCobros.idDetCobro = ? order by id.amortizaciones.id.numeroRecibo desc", detCobro.getIdDetCobro());

			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad(user.getIdUsuario());
			
			Long reciboMenor = SiafaConstantes.CERO_LONG;
			for (CobrosAmortizacion cobrosAmortizacion : cobrosList) {
				if(SiafaConstantes.CERO_LONG.equals(reciboMenor)){
					reciboMenor = cobrosAmortizacion.getNumeroRecibo();
				} 
				if(reciboMenor > cobrosAmortizacion.getNumeroRecibo() ){
					reciboMenor = cobrosAmortizacion.getNumeroRecibo();
				}
			}
			/**
			 * ALGORITMO REVERSOS
			 * Validar que tipo de procesamiento se va a llevar a cabo en los reversos 
			 */
			for (CobrosAmortizacion cobrosAmortizacion : cobrosList) {
				
				
				Date fechaInicio = cobrosAmortizacion.getId().getAmortizaciones().getFechaInicio();
				Date fechaFin = cobrosAmortizacion.getId().getAmortizaciones().getFechaFin();
				Double interes = cobrosAmortizacion.getId().getAmortizaciones().getInteres();
				TiposAplicacion tipo = TiposAplicacion.getTipo(detCobro.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro());
				Long tipoAmor = cobrosAmortizacion.getId().getAmortizaciones().getCatTiposAmortizacion().getIdTipoAmortizacion();
				Date fechaReverso = new Date();

				FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones = (FmatfTSaldosDevoluciones) findUniqueByProperties(FmatfTSaldosDevoluciones.class, "operaciones.idOper = ? ", idOper);

				if(fmatfTSaldosDevoluciones != null){
					log.debug("LIQUIDACION_ANTICIPADA");
					borrarCobrosYPenalizaciones(cobrosAmortizacion);
					borrarCobrosComisionInteres(cobrosAmortizacion);
					List<AsientosContables>	asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ", cobrosAmortizacion.getId().getDetCobros().getIdDetCobro(), cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo(), cobrosAmortizacion.getId().getAmortizaciones().getId().getOperaciones().getIdOper());
					contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
					
				   if (fmatfTSaldosDevoluciones != null ){
					   
					   
						    FmatfTSaldosAfavor fmatfTSaldosAfavor = saldosAfavorManejador.eliminarReversoDevoluciones(idOper);
						    contabilidadManejador.ejecutarGeneradorContabilidad(fmatfTSaldosAfavor, DireccionContable.REVERSO, Transaccion.COBRO_SALDOS_A_FAVOR.getId());
							
					   if (fmatfTSaldosDevoluciones.getSaldoPagado() != null ){
						    SqlSaldosAfavorPago sqlSaldosAfavorPago = new SqlSaldosAfavorPago();
							sqlSaldosAfavorPago.setImporte(fmatfTSaldosAfavor.getImporte());
							
							//sqlSaldosAfavorPago.setDetCobros(new DetCobros(SiafaConstantes.BANCOMER_PAGO));
							sqlSaldosAfavorPago.setDetCobros(new DetCobros());
							sqlSaldosAfavorPago.getDetCobros().setCobros(new Cobros());
							sqlSaldosAfavorPago.getDetCobros().getCobros().setCatBancos(new CatBancos(SiafaConstantes.BANCOMER_PAGO) );
							
							sqlSaldosAfavorPago.setOperaciones(fmatfTSaldosAfavor.getOperaciones());
						   contabilidadManejador.ejecutarGeneradorContabilidad(sqlSaldosAfavorPago, DireccionContable.REVERSO, Transaccion.PAGO_SALDOS_A_FAVOR.getId());
					   }
					}
					reconstruirAmortizacion(oper, tipo, detCobro, cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo(),reciboMenor);
				}
				
				//Validar si es Liquidacion anticipada --Que sea del tipo, que tenga Intereses, Entrega a Cuenta (Tipo Amortizacion), fecha inicio y fin del recibo debe ser la misma
				else if (tipo.isLiquidacionAnticipada() && interes > 0.00 && tipoAmor == 2 && fechaInicio.equals(fechaFin)) {
					log.debug("LIQUIDACION_ANTICIPADA");
					borrarCobrosYPenalizaciones(cobrosAmortizacion);
					borrarCobrosComisionInteres(cobrosAmortizacion);
					List<AsientosContables>	asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ", cobrosAmortizacion.getId().getDetCobros().getIdDetCobro(), cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo(), cobrosAmortizacion.getId().getAmortizaciones().getId().getOperaciones().getIdOper());
					contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
				   	
					reconstruirAmortizacion(oper, tipo, detCobro, cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo(),reciboMenor);
				}
				//Validar si es reduccion de capital
				else if (interes == 0.00 && tipoAmor == 2 && fechaInicio.equals(fechaFin)) {
					log.debug("REDUCCION_DE_CAPITAL");
					borrarCobrosYPenalizaciones(cobrosAmortizacion);
					borrarCobrosComisionInteres(cobrosAmortizacion);
					List<AsientosContables>	asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ", cobrosAmortizacion.getId().getDetCobros().getIdDetCobro(), cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo(), cobrosAmortizacion.getId().getAmortizaciones().getId().getOperaciones().getIdOper());
					contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
					
					reconstruirAmortizacion(oper, tipo, detCobro, cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo(),reciboMenor);

				}
				//Validar si es pago adelantado
				else if(tipo.isAdelantados() && (detCobro.getCobros().getFechaCobro().before(fechaFin) || detCobro.getCobros().getFechaCobro().equals(fechaFin))){ //Fecha Cobro(Det Cobros) <= Fecha Fin (Amortizaciones)
					log.debug("PAGO_ADELANTADO");
					borrarCobrosYPenalizaciones(cobrosAmortizacion);
					borrarCobrosComisionInteres(cobrosAmortizacion);
					
					//Obtener asientos contables sin transacción 109
					List<AsientosContables>	asientoslst = null;
					if(DateUtils.truncate(fechaReverso, Calendar.DATE).after(fechaFin)){
						asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? and catTransacciones.idTransaccion not in ( ? ) ", cobrosAmortizacion.getId().getDetCobros().getIdDetCobro(), cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo(), cobrosAmortizacion.getId().getAmortizaciones().getId().getOperaciones().getIdOper(),Transaccion.PROV_INT_COBRO_VIG_NOEX.getId());
					} else {
						asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ", cobrosAmortizacion.getId().getDetCobros().getIdDetCobro(), cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo(), cobrosAmortizacion.getId().getAmortizaciones().getId().getOperaciones().getIdOper());						
					}
					contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
				
				} else {
					//Es un ordinario
					borrarCobrosYPenalizaciones(cobrosAmortizacion);
					borrarCobrosComisionInteres(cobrosAmortizacion);
					List<AsientosContables>	asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ", 
							cobrosAmortizacion.getId().getDetCobros().getIdDetCobro()
							, cobrosAmortizacion.getId().getAmortizaciones().getId().getNumeroRecibo()
							, cobrosAmortizacion.getId().getAmortizaciones().getId().getOperaciones().getIdOper());
					contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
				}
			}
			
			CatParametros catParametrosReverso = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_FILTER_COBROS_REVERSOS_COVID);

			if("ACTIVO".equals(catParametrosReverso.getValor().trim())){
				if(cobrosList.isEmpty()){
					//SqlFilter filter = new CobroAplicadoSqlFilter(idReverso);	
					//List<SqlCobroAplicado> cobrosAplicadoList = (List<SqlCobroAplicado>) filterService.findBySqlFilter(filter);
					Double amortizacion = 0.0;
					Double interes = 0.0;
					Double iva = 0.0;
					Double totalCovid = 0.0;
					Double CERO_DOUBLE =0.0;
					
					List<VwCobrosAplicadosExt> cobrosAplicadoList = (List<VwCobrosAplicadosExt>)findByProperties(VwCobrosAplicadosExt.class, "id.idDetCobro = ? and id.idOper = ? ",idReverso,idOper);
					if(!cobrosAplicadoList.isEmpty()){
						for (VwCobrosAplicadosExt element : cobrosAplicadoList) {
							amortizacion =(element.getAmortizacion()==null?0.0:element.getAmortizacion());
							interes =(element.getInteres()==null?0.0:element.getInteres());
							iva =(element.getIva()==null?0.0:element.getIva());
							totalCovid = (element.getInteresComision()==null?0.0:element.getInteresComision()) + (element.getIvaComision()==null?0.0:element.getIvaComision());
							
							if(CERO_DOUBLE.equals(amortizacion)){
									if(CERO_DOUBLE.equals(interes)){ 
										  if(CERO_DOUBLE.equals(iva)){
												if(totalCovid > CERO_DOUBLE){
													borrarCobrosComisionInteresUnicoCovid(idOper,element.getId().getNumeroRecibo(),element.getId().getIdDetCobro());
													List<AsientosContables>	asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, 
															"referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ",
															element.getId().getIdDetCobro(), element.getId().getNumeroRecibo(), idOper);
													contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
												}
										  }	
									}	
							}
						}
					}
				}
			}
			if(SiafaConstantes.ACTIVO.equals(reversoTemporal)) {
				
				DetCobros detCobroReverse = new DetCobros();
				detCobroReverse = (DetCobros) detCobro.clone();
				detCobroReverse.setIdDetCobro(null);
				detCobroReverse.setFechaAplicacion(null);
				detCobroReverse.setCatTipoAplicacionCobro(new CatTipoAplicacionCobro(TiposAplicacion.REVERSADO.getTipo()));
				//detCobroReverse.setCatTipoPago(new FmatfTCatTipoPago(0L));
				insertar(detCobroReverse);
			}
			
			/** ACTUALIZAR DETALLE COBRO **/
			detCobro.setCatTipoAplicacionCobro(new CatTipoAplicacionCobro(TiposAplicacion.REVERSADO.getTipo()));
			//detCobro.setCatTipoPago(new FmatfTCatTipoPago(0L));
			detCobro.setCobrosAmortizacions(null);
			detCobro.setCobrosPenalizacions(null);
			
			guardar(detCobro);
			guardaIdentificadorCnbv(detCobro);
			//guardarReversosEnCalculoMoratorio(cobrosList,user.getIdUsuario());

			
			
		} catch (ValidationException e) {	
			throw e;
		} catch (FinanMadridException e) {	
			throw e;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al ejecutar reverso ");
		}
	}

	
	/**
	 * 
	 * @param idOper
	 * @param fechaPuentePago
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	protected void validarOperacionesCovidGrupo1Meses4(final Long idOper) throws ValidationException, FinanMadridException {
		try {
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1 ", idOper);
			if(fmatfTContingenciaDetalle!=null){
				Date FechaContingenciaInicio =  fmatfTContingenciaDetalle.getFechaInicio();
				String FechaContingenciaInicioCadena = Parser.shDate(FechaContingenciaInicio);
				if("01/03/2020".equals(FechaContingenciaInicioCadena) && SiafaConstantes.CUATRO_MESES_DIFERIMIENTO.equals(fmatfTContingenciaDetalle.getMeses().longValue())){
						throw new ValidationException("error.validacion", "Pago COVID marzo candado 4 meses" + " " + idOper);
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	
	/**
	 * 
	 * @param idOper
	 * @param fechaPuentePago
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	protected void validarOperacionesCovidGrupo1Meses6(final Long idOper) throws ValidationException, FinanMadridException {
		try {
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1 ", idOper);
			if(fmatfTContingenciaDetalle!=null){
				Date FechaContingenciaInicio =  fmatfTContingenciaDetalle.getFechaInicio();
				String FechaContingenciaInicioCadena = Parser.shDate(FechaContingenciaInicio);
				if("01/03/2020".equals(FechaContingenciaInicioCadena) && SiafaConstantes.SEIS_MESES_DIFERIMIENTO.equals(fmatfTContingenciaDetalle.getMeses().longValue())){
						throw new ValidationException("error.validacion", "Pago COVID marzo candado 6 meses" + " " + idOper);
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	
	/**
	 * 
	 * @param idOper
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	protected void validarOperacionesCovidGrupo2Meses4(final Long idOper) throws ValidationException, FinanMadridException {
		try {
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1 ", idOper);
			if(fmatfTContingenciaDetalle!=null){
				Date FechaContingenciaInicio =  fmatfTContingenciaDetalle.getFechaInicio();
				String FechaContingenciaInicioCadena = Parser.shDate(FechaContingenciaInicio);
				if("01/04/2020".equals(FechaContingenciaInicioCadena) && SiafaConstantes.CUATRO_MESES_DIFERIMIENTO.equals(fmatfTContingenciaDetalle.getMeses().longValue()) ){
						throw new ValidationException("error.validacion", "Pago COVID abril candado 4 meses" + " " + idOper);
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	
	/**
	 * 
	 * @param idOper
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	protected void validarOperacionesCovidGrupo2Meses6(final Long idOper) throws ValidationException, FinanMadridException {
		try {
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1 ", idOper);
			if(fmatfTContingenciaDetalle!=null){
				Date FechaContingenciaInicio =  fmatfTContingenciaDetalle.getFechaInicio();
				String FechaContingenciaInicioCadena = Parser.shDate(FechaContingenciaInicio);
				if("01/04/2020".equals(FechaContingenciaInicioCadena) && SiafaConstantes.SEIS_MESES_DIFERIMIENTO.equals(fmatfTContingenciaDetalle.getMeses().longValue()) ){
						throw new ValidationException("error.validacion", "Pago COVID abril candado 6 meses" + " " + idOper);
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	
	/**
	 * 
	 * @param idOper
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	protected void validarOperacionesCovidGrupo3Meses4(final Long idOper) throws ValidationException, FinanMadridException {
		try {
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1 ", idOper);
			if(fmatfTContingenciaDetalle!=null){
				Date FechaContingenciaInicio =  fmatfTContingenciaDetalle.getFechaInicio();
				String FechaContingenciaInicioCadena = Parser.shDate(FechaContingenciaInicio);
				if("01/05/2020".equals(FechaContingenciaInicioCadena) && SiafaConstantes.CUATRO_MESES_DIFERIMIENTO.equals(fmatfTContingenciaDetalle.getMeses().longValue()) ){
						throw new ValidationException("error.validacion", "Pago COVID mayo candado 4 meses " + " " + idOper);
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	/**
	 * 
	 * @param idOper
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	protected void validarOperacionesCovidGrupo3Meses6(final Long idOper) throws ValidationException, FinanMadridException {
		try {
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = 1 ", idOper);
			if(fmatfTContingenciaDetalle!=null){
				Date FechaContingenciaInicio =  fmatfTContingenciaDetalle.getFechaInicio();
				String FechaContingenciaInicioCadena = Parser.shDate(FechaContingenciaInicio);
				if("01/05/2020".equals(FechaContingenciaInicioCadena) && SiafaConstantes.SEIS_MESES_DIFERIMIENTO.equals(fmatfTContingenciaDetalle.getMeses().longValue()) ){
						throw new ValidationException("error.validacion", "Pago COVID mayo candado 6 meses " + " " + idOper);
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	
	/**
	 * 
	 * @param idOper
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	protected void validarOperacionesOtis(final Long idOper) throws ValidationException, FinanMadridException {
		try {
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 2 ", idOper);
			if(fmatfTContingenciaDetalle!=null){
				Date FechaContingenciaInicio =  fmatfTContingenciaDetalle.getFechaInicio();
				String FechaContingenciaInicioCadena = Parser.shDate(FechaContingenciaInicio);
				if("01/11/2023".equals(FechaContingenciaInicioCadena) && SiafaConstantes.CINCO_MESES_DIFERIMIENTO.equals(fmatfTContingenciaDetalle.getMeses().longValue()) ){
						throw new ValidationException("error.validacion", "Pago OTIS diciembre candado 5 meses " + " " + idOper);
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	
	
	protected void validarCarencia(final Long idOper,Date fecha) throws ValidationException, FinanMadridException {
		try {
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());

			if(fmatfTRelCarenciaTarifa!=null){
				
				Date fechaInicioCarencia = Parser.obtenerFechaSumandoMes(operaciones.getFechaFirma(),SiafaConstantes.CERO_LONG);
				Date fechaFinCarencia = Parser.obtenerFechaSumandoMes(fechaInicioCarencia,fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo()+SiafaConstantes.UNO_LONG);
				fechaFinCarencia = Parser.obtenerFechaEntrada(fechaFinCarencia);
				fechaFinCarencia = FechaUtil.sumarDias(fechaFinCarencia,-1);
		
				Date fechaPagoToday = fecha;
				String fechaPagoCadena= Parser.shDate(fechaPagoToday);
				fechaPagoToday = Parser.mkDate(fechaPagoCadena);
				
				if((fechaPagoToday.equals(fechaInicioCarencia) || fechaPagoToday.equals(fechaFinCarencia)) ||
						 (fechaPagoToday.after(fechaInicioCarencia) && fechaPagoToday.before(fechaFinCarencia))){
					throw new ValidationException("error.validacion", "Pago CARENCIA no valido" + " " + idOper);
				}
				
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	
	protected void validarReestructurados(final Long idOper) throws ValidationException, FinanMadridException {
		try {
			FmatFtRelReestructurados reestructurados = (FmatFtRelReestructurados) findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.idOper = ? ",idOper);
			if(reestructurados!=null){
					throw new ValidationException("error.validacion", "Pago contrato Reestructurados no valido" + " " + idOper);
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar validarReestructurados para aplicacion de cobro");
		}
	}
	
	
	/**
	 * 
	 * @param operacion
	 * @param tipoAplicacion
	 * @param detCobro
	 * @throws FinanMadridException
	 */
	private void reconstruirAmortizacion(Operaciones operacion, TiposAplicacion tipoAplicacion, DetCobros detCobro, Long maxRecibo
			, Long reciboComision) throws FinanMadridException, ValidationException {
		log.debug("Recalculando tabla de amortizacion...");
		try {
			
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(operacion.getIdOper(), maxRecibo);
			Double tasaIva = impuestosManejador.obtenerIvaAcreditable(operacion.getIdOper(), detCobro.getCobros().getFechaCobro());
			Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(operacion.getIdOper())/100;;
		 	datosOperacion.setTasaInteres(tasaInteres);
			datosOperacion.setTasaIva(tasaIva);
			
			
			Date fechaInicio = consultasAmortizacionesManejador.obtenerSiguienteFechaInicio(operacion, maxRecibo);
			
			validarAlteracionHistorica(fechaInicio, maxRecibo);
			 Integer idBitacoraAnterior = null;
			 
			 List<FmatfTBitAmortizaModifica> bitacoraCompletaList = (List<FmatfTBitAmortizaModifica>) 
			 findByProperties(FmatfTBitAmortizaModifica.class
					 , "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo != ?  order by amortizaciones.id.numeroRecibo asc ",operacion.getIdOper(),maxRecibo);
			 
			 if(!bitacoraCompletaList.isEmpty()){
				 for (FmatfTBitAmortizaModifica element : bitacoraCompletaList) {
					 idBitacoraAnterior = element.getIdBitacora();
					 break;
				 }
			 }
			ConsultaAmortizacionesTodoSqlFilter sqlfilter = new ConsultaAmortizacionesTodoSqlFilter(operacion.getIdOper());
			List<SqlConsultaAmortizaciones> listaAmortizacionAnterior = (List<SqlConsultaAmortizaciones>) filterService.findBySqlFilter(sqlfilter);
			Date fechaInicioAnterior = null;
			Double interesAnterior = 0.0;
			if(!listaAmortizacionAnterior.isEmpty()){
				for (SqlConsultaAmortizaciones element : listaAmortizacionAnterior) {
					if(maxRecibo.equals(element.getNumeroRecibo())){//busca la fecha del recibo en la tabla de amortizacion al que voy a regresar
							fechaInicioAnterior  = element.getFechaInicio();
							break;
					}
				}
				for (SqlConsultaAmortizaciones element : listaAmortizacionAnterior) {
					if(element.getNumeroRecibo() > maxRecibo){
						if(element.getCobroInteres() > 0.0 && element.getCobroIva() > 0.0 ){
								interesAnterior = element.getCobroInteres();
								break;
						}						
					}
				}
			}
			 
			//consultar bitacora completa
			FmatfTBitAmortizaModifica amortMod = bitacoraAmortizacionesManejador.validarBitacora(operacion.getIdOper(), maxRecibo);
			
			double mensualidadAnt =amortMod.getMensualidadAnt().doubleValue() -amortMod.getComisionCarAnterior().doubleValue();
			
			amortizacionDetalleManejador.eliminarBitacora(operacion.getIdOper(), maxRecibo);
			amortizacionDetalleManejador.eliminarTablaDesde(operacion.getIdOper(), maxRecibo);
			
			amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, maxRecibo, fechaInicio, amortMod.getPlazoAnt(),mensualidadAnt);
			if(idBitacoraAnterior!= null){
				tarifaManejador.guardarComisionInteresReverso(operacion.getIdOper(), maxRecibo, idBitacoraAnterior,fechaInicioAnterior,interesAnterior
						,reciboComision);
				tarifaManejador.guardarCovidReverso(operacion.getIdOper(), maxRecibo, idBitacoraAnterior,fechaInicioAnterior,interesAnterior
						,reciboComision);
				tarifaManejador.guardarComisionInteresReestructuraReverso(operacion.getIdOper(), maxRecibo, idBitacoraAnterior,fechaInicioAnterior,interesAnterior
						,reciboComision);
				
				
			}else{
				tarifaManejador.guardarComisionInteresReverso(operacion.getIdOper(), maxRecibo, null,fechaInicioAnterior,interesAnterior
						,reciboComision);
				tarifaManejador.guardarCovidReverso(operacion.getIdOper(), maxRecibo, null,fechaInicioAnterior,interesAnterior
						,reciboComision);
				tarifaManejador.guardarComisionInteresReestructuraReverso(operacion.getIdOper(), maxRecibo, null,fechaInicioAnterior,interesAnterior
						,reciboComision);
			}
			

//			if(tipo.equals(TiposAplicacion.RED_CUOTA_DIR) || tipo.equals(TiposAplicacion.RED_CUOTA_ORD)) {
//				
//				amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, maxRecibo, fechaInicio, amortMod.getPlazo(), amortMod.getMensualidadAnt().doubleValue());
//				
//			} else if (tipo.equals(TiposAplicacion.RED_PLAZO_DIR) || tipo.equals(TiposAplicacion.RED_PLAZO_ORD) || tipo.equals(TiposAplicacion.ORDINARIO) || tipo.equals(TiposAplicacion.LIQ_REFINAN) || tipo.equals(TiposAplicacion.LIQ_SINIESTRO) || tipo.equals(TiposAplicacion.LIQ_TOTAL)){
//				
//				amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, maxRecibo, fechaInicio, amortMod.getPlazoAnt(), amortMod.getMensualidad().doubleValue());
//			}

		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al recalcular tabla de amortizacion");
		}
		
		
	}
	/**
	 * 
	 * @param fechaInicio
	 * @param maxRecibo
	 * @throws ValidationException
	 */
	private void validarAlteracionHistorica(Date fechaInicio, Long maxRecibo) throws  ValidationException,FinanMadridException {
		try {
			
			CatParametros param =  (CatParametros) findById(ParametrosBD.VALIDACION_REVERSO_REDUCCION_DEVENGADA.getId(), CatParametros.class);
			
			if (SiafaConstantes.ACTIVO.equals(param.getValor())){
				Date fecha = DateUtils.truncate(new Date(), Calendar.DATE);
				Date fechaFin = DateUtils.addMonths(fechaInicio, 1);
				if (fecha.after(fechaFin)) {
					throw new ValidationException("error.validacion", "No se puede alterar la composición de un recibo ya devengado "+maxRecibo);
				}
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al validar alteración historica");
		}
	}
	
	
	/**
	 * 
	 * @param cobrosAmortiza
	 * @throws FinanMadridException
	 */
	private void borrarCobrosYPenalizaciones(CobrosAmortizacion cobrosAmortiza) throws FinanMadridException {
		log.debug("Borrando cobros y penalizaciones...");
		try {
			
			List<CobrosPenalizacion> cobrosPenalizacionesList = (List<CobrosPenalizacion>) findByProperties(CobrosPenalizacion.class, "id.detCobros.idDetCobro = ? and id.penalizaciones.aux1 = ? ", cobrosAmortiza.getId().getDetCobros().getIdDetCobro(), cobrosAmortiza.getId().getAmortizaciones().getId().getNumeroRecibo());
			for (CobrosPenalizacion cobrosPenalizacion : cobrosPenalizacionesList) {
				eliminar(cobrosPenalizacion);
			}
			
			List<FmatfTCobroAmortizaDetalle> cobrosDetalleList = (List<FmatfTCobroAmortizaDetalle>) findByProperties(FmatfTCobroAmortizaDetalle.class, "id.idOper = ? and id.numeroRecibo = ? and id.idDetCobro = ? ", cobrosAmortiza.getId().getAmortizaciones().getId().getOperaciones().getIdOper(), cobrosAmortiza.getId().getAmortizaciones().getId().getNumeroRecibo(), cobrosAmortiza.getId().getDetCobros().getIdDetCobro());
			for (FmatfTCobroAmortizaDetalle cobroDetalle : cobrosDetalleList) {
				eliminar(cobroDetalle);
			}

			eliminar(cobrosAmortiza);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al borrar cobro y penalizacion");
		}
	}

	/**
	 * 
	 * @param cobrosAmortiza
	 * @throws FinanMadridException
	 */
	private void borrarCobrosComisionInteres(CobrosAmortizacion cobrosAmortiza) throws FinanMadridException {
		log.debug("borrarCobrosComisionInteres...");
		try {
			if(cobrosAmortiza.getIdOper()!= null){
				Operaciones operaciones =(Operaciones)findUniqueByProperties(Operaciones.class, "idOper = ?", cobrosAmortiza.getIdOper());
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion)findUniqueByProperties(VwProsVehiculoCotizacion.class
						, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones =(Cotizaciones)findUniqueByProperties(Cotizaciones.class
						, "idCotizacion = ?", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				CondicionesTarifa condicionesTarifa =(CondicionesTarifa)findUniqueByProperties(CondicionesTarifa.class
						, "idCondicion = ?", cotizaciones.getCondicionesTarifa().getIdCondicion());
				CatTarifas catTarifas =(CatTarifas)findUniqueByProperties(CatTarifas.class
						, "cveTarifa = ?", condicionesTarifa.getCatTarifas().getCveTarifa());
				List<FmatfTRelCarenciaTarifa> carencialist = (List<FmatfTRelCarenciaTarifa>) 
				findByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ",catTarifas.getCveTarifa());
				if(!carencialist.isEmpty()){
					List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresList = (List<FmatfTSaldoComisionInteres>) 
					findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? and recibo = ? and detCobros.idDetCobro = ? ", 
							cobrosAmortiza.getIdOper()
							, cobrosAmortiza.getId().getAmortizaciones().getId().getNumeroRecibo()
							, cobrosAmortiza.getId().getDetCobros().getIdDetCobro());
					if(!fmatfTSaldoComisionInteresList.isEmpty()){
						for (FmatfTSaldoComisionInteres element : fmatfTSaldoComisionInteresList) {
							eliminar(element);
						}
				 	}
				 }
				
				
				Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+cobrosAmortiza.getIdOper());

				
				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
					(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, 
							"operaciones.idOper = ?  and id.idContingencia = ? ", cobrosAmortiza.getIdOper(), idContingencia.shortValue());
				if(fmatfTContingenciaDetalle!=null){
					List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresList = (List<FmatfTSaldoComisionInteres>) 
					findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? and recibo = ? and detCobros.idDetCobro = ? ", 
							cobrosAmortiza.getIdOper()
							, cobrosAmortiza.getId().getAmortizaciones().getId().getNumeroRecibo()
							, cobrosAmortiza.getId().getDetCobros().getIdDetCobro());
					if(!fmatfTSaldoComisionInteresList.isEmpty()){
						for (FmatfTSaldoComisionInteres element : fmatfTSaldoComisionInteresList) {
							eliminar(element);
						}
				 	}
				}
				
				FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				if(fmatFtRelReestructurados != null){
					List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresList = (List<FmatfTSaldoComisionInteres>) 
					findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? and recibo = ? and detCobros.idDetCobro = ? ", 
							cobrosAmortiza.getIdOper()
							, cobrosAmortiza.getId().getAmortizaciones().getId().getNumeroRecibo()
							, cobrosAmortiza.getId().getDetCobros().getIdDetCobro());
					if(!fmatfTSaldoComisionInteresList.isEmpty()){
						for (FmatfTSaldoComisionInteres element : fmatfTSaldoComisionInteresList) {
							eliminar(element);
						}
				 	}
				 }
				
				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al borrar ComisionInteres");
		}
	}
	
	
	
	private void borrarCobrosComisionInteresUnicoCovid(Long idOper, Long recibo, Long idDetCobro) throws FinanMadridException {
		log.debug("borrarCobrosComisionInteresUnicoCovid...");
		try {
			if(idOper!= null){
				Operaciones operaciones =(Operaciones)findUniqueByProperties(Operaciones.class, "idOper = ?", idOper);
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion)findUniqueByProperties(VwProsVehiculoCotizacion.class
						, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones =(Cotizaciones)findUniqueByProperties(Cotizaciones.class
						, "idCotizacion = ?", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				CondicionesTarifa condicionesTarifa =(CondicionesTarifa)findUniqueByProperties(CondicionesTarifa.class
						, "idCondicion = ?", cotizaciones.getCondicionesTarifa().getIdCondicion());
				CatTarifas catTarifas =(CatTarifas)findUniqueByProperties(CatTarifas.class
						, "cveTarifa = ?", condicionesTarifa.getCatTarifas().getCveTarifa());
				List<FmatfTRelCarenciaTarifa> carencialist = (List<FmatfTRelCarenciaTarifa>) 
				findByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ",catTarifas.getCveTarifa());
				if(!carencialist.isEmpty()){
					List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresList = (List<FmatfTSaldoComisionInteres>) 
					findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? and recibo = ? and detCobros.idDetCobro = ? ", 
							idOper
							, recibo
							, idDetCobro);
					if(!fmatfTSaldoComisionInteresList.isEmpty()){
						for (FmatfTSaldoComisionInteres element : fmatfTSaldoComisionInteresList) {
							eliminar(element);
						}
				 	}
				 }
				Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
					(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, 
							"operaciones.idOper = ?  and id.idContingencia = ? ", idOper, idContingencia.shortValue());
				if(fmatfTContingenciaDetalle!=null){
					List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresList = (List<FmatfTSaldoComisionInteres>) 
					findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? and recibo = ? and detCobros.idDetCobro = ? ", 
							idOper
							, recibo
							, idDetCobro);
					if(!fmatfTSaldoComisionInteresList.isEmpty()){
						for (FmatfTSaldoComisionInteres element : fmatfTSaldoComisionInteresList) {
							eliminar(element);
						}
				 	}
				}
				
				FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				if(fmatFtRelReestructurados != null){
					List<FmatfTSaldoComisionInteres> fmatfTSaldoComisionInteresList = (List<FmatfTSaldoComisionInteres>) 
					findByProperties(FmatfTSaldoComisionInteres.class, "operaciones.idOper = ? and recibo = ? and detCobros.idDetCobro = ? ", 
							idOper
							, recibo
							, idDetCobro);
					if(!fmatfTSaldoComisionInteresList.isEmpty()){
						for (FmatfTSaldoComisionInteres element : fmatfTSaldoComisionInteresList) {
							eliminar(element);
						}
				 	}
				 }
				
				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al borrar borrarCobrosComisionInteresUnicoCovid");
		}
	}
	
	
	/**
	 * Incremento de consecutivo en reverso para identificador por cobro cnbv
	 * 
	 * @param detCobro
	 * @throws FinanMadridException
	 */
	private void guardaIdentificadorCnbv(DetCobros detCobro) throws FinanMadridException {
		try {
			int maximoIdentificadorCnbv = 0;
			if(detCobro != null){
				if(detCobro.getReferencia() != null){
					if(StringUtils.isNotBlank(detCobro.getReferencia())) {
						Long identificador = (Long) findUniqueByProperties(DetCobros.class, UniqueOperation.max("identificadorCobroCnbv"), "referencia = ?", detCobro.getReferencia());
						if(identificador != null) {
							maximoIdentificadorCnbv = (int)identificador.longValue();
						}
						if(identificador!= null && !new Long(identificador).equals(0L)){
							detCobro.setIdentificadorCobroCnbv(generarIdentificadorCnbv(new Long(maximoIdentificadorCnbv)));
						}else{
							detCobro.setIdentificadorCobroCnbv(1L);
						}
					}
				}	
			}
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar identificador");
		}
	}

	
	/**
	 * 
	 * @param ultimoIdentificadorCnbv
	 * @return
	 */
	private Long generarIdentificadorCnbv(Long ultimoIdentificadorCnbv){
		Long contador = 0L;
		contador = ultimoIdentificadorCnbv + 1;
		return contador;
	}

	
//	private void guardarReversosEnCalculoMoratorio  (List<CobrosAmortizacion> cobrosList, Long idUsuario) throws ValidationException, FinanMadridException{
//		if(!cobrosList.isEmpty()){
//			for (CobrosAmortizacion element : cobrosList) {
//				cobranzaConsultasManejador.guardarIndicadorReversosMoratorios
//							(element.getIdOper(),element.getNumeroRecibo(),idUsuario);
//			}
//		}
//	}
	
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setAmortizacionDetalleManejador(AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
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

	public void setBitacoraAmortizacionesManejador(BitacoraAmortizacionesService bitacoraAmortizacionesManejador) {
		this.bitacoraAmortizacionesManejador = bitacoraAmortizacionesManejador;
	}

	public void setSaldosAfavorManejador(SaldosAfavorService saldosAfavorManejador) {
		this.saldosAfavorManejador = saldosAfavorManejador;
	}

	public void setTarifaManejador(TarifaService tarifaManejador) {
		this.tarifaManejador = tarifaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}
	
	
}
