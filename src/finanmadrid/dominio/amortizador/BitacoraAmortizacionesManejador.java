/**
 * 
 */
package finanmadrid.dominio.amortizador;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtAmortizaMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
/**
 * @author AMARROQUIN
 *
 */
public class BitacoraAmortizacionesManejador extends SiafaManejador implements BitacoraAmortizacionesService {
	private static Log log = LogFactory.getLog(BitacoraAmortizacionesManejador.class);
	
	private AmortizacionService amortizacionManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.BitacoraAmortizacionesService#guardarBitacora(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Long, java.lang.Double, java.lang.Long)
	 */
	@Override
	public void guardarBitacora(Long idOper, Long numeroRecibo, Long plazoAnterior, Double mensualidadAnterior, 
			Long plazo, Double mensualidad, Long idUsuario,Double comision,  Double comisionAnterior) throws FinanMadridException {
		log.debug("Guardando bitacora de cambios en tabla de amortizacion...");
		try {
			FmatfTBitAmortizaModifica amortizaModifica = new FmatfTBitAmortizaModifica();
			amortizaModifica.setAmortizaciones(new Amortizaciones(numeroRecibo, idOper));
			amortizaModifica.setCatUsuarios(new CatUsuarios(idUsuario));
			amortizaModifica.setMensualidadAnt(new BigDecimal(mensualidadAnterior));
			amortizaModifica.setPlazoAnt(plazoAnterior);
			amortizaModifica.setMensualidad(new BigDecimal(mensualidad));
			amortizaModifica.setPlazo(plazo);
			amortizaModifica.setComisionCarActual(new BigDecimal(comision));
			amortizaModifica.setComisionCarAnterior(new BigDecimal(comisionAnterior));
			insertar(amortizaModifica);	
		} catch (Exception e) {
			log.error("Error al guardar bitacora de cambios en tabla de amortizacion",e);
			throw new FinanMadridException("error.general", "Al guardar bitacora de cambios en tabla de amortizacion");
		}
	}

	/*
	 * 
	 */

	@SuppressWarnings("unchecked")
	@Override
	public void guardarBitacora
	(Long idOper, Date fecha
			//recibo pivote
			, Long numeroRecibo
			//recibos no exigibles
			, Long plazoAnterior
			, Double mensualidadAnterior
			, Long idUsuario, Double comision, Double comisionAnterior, Long idTipoSeguro) throws FinanMadridException {
		log.debug("Guardando bitacora de cambios en tabla de amortizacion...");
		try {
//			Double mensualidad = amortizacionManejador.obtenerMensualidadActual(idOper);
			List<SqlRecibo> reciosNoExigibleListPost = consultasAmortizacionesManejador.consultarNoExigiblesSinCobro(idOper, fecha);
			
			Double mensualidad = 0.0; ;
			Long plazo = 0L;
			
		    if (!reciosNoExigibleListPost.isEmpty()) {
		    	//plazo nuevo		    	
		    	plazo  = (long) reciosNoExigibleListPost.size();
		    	
		    	SqlRecibo sqlRecibo = null;
		    	
		    	if(numeroRecibo.intValue() !=1)
		    		sqlRecibo = reciosNoExigibleListPost.get(0);
		    	else
		    		sqlRecibo = reciosNoExigibleListPost.get(1);
		    	
		    	if (sqlRecibo.getCapital() != null) {
		    		mensualidad += sqlRecibo.getCapital();
		    	}
		    	
		    	if (sqlRecibo.getExtraordinario() != null) {
		    		mensualidad += sqlRecibo.getExtraordinario();
		    	}	
		    	
		    	if (sqlRecibo.getInteres() != null) {
		    		mensualidad += sqlRecibo.getInteres();
		    	}
		    	
		    	if (sqlRecibo.getIva() != null) {
		    		mensualidad += sqlRecibo.getIva();
		    	}
		    	
		    	System.out.println("Mens Calculada:" +mensualidad);
			    System.out.println("mens Query:" +sqlRecibo.getMensualidad());
		    }
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
		    
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ", idOper, idContingencia.shortValue());
		    
			if(fmatfTContingenciaDetalle != null){
				List<FmatfTBitAmortizaModifica> fmatfTBitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) 
				findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? order by idBitacora desc ",idOper);
				if(!fmatfTBitAmortizaModificaList.isEmpty()){
					for (FmatfTBitAmortizaModifica element : fmatfTBitAmortizaModificaList) {
						if(element.getComisionCarActual()==null){
							comisionAnterior = 0.0;
						}else{
							if(new Double(0.0).equals(element.getComisionCarActual().doubleValue())){
								comisionAnterior = 0.0;
							}
						}
						break;
					}
				}else{
					comisionAnterior = 0.0;
				}
		    }
		    
//			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
//				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
//			Cotizaciones cotizaciones = 
//				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
//			CatTarifas catTarifas = 
//				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
//			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
//				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
//			
//		    if(fmatfTRelCarenciaTarifa != null){
//				List<FmatfTBitAmortizaModifica> fmatfTBitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) 
//				findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? order by idBitacora desc ",idOper);
//				if(!fmatfTBitAmortizaModificaList.isEmpty()){
//					for (FmatfTBitAmortizaModifica element : fmatfTBitAmortizaModificaList) {
//						if(element.getComisionCarActual()==null){
//							comisionAnterior = 0.0;
//						}else{
//							if(new Double(0.0).equals(element.getComisionCarActual().doubleValue())){
//								comisionAnterior = 0.0;
//							}
//						}
//						break;
//					}
//				}else{
//					comisionAnterior = 0.0;
//				}
//		    }
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
		    if(fmatFtRelReestructurados != null){
				List<FmatfTBitAmortizaModifica> fmatfTBitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) 
				findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? order by idBitacora desc ",idOper);
				if(!fmatfTBitAmortizaModificaList.isEmpty()){
					for (FmatfTBitAmortizaModifica element : fmatfTBitAmortizaModificaList) {
						if(element.getComisionCarActual()==null){
							comisionAnterior = 0.0;
						}else{
							if(new Double(0.0).equals(element.getComisionCarActual().doubleValue())){
								comisionAnterior = 0.0;
							}
						}
						break;
					}
				}else{
					comisionAnterior = 0.0;
				}
		    }
		    
