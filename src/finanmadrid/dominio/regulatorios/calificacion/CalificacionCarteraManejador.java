package finanmadrid.dominio.regulatorios.calificacion;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.credito.DatosCalificacionCarteraSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.reportes.FmatfTCatRangosCalCartera;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificacionCartera;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificacionCarteraId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEstReservPrev;

/**
 * @author MCHAVEZ
 * @version 1.0 28/07/2016 
 */
@SuppressWarnings("unchecked")
public class CalificacionCarteraManejador extends SiafaManejador implements CalificacionCarteraService  {
	private static Log log = LogFactory.getLog(CalificacionCarteraManejador.class);
	
	
	public void guardarCalificacionCartera(Long idTipoCartera, Long idOper, Long idPeriodo,	Double capitalValor, Double interesesDevengados, Double importeReserva, Double reserva, Long idUsuario, Long idPropietario)	throws FinanMadridException, ValidationException {
		log.debug("Guardando registro calificación cartera...");
		try {
			String calificacionCartera = calificarCartera(idTipoCartera, reserva);
			guardarCalificacionCartera(idTipoCartera, idOper, idPeriodo, capitalValor, interesesDevengados, importeReserva, calificacionCartera, idUsuario, idPropietario);
			
		} catch (ValidationException e) {
				throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar calificacion de cartera.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cargaCalificacionCartera.CalificacionCarteraService#guardarCalificacionCartera(java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Double, java.lang.String, java.lang.Double, java.lang.Long)
	 */
	@Override
	public void guardarCalificacionCartera(Long idTipoCartera, Long idOper, Long idPeriodo,	Double capitalValor, Double interesesDevengados, Double importeReserva, String calificacionCartera, Long idUsuario, Long idPropietario)	throws FinanMadridException, ValidationException {
		log.debug("Guardando registro calificación cartera...");
		try{
			FmatfTCalificacionCartera calCartera = (FmatfTCalificacionCartera) findUniqueByProperties(FmatfTCalificacionCartera.class, "id.idOper = ? and id.idPeriodo = ?",idOper.intValue(), idPeriodo.intValue());
			
			if(calCartera != null && calCartera.getOperaciones().getIdOper() != null && calCartera.getCatPeriodosContables().getIdPeriodo() != null ){
				throw new ValidationException("error.validacion","no se pudo continuar con la operacion debido a que el registro ya existe.");
			}
			
			if(calCartera == null) {
				calCartera = new FmatfTCalificacionCartera(); 
			}
			
			FmatfTCalificacionCarteraId calCarteraId = new FmatfTCalificacionCarteraId(idOper.intValue(),idPeriodo.intValue());
			calCartera.setId(calCarteraId);
			calCartera.setOperaciones(new Operaciones(idOper));
			calCartera.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			calCartera.setCapitalValor(capitalValor);
			calCartera.setInteresesDevengados(interesesDevengados);
			String calificacion = calificacionCartera;
			calCartera.setCalificacionCartera(calificacion);
			calCartera.setImporteReserva(importeReserva);
			
			calCartera.setFechaCreacion(new Date());
			calCartera.setCatUsuarios(new CatUsuarios(idUsuario));
			calCartera.setIdPropietario(idPropietario);
			
			guardar(calCartera);
		}
		catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar calificacion de cartera.");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.calificacion.CalificacionCarteraService#calificarCartera(java.lang.Long, java.lang.Double)
	 */
	@Override
	public String calificarCartera(Long tipoCartera, Double reserva)throws FinanMadridException {
		log.debug("Calificando cartera...");
		try {
			String calificacion = null;
			
			if (TipoCartera.CONSUMO.getId().equals(tipoCartera)) {
				List<FmatfTCatRangosCalCartera> lst =(List<FmatfTCatRangosCalCartera>)findByProperties(FmatfTCatRangosCalCartera.class, "fmatfTCatTiposCartera.idTipoCartera = ?", tipoCartera);
				for (FmatfTCatRangosCalCartera fmatfTCatRangosCalCartera : lst) {
					DecimalFormat df = new DecimalFormat("#.####");
					df.setRoundingMode(RoundingMode.CEILING);
					if(Double.valueOf(df.format(reserva/100)) >= fmatfTCatRangosCalCartera.getRangoDe() && Double.valueOf(df.format(reserva/100)) <= fmatfTCatRangosCalCartera.getRangoHasta()) {
						calificacion = fmatfTCatRangosCalCartera.getCalificacion();
						break;
					}
				}
			} else if (TipoCartera.COMERCIAL.getId().equals(tipoCartera)) {
				
				List<FmatfTCatRangosCalCartera> lst =(List<FmatfTCatRangosCalCartera>) findByProperties(FmatfTCatRangosCalCartera.class, "fmatfTCatTiposCartera.idTipoCartera = ?", tipoCartera);
				for (FmatfTCatRangosCalCartera fmatfTCatRangosCalCartera : lst) {
					DecimalFormat df = new DecimalFormat("#.####");
					df.setRoundingMode(RoundingMode.CEILING);
					if(Double.valueOf(df.format(reserva)) >= fmatfTCatRangosCalCartera.getRangoDe() && Double.valueOf(df.format(reserva)) <= fmatfTCatRangosCalCartera.getRangoHasta()) {
						calificacion = fmatfTCatRangosCalCartera.getCalificacion();
						break;
					}
				}
			}
			
			return calificacion;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al guardar calificar cartera.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.calificacion.CalificacionCarteraService#eliminarCalificacionCartera(java.lang.Long, java.lang.Long)
	 */
	@Override
	public void eliminarCalificacionCartera(final Long idPeriodo, final Long tipoCartera, final Long idPropietario) throws FinanMadridException {
		log.debug("Eliminando calificacion cartera...");
		try {
			eliminar(FmatfTCalificacionCartera.class, "catPeriodosContables.idPeriodo = ? and operaciones in ( from Operaciones where fmatfTCatTiposCartera.idTipoCartera = ?) and idPropietario = ? ",idPeriodo, tipoCartera, idPropietario);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al eliminar la calificacion de cartera");
		}
	}
	
	
	public void guardarCalificacionCartera(Long idPeriodo, Long idCartera, Long idUsuario) throws FinanMadridException {
		log.debug("Guardar Calificación Cartera...");
		try{
			
			boolean existe = false;
			
			TipoCartera tipoCartera = TipoCartera.getById(idCartera);
			List<FmatfTCalificacionCartera> listCalifica = (List<FmatfTCalificacionCartera>) findByProperties(FmatfTCalificacionCartera.class, "catPeriodosContables.idPeriodo = ? and operaciones.fmatfTCatTiposCartera.idTipoCartera = ? ", idPeriodo,tipoCartera.getId());	

			existe = !listCalifica.isEmpty();
			if(existe){
				for (FmatfTCalificacionCartera fmatfTCalificacionCartera : listCalifica) {
					eliminar(fmatfTCalificacionCartera);
				}
			}
			
			if(TipoCartera.CONSUMO.equals(tipoCartera)) {
				
				SqlFilter filter = new DatosCalificacionCarteraSqlFilter(idPeriodo, idCartera);
//				List<FmatfTEstReservPrev> list = (List<FmatfTEstReservPrev>) filterService.findBySqlFilter(filter);
				List<FmatfTEstReservPrev> list = null;
				for (FmatfTEstReservPrev fmatfTEstReservPrev : list) {
					
					
					String contrato = fmatfTEstReservPrev.getNumContrato().toString();
					contrato = contrato.substring(contrato.length() - 5, contrato.length());
					
					
//					guardarCalificacionCartera(
//							Integer.valueOf(contrato)
//							, idPeriodo
//							, fmatfTEstReservPrev.getSaldoCapital()
//							, fmatfTEstReservPrev.getInteresesDev()
//							, calificacionCartera
//							, importeReserva
//							, idUsuario);
					
					FmatfTCalificacionCartera calif = new FmatfTCalificacionCartera();
					calif.setId(new FmatfTCalificacionCarteraId(Integer.valueOf(contrato), idPeriodo.intValue()));
					calif.setOperaciones(new Operaciones(Long.valueOf(contrato)));
					calif.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
					calif.setCapitalValor(fmatfTEstReservPrev.getSaldoCapital());
					calif.setInteresesDevengados(fmatfTEstReservPrev.getInteresesDev());
					
					List<FmatfTCatRangosCalCartera> lst =(List<FmatfTCatRangosCalCartera>)findByProperties(FmatfTCatRangosCalCartera.class, "idCartera = ?", idCartera);
					for (FmatfTCatRangosCalCartera fmatfTCatRangosCalCartera : lst) {
						DecimalFormat df = new DecimalFormat("#.####");
						df.setRoundingMode(RoundingMode.CEILING);
						if(Double.valueOf(df.format(fmatfTEstReservPrev.getReserva()/100)) >= fmatfTCatRangosCalCartera.getRangoDe() && Double.valueOf(df.format(fmatfTEstReservPrev.getReserva()/100)) <= fmatfTCatRangosCalCartera.getRangoHasta()){
							calif.setCalificacionCartera(fmatfTCatRangosCalCartera.getCalificacion());
						}
					}
					
					calif.setImporteReserva(fmatfTEstReservPrev.getMontoReserva());
					calif.setFechaCreacion(new Date());
					calif.setCatUsuarios(new CatUsuarios(idUsuario)); 
					fusionar(calif);
				}
			}else if(TipoCartera.COMERCIAL.equals(tipoCartera)) {
				List<FmatfTEprcComercial> eprcList = (List<FmatfTEprcComercial>) findByProperties(FmatfTEprcComercial.class, " id.idPeriodo = ? ", idPeriodo);
				
				for (FmatfTEprcComercial fmatfTEprcComercial :eprcList){
					Long idOper = fmatfTEprcComercial.getId().getIdPeriodo();
					FmatfTCalificacionCartera calif = new FmatfTCalificacionCartera();
					calif.setId(new FmatfTCalificacionCarteraId(Integer.valueOf(idOper.intValue()), idPeriodo.intValue()));
					calif.setOperaciones(new Operaciones(Long.valueOf(idOper)));
					calif.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
					calif.setCapitalValor(fmatfTEprcComercial.getSaldoCartera());
					calif.setInteresesDevengados(null);
					
					List<FmatfTCatRangosCalCartera> lst =(List<FmatfTCatRangosCalCartera>)findByProperties(FmatfTCatRangosCalCartera.class, "fmatfTCatTiposCartera.idTipoCartera = ?", idCartera);
					for (FmatfTCatRangosCalCartera fmatfTCatRangosCalCartera : lst) {
						DecimalFormat df = new DecimalFormat("#.####");
						df.setRoundingMode(RoundingMode.CEILING);
						if(Double.valueOf(df.format(fmatfTEprcComercial.getReserva()/100)) >= fmatfTCatRangosCalCartera.getRangoDe() && Double.valueOf(df.format(fmatfTEprcComercial.getReserva()/100)) <= fmatfTCatRangosCalCartera.getRangoHasta()){
							calif.setCalificacionCartera(fmatfTCatRangosCalCartera.getCalificacion());
						}
					}
					
					calif.setImporteReserva(fmatfTEprcComercial.getMontoReserva());
					calif.setFechaCreacion(new Date());
					calif.setCatUsuarios(new CatUsuarios(idUsuario)); 
					fusionar(calif);
				}
				
			}

			
		} catch(Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar Calificación Cartera");
		}
		
	}
	
}
