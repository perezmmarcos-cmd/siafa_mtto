package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacionMensualidadNivelada;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.detalle.ConsultasAmortizacionesDetalleService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboIncremento;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class AmortizacionProporcionesManejador extends SiafaManejador implements AmortizacionProporcionesService {
	private static Log log = LogFactory.getLog(AmortizacionProporcionesManejador.class);
	
	private AccesoriosFinanService accesoriosFinanManejador;
	private ConsultasAmortizacionesDetalleService consultasAmortizacionesDetalleManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizaDetalleProporcionService#generarDetalleTablaAmortizacion(java.lang.Long, java.util.List)
	 */
	@Override
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(Long idOper, List<Amortizaciones> recibosList, Long tipoAmortizaDetalle) throws FinanMadridException {
		log.debug("Generando detalle tabla de amortización...");
		try {

			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper);
			
			return generarDetalleTablaAmortizacion(datosOperacion, recibosList,tipoAmortizaDetalle);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar detalle tabla de amortización.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionProporcionesService#generarDetalleTablaAmortizacion(finanmadrid.persistencia.pojo.SqlDatosOperacion, java.util.List)
	 */
	@Override
	public List<FmatfTAmortizacionesDetalle> generarDetalleTablaAmortizacion(SqlDatosOperacion datosOperacion, List<Amortizaciones> recibosList, Long tipoAmortizaDetalle) throws FinanMadridException {
		log.debug("Generando detalle tabla de amortización...");
		try {
			SqlDatosOperacion datosOperacionActual = new SqlDatosOperacion();
			BeanUtils.copyProperties(datosOperacionActual, datosOperacion);

			List<FmatfTAmortizacionesDetalle> recibosDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
			for (Amortizaciones recibo : recibosList) {

				List<FmatfTAmortizacionesDetalle> reciboDetalleList = this.generarDetalleRecibo(datosOperacionActual, recibo.getNumeroRecibo(), recibo,tipoAmortizaDetalle);								
				ajustePorRedondeoAlMenosSignificativo(recibo, reciboDetalleList);
				
				recibosDetalleList.addAll(reciboDetalleList);
			}
			
			return recibosDetalleList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar detalle tabla de amortización.");
		}
	}
	
	private void ajustePorRedondeoAlMenosSignificativo(Amortizaciones recibo, List<FmatfTAmortizacionesDetalle> reciboDetalleList)  throws FinanMadridException {
		try {
			
			Double insoluto = 0.0;
			Double capital = 0.0;
			Double extraordinario = 0.0;
			Double interes = 0.0;
			Double iva = 0.0;
			
			FmatfTAmortizacionesDetalle detallePrincipal = null;  
			for (FmatfTAmortizacionesDetalle amortizacionesDetalle : reciboDetalleList) {
				
				insoluto += amortizacionesDetalle.getInsoluto();
				capital += amortizacionesDetalle.getCapital();
				extraordinario += amortizacionesDetalle.getExtraordinario();
				interes += amortizacionesDetalle.getInteres();
				iva += amortizacionesDetalle.getIva();
				
				if (AccesoriosAmortizacion.PRINCIPAL.getId().equals(amortizacionesDetalle.getId().getIdAccesorio())) {
					detallePrincipal = amortizacionesDetalle;
				}
			}
			
			insoluto = Parser.redondear(insoluto,6);
			capital = Parser.redondear(capital,6);
			extraordinario = Parser.redondear(extraordinario,6);
			interes = Parser.redondear(interes,6);
			iva = Parser.redondear(iva,6);
			
						
			if(!recibo.getInsoluto().equals(insoluto)) {
				Double difInsoluto = recibo.getInsoluto() - insoluto;
				detallePrincipal.setInsoluto(detallePrincipal.getInsoluto() + difInsoluto);
			}
			
			if(!recibo.getAmortizacion().equals(capital)) {
				Double difCapital = recibo.getAmortizacion()- capital;
				detallePrincipal.setCapital(detallePrincipal.getCapital() + difCapital);				
			}
			
			if(!recibo.getExtra().equals(extraordinario)) {
				Double difExtra = recibo.getExtra() - extraordinario;
				detallePrincipal.setExtraordinario(detallePrincipal.getExtraordinario() + difExtra);
			}
			
			if(!recibo.getInteres().equals(interes)) {
				Double difInteres = recibo.getInteres() - interes;
				detallePrincipal.setInteres(detallePrincipal.getInteres() + difInteres);
			}

			if(!recibo.getIva().equals(iva)) {
				Double difIva = recibo.getIva() - iva;
				detallePrincipal.setIva(detallePrincipal.getIva() + difIva);
			}

			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al aplicar ajuste por redondeo al digito menos significativo.");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizaDetalleProporcionService#generarDetalleRecibo(java.lang.Long, java.lang.Long, finanmadrid.persistencia.pojo.Amortizaciones, finanmadrid.persistencia.pojo.SqlDatosOperacion)
	 */
	@Override
	public List<FmatfTAmortizacionesDetalle> generarDetalleRecibo(SqlDatosOperacion datosOperacion, Long numeroRecibo, Amortizaciones recibo, Long tipoAmortizaDetalle) throws FinanMadridException {
		log.debug("Generando detalle de amortizacion...");
		try {
			
			List<FmatfTAmortizacionesDetalle> amortizacionesDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
			
			FmatfTAmortizacionesDetalle reciboDetalle = null;
			  Operaciones operaciones =(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?", datosOperacion.getIdOper());

			  ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
			  if(AperturaConstantes.TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())) {
					
				  	for (AccesoriosAmortizacionMensualidadNivelada accesorio : AccesoriosAmortizacionMensualidadNivelada.values()) {
				  		Double proporcion = AccesoriosUtil.obtenerProporcionMensualidadNivelada(accesorio, datosOperacion.getPrincipal() , datosOperacion.getSeguroAuto(), datosOperacion.getSeguroVida(), datosOperacion.getComisionApertura(), datosOperacion.getIvaComisionApertura(),tipoAmortizaDetalle);
						reciboDetalle = AccesoriosUtil.construirAccesorioDeReciboMensualidadNivelada(datosOperacion.getIdOper(), numeroRecibo, accesorio, proporcion, recibo);
						amortizacionesDetalleList.add(reciboDetalle);
					}				  
			  }else {
					for (AccesoriosAmortizacion accesorio : AccesoriosAmortizacion.values()) {
						Double proporcion = AccesoriosUtil.obtenerProporcion(accesorio, datosOperacion.getPrincipal() , datosOperacion.getSeguroAuto(), datosOperacion.getSeguroVida(), datosOperacion.getComisionApertura(), datosOperacion.getIvaComisionApertura());
						reciboDetalle = AccesoriosUtil.construirAccesorioDeRecibo(datosOperacion.getIdOper(), numeroRecibo, accesorio, proporcion, recibo);
						amortizacionesDetalleList.add(reciboDetalle);
					}
			  }
			
			return amortizacionesDetalleList;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al generar detalle de amortizacion");
		}
	}
	
	/**
	 * 
	 * @param datosOperacion
	 * @param reciboIncremento
	 */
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
	 * @param datosOperacion
	 * @param numeroRecibo
	 * @param recibo
	 * @param reciboIncremento
	 * @return
	 * @throws FinanMadridException
	 */
//	private List<FmatfTAmortizacionesDetalle> generarDetalleRecibo(SqlDatosOperacion datosOperacion, Long numeroRecibo, Amortizaciones recibo, SqlReciboIncremento reciboIncremento) throws FinanMadridException {
//		log.debug("Generando detalle de amortizacion...");
//		try {
//			
//			List<FmatfTAmortizacionesDetalle> amortizacionesDetalleList = new ArrayList<FmatfTAmortizacionesDetalle>();							
//			FmatfTAmortizacionesDetalle reciboDetalle = null;
//			
//			if (reciboIncremento != null) {
//				aplicarIncrementoSeguro(datosOperacion, reciboIncremento);
//			}
//			
//			for (AccesoriosAmortizacion accesorio : AccesoriosAmortizacion.values()) {
//				Double proporcion = AccesoriosUtil.obtenerProporcion(accesorio, datosOperacion.getPrincipal() , datosOperacion.getSeguroAuto(), datosOperacion.getSeguroVida(), datosOperacion.getComisionApertura(), datosOperacion.getIvaComisionApertura());
//				reciboDetalle = AccesoriosUtil.construirAccesorioDeRecibo(datosOperacion.getIdOper(), numeroRecibo, accesorio, proporcion, recibo);
//				amortizacionesDetalleList.add(reciboDetalle);
//			}
//			
//			AccesoriosUtil.actualizarSaldos(datosOperacion, amortizacionesDetalleList);
//			
//			return amortizacionesDetalleList;
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e,"error.general","Al generar detalle de amortizacion");
//		}
//	}

	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setConsultasAmortizacionesDetalleManejador(ConsultasAmortizacionesDetalleService consultasAmortizacionesDetalleManejador) {
		this.consultasAmortizacionesDetalleManejador = consultasAmortizacionesDetalleManejador;
	}

}
