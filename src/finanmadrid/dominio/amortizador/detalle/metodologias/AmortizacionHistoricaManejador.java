package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacionDetalle;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleManejador;
import finanmadrid.dominio.amortizador.detalle.ConsultasAmortizacionesDetalleService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.amortizaciones.RecibosAbonautoSqlFilter;
import finanmadrid.persistencia.filters.amortizaciones.RecibosDevengados2SqlFilter;
import finanmadrid.persistencia.filters.amortizaciones.RecibosNoExigibles2SqlFilter;
import finanmadrid.persistencia.filters.operaciones.OperacionDatosInicialesSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboIncremento;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboProvision;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class AmortizacionHistoricaManejador extends SiafaManejador implements AmortizacionHistoricaService {
	private static Log log = LogFactory.getLog(AmortizacionDetalleManejador.class);
	
	protected FilterService filterService;
	private AmortizacionProporcionesService amortizacionProporcionesManejador;
	private ConsultasAmortizacionesDetalleService consultasAmortizacionesDetalleManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.AmortizacionHistoricaService#guardarDetalleTablaAmortizacion(java.lang.Long, java.util.Date)
	 */
	@Override
	public void guardarDetalleTablaAmortizacion(Long idOper) throws FinanMadridException {
		log.debug("Generando tabla de amortización...");
		try {
			
			eliminar(FmatfTAmortizacionesDetalle.class, "id.idOper = ? ", idOper);
			
			SqlFilter filter = new OperacionDatosInicialesSqlFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlDatosOperacion datosOperacion = (SqlDatosOperacion) filterService.getUniqueResultBySqlFilter(filter);
			
			List<FmatfTAmortizacionesDetalle> detalleList = generarDetalleTablaAmorizacionAbonauto(datosOperacion);
			for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
				insertar(fmatfTAmortizacionesDetalle);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar detalle de tabla de amortización");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.AmortizacionHistoricaService#guardarDetalleTablaAmortizacion(finanmadrid.persistencia.pojo.SqlDatosOperacion, java.util.Date)
	 */
	@Override
	public void guardarDetalleTablaAmortizacion(SqlDatosOperacion datosOperacion) throws FinanMadridException {
		log.debug("Generando tabla de amortización...");
		try {
			
			eliminar(FmatfTAmortizacionesDetalle.class, "id.idOper = ? ", datosOperacion.getIdOper());
			List<FmatfTAmortizacionesDetalle> detalleList = generarDetalleTablaAmorizacionAbonauto(datosOperacion);
			for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
				insertar(fmatfTAmortizacionesDetalle);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar detalle de tabla de amortización");
		}
	}
	
//	private List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmorizacion(SqlDatosOperacion datosOperacion, Date fecha) throws FinanMadridException {
//		try {
//			Double pendiente = datosOperacion.getComisionApertura();
// 
//			List<FmatfTAmortizacionesDetalle> reciboDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
//			
//			
//			List<SqlReciboProvision> devengadosList = (List<SqlReciboProvision>) filterService.findBySqlFilter(new RecibosDevengadosSqlFilter(datosOperacion.getIdOper(), fecha));			
//			for (SqlReciboProvision recibo : devengadosList) {
//				SqlReciboIncremento reciboIncremento = consultasAmortizacionesDetalleManejador.consultarIncremento(recibo.getIdOper(), recibo.getNumeroRecibo());
//				reciboDetalleList.addAll(this.generarDetalleReciboDevengado(datosOperacion, RecibosUtil.convertir(recibo), pendiente, recibo.getProvision(),reciboIncremento));
//				pendiente = recibo.getPendiente() - recibo.getProvision();
//			}
//			
//			List<SqlRecibo> noExigiblesList = (List<SqlRecibo>) filterService.findBySqlFilter(new RecibosNoExigiblesSqlFilter(datosOperacion.getIdOper(), fecha));
//			reciboDetalleList.addAll(amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion.getIdOper(), RecibosUtil.convertir(noExigiblesList)));
//			
//			return reciboDetalleList;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "al generar tabla de amortización.");
//		}
//		
//	}
	
	
	private List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmorizacionAbonauto(SqlDatosOperacion datosOperacion) throws FinanMadridException {
		try {
			Double pendiente = datosOperacion.getComisionApertura();
			Long numeroRecibo = 1L;
			List<FmatfTAmortizacionesDetalle> reciboDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
			
			
			List<SqlReciboProvision> abonautoList = (List<SqlReciboProvision>) filterService.findBySqlFilter(new RecibosAbonautoSqlFilter(datosOperacion.getIdOper()));
			for (SqlReciboProvision recibo : abonautoList) {
				
				reciboDetalleList.addAll(this.generarDetalleReciboDevengado(datosOperacion, RecibosUtil.convertir(recibo), pendiente, recibo.getProvision(),null));
				pendiente = recibo.getPendiente() - recibo.getProvision();
				numeroRecibo = recibo.getNumeroRecibo() + 1;
				
			}
			
			List<SqlReciboProvision> devengadosList = (List<SqlReciboProvision>) filterService.findBySqlFilter(new RecibosDevengados2SqlFilter(datosOperacion.getIdOper(), numeroRecibo, pendiente));			
			for (SqlReciboProvision recibo : devengadosList) {
				
				SqlReciboIncremento reciboIncremento = consultasAmortizacionesDetalleManejador.consultarIncremento(datosOperacion.getIdOper(), numeroRecibo);
				
				reciboDetalleList.addAll(this.generarDetalleReciboDevengado(datosOperacion, RecibosUtil.convertir(recibo), pendiente, recibo.getProvision(),reciboIncremento));
				pendiente = recibo.getPendiente() - recibo.getProvision();
				numeroRecibo = recibo.getNumeroRecibo() + 1;
			}
			
			
			List<SqlRecibo> noExigiblesList = (List<SqlRecibo>) filterService.findBySqlFilter(new RecibosNoExigibles2SqlFilter(datosOperacion.getIdOper(), numeroRecibo));
			reciboDetalleList.addAll(amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, RecibosUtil.convertir(noExigiblesList),TipoAmortizacionDetalle.NORMAL_TABLA.getId()));
			
			return reciboDetalleList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar tabla de amortización.");
		}
	}
	
	/**
	 * 
	 * @param datosOperacion
	 * @param recibo
	 * @return
	 * @throws FinanMadridException
	 */
	private List<FmatfTAmortizacionesDetalle> generarDetalleReciboDevengado(SqlDatosOperacion datosOperacion, Amortizaciones recibo, Double pendiente, Double provision, SqlReciboIncremento reciboIncremento) throws FinanMadridException {
		log.debug("Generando detalle de recibo devengado...");
		try {
			
			List<FmatfTAmortizacionesDetalle> recibosDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();									
			
			
			if (reciboIncremento != null) {
				aplicarIncrementoSeguro(datosOperacion, reciboIncremento);
			}
			
			Double proporcion = AccesoriosUtil.obtenerProporcion(AccesoriosAmortizacion.SEGURO_AUTO, datosOperacion.getPrincipal(), datosOperacion.getSeguroAuto(), datosOperacion.getSeguroVida(), datosOperacion.getComisionApertura(), datosOperacion.getIvaComisionApertura());			
			FmatfTAmortizacionesDetalle rdSeguroAuto = AccesoriosUtil.construirAccesorioPorProporcion(AccesoriosAmortizacion.SEGURO_AUTO, recibo, proporcion);
			if(rdSeguroAuto != null) {
				recibosDetalleList.add(rdSeguroAuto);
			}
			
			proporcion = AccesoriosUtil.obtenerProporcion(AccesoriosAmortizacion.SEGURO_VIDA, datosOperacion.getPrincipal(), datosOperacion.getSeguroAuto(), datosOperacion.getSeguroVida(), datosOperacion.getComisionApertura(), datosOperacion.getIvaComisionApertura());
			FmatfTAmortizacionesDetalle rdSeguroVida = AccesoriosUtil.construirAccesorioPorProporcion(AccesoriosAmortizacion.SEGURO_VIDA, recibo, proporcion);
			if(rdSeguroVida != null) {
				recibosDetalleList.add(rdSeguroVida);
			}
													
			FmatfTAmortizacionesDetalle rdComApertura = this.construirAccesorioDevengado(AccesoriosAmortizacion.COMISION_APERTURA, recibo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), pendiente, provision);
			if(rdComApertura != null) {
				recibosDetalleList.add(rdComApertura);
			}
			
			FmatfTAmortizacionesDetalle rdIVAComApertura = this.construirAccesorioDevengado(AccesoriosAmortizacion.IVA_COMISION_APERTURA, recibo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), pendiente * datosOperacion.getTasaIva(), provision * datosOperacion.getTasaIva());
			if(rdIVAComApertura != null) {
				recibosDetalleList.add(rdIVAComApertura);
			}
			
			FmatfTAmortizacionesDetalle rdAuto = AccesoriosUtil.construirAccesorioPrincipal(recibo, rdSeguroAuto, rdSeguroVida, rdComApertura, rdIVAComApertura);
			if(rdAuto != null) {
				recibosDetalleList.add(rdAuto);
			}
			
			AccesoriosUtil.actualizarSaldos(datosOperacion, recibosDetalleList);
			
			return recibosDetalleList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar detalle de recibo devengado.");
		}
	}
	
	private void aplicarIncrementoSeguro(SqlDatosOperacion datosOperacion, SqlReciboIncremento reciboIncremento) {
		try {
			
			if (reciboIncremento.getMontoAuto() != null) {
				Double seguroAuto = datosOperacion.getSeguroAuto() + reciboIncremento.getMontoAuto();
				datosOperacion.setSeguroAuto(seguroAuto);
			}
			
			if (reciboIncremento.getMontoVida() != null) {
				Double seguroVida = datosOperacion.getSeguroVida() + reciboIncremento.getMontoVida();
				datosOperacion.setSeguroVida(seguroVida);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
	}
	
	/**
	 * 
	 * @param tipoAccesorio
	 * @param recibo
	 * @param tasaInteresAnual
	 * @param tasaIva
	 * @param pendiente
	 * @param provisio
	 * @return
	 * @throws FinanMadridException
	 */
	private FmatfTAmortizacionesDetalle construirAccesorioDevengado(AccesoriosAmortizacion tipoAccesorio, Amortizaciones recibo, Double tasaInteresAnual, Double tasaIva, Double pendiente, Double provisio) throws FinanMadridException {
		log.debug("Generando concepto de amortizacion...");
		try {
			FmatfTAmortizacionesDetalle reciboDetalle = null;
						
			reciboDetalle = new FmatfTAmortizacionesDetalle(recibo.getIdOper(), recibo.getNumeroRecibo(), tipoAccesorio.getId(),recibo.getFechaInicio(),recibo.getFechaFin());			
			reciboDetalle.setInsoluto(pendiente);
			reciboDetalle.setCapital(provisio);
			if ((AccesoriosAmortizacion.COMISION_APERTURA.equals(tipoAccesorio) || AccesoriosAmortizacion.IVA_COMISION_APERTURA.equals(tipoAccesorio)) && recibo.getInteres() > 0) {
				Double tasaInteresMensual = tasaInteresAnual/12;
				reciboDetalle.setInteres(reciboDetalle.getInsoluto() * tasaInteresMensual);
				reciboDetalle.setIva(reciboDetalle.getInteres() * tasaIva);
			} else {
				reciboDetalle.setInteres(0.0);
				reciboDetalle.setIva(0.0);
			}
			reciboDetalle.setExtraordinario(0.0);
			
			return  reciboDetalle;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar concepto de amortizacion");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setAmortizacionProporcionesManejador(AmortizacionProporcionesService amortizacionProporcionesManejador) {
		this.amortizacionProporcionesManejador = amortizacionProporcionesManejador;
	}

	public void setConsultasAmortizacionesDetalleManejador(ConsultasAmortizacionesDetalleService consultasAmortizacionesDetalleManejador) {
		this.consultasAmortizacionesDetalleManejador = consultasAmortizacionesDetalleManejador;
	}
	
}
