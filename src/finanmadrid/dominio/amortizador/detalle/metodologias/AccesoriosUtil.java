package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacionMensualidadNivelada;
import finanmadrid.constantes.CobrosConstantes.EstadoRecibo;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacionDetalle;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTCatEstadoRecibo;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class AccesoriosUtil {
	private static Log log = LogFactory.getLog(AccesoriosUtil.class);
	
	/**
	 * 
	 * @param concepto
	 * @param principal
	 * @param seguroAuto
	 * @param seguroVida
	 * @param comisionApertura
	 * @param ivacomisionApertura
	 * @return
	 * @throws FinanMadridException
	 */
	protected static Double obtenerProporcion(AccesoriosAmortizacion concepto, Double principal, Double seguroAuto, Double seguroVida, Double comisionApertura, Double ivacomisionApertura) throws FinanMadridException {
		log.debug("Obteniendo proporcion correspondiente al accesorio financiado...");
		try {
			
			Double importeFinanciado = principal + seguroAuto + seguroVida + comisionApertura + ivacomisionApertura;

			Double proporcion = 0.0;
			if(Parser.redondear(importeFinanciado) > 0) {
				switch (concepto) {
				case COMISION_APERTURA:
					proporcion = comisionApertura/importeFinanciado;
					break;
				case IVA_COMISION_APERTURA:
					proporcion = ivacomisionApertura/importeFinanciado;
					break;
				case PRINCIPAL:
					proporcion = principal/importeFinanciado;
					break;
				case SEGURO_AUTO:
					proporcion = seguroAuto/importeFinanciado;
					break;
				case SEGURO_VIDA:
					proporcion = seguroVida/importeFinanciado;
					break;
				}
			}
			return proporcion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar detalle de amortizacion");
		}
	}
	
	
	protected static Double obtenerProporcionMensualidadNivelada(AccesoriosAmortizacionMensualidadNivelada concepto, Double principal
			, Double seguroAuto, Double seguroVida
			, Double comisionApertura, Double ivacomisionApertura
			, Long tipoAmortizaDetalle) throws FinanMadridException {
		log.debug("Obteniendo proporcion correspondiente al accesorio financiado de la obtenerProporcionMensualidadNivelada...");
		try {
			Double importeFinanciado = 0.0;
			
			if(TipoAmortizacionDetalle.PRINCIPAL_NIVELADA_TABLA.getId().equals(tipoAmortizaDetalle)) {
				importeFinanciado = principal + comisionApertura + ivacomisionApertura;	
			}else if(TipoAmortizacionDetalle.VIDA_NIVELADA_TABLA.getId().equals(tipoAmortizaDetalle)){
				importeFinanciado = seguroVida;
			}else if(TipoAmortizacionDetalle.AUTO_NIVELADA_TABLA.getId().equals(tipoAmortizaDetalle)){
				importeFinanciado = seguroAuto;
			}else if(TipoAmortizacionDetalle.NORMAL_TABLA.getId().equals(tipoAmortizaDetalle)){
				importeFinanciado = principal + seguroAuto + seguroVida + comisionApertura + ivacomisionApertura;
			}

			Double proporcion = 0.0;
			
			if(TipoAmortizacionDetalle.PRINCIPAL_NIVELADA_TABLA.getId().equals(tipoAmortizaDetalle)) {
				
				if(Parser.redondear(importeFinanciado) > 0) {
					switch (concepto) {
					case COMISION_APERTURA:
						proporcion = comisionApertura/importeFinanciado;
						break;
					case IVA_COMISION_APERTURA:
						proporcion = ivacomisionApertura/importeFinanciado;
						break;
					case PRINCIPAL:
						proporcion = principal/importeFinanciado;
						break;
					case SEGURO_AUTO:
						proporcion = 0.0;
						break;
					case SEGURO_VIDA:
						proporcion = 0.0;
						break;
					}
				}
				
				
			}else if(TipoAmortizacionDetalle.VIDA_NIVELADA_TABLA.getId().equals(tipoAmortizaDetalle)){
				
				if(Parser.redondear(importeFinanciado) > 0) {
					switch (concepto) {
					case COMISION_APERTURA:
						proporcion = 0.0;
						break;
					case IVA_COMISION_APERTURA:
						proporcion = 0.0;
						break;
					case PRINCIPAL:
						proporcion = 0.0;
						break;
					case SEGURO_AUTO:
						proporcion = 0.0;
						break;
					case SEGURO_VIDA:
						proporcion = seguroVida/importeFinanciado;
						break;
					}
				}
				
			}else if(TipoAmortizacionDetalle.AUTO_NIVELADA_TABLA.getId().equals(tipoAmortizaDetalle)){
				
				if(Parser.redondear(importeFinanciado) > 0) {
					switch (concepto) {
					case COMISION_APERTURA:
						proporcion = 0.0;
						break;
					case IVA_COMISION_APERTURA:
						proporcion = 0.0;
						break;
					case PRINCIPAL:
						proporcion = 0.0;
						break;
					case SEGURO_AUTO:
						proporcion = seguroAuto/importeFinanciado;
						break;
					case SEGURO_VIDA:
						proporcion = 0.0;
						break;
					}
				}
			}else if(TipoAmortizacionDetalle.NORMAL_TABLA.getId().equals(tipoAmortizaDetalle)){
				
				if(Parser.redondear(importeFinanciado) > 0) {
					switch (concepto) {
					case COMISION_APERTURA:
						proporcion = comisionApertura/importeFinanciado;
						break;
					case IVA_COMISION_APERTURA:
						proporcion = ivacomisionApertura/importeFinanciado;
						break;
					case PRINCIPAL:
						proporcion = principal/importeFinanciado;
						break;
					case SEGURO_AUTO:
						proporcion = seguroAuto/importeFinanciado;
						break;
					case SEGURO_VIDA:
						proporcion = seguroVida/importeFinanciado;
						break;
					}
				}
			}
			
			
			

			
			
		
			return proporcion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar detalle de obtenerProporcionMensualidadNivelada");
		}
	}
	
	protected static void actualizarSaldos(SqlDatosOperacion datosOperacionActual, List<FmatfTAmortizacionesDetalle> recibosDetalleList) throws FinanMadridException {
		log.debug("Obteniendo proporcion correspondiente al accesorio financiado...");
		try {
			
			for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : recibosDetalleList) {
					switch (AccesoriosAmortizacion.getById(fmatfTAmortizacionesDetalle.getId().getIdAccesorio())) {
					case COMISION_APERTURA:
						datosOperacionActual.setComisionApertura(fmatfTAmortizacionesDetalle.getInsoluto() - fmatfTAmortizacionesDetalle.getCapital() - fmatfTAmortizacionesDetalle.getExtraordinario());
						break;						
					case IVA_COMISION_APERTURA:
						datosOperacionActual.setIvaComisionApertura(fmatfTAmortizacionesDetalle.getInsoluto() - fmatfTAmortizacionesDetalle.getCapital() - fmatfTAmortizacionesDetalle.getExtraordinario());
						break;
					case PRINCIPAL:
						datosOperacionActual.setPrincipal(fmatfTAmortizacionesDetalle.getInsoluto() - fmatfTAmortizacionesDetalle.getCapital() - fmatfTAmortizacionesDetalle.getExtraordinario());
						break;
					case SEGURO_AUTO:
						datosOperacionActual.setSeguroAuto(fmatfTAmortizacionesDetalle.getInsoluto() - fmatfTAmortizacionesDetalle.getCapital() - fmatfTAmortizacionesDetalle.getExtraordinario());
						break;
					case SEGURO_VIDA:
						datosOperacionActual.setSeguroVida(fmatfTAmortizacionesDetalle.getInsoluto() - fmatfTAmortizacionesDetalle.getCapital() - fmatfTAmortizacionesDetalle.getExtraordinario());
						break;
					}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar detalle de amortizacion");
		}
	}
	
	protected static FmatfTAmortizacionesDetalle construirAccesorioPorProporcion(AccesoriosAmortizacion tipoAccesorio, Amortizaciones recibo, Double proporcion) throws FinanMadridException {
        log.debug("Generando concepto de amortizacion...");
        try {
			FmatfTAmortizacionesDetalle reciboDetalle = new FmatfTAmortizacionesDetalle(recibo.getIdOper(), recibo.getNumeroRecibo(), tipoAccesorio.getId(), recibo.getFechaInicio(),recibo.getFechaFin());

			reciboDetalle.setInsoluto(recibo.getInsoluto() * proporcion);
			reciboDetalle.setCapital(recibo.getAmortizacion() * proporcion);
			reciboDetalle.setInteres(recibo.getInteres() * proporcion);
			reciboDetalle.setIva(recibo.getIva() * proporcion);
			reciboDetalle.setExtraordinario(recibo.getExtra() * proporcion);

            return  reciboDetalle;
        } catch (Exception e) {
              e.printStackTrace();
              throw new FinanMadridException("error.general","Al generar concepto de amortizacion");
        }
  }

	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param concepto
	 * @param prop
	 * @param recibo
	 * @return
	 * @throws FinanMadridException
	 */
	protected static FmatfTAmortizacionesDetalle construirAccesorioDeRecibo(Long idOper, Long numeroRecibo, AccesoriosAmortizacion concepto, Double prop, Amortizaciones recibo) throws FinanMadridException {
		log.debug("Generando concepto de amortizacion...");
		try {
			
			FmatfTAmortizacionesDetalle reciboDetalle = new FmatfTAmortizacionesDetalle(idOper, numeroRecibo, concepto.getId());
			
			reciboDetalle.setFechaInicio(recibo.getFechaInicio());
			reciboDetalle.setFechaFin(recibo.getFechaFin());				
			reciboDetalle.setInsoluto(Parser.redondear(recibo.getInsoluto() * prop,6));
			reciboDetalle.setCapital(Parser.redondear(recibo.getAmortizacion() * prop,6));
			reciboDetalle.setInteres(Parser.redondear(recibo.getInteres() * prop,6));
			reciboDetalle.setIva(Parser.redondear(recibo.getIva() * prop,6));
			reciboDetalle.setExtraordinario(Parser.redondear(recibo.getExtra() * prop,6));
			reciboDetalle.setFmatfTCatEstadoRecibo(new FmatfTCatEstadoRecibo(EstadoRecibo.PENDIENTE.getId()));
			
			return  reciboDetalle;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar concepto de amortizacion");
		}
	}
	
	protected static FmatfTAmortizacionesDetalle construirAccesorioDeReciboMensualidadNivelada(Long idOper, Long numeroRecibo, AccesoriosAmortizacionMensualidadNivelada concepto, Double prop
			, Amortizaciones recibo) throws FinanMadridException {
		log.debug("Generando concepto de amortizacion...");
		try {
			
			FmatfTAmortizacionesDetalle reciboDetalle = new FmatfTAmortizacionesDetalle(idOper, numeroRecibo, concepto.getId());
			
			reciboDetalle.setFechaInicio(recibo.getFechaInicio());
			reciboDetalle.setFechaFin(recibo.getFechaFin());				
			reciboDetalle.setInsoluto(Parser.redondear(recibo.getInsoluto() * prop,6));
			reciboDetalle.setCapital(Parser.redondear(recibo.getAmortizacion() * prop,6));
			reciboDetalle.setInteres(Parser.redondear(recibo.getInteres() * prop,6));
			reciboDetalle.setIva(Parser.redondear(recibo.getIva() * prop,6));
			reciboDetalle.setExtraordinario(Parser.redondear(recibo.getExtra() * prop,6));
			reciboDetalle.setFmatfTCatEstadoRecibo(new FmatfTCatEstadoRecibo(EstadoRecibo.PENDIENTE.getId()));
			
			return  reciboDetalle;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar concepto de amortizacion");
		}
	}
	
	protected static FmatfTAmortizacionesDetalle construirAccesorioDeRecibo(Long idOper, Long numeroRecibo, AccesoriosAmortizacion concepto, Double prop, Amortizaciones recibo, SqlDatosOperacion datosOperacion) throws FinanMadridException {
		log.debug("Generando concepto de amortizacion...");
		try {
			
			FmatfTAmortizacionesDetalle reciboDetalle = new FmatfTAmortizacionesDetalle(idOper, numeroRecibo, concepto.getId());
			
			reciboDetalle.setFechaInicio(recibo.getFechaInicio());
			reciboDetalle.setFechaFin(recibo.getFechaFin());				
			reciboDetalle.setInsoluto(recibo.getInsoluto() * prop);
			reciboDetalle.setCapital(recibo.getAmortizacion() * prop);
			reciboDetalle.setInteres(recibo.getInteres() * prop);
			reciboDetalle.setIva(recibo.getIva() * prop);
			reciboDetalle.setExtraordinario(recibo.getExtra() * prop);
			reciboDetalle.setFmatfTCatEstadoRecibo(new FmatfTCatEstadoRecibo(EstadoRecibo.PENDIENTE.getId()));
			
			return  reciboDetalle;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar concepto de amortizacion");
		}
	}
	
	
	
	/**
	 * 
	 * @param recibo
	 * @param reciboDetalleArray
	 * @return
	 * @throws FinanMadridException
	 */
	protected static FmatfTAmortizacionesDetalle construirAccesorioPrincipal(Amortizaciones recibo, FmatfTAmortizacionesDetalle... reciboDetalleArray) throws FinanMadridException {
		log.debug("Generando concepto de amortizacion...");
		try {
			
			Double insoluto = 0.0;
			Double capital = 0.0;
			Double extraordinario = 0.0;
			Double interes = 0.0;
			Double iva = 0.0;
			
			for (FmatfTAmortizacionesDetalle reciboDetalle : reciboDetalleArray) {
				if (reciboDetalle != null) {
					insoluto += reciboDetalle.getInsoluto();
					capital += reciboDetalle.getCapital();
					extraordinario += reciboDetalle.getExtraordinario();
					interes += reciboDetalle.getInteres();
					iva += reciboDetalle.getIva();
				}
			}
			
			FmatfTAmortizacionesDetalle reciboDetalle = new FmatfTAmortizacionesDetalle(recibo.getIdOper(), recibo.getNumeroRecibo(), AccesoriosAmortizacion.PRINCIPAL.getId(),recibo.getFechaInicio(),recibo.getFechaFin());
			reciboDetalle.setInsoluto(recibo.getInsoluto() - insoluto);
			reciboDetalle.setCapital(recibo.getAmortizacion() - capital);
			reciboDetalle.setInteres(recibo.getInteres() - interes);
			reciboDetalle.setIva(recibo.getIva() - iva);
			reciboDetalle.setExtraordinario(recibo.getExtra() - extraordinario);
			
			return  reciboDetalle;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar concepto de amortizacion");
		}
	}
}
