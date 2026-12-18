package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.amortizador.DiferimientoBean;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes.ConceptoCobro;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobros.ConsultaDeudaComisionInteresSqlFilter;
import finanmadrid.persistencia.filters.cobros.PenalizacionesSaldosHqlFilter;
import finanmadrid.persistencia.pojo.CatTiposPenalizacion;
import finanmadrid.persistencia.pojo.CobrosPenalizacion;
import finanmadrid.persistencia.pojo.CobrosPenalizacionId;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaDeudaComisionInteres;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.servicios.FilterService;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class Penalizaciones2Manejador extends SiafaManejador implements Penalizaciones2Service {
	private static Log log = LogFactory.getLog(Penalizaciones2Manejador.class);
	
	
	private FilterService filterService;
	private ImpuestosService impuestosManejador;
	private ContabilidadService contabilidadManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.Penalizaciones2Service#guardarCobroPenalizacion(java.lang.Long, java.lang.Double, java.lang.Long, java.lang.Long, finanmadrid.constantes.CobrosConstantes.ConceptoCobro)
	 */
	@Override
	public BigDecimal guardarCobroPenalizacion(Contabilidad contabilidad, Long idDetCobro, BigDecimal importePago,Long idOper, Long numeroRecibo, ConceptoCobro conceptoCobro) throws FinanMadridException {
		log.debug("Construyendo cobro penalizacion...");
		try {
			Penalizaciones penalizacion = consultarSaldoPenalizacion(idOper, numeroRecibo);
			if (penalizacion != null && (penalizacion.getIva() + penalizacion.getImporte()) > 0) {
				
				DetCobros detCobros = (DetCobros) findById(idDetCobro, DetCobros.class);
//				DetCobros detCobros = new DetCobros(idDetCobro); 
				CobrosPenalizacion cobroPenalizacion = (CobrosPenalizacion)findById(new CobrosPenalizacionId(detCobros, penalizacion), CobrosPenalizacion.class);
				if (cobroPenalizacion == null) {
					cobroPenalizacion = new CobrosPenalizacion((new CobrosPenalizacionId(detCobros, penalizacion)));
				}
				
				Double pago = 0.0;
				CobrosPenalizacion cobrosPenalizacionConta = new CobrosPenalizacion(cobroPenalizacion.getId());
				if (ConceptoCobro.IVA_INTERES_MORATORIO.equals(conceptoCobro)) {
					pago = CobrosUtil.calcularImporteAPagar(penalizacion.getIva(), importePago.doubleValue());
					cobroPenalizacion.setIva(Parser.redondear(pago));
					cobrosPenalizacionConta.setIva(Parser.redondear(pago));					
				} else if (ConceptoCobro.INTERES_MORATORIO.equals(conceptoCobro)) {					
					pago = CobrosUtil.calcularImporteAPagar(penalizacion.getImporte(), importePago.doubleValue());
					cobroPenalizacion.setImporte(Parser.redondear(pago));
					cobrosPenalizacionConta.setImporte(Parser.redondear(pago));
				}
				guardar(cobroPenalizacion);
				contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, cobrosPenalizacionConta, DireccionContable.ORDINARIO, Transaccion.COBRO_MORATORIOS.getId());
				importePago = importePago.subtract(new BigDecimal(pago));
				
			}
			
			return importePago;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al contruir cobro de penalizacion");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.Penalizaciones2Service#guardarCobroComisionInteres(finanmadrid.persistencia.pojo.Contabilidad, java.lang.Long, java.math.BigDecimal, java.lang.Long, java.lang.Long, finanmadrid.constantes.CobrosConstantes.ConceptoCobro)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public DiferimientoBean guardarCobroComisionInteres(DiferimientoBean diferimientoBean, Contabilidad contabilidad, DetCobros detCobro, BigDecimal importePago,Long idOper, SqlRecibo sqlRecibo, ConceptoCobro conceptoCobro) throws FinanMadridException {
		log.debug("Construyendo cobro comision interes...");
		try {

			diferimientoBean.setImporte(importePago);
		
			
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
			
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);

			List<FmatfTContingenciaDetalle> contingencialist = (List<FmatfTContingenciaDetalle>)  findByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ",+idOper, idContingencia.shortValue());
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

			
			if(!contingencialist.isEmpty()){
				
				Double remanenteDoubleInteres = 0.0;
				Double remanenteDoubleIva= 0.0;

				Double comisionDeuda = 0.0;
				Double ivaComisionDeuda= 0.0;
				Double pagoInteres = 0.0;
				Double pagoIva = 0.0;
				
				ConsultaDeudaComisionInteresSqlFilter sqlFilter = new ConsultaDeudaComisionInteresSqlFilter(idOper,sqlRecibo.getNumeroRecibo());
				List <SqlConsultaDeudaComisionInteres> listaDeuda = (List <SqlConsultaDeudaComisionInteres>) filterService.findBySqlFilter(sqlFilter);
				for (SqlConsultaDeudaComisionInteres element : listaDeuda) {
					comisionDeuda = Parser.round6((element.getComisionDeuda()==null?0.0:element.getComisionDeuda()));
					ivaComisionDeuda = Parser.round6((element.getComisionIvaDeuda()==null?0.0:element.getComisionIvaDeuda()));
				}
				
				if (ConceptoCobro.COMISION_INTERES.equals(conceptoCobro)) {
					if(comisionDeuda > 0.0){
						remanenteDoubleInteres = importePago.doubleValue();
						
						if(importePago.doubleValue() >= 1.0){
							//remannate es mas chico que interes
							if(remanenteDoubleInteres <= comisionDeuda){
								pagoInteres = remanenteDoubleInteres;
							}else{//remanante es igual o mas grande que interes
								pagoInteres = comisionDeuda;
								//remanenteDoubleInteres = remanenteDoubleInteres - comisionDeuda;
							}
						}
						FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
						comi.setComision(pagoInteres);
						comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
						comi.setFechaAuditoria(new Date());
						comi.setOperaciones(new Operaciones(idOper));
						Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
						comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
						comi.setRecibo(sqlRecibo.getNumeroRecibo());
						insertar(comi);
						importePago = importePago.subtract(new BigDecimal(pagoInteres));
						diferimientoBean.setComisionInteres(pagoInteres);
						diferimientoBean.setImporte(importePago);
						System.out.print("guardar el monto de comision en la tabla nueva");	
						
					}					
				}

				if (ConceptoCobro.COMISION_IVA.equals(conceptoCobro)) {
					if(ivaComisionDeuda > 0.0){
						remanenteDoubleIva = importePago.doubleValue();
						
						if(importePago.doubleValue() >= 1.0){
							//remannate es mas chico que iva
							if(remanenteDoubleIva <= ivaComisionDeuda){
								pagoIva = remanenteDoubleIva;
							}else{//remanante es igual o mas grande que iva
								pagoIva = ivaComisionDeuda;
								//remanenteDoubleIva = remanenteDoubleIva - ivaComisionDeuda;
							}
						}
						FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
						comi.setIva_comision(pagoIva);
						comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
						comi.setFechaAuditoria(new Date());
						comi.setOperaciones(new Operaciones(idOper));
						Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
						comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
						comi.setRecibo(sqlRecibo.getNumeroRecibo());
						importePago = importePago.subtract(new BigDecimal(pagoIva));
						insertar(comi);
						diferimientoBean.setImporte(importePago);
						diferimientoBean.setComisionIva(pagoIva);
						System.out.print("guardar el monto de iva_comision en la tabla nueva");	
					}
				}
				
				
				
				System.out.print("guardar el monto de comision en la tabla nueva");
			}else if(fmatfTRelCarenciaTarifa != null){
				
				Double remanenteDoubleInteres = 0.0;
				Double remanenteDoubleIva= 0.0;

				Double comisionDeuda = 0.0;
				Double ivaComisionDeuda= 0.0;
				Double pagoInteres = 0.0;
				Double pagoIva = 0.0;
				
				ConsultaDeudaComisionInteresSqlFilter sqlFilter = new ConsultaDeudaComisionInteresSqlFilter(idOper,sqlRecibo.getNumeroRecibo());
				List <SqlConsultaDeudaComisionInteres> listaDeuda = (List <SqlConsultaDeudaComisionInteres>) filterService.findBySqlFilter(sqlFilter);
				for (SqlConsultaDeudaComisionInteres element : listaDeuda) {
					comisionDeuda = Parser.round6((element.getComisionDeuda()==null?0.0:element.getComisionDeuda()));
					ivaComisionDeuda = Parser.round6((element.getComisionIvaDeuda()==null?0.0:element.getComisionIvaDeuda()));
				}
				
				if (ConceptoCobro.COMISION_INTERES.equals(conceptoCobro)) {
					if(comisionDeuda > 0.0){
						remanenteDoubleInteres = importePago.doubleValue();
						
						if(importePago.doubleValue() >= 1.0){
							//remannate es mas chico que interes
							if(remanenteDoubleInteres <= comisionDeuda){
								pagoInteres = remanenteDoubleInteres;
							}else{//remanante es igual o mas grande que interes
								pagoInteres = comisionDeuda;
								//remanenteDoubleInteres = remanenteDoubleInteres - comisionDeuda;
							}
						}
						FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
						comi.setComision(pagoInteres);
						comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
						comi.setFechaAuditoria(new Date());
						comi.setOperaciones(new Operaciones(idOper));
						Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
						comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
						comi.setRecibo(sqlRecibo.getNumeroRecibo());
						insertar(comi);
						importePago = importePago.subtract(new BigDecimal(pagoInteres));
						diferimientoBean.setComisionInteres(pagoInteres);
						diferimientoBean.setImporte(importePago);
						System.out.print("guardar el monto de comision en la tabla nueva");	
						
					}					
				}

				if (ConceptoCobro.COMISION_IVA.equals(conceptoCobro)) {
					if(ivaComisionDeuda > 0.0){
						remanenteDoubleIva = importePago.doubleValue();
						
						if(importePago.doubleValue() >= 1.0){
							//remannate es mas chico que iva
							if(remanenteDoubleIva <= ivaComisionDeuda){
								pagoIva = remanenteDoubleIva;
							}else{//remanante es igual o mas grande que iva
								pagoIva = ivaComisionDeuda;
								//remanenteDoubleIva = remanenteDoubleIva - ivaComisionDeuda;
							}
						}
						FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
						comi.setIva_comision(pagoIva);
						comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
						comi.setFechaAuditoria(new Date());
						comi.setOperaciones(new Operaciones(idOper));
						Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
						comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
						comi.setRecibo(sqlRecibo.getNumeroRecibo());
						importePago = importePago.subtract(new BigDecimal(pagoIva));
						insertar(comi);
						diferimientoBean.setImporte(importePago);
						diferimientoBean.setComisionIva(pagoIva);
						System.out.print("guardar el monto de iva_comision en la tabla nueva");	
					}
				}
				
				
			}else if(fmatFtRelReestructurados != null){
				Double remanenteDoubleInteres = 0.0;
				Double remanenteDoubleIva= 0.0;

				Double comisionDeuda = 0.0;
				Double ivaComisionDeuda= 0.0;
				Double pagoInteres = 0.0;
				Double pagoIva = 0.0;
				
				ConsultaDeudaComisionInteresSqlFilter sqlFilter = new ConsultaDeudaComisionInteresSqlFilter(idOper,sqlRecibo.getNumeroRecibo());
				List <SqlConsultaDeudaComisionInteres> listaDeuda = (List <SqlConsultaDeudaComisionInteres>) filterService.findBySqlFilter(sqlFilter);
				for (SqlConsultaDeudaComisionInteres element : listaDeuda) {
					comisionDeuda = Parser.round6((element.getComisionDeuda()==null?0.0:element.getComisionDeuda()));
					ivaComisionDeuda = Parser.round6((element.getComisionIvaDeuda()==null?0.0:element.getComisionIvaDeuda()));
				}
				
				if (ConceptoCobro.COMISION_INTERES.equals(conceptoCobro)) {
					if(comisionDeuda > 0.0){
						remanenteDoubleInteres = importePago.doubleValue();
						
						if(importePago.doubleValue() >= 1.0){
							//remannate es mas chico que interes
							if(remanenteDoubleInteres <= comisionDeuda){
								pagoInteres = remanenteDoubleInteres;
							}else{//remanante es igual o mas grande que interes
								pagoInteres = comisionDeuda;
								//remanenteDoubleInteres = remanenteDoubleInteres - comisionDeuda;
							}
						}
						FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
						comi.setComision(pagoInteres);
						comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
						comi.setFechaAuditoria(new Date());
						comi.setOperaciones(new Operaciones(idOper));
						Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
						comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
						comi.setRecibo(sqlRecibo.getNumeroRecibo());
						insertar(comi);
						importePago = importePago.subtract(new BigDecimal(pagoInteres));
						diferimientoBean.setComisionInteres(pagoInteres);
						diferimientoBean.setImporte(importePago);
						System.out.print("guardar el monto de comision en la tabla nueva");	
						
					}					
				}

				if (ConceptoCobro.COMISION_IVA.equals(conceptoCobro)) {
					if(ivaComisionDeuda > 0.0){
						remanenteDoubleIva = importePago.doubleValue();
						
						if(importePago.doubleValue() >= 1.0){
							//remannate es mas chico que iva
							if(remanenteDoubleIva <= ivaComisionDeuda){
								pagoIva = remanenteDoubleIva;
							}else{//remanante es igual o mas grande que iva
								pagoIva = ivaComisionDeuda;
								//remanenteDoubleIva = remanenteDoubleIva - ivaComisionDeuda;
							}
						}
						FmatfTSaldoComisionInteres comi = new FmatfTSaldoComisionInteres();
						comi.setIva_comision(pagoIva);
						comi.setDetCobros(new DetCobros(detCobro.getIdDetCobro()));
						comi.setFechaAuditoria(new Date());
						comi.setOperaciones(new Operaciones(idOper));
						Operaciones opera = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?  ", idOper);
						comi.setProspectoOperaciones(new ProspectoOperaciones(opera.getProspectoOperaciones().getIdProsOper()));
						comi.setRecibo(sqlRecibo.getNumeroRecibo());
						importePago = importePago.subtract(new BigDecimal(pagoIva));
						insertar(comi);
						diferimientoBean.setImporte(importePago);
						diferimientoBean.setComisionIva(pagoIva);
						System.out.print("guardar el monto de iva_comision en la tabla nueva");	
					}
				}
				
			}else{
				diferimientoBean.setComisionInteres(0.0);
				diferimientoBean.setComisionIva(0.0);
			}
			
			return diferimientoBean;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al contruir comision interes");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.Penalizaciones2Service#guardarCobroPenalizacionLiq(finanmadrid.persistencia.pojo.DetCobros, java.lang.Double, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public CobrosPenalizacion guardarCobroPenalizacionLiq(DetCobros detCobro, Double monto, Long idOper, Long numeroRecibo, Long idUsuario) throws FinanMadridException {
		log.debug("Construyendo cobro penalizacion por exceso de pago en liquidacion...");
		try {

			CobrosPenalizacion cobroPenalizacion = null;
			if (monto > 0) {
				Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, detCobro.getCobros().getFechaCobro());
				Double importe = monto / (1 + tasaIva);
				Double iva =  importe * tasaIva;
				
				Penalizaciones penalizaciones = new Penalizaciones(idUsuario, importe, iva, 0L);
				penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(3L));
				penalizaciones.setOperaciones(new Operaciones(idOper));
				penalizaciones.setAux1(numeroRecibo);
				guardar(penalizaciones);
				
				cobroPenalizacion = new CobrosPenalizacion(new CobrosPenalizacionId(detCobro, penalizaciones));
				cobroPenalizacion.setImporte(Parser.redondear(importe));
				cobroPenalizacion.setIva(Parser.redondear(iva));
				guardar(cobroPenalizacion);
				
			}

			return cobroPenalizacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al contruir cobro de penalizacion");
		}

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.Penalizaciones2Service#consultarSaldoPenalizacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public Penalizaciones consultarSaldoPenalizacion(final Long idOper, final Long numeroRecibo) throws FinanMadridException {
		log.debug("Consultando saldo penalizacion...");
		try {
			HqlFilter hqlfilter = new PenalizacionesSaldosHqlFilter(Parametros.MORATORIOS, idOper, numeroRecibo);
			hqlfilter.setUniqueOperation(UniqueOperation.single());			
			Penalizaciones penalizacion  = (Penalizaciones) filterService.getUniqueResultByHqlFilter(hqlfilter);
			return penalizacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultar saldo penalizacion");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}


	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

}
