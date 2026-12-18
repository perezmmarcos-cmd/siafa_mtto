package finanmadrid.dominio.cobros;

import hildebrando.framework.util.FechaUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.dml.Updater;
import finanmadrid.persistencia.dml.cobros.DetCobrosUpdater;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * Objeto para la aplicacion de cobros recibidos
 * 
 * @author amarroquin
 * @version 20141024 - Reingeniería
 * 
 */
public class AplicacionCobrosManejador extends SiafaManejador {
	private static Log log = LogFactory.getLog(AplicacionCobrosManejador.class);

	protected final Integer PRESICION = 6;
	protected final Integer PRESICION_MONEDA = 2;
	
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private FilterService filterService;
	
	
	/**
	 * 
	 * @param idDetCobros
	 * @param fechaAplicacion
	 * @throws FinanMadridException
	 */
	public void guardarFechaAplicacion(final Long idDetCobros, final Date fechaAplicacion) throws FinanMadridException {
		log.debug("Guardando fecha de aplicacion de cobro...");
		try {
			
			Updater updater =  new DetCobrosUpdater(idDetCobros, fechaAplicacion);
			filterService.executeBySqlFilter(updater);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al guardar fecha de aplicacion de cobro");
		}
	}
	
	/**
	 * Valida la información basica de la operación, y el estatus requerido para
	 * que pueda aplicarsele un cobro
	 * 
	 **/
	protected void validarOperacion(final Long cveEstatus) throws ValidationException, FinanMadridException {
		try {
			if (!CobrosUtil.operaForPay(cveEstatus, IndiceParametros.ST_PAY_ALIVE, IndiceParametros.ST_PAY_CONFIA)) {
				throw new ValidationException("error.validacion", Parametros.MSJ_ERROR_STATUS + " " + cveEstatus);
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al validar estatus operacion para aplicacion de cobro");
		}
	}
	/**
	 * Valida la información basica del cobro para que este pueda ser aplicados
	 * 
	 * @param operacion
	 * @param detCobro
	 * @throws ValidationException
	 */
	protected void validarCobro(Date fechaFirmaOperacion, DetCobros detCobro) throws ValidationException {
		log.debug("Validando si el cobro es aplicable...");
		TiposAplicacion tiposAplicacion = TiposAplicacion.getTipo(detCobro.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro());

		if (tiposAplicacion == null) {
			throw new ValidationException("error.validacion", "Tipo de cobro no valido ");
		}

//		if (!DataHard.getParamLIds("PAY_TP_APLICA").contains(tiposAplicacion.getTipo())) {
		if (!CobrosUtil.operaForPay(tiposAplicacion.getTipo(), IndiceParametros.PAY_TP_APLICA)) {
			throw new ValidationException("error.validacion", "Tipo de cobro " + tiposAplicacion.name() + "NO aplicable ");
		}

		if (detCobro.getImpCobro() <= 0) {
			throw new ValidationException("error.validacion", "El importe de cobro es igual o menor a cero");
		}

		if (fechaFirmaOperacion.after(detCobro.getCobros().getFechaCobro())) {
			throw new ValidationException("error.validacion", "La fecha de cobro es anterior a la fecha firma");
		}
	}
	
	protected void validarTablaDetalle(Long idOper) throws FinanMadridException, ValidationException {
		Long numRegistros = consultasAmortizacionesManejador.consultarNumRegistrosDetalleAmortizaciones(idOper);
		if (numRegistros <= 0) {
			throw new ValidationException("error.validacion", "No se realizado la separación de la tabla de amortización ");
		}
	}

	/**
	 * 
	 */
	protected void validarPagoAdelantadoParcial(Long idOper, Date fechaCobro, Integer numAdelantos, TiposAplicacion tiposAplicacion) throws ValidationException, FinanMadridException {
		log.debug("Validando si la tabla tiene un pago adelantado parcial");
		try {
			if (TiposAplicacion.RED_CUOTA_DIR.equals(tiposAplicacion) || TiposAplicacion.RED_PLAZO_DIR.equals(tiposAplicacion) || TiposAplicacion.LIQ_TOTAL.equals(tiposAplicacion)
					|| TiposAplicacion.LIQ_SINIESTRO.equals(tiposAplicacion) || TiposAplicacion.LIQ_REFINAN.equals(tiposAplicacion)) {

				List<SqlRecibo> parcialesList = (List<SqlRecibo>) consultasAmortizacionesManejador.consultarReciboParcialAdelantado(idOper, fechaCobro, numAdelantos);

				if (!parcialesList.isEmpty()) {
					throw new ValidationException("error.validacion", "No se puede aplicar a capital directamente, el credito tiene un pago adelantado parcial");
				}
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar pagos adelantados");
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
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = 1 ", idOper);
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
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1  ", idOper);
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
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1  ", idOper);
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
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1  ", idOper);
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
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1  ", idOper);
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
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = 1  ", idOper);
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
						throw new ValidationException("error.validacion", "Pago OTIS diciembre candado 6 meses " + " " + idOper);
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
	
	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}