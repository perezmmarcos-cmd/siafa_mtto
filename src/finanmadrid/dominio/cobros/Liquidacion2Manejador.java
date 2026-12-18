package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.InteresesService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.reportes.credito.SaldosAfavorService;
import finanmadrid.dominio.seguros.ConstantesSeguros.ProcesosMensualidadNivelada;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosAmortizacionId;
import finanmadrid.persistencia.pojo.CobrosPenalizacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatFtAmortizaMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatFtBitMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatFtCatProcesoMensNivelada;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTCatAccesorioAmortiza;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTSaldosAfavor;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalle;
import finanmadrid.persistencia.pojo.cobros.SqlCobros;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

/**
 * 
 * @author AMARROQUIN 
 * 
 */
public class Liquidacion2Manejador extends CobrosManejador implements Liquidacion2Service {
	private static Log log = LogFactory.getLog(Liquidacion2Manejador.class);
	
	private ImpuestosService impuestosManejador;
	private CotizacionesService cotizacionesManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private InteresesService interesesManejador;
	private AmortizacionDetalleService amortizacionDetalleManejador;
	private AccesoriosFinanService accesoriosFinanManejador;
	private SaldosAfavorService saldosAfavorManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.LiquidacionService#calculaLiquidacion(finanmadrid.persistencia.pojo.Operaciones, java.util.Date)
	 */
	@Override
	public double calculaLiquidacion(Long idOper, Date fechaLiquidacion) throws FinanMadridException {
		log.debug("Calculando importe para liquidación anticipada...");
		try {
			
			double impagados = 0.0;
			double moratorios = 0.0;
			
			List<SqlRecibo> recibosImpagadosList = consultasAmortizacionesManejador.consultarImpagados(idOper, fechaLiquidacion);
			for (SqlRecibo reciboImpagado : recibosImpagadosList) {
				Penalizaciones penalizacion = penalizacionesManejador.consultarSaldoPenalizacion(idOper, reciboImpagado.getNumeroRecibo());
				if (penalizacion != null){
					moratorios += penalizacion.getImporte() + penalizacion.getIva();
				}
				impagados += reciboImpagado.getCapital() + reciboImpagado.getInteres() + reciboImpagado.getIva();
			}
			
			double insoluto = 0.0;
			Double interes = 0.0;
			double iva = 0.0;
			List<SqlRecibo> recibosNoExigiblesList =  consultasAmortizacionesManejador.consultarNoExigibles(idOper, fechaLiquidacion, 1);
			
			if (recibosNoExigiblesList != null && !recibosNoExigiblesList.isEmpty()){
				SqlRecibo recibo = recibosNoExigiblesList.get(0);
				insoluto = recibo.getInsoluto();
				
				double tasaBaseInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
				interes = interesesManejador.calcularInteres(tasaBaseInteres, insoluto, fechaLiquidacion);
				
				double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, fechaLiquidacion);
				iva = interes *  tasaIva;
			}
			
			Double diferenciaComisionInteres = 0.0;
			Double diferenciaComisionIva = 0.0;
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
				
				Double totalComisionCotizaciones = cotizaciones.getComisionInteresTotal();
				Double totalComisionIvaCotizaciones = cotizaciones.getComisionIvaTotal();
	
				Double totalComisionCobrada = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Double totalComisionCobradaIva = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());

				diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
				diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);

			}
			
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ? ", idOper, idContingencia.shortValue());
			if(fmatfTContingenciaDetalle!= null){
				Double totalComisionCotizaciones = cotizaciones.getComisionInteresTotal();
				Double totalComisionIvaCotizaciones = cotizaciones.getComisionIvaTotal();
	
				Double totalComisionCobrada = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Double totalComisionCobradaIva = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());

				diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
				diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
				
			}
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(fmatFtRelReestructurados!=null){
				Double totalComisionCotizaciones = cotizaciones.getComisionInteresTotal();
				Double totalComisionIvaCotizaciones = cotizaciones.getComisionIvaTotal();
	
				Double totalComisionCobrada = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Double totalComisionCobradaIva = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());

				diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
				diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
				
			}
			
			double result = moratorios + impagados + insoluto + interes + iva + diferenciaComisionInteres + diferenciaComisionIva;			
			
			return Parser.redondear(result, PRESICION_MONEDA);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al calcular monto para liquidacion anticipada.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.Liquidacion2Service#liquidarOperacion(finanmadrid.persistencia.pojo.Operaciones, finanmadrid.persistencia.pojo.DetCobros, finanmadrid.constantes.CobrosConstantes.TiposAplicacion, java.lang.Double, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	//@SuppressWarnings("unchecked")
	@Override
	public void liquidarOperacion(Long idOper, Long idProsOper, DetCobros detCobro, TiposAplicacion tipoAplicacion, 
			BigDecimal cobroRemanente, Long idUsuario,Long reciboPagoComision,Contabilidad contabilidad) throws FinanMadridException {
		log.debug("Liquidandos la operacion...");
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
				
				Double totalComisionCotizaciones = cotizaciones.getComisionInteresTotal();
				Double totalComisionIvaCotizaciones = cotizaciones.getComisionIvaTotal();
	
				Double totalComisionCobrada = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", idProsOper);
				Double totalComisionCobradaIva = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", idProsOper);
				
				Double diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
				Double diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
				
				Double remanenteDouble = cobroRemanente.doubleValue();
				Double pagoIva = 0.0;
				Double pagoInteres = 0.0;
				
				String pagoCompletoComision = "";
				Long reciboLiquidado = 0L; 
				

				
				if(remanenteDouble > 1.0){
					//remannate es mas chico que iva
					if(remanenteDouble <= diferenciaComisionIva){
						pagoIva = remanenteDouble;
						remanenteDouble = 0.0;
					}else{//remanante es igual o mas grande que iva
						pagoIva = diferenciaComisionIva;
						remanenteDouble = remanenteDouble - diferenciaComisionIva;
						if(pagoIva < 0.0){
							pagoIva = 0.0;
						}
						//remanenteDouble = remanenteDouble - pagoIva;
					}
					//remannate es mas chico que interes
					if(remanenteDouble <= diferenciaComisionInteres){
						pagoInteres = remanenteDouble;
						remanenteDouble = 0.0;
						pagoCompletoComision = "INCOMPLETO";
						System.out.println("No alcanza a pagar la comision"+diferenciaComisionInteres+" Pago: "+pagoInteres);
					}else{//remanante es igual o mas grande que interes
						pagoInteres = diferenciaComisionInteres;
						remanenteDouble = remanenteDouble - diferenciaComisionInteres;
						if(pagoInteres < 0.0){
							pagoInteres = 0.0;
						}
					}
					
				}else{
					
					if(diferenciaComisionInteres > 0.0){
						pagoCompletoComision = "INCOMPLETO";	
					}
					
				}
				
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) 
				findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? and pagoCapitalActivo = ? order by recibo asc  ",
						operaciones.getProspectoOperaciones().getIdProsOper(),"LIQUIDACION");
				
				if(!fmatfTBitComisionInteresLista.isEmpty()){
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresLista) {
						reciboLiquidado = element.getRecibo();
					}
				}
				
				if((pagoIva+pagoInteres)> 0.0){
					FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
					comi.setComision(Parser.round6(pagoInteres));
					comi.setIva_comision(Parser.round6(pagoIva));
					comi.setDetCobros(detCobro);
					//comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
					comi.setFechaAuditoria(new Date());
					comi.setOperaciones(new Operaciones(idOper));
					Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
					comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
					if(SiafaConstantes.CERO_LONG.equals(reciboPagoComision)){
						comi.setRecibo(reciboLiquidado);
					}else{
						comi.setRecibo(reciboPagoComision);
					}
					
					insertar(comi);
					
					FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
					fmatfTBitComisionInteres.setComision(Parser.round6(pagoInteres));
					fmatfTBitComisionInteres.setDetCobros(detCobro);
					fmatfTBitComisionInteres.setFechaAuditoria(new Date());
					//fmatfTBitComisionInteres.setFechaEntrada(fechaEntrada);
					//fmatfTBitComisionInteres.setFmatfTBitAmortizaModifica(fmatfTBitAmortizaModifica);
					//fmatfTBitComisionInteres.setIdComisionInteres(idComisionInteres),
					fmatfTBitComisionInteres.setIva_comision(Parser.round6(pagoIva));
					fmatfTBitComisionInteres.setOperaciones(new Operaciones(idOper));
					//fmatfTBitComisionInteres.setPagoCapitalActivo(pagoCapitalActivo);
					//fmatfTBitComisionInteres.setProspectoOperaciones(prospectoOperaciones);
					if(SiafaConstantes.CERO_LONG.equals(reciboPagoComision)){
						fmatfTBitComisionInteres.setRecibo(reciboLiquidado);
					}else{
						fmatfTBitComisionInteres.setRecibo(reciboPagoComision);
					}
					
					
					
					Transaccion transaccion = Transaccion.COBRO_LIQUIDACION_ANTICIPADA;
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, fmatfTBitComisionInteres, DireccionContable.ORDINARIO,transaccion.getId());
	
				}
				if(pagoCompletoComision.equals("INCOMPLETO")){
					cobroRemanente = new BigDecimal(-1000.0);
				}else{
					cobroRemanente = cobroRemanente.subtract(new BigDecimal(pagoIva+pagoInteres));
				}
			}
			
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ?  ", idOper, idContingencia.shortValue());
			if(fmatfTContingenciaDetalle!=null){
				Double totalComisionCotizaciones = cotizaciones.getComisionInteresTotal();
				Double totalComisionIvaCotizaciones = cotizaciones.getComisionIvaTotal();
	
				Double totalComisionCobrada = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", idProsOper);
				Double totalComisionCobradaIva = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", idProsOper);
				
				Double diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
				Double diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
				
				Double remanenteDouble = cobroRemanente.doubleValue();
				Double pagoIva = 0.0;
				Double pagoInteres = 0.0;
				
				String pagoCompletoComision = "";
				Long reciboLiquidado = 0L; 
				
				if(remanenteDouble > 1.0){
					//remannate es mas chico que iva
					if(remanenteDouble <= diferenciaComisionIva){
						pagoIva = remanenteDouble;
						remanenteDouble = 0.0;
					}else{//remanante es igual o mas grande que iva
						pagoIva = diferenciaComisionIva;
						remanenteDouble = remanenteDouble - diferenciaComisionIva;
						if(pagoIva < 0.0){
							pagoIva = 0.0;
						}
						//remanenteDouble = remanenteDouble - pagoIva;
					}
					//remannate es mas chico que interes
					if(remanenteDouble <= diferenciaComisionInteres){
						pagoInteres = remanenteDouble;
						remanenteDouble = 0.0;
						pagoCompletoComision = "INCOMPLETO";
						System.out.println("No alcanza a pagar la comision"+diferenciaComisionInteres+" Pago: "+pagoInteres);
					}else{//remanante es igual o mas grande que interes
						pagoInteres = diferenciaComisionInteres;
						remanenteDouble = remanenteDouble - diferenciaComisionInteres;
						if(pagoInteres < 0.0){
							pagoInteres = 0.0;
						}
					}
					
				}else{
					
					if(diferenciaComisionInteres > 0.0){
						pagoCompletoComision = "INCOMPLETO";	
					}
				}
				
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) 
				findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? and pagoCapitalActivo = ? order by recibo asc  ",
						operaciones.getProspectoOperaciones().getIdProsOper(),"LIQUIDACION");
				
				if(!fmatfTBitComisionInteresLista.isEmpty()){
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresLista) {
						reciboLiquidado = element.getRecibo();
					}
				}
				
				if((pagoIva+pagoInteres)> 0.0){
					FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
					comi.setComision(Parser.round6(pagoInteres));
					comi.setIva_comision(Parser.round6(pagoIva));
					comi.setDetCobros(detCobro);
					//comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
					comi.setFechaAuditoria(new Date());
					comi.setOperaciones(new Operaciones(idOper));
					Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
					comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
					if(SiafaConstantes.CERO_LONG.equals(reciboPagoComision)){
						comi.setRecibo(reciboLiquidado);
					}else{
						comi.setRecibo(reciboPagoComision);
					}
					
					insertar(comi);
					
					FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
					fmatfTBitComisionInteres.setComision(Parser.round6(pagoInteres));
					fmatfTBitComisionInteres.setDetCobros(detCobro);
					fmatfTBitComisionInteres.setFechaAuditoria(new Date());
					//fmatfTBitComisionInteres.setFechaEntrada(fechaEntrada);
					//fmatfTBitComisionInteres.setFmatfTBitAmortizaModifica(fmatfTBitAmortizaModifica);
					//fmatfTBitComisionInteres.setIdComisionInteres(idComisionInteres),
					fmatfTBitComisionInteres.setIva_comision(Parser.round6(pagoIva));
					fmatfTBitComisionInteres.setOperaciones(new Operaciones(idOper));
					//fmatfTBitComisionInteres.setPagoCapitalActivo(pagoCapitalActivo);
					//fmatfTBitComisionInteres.setProspectoOperaciones(prospectoOperaciones);
					if(SiafaConstantes.CERO_LONG.equals(reciboPagoComision)){
						fmatfTBitComisionInteres.setRecibo(reciboLiquidado);
					}else{
						fmatfTBitComisionInteres.setRecibo(reciboPagoComision);
					}
					
					
					
					Transaccion transaccion = Transaccion.COBRO_LIQUIDACION_ANTICIPADA;
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, fmatfTBitComisionInteres, DireccionContable.ORDINARIO,transaccion.getId());
	
				}
				if(pagoCompletoComision.equals("INCOMPLETO")){
					cobroRemanente = new BigDecimal(-1000.0);
				}else{
					cobroRemanente = cobroRemanente.subtract(new BigDecimal(pagoIva+pagoInteres));
				}
			}
			
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(fmatFtRelReestructurados!=null){
				Double totalComisionCotizaciones = cotizaciones.getComisionInteresTotal();
				Double totalComisionIvaCotizaciones = cotizaciones.getComisionIvaTotal();
	
				Double totalComisionCobrada = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", idProsOper);
				Double totalComisionCobradaIva = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", idProsOper);
				
				Double diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
				Double diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
				
				Double remanenteDouble = cobroRemanente.doubleValue();
				Double pagoIva = 0.0;
				Double pagoInteres = 0.0;
				
				String pagoCompletoComision = "";
				Long reciboLiquidado = 0L; 
				
				if(remanenteDouble > 1.0){
					//remannate es mas chico que iva
					if(remanenteDouble <= diferenciaComisionIva){
						pagoIva = remanenteDouble;
						remanenteDouble = 0.0;
					}else{//remanante es igual o mas grande que iva
						pagoIva = diferenciaComisionIva;
						remanenteDouble = remanenteDouble - diferenciaComisionIva;
						if(pagoIva < 0.0){
							pagoIva = 0.0;
						}
						//remanenteDouble = remanenteDouble - pagoIva;
					}
					//remannate es mas chico que interes
					if(remanenteDouble <= diferenciaComisionInteres){
						pagoInteres = remanenteDouble;
						remanenteDouble = 0.0;
						pagoCompletoComision = "INCOMPLETO";
						System.out.println("No alcanza a pagar la comision"+diferenciaComisionInteres+" Pago: "+pagoInteres);
					}else{//remanante es igual o mas grande que interes
						pagoInteres = diferenciaComisionInteres;
						remanenteDouble = remanenteDouble - diferenciaComisionInteres;
						if(pagoInteres < 0.0){
							pagoInteres = 0.0;
						}
					}
					
				}else{
					
					if(diferenciaComisionInteres > 0.0){
						pagoCompletoComision = "INCOMPLETO";	
					}
				}
				
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) 
				findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? and pagoCapitalActivo = ? order by recibo asc  ",
						operaciones.getProspectoOperaciones().getIdProsOper(),"LIQUIDACION");
				
				if(!fmatfTBitComisionInteresLista.isEmpty()){
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresLista) {
						reciboLiquidado = element.getRecibo();
					}
				}
				
				if((pagoIva+pagoInteres)> 0.0){
					FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
					comi.setComision(Parser.round6(pagoInteres));
					comi.setIva_comision(Parser.round6(pagoIva));
					comi.setDetCobros(detCobro);
					//comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
					comi.setFechaAuditoria(new Date());
					comi.setOperaciones(new Operaciones(idOper));
					Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
					comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
					if(SiafaConstantes.CERO_LONG.equals(reciboPagoComision)){
						comi.setRecibo(reciboLiquidado);
					}else{
						comi.setRecibo(reciboPagoComision);
					}
					
					insertar(comi);
					
					FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
					fmatfTBitComisionInteres.setComision(Parser.round6(pagoInteres));
					fmatfTBitComisionInteres.setDetCobros(detCobro);
					fmatfTBitComisionInteres.setFechaAuditoria(new Date());
					//fmatfTBitComisionInteres.setFechaEntrada(fechaEntrada);
					//fmatfTBitComisionInteres.setFmatfTBitAmortizaModifica(fmatfTBitAmortizaModifica);
					//fmatfTBitComisionInteres.setIdComisionInteres(idComisionInteres),
					fmatfTBitComisionInteres.setIva_comision(Parser.round6(pagoIva));
					fmatfTBitComisionInteres.setOperaciones(new Operaciones(idOper));
					//fmatfTBitComisionInteres.setPagoCapitalActivo(pagoCapitalActivo);
					//fmatfTBitComisionInteres.setProspectoOperaciones(prospectoOperaciones);
					if(SiafaConstantes.CERO_LONG.equals(reciboPagoComision)){
						fmatfTBitComisionInteres.setRecibo(reciboLiquidado);
					}else{
						fmatfTBitComisionInteres.setRecibo(reciboPagoComision);
					}
					
					
					
					Transaccion transaccion = Transaccion.COBRO_LIQUIDACION_ANTICIPADA;
					contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, fmatfTBitComisionInteres, DireccionContable.ORDINARIO,transaccion.getId());
	
				}
				if(pagoCompletoComision.equals("INCOMPLETO")){
					cobroRemanente = new BigDecimal(-1000.0);
				}else{
					cobroRemanente = cobroRemanente.subtract(new BigDecimal(pagoIva+pagoInteres));
				}
			}
			
			Double capital = (Double) findUniqueByProperties(Amortizaciones.class, UniqueOperation.sum("amortizacion + extra"), "id.operaciones.idOper = ? ", idOper);
			Double cobrosCapital = (Double) findUniqueByProperties(CobrosAmortizacion.class, UniqueOperation.sum("amortizacion"), "id.amortizaciones.id.operaciones.idOper = ? ", idOper);
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.SWITCH_LIQUIDACION_MONTO);
			if("ACTIVO".equals(catParametros.getValor())) {
				
					Double diferenciaCobroMenosDeberSer = Parser.redondear((capital==null?0.0:capital)) - Parser.redondear((cobrosCapital==null?0.0:cobrosCapital)+(cobroRemanente == null?0.0:cobroRemanente.doubleValue()));
						
					CatParametros catParametrosDato = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesContable.MONTO_LIQUIDACION);
					
					if(diferenciaCobroMenosDeberSer < Parser.mkDouble(catParametrosDato.getValor())) {
							if (cobroRemanente.setScale(PRESICION_MONEDA,RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) > 0)  {

								   BigDecimal constante = new BigDecimal(SiafaConstantes.CIEN_LONG);
								   if (constante.compareTo(cobroRemanente) <= 0 ){
									    FmatfTSaldosAfavor fmatfTSaldosAfavor = saldosAfavorManejador.guardarBitacoraSaldos(idOper, cobroRemanente.doubleValue(), detCobro.getCatTipoPago().getIdTipoPago(),detCobro.getIdDetCobro(),detCobro.getCobros().getCatBancos().getIdBanco(),detCobro.getCatTipoPago().getIdTipoPago(),detCobro.getCobros().getFechaCobro());
										contabilidadManejador.ejecutarGeneradorContabilidad(fmatfTSaldosAfavor, DireccionContable.ORDINARIO, Transaccion.COBRO_SALDOS_A_FAVOR.getId());
													   
									    System.out.println("Yep, " + constante+ " is smaller than " +cobroRemanente+ "!");
								   }else{
										Long ultimoRecibo = (Long) findUniqueByProperties(Amortizaciones.class, UniqueOperation.max("id.numeroRecibo"), "id.operaciones.idOper = ? ", idOper);
										CobrosPenalizacion cobroPenalizacion = penalizacionesManejador.guardarCobroPenalizacionLiq(detCobro, cobroRemanente.doubleValue(), idOper, ultimoRecibo, idUsuario);
										contabilidadManejador.ejecutarGeneradorContabilidad(cobroPenalizacion, DireccionContable.ORDINARIO, Transaccion.COBRO_MORATORIOS_X_LIQUIDACION.getId());
								   }
						
							}

							EstatusOperacion cveEstatusLiquidacion = null;
							switch (tipoAplicacion) {
							case LIQ_REFINAN:
								cveEstatusLiquidacion = EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO;
								break;
							case LIQ_SINIESTRO:
								cveEstatusLiquidacion = EstatusOperacion.LIQUIDADO_POR_SINIESTRO;
								break;
							default:
								cveEstatusLiquidacion = EstatusOperacion.LIQUIDADO;
							}

							ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
							prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(cveEstatusLiquidacion.getClave()));
							guardar(prospectoOperaciones);
						}
				
			
			
			
			
			}else {
				
				
				if (Parser.redondear(capital) <= Parser.redondear(cobrosCapital+cobroRemanente.doubleValue())) {

					if (cobroRemanente.setScale(PRESICION_MONEDA,RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) > 0)  {

						   BigDecimal constante = new BigDecimal(SiafaConstantes.CIEN_LONG);
						   if (constante.compareTo(cobroRemanente) <= 0 ){
							    FmatfTSaldosAfavor fmatfTSaldosAfavor = saldosAfavorManejador.guardarBitacoraSaldos(idOper, cobroRemanente.doubleValue(), detCobro.getCatTipoPago().getIdTipoPago(),detCobro.getIdDetCobro(),detCobro.getCobros().getCatBancos().getIdBanco(),detCobro.getCatTipoPago().getIdTipoPago(),detCobro.getCobros().getFechaCobro());
								contabilidadManejador.ejecutarGeneradorContabilidad(fmatfTSaldosAfavor, DireccionContable.ORDINARIO, Transaccion.COBRO_SALDOS_A_FAVOR.getId());
											   
							    System.out.println("Yep, " + constante+ " is smaller than " +cobroRemanente+ "!");
						   }else{
								Long ultimoRecibo = (Long) findUniqueByProperties(Amortizaciones.class, UniqueOperation.max("id.numeroRecibo"), "id.operaciones.idOper = ? ", idOper);
								CobrosPenalizacion cobroPenalizacion = penalizacionesManejador.guardarCobroPenalizacionLiq(detCobro, cobroRemanente.doubleValue(), idOper, ultimoRecibo, idUsuario);
								contabilidadManejador.ejecutarGeneradorContabilidad(cobroPenalizacion, DireccionContable.ORDINARIO, Transaccion.COBRO_MORATORIOS_X_LIQUIDACION.getId());
						   }
				
					}

					EstatusOperacion cveEstatusLiquidacion = null;
					switch (tipoAplicacion) {
					case LIQ_REFINAN:
						cveEstatusLiquidacion = EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO;
						break;
					case LIQ_SINIESTRO:
						cveEstatusLiquidacion = EstatusOperacion.LIQUIDADO_POR_SINIESTRO;
						break;
					default:
						cveEstatusLiquidacion = EstatusOperacion.LIQUIDADO;
					}

					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
					prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(cveEstatusLiquidacion.getClave()));
					guardar(prospectoOperaciones);
				}
				
				
			}
			
			

			

			


		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al liquidar la operacion");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.Liquidacion2Service#validarLiquidacionAnticipada(java.lang.Long, finanmadrid.constantes.CobrosConstantes.TiposAplicacion, java.util.Date, java.lang.Double)
	 */
	@Override
	public void validarLiquidacionAnticipada(Long idOper, TiposAplicacion tipoAplicacion, Date fechaCobro, Double importePago) throws FinanMadridException, ValidationException {
		log.debug("Validando liquidacion anticipada...");
		try {

			if (tipoAplicacion.isLiquidacionAnticipada()) {
				double montoPendiente = calculaLiquidacion(idOper, fechaCobro);

				if (Parser.redondear(montoPendiente - importePago, PRESICION_MONEDA) > 0.00) {
					throw new ValidationException("error.validacion", "El importe de cobro " + importePago + " es menor al monto necesario para liquidar la operación " + montoPendiente);
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al validar liquidacion anticipada");
		}

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.Liquidacion2Service#guardarCobroLiquidacionAnticipada(finanmadrid.persistencia.pojo.Operaciones, finanmadrid.persistencia.pojo.DetCobros, finanmadrid.constantes.CobrosConstantes.TiposAplicacion, java.math.BigDecimal, java.lang.Integer, finanmadrid.persistencia.pojo.Contabilidad)
	 */
	//@SuppressWarnings("unchecked")
	@Override
	public BigDecimal guardarCobroLiquidacionAnticipada(Long idOper,Long idTipoSeguro,Long primerReciboApagar, Long cveStatusOperativo, DetCobros detCobro, 
			TiposAplicacion tiposAplicacion, BigDecimal importeCobro, Integer numAdelantos
			, Contabilidad contabilidad, CatUsuarios usuario ) throws FinanMadridException, ValidationException {
		log.debug("Generando cobro para liquidación anticipada...");
		try {

			if(!tiposAplicacion.isAdelantados()){
				numAdelantos--;
			}
			
			List<SqlRecibo> reciosNoExigibleList = consultasAmortizacionesManejador.consultarNoExigibles(idOper, detCobro.getCobros().getFechaCobro(), numAdelantos + 1);

			if (reciosNoExigibleList != null && !reciosNoExigibleList.isEmpty()) {
				
				SqlRecibo reciboPivote = reciosNoExigibleList.get(0);
				Long numReciboPivote = reciboPivote.getNumeroRecibo();
				
				validarDevengados(reciboPivote.getFechaFin());
				validarIncrementosPosteriores(idOper, numReciboPivote);
				
				Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, detCobro.getCobros().getFechaCobro());
				Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;					
				
				SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, numReciboPivote);
				datosOperacion.setTasaIva(tasaIva);
				datosOperacion.setTasaInteres(tasaInteres);

				amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
				
				Amortizaciones recibo = amortizacionDetalleManejador.guardarReciboLiquidacion(datosOperacion, numReciboPivote, detCobro.getCobros().getFechaCobro(), tasaInteres, tasaIva);
				
				CobrosAmortizacion cobrosAmortizacion = new CobrosAmortizacion(new CobrosAmortizacionId(detCobro, recibo));
				SqlCobros cobro = new SqlCobros(cobrosAmortizacion.getIdOper(), cobrosAmortizacion.getNumeroRecibo(), cobrosAmortizacion.getId().getDetCobros().getIdDetCobro(), cobrosAmortizacion.getId().getDetCobros().getCobros().getCatBancos().getIdBanco()); 
				importeCobro = guardarCobro(importeCobro, cobrosAmortizacion, recibo, cobro);

				Transaccion transaccion = Transaccion.COBRO_LIQUIDACION_ANTICIPADA;
				if (OperaStsParams.FALLIDO.equals(cveStatusOperativo)) {
					transaccion = Transaccion.COBRO_FALLIDO;
				}
				
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, cobro, DireccionContable.ORDINARIO,transaccion.getId());
				
				Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", datosOperacion.getIdOper());
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
					
					List<FmatFtBitMensualidadNivelada> FmatFtBitMensualidadNiveladaList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
					if(!FmatFtBitMensualidadNiveladaList.isEmpty()) {
						
						FmatFtBitMensualidadNivelada ultimoRegistroBitacora = FmatFtBitMensualidadNiveladaList.get(0);
						
						if(!ProcesosMensualidadNivelada.LIQUIDACION.getId().equals(ultimoRegistroBitacora.getFmatFtCatProcesoMensNivelada().getIdProcesoMensNivelada())) {
							FmatFtBitMensualidadNivelada fmatFtBitMensualidadNivelada = new FmatFtBitMensualidadNivelada();
							
							fmatFtBitMensualidadNivelada.setFecha(new Date());
							fmatFtBitMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
							fmatFtBitMensualidadNivelada.setNumeroRecibo(SiafaConstantes.CERO_LONG);
							fmatFtBitMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtBitMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperaciones.getIdProsOper()));
		
							fmatFtBitMensualidadNivelada.setPlazoActual((ultimoRegistroBitacora.getPlazoActual()==null?SiafaConstantes.CERO_LONG:ultimoRegistroBitacora.getPlazoActual()+SiafaConstantes.UNO_LONG));
							fmatFtBitMensualidadNivelada.setPlazoAnterior(ultimoRegistroBitacora.getPlazoActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadAutoActual(0.0);
							//fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses));
							fmatFtBitMensualidadNivelada.setMensualidadAutoAnterior(ultimoRegistroBitacora.getMensualidadAutoActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadNormalActual(0.0);
							fmatFtBitMensualidadNivelada.setMensualidadNormalAnterior(ultimoRegistroBitacora.getMensualidadNormalActual());
							
							Double mensualidadTotalSumada = (0.0);
							//Double mensualidadTotalSumada = (mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses) + (mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses)+(mensualidadNormal==null?0.0:mensualidadNormal);
							
							fmatFtBitMensualidadNivelada.setMensualidadTotalActual(mensualidadTotalSumada);
							fmatFtBitMensualidadNivelada.setMensualidadTotalAnterior(ultimoRegistroBitacora.getMensualidadTotalActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadVidaActual(0.0);
							//fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses));
							fmatFtBitMensualidadNivelada.setMensualidadVidaAnterior(ultimoRegistroBitacora.getMensualidadVidaActual());
							
							fmatFtBitMensualidadNivelada.setInsolutoPrincipal(datosOperacion.getPrincipal());
							fmatFtBitMensualidadNivelada.setInsolutoComisionApertura(datosOperacion.getComisionApertura());
							fmatFtBitMensualidadNivelada.setInsolutoComisionAperturaIva(datosOperacion.getIvaComisionApertura());
							
							fmatFtBitMensualidadNivelada.setFechaInicioPrimerAnio(ultimoRegistroBitacora.getFechaInicioPrimerAnio());
							fmatFtBitMensualidadNivelada.setFechaFinPrimerAnio(ultimoRegistroBitacora.getFechaFinPrimerAnio());
							
							insertar(fmatFtBitMensualidadNivelada);
						} 
						
						
						
					}
					
					Long tipoProcesoNivelada = null;
					Long conteoEjecucion = SiafaConstantes.CERO_LONG;
					List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",datosOperacion.getIdOper());
					if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
						for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
								if(element.getConteoEjecucion() != null){
									tipoProcesoNivelada = element.getFmatFtCatProcesoMensNivelada().getIdProcesoMensNivelada();
									conteoEjecucion = element.getConteoEjecucion();
									break;
							}
						}
					}
					
					conteoEjecucion++;
					
					
					if(!ProcesosMensualidadNivelada.LIQUIDACION.getId().equals(tipoProcesoNivelada)) {

						FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaPrincipal = new FmatFtAmortizaMensualidadNivelada();
						fmatFtAmortizaMensualidadNiveladaPrincipal.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtAmortizaMensualidadNiveladaPrincipal.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
						fmatFtAmortizaMensualidadNiveladaPrincipal.setNumeroRecibo(SiafaConstantes.CERO_LONG);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setInsoluto(0.0);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setAmortizacion(0.0);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setInteres(0.0);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setIva(0.0);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setExtra(0.0);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setCatStatusRecibo(null);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setCatTiposAmortizacion(null);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setProvision(null);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setComisionApertura(null);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setComisionCedida(null);
						fmatFtAmortizaMensualidadNiveladaPrincipal.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.PRINCIPAL.getId()));
						fmatFtAmortizaMensualidadNiveladaPrincipal.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
						fmatFtAmortizaMensualidadNiveladaPrincipal.setConteoEjecucion(conteoEjecucion);
						guardar(fmatFtAmortizaMensualidadNiveladaPrincipal);
						
						FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaVida = new FmatFtAmortizaMensualidadNivelada();
						fmatFtAmortizaMensualidadNiveladaVida.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtAmortizaMensualidadNiveladaVida.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
						fmatFtAmortizaMensualidadNiveladaVida.setNumeroRecibo(SiafaConstantes.CERO_LONG);
						fmatFtAmortizaMensualidadNiveladaVida.setInsoluto(0.0);
						fmatFtAmortizaMensualidadNiveladaVida.setAmortizacion(0.0);
						fmatFtAmortizaMensualidadNiveladaVida.setInteres(0.0);
						fmatFtAmortizaMensualidadNiveladaVida.setIva(0.0);
						fmatFtAmortizaMensualidadNiveladaVida.setExtra(0.0);
						fmatFtAmortizaMensualidadNiveladaVida.setCatStatusRecibo(null);
						fmatFtAmortizaMensualidadNiveladaVida.setCatTiposAmortizacion(null);
						fmatFtAmortizaMensualidadNiveladaVida.setProvision(null);
						fmatFtAmortizaMensualidadNiveladaVida.setComisionApertura(null);
						fmatFtAmortizaMensualidadNiveladaVida.setComisionCedida(null);
						fmatFtAmortizaMensualidadNiveladaVida.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
						fmatFtAmortizaMensualidadNiveladaVida.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
						fmatFtAmortizaMensualidadNiveladaVida.setConteoEjecucion(conteoEjecucion);
						guardar(fmatFtAmortizaMensualidadNiveladaVida);
						
						FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaAuto = new FmatFtAmortizaMensualidadNivelada();
						fmatFtAmortizaMensualidadNiveladaAuto.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtAmortizaMensualidadNiveladaAuto.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
						fmatFtAmortizaMensualidadNiveladaAuto.setNumeroRecibo(SiafaConstantes.CERO_LONG);
						fmatFtAmortizaMensualidadNiveladaAuto.setInsoluto(0.0);
						fmatFtAmortizaMensualidadNiveladaAuto.setAmortizacion(0.0);
						fmatFtAmortizaMensualidadNiveladaAuto.setInteres(0.0);
						fmatFtAmortizaMensualidadNiveladaAuto.setIva(0.0);
						fmatFtAmortizaMensualidadNiveladaAuto.setExtra(0.0);
						fmatFtAmortizaMensualidadNiveladaAuto.setCatStatusRecibo(null);
						fmatFtAmortizaMensualidadNiveladaAuto.setCatTiposAmortizacion(null);
						fmatFtAmortizaMensualidadNiveladaAuto.setProvision(null);
						fmatFtAmortizaMensualidadNiveladaAuto.setComisionApertura(null);
						fmatFtAmortizaMensualidadNiveladaAuto.setComisionCedida(null);
						fmatFtAmortizaMensualidadNiveladaAuto.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_AUTO.getId()));
						fmatFtAmortizaMensualidadNiveladaAuto.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
						fmatFtAmortizaMensualidadNiveladaAuto.setConteoEjecucion(conteoEjecucion);
						guardar(fmatFtAmortizaMensualidadNiveladaAuto);
					}
					
					
					System.out.println("termino proceso de aplicacion de cobros reduccion de plazo en modo liquidacion");
					
					
				}

				
				