			//mensualidad = mensualidad +comision;
			guardarBitacora(idOper, numeroRecibo, plazoAnterior, mensualidadAnterior
					, plazo, mensualidad, idUsuario,comision,comisionAnterior);
			
		} catch (Exception e) {
			log.error("Error al guardar bitacora de cambios en tabla de amortizacion",e);
			throw new FinanMadridException("error.general", "Al guardar bitacora de cambios en tabla de amortizacion");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.BitacoraAmortizacionesService#guardarBitacora(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Long, java.lang.Double, java.lang.Long)
	 */
	@Override
	public void guardarBitacoraRetro(Long idOper, Long numeroRecibo, Long plazoAnterior, Double mensualidadAnterior, Long plazo, Double mensualidad, Long idUsuario, Date fechaRetro, Double comision, Double comisionAnterior) throws FinanMadridException {
		log.debug("Guardando bitacora de cambios en tabla de amortizacion...");
		try {
			FmatfTBitAmortizaModifica amortizaModifica = new FmatfTBitAmortizaModifica();
			amortizaModifica.setAmortizaciones(new Amortizaciones(numeroRecibo, idOper));
			amortizaModifica.setCatUsuarios(new CatUsuarios(idUsuario));
			amortizaModifica.setMensualidadAnt(new BigDecimal(mensualidadAnterior));
			amortizaModifica.setPlazoAnt(plazoAnterior);
			amortizaModifica.setMensualidad(new BigDecimal(mensualidad));
			amortizaModifica.setPlazo(plazo);
			amortizaModifica.setFechaCreacion(fechaRetro);
			amortizaModifica.setComisionCarActual(new BigDecimal(comision));
			amortizaModifica.setComisionCarAnterior(new BigDecimal(comisionAnterior));			
			insertar(amortizaModifica);	
		} catch (Exception e) {
			log.error("Error al guardar bitacora de cambios en tabla de amortizacion",e);
			throw new FinanMadridException("error.general", "Al guardar bitacora de cambios en tabla de amortizacion");
		}
	}	
	
	/*
	 * 
	 */
	@Override
	public void guardarBitacoraRetro(Long idOper, Date fecha, Long numeroRecibo, Long plazoAnterior, Double mensualidadAnterior, Long idUsuario, Double comision, Double comisionAnterior) throws FinanMadridException {
		log.debug("Guardando bitacora de cambios retroactiva en tabla de amortizacion...");
		try {
//			Double mensualidad = amortizacionManejador.obtenerMensualidadActual(idOper);
			List<SqlRecibo> reciosNoExigibleListPost = consultasAmortizacionesManejador.consultarNoExigiblesSinCobro(idOper, fecha);
			
			Double mensualidad = 0.0; 
			Long plazo = 0L;
			
		    if (!reciosNoExigibleListPost.isEmpty()) {
		    			    	
		    	plazo  = (long) reciosNoExigibleListPost.size();
		    	
		    	SqlRecibo sqlRecibo = reciosNoExigibleListPost.get(0);
		    	if (sqlRecibo.getCapital() != null) {
		    		mensualidad += sqlRecibo.getCapital();
		    	}
		    	
		    	if (sqlRecibo.getExtraordinario() != null) {
		    		mensualidad += sqlRecibo.getExtraordinario();
		    	}	
		    	
		    	if (sqlRecibo.getInteres() != null) {
		    		mensualidad += sqlRecibo.getInteres();
		    	}
		    	
		    	if (sqlRecibo.getIva() != null) {
		    		mensualidad += sqlRecibo.getIva();
		    	}
		    }
		    
		    //TODO Parte COVID
		    Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+idOper);
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ", idOper, idContingencia.shortValue());
		    if(fmatfTContingenciaDetalle != null){
				List<FmatfTBitAmortizaModifica> fmatfTBitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) 
				findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? order by idBitacora desc ",idOper);
				if(!fmatfTBitAmortizaModificaList.isEmpty()){
					for (FmatfTBitAmortizaModifica element : fmatfTBitAmortizaModificaList) {
						if(element.getComisionCarActual()==null){
							comisionAnterior = 0.0;
						}else{
							if(new Double(0.0).equals(element.getComisionCarActual().doubleValue())){
								comisionAnterior = 0.0;
							}
						}
						break;
					}
				}else{
					comisionAnterior = 0.0;
				}
		    }
		    
		    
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
			
		    if(fmatfTRelCarenciaTarifa != null){
				List<FmatfTBitAmortizaModifica> fmatfTBitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) 
				findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? order by idBitacora desc ",idOper);
				if(!fmatfTBitAmortizaModificaList.isEmpty()){
					for (FmatfTBitAmortizaModifica element : fmatfTBitAmortizaModificaList) {
						if(element.getComisionCarActual()==null){
							comisionAnterior = 0.0;
						}else{
							if(new Double(0.0).equals(element.getComisionCarActual().doubleValue())){
								comisionAnterior = 0.0;
							}
						}
						break;
					}
				}else{
					comisionAnterior = 0.0;
				}
		    }
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
		    if(fmatFtRelReestructurados != null){
				List<FmatfTBitAmortizaModifica> fmatfTBitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) 
				findByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? order by idBitacora desc ",idOper);
				if(!fmatfTBitAmortizaModificaList.isEmpty()){
					for (FmatfTBitAmortizaModifica element : fmatfTBitAmortizaModificaList) {
						if(element.getComisionCarActual()==null){
							comisionAnterior = 0.0;
						}else{
							if(new Double(0.0).equals(element.getComisionCarActual().doubleValue())){
								comisionAnterior = 0.0;
							}
						}
						break;
					}
				}else{
					comisionAnterior = 0.0;
				}
		    }		    

			guardarBitacoraRetro(idOper, numeroRecibo, plazoAnterior, mensualidadAnterior, plazo, mensualidad, idUsuario, fecha, comision, comisionAnterior);
			
		} catch (Exception e) {
			log.error("Error al guardar bitacora de cambios en tabla de amortizacion",e);
			throw new FinanMadridException("error.general", "Al guardar bitacora de cambios en tabla de amortizacion");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.BitacoraAmortizacionesService#consutarBitacora(java.lang.Long, java.lang.Long)
	 */
	@Override
	public FmatfTBitAmortizaModifica consutarBitacora(Long idOper, Long numeroRecibo) throws FinanMadridException {
		log.debug("Consultando bitacora de cambios en tabla de amortizacion...");
		try {
			//FmatfTBitAmortizaModifica bitAmortizaModifica = (FmatfTBitAmortizaModifica) findUniqueByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ?", idOper,numeroRecibo);
			@SuppressWarnings("unchecked")
			List<FmatfTBitAmortizaModifica> lstBitAmortizaModifica = (List<FmatfTBitAmortizaModifica>) findByWhere("amortizaciones.id.operaciones.idOper = " +idOper+" and amortizaciones.id.numeroRecibo = " +numeroRecibo+" order by idBitacora desc", FmatfTBitAmortizaModifica.class);
			//List<FmatfTBitAmortizaModifica> lstFmatfTBitAmortizaModifica = (List<FmatfTBitAmortizaModifica>) findByProperties(FmatfTRelAmortizaSeguro.class, "idBitacora = ? ", idBitacora);
			FmatfTBitAmortizaModifica bitAmortizaModifica = lstBitAmortizaModifica.get(0);					
			
			return bitAmortizaModifica;
		} catch (Exception e) {
			log.error("Error al consultar bitacora de cambios en tabla de amortizacion",e);
			throw new FinanMadridException("error.general", "Al consutar bitacora de cambios en tabla de amortizacion");
		}		
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.BitacoraAmortizacionesService#validarBitacora(java.lang.Long, java.lang.Long)
	 */
	public FmatfTBitAmortizaModifica validarBitacora(Long idOper, Long numeroRecibo) throws ValidationException, FinanMadridException {
		FmatfTBitAmortizaModifica bitAmortizaModifica = consutarBitacora(idOper, numeroRecibo);
		if(bitAmortizaModifica == null) {
			throw new ValidationException("error.general", "El movimiento que modifico la tabla no generó bitacora, por lo que no se puede obtener el estado anterior.");
		}
		return bitAmortizaModifica;

	}
	
	
	
	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}

	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	
	
}