//				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
//					(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? ", idOper);
//				Operaciones operaciones = 
//					(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
//				System.out.print("ortega");
//						if(fmatfTContingenciaDetalle!=null){
//							List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) 
//							findByProperties(FmatfTBitComisionInteres.class, 
//									"prospectoOperaciones.idProsOper = ? and recibo = ? order by recibo asc  ",
//									operaciones.getProspectoOperaciones().getIdProsOper(),recibo.getId().getNumeroRecibo());
//							if(!fmatfTBitComisionInteresLista.isEmpty()){
//								for (FmatfTBitComisionInteres comision  : fmatfTBitComisionInteresLista) {
//									contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, comision, 
//											DireccionContable.ORDINARIO, transaccion.getId());	
//								}
//							}
//						}
				
				
				
			}
			
			return importeCobro;
			
		} catch (ValidationException e) {
			throw e;	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar cobro para liquidación anticipada.");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private BigDecimal guardarCobro(BigDecimal importePago, CobrosAmortizacion cobrosAmortizacion, Amortizaciones recibo, SqlCobros cobroSeparado) throws FinanMadridException {
		log.debug("Generando detalle de cobro reducción...");
		try {						
			
			Long idOper = cobrosAmortizacion.getIdOper();
			Long numeroRecibo = cobrosAmortizacion.getNumeroRecibo();
			Long idDetCobro = cobrosAmortizacion.getId().getDetCobros().getIdDetCobro();
			
			guardar(cobrosAmortizacion);
			Double pagoCapitalTotal = 0.0;
			Double pagoComisionAperturaTotal = 0.0;
			Double pagoIvaComisionAperturaTotal = 0.0;
			Double pagoInteresTotal = 0.0;
			Double pagoIvaTotal = 0.0;
			
			List<FmatfTAmortizacionesDetalle> amortizacionDetalleList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and id.numeroRecibo = ? ", idOper, numeroRecibo);
			
			for (FmatfTAmortizacionesDetalle amortizacionDetalle : amortizacionDetalleList) {
				
				FmatfTCobroAmortizaDetalle cobroDetalle = new FmatfTCobroAmortizaDetalle(idOper, numeroRecibo, amortizacionDetalle.getId().getIdAccesorio(), idDetCobro);
				
				Double pagoCapital = CobrosUtil.calcularImporteAPagar(amortizacionDetalle.getCapital(), importePago.doubleValue());
				cobroDetalle.setCapital(Parser.redondear(pagoCapital,PRESICION_DETALLE));				
				importePago = importePago.subtract(new BigDecimal(pagoCapital));					
				
				if (AccesoriosAmortizacion.COMISION_APERTURA.getId().equals(amortizacionDetalle.getId().getIdAccesorio())) {
					pagoComisionAperturaTotal += pagoCapital;
				} else if (AccesoriosAmortizacion.IVA_COMISION_APERTURA.getId().equals(amortizacionDetalle.getId().getIdAccesorio())) {
					pagoIvaComisionAperturaTotal += pagoCapital;
				} else {
					pagoCapitalTotal += pagoCapital;
				}
					
				
				Double pagoInteres = CobrosUtil.calcularImporteAPagar(amortizacionDetalle.getInteres(), importePago.doubleValue());
				cobroDetalle.setInteres(Parser.redondear(pagoInteres,PRESICION_DETALLE));
				pagoInteresTotal += pagoInteres;
				importePago = importePago.subtract(new BigDecimal(pagoInteres));
				
				Double pagoIva = CobrosUtil.calcularImporteAPagar(amortizacionDetalle.getIva(), importePago.doubleValue());
				cobroDetalle.setIva(Parser.redondear(pagoIva,PRESICION_DETALLE));
				pagoIvaTotal += pagoIva;
				importePago = importePago.subtract(new BigDecimal(pagoIva));
				
				
				guardar(cobroDetalle);
				
			}
			
			cobrosAmortizacion.setAmortizacion(Parser.redondear(pagoCapitalTotal + pagoComisionAperturaTotal + pagoIvaComisionAperturaTotal,PRESICION_DETALLE));
			cobrosAmortizacion.setInteres(Parser.redondear(pagoInteresTotal,PRESICION_DETALLE));
			cobrosAmortizacion.setIva(Parser.redondear(pagoIvaTotal,PRESICION_DETALLE));
			
			guardar(cobrosAmortizacion);
			
			cobroSeparado.setAmortizacion(pagoCapitalTotal);
			cobroSeparado.setComisionApertura(pagoComisionAperturaTotal);
			cobroSeparado.setIvaComisionApertura(pagoIvaComisionAperturaTotal);
			cobroSeparado.setInteres(pagoInteresTotal);
			cobroSeparado.setIva(pagoIvaTotal);
			
			return importePago;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar detalle de cobro reducción");
		}
	}
	

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setPenalizacionesManejador(Penalizaciones2Service penalizacionesManejador) {
		this.penalizacionesManejador = penalizacionesManejador;
	}

	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setInteresesManejador(InteresesService interesesManejador) {
		this.interesesManejador = interesesManejador;
	}

	public void setAmortizacionDetalleManejador(AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setSaldosAfavorManejador(SaldosAfavorService saldosAfavorManejador) {
		this.saldosAfavorManejador = saldosAfavorManejador;
	}
	
	
	
}
