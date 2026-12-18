/**
 * 
 */
package finanmadrid.dominio.procesos;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.servicios.EmisionWsService;
import finanmadrid.dominio.tarifas.Facultades;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitacoraExpediente;
import finanmadrid.persistencia.pojo.FmatfTBitacoraTxns;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTTipoTxn;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SeguimientosVehiculo;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CambioEstatusManejador extends SiafaManejador implements CambioEstatusService {	
	private static Log log = LogFactory.getLog(CambioEstatusManejador.class);
	
	private EmisionWsService emisionWsManejador;
	private FacultadesService facultadesManejador;
	
	private ContabilidadService contabilidadManejador;

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.CambioEstatusService#guardarEstatus(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarEstatus(final Long idProsOper,final Long cveEstatusNvo,  final Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Guardando cambio de estatus manual de solicitud "+idProsOper+"...");
		try {
			
			if(EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(cveEstatusNvo)) {
				guardarVehiculoRetirado(idProsOper, cveEstatusNvo, idUsuario);

			} else if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusNvo)) {
				guardarCancelado(idProsOper, cveEstatusNvo, idUsuario);
				
			} else if(EstatusOperacion.ANULADO.getClave().equals(cveEstatusNvo)) {
				guardarAnulado(idProsOper, cveEstatusNvo, idUsuario);
			} 
			
			else if(EstatusOperacion.LIQUIDADO.getClave().equals(cveEstatusNvo)) {
				CatParametros catParametros1 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.VALIDAR_LIQUIDAR_COVID);
				if("ACTIVO".equals(catParametros1.getValor().trim())){
					guardarLiquidado(idProsOper, cveEstatusNvo, idUsuario);
				}
			} else if(EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO.getClave().equals(cveEstatusNvo)) {
				CatParametros catParametros1 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.VALIDAR_LIQUIDAR_COVID);
				if("ACTIVO".equals(catParametros1.getValor().trim())){
					guardarLiquidado(idProsOper, cveEstatusNvo, idUsuario);
				}
			} else if(EstatusOperacion.LIQUIDADO_POR_SINIESTRO.getClave().equals(cveEstatusNvo)) {
				CatParametros catParametros1 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.VALIDAR_LIQUIDAR_COVID);
				if("ACTIVO".equals(catParametros1.getValor().trim())){
					guardarLiquidado(idProsOper, cveEstatusNvo, idUsuario);
				}
			} 
			CatStatusOperacion catStatusOperacion = (CatStatusOperacion) findUniqueByProperties(CatStatusOperacion.class, "cveStatus = ? ", cveEstatusNvo);
			guardarEstatusConBitacora(idProsOper, cveEstatusNvo, idUsuario, catStatusOperacion.getDescripcion());
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al cambiar estatus a CANCELADO");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.CambioEstatusService#guardarCambioCancelado(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void guardarCancelado(final Long idProsOper,final Long cveEstatusNvo,  final Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Guardando cambio de estatus manual de solicitud "+idProsOper+"...");
		try {
			
			FmatfTBitacoraExpediente fmatfTBitacoraExpediente = new FmatfTBitacoraExpediente();
			fmatfTBitacoraExpediente.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTBitacoraExpediente.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatfTBitacoraExpediente.setFechaActualizacionUsuario(new Date());
			fmatfTBitacoraExpediente.setFechaActualizacionProceso(null);
			fmatfTBitacoraExpediente.setEstatus("N");
			guardar(fmatfTBitacoraExpediente);
			
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			
			if(new Long(2L).equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())) {
				emisionWsManejador.guardarCancelacion(idProsOper);
			}	

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al cambiar estatus a CANCELADO");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @param cveEstatusNvo
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	private void guardarVehiculoRetirado(final Long idProsOper,final Long cveEstatusNvo,  final Long idUsuario) throws FinanMadridException {
		log.debug("Guardando cambio de estatus manual a VEHICULO RETIRADO de solicitud "+idProsOper+"...");
		try {

			Long idOper = (Long) findUniqueByProperties(Operaciones.class,UniqueOperation.max("idOper"), "prospectoOperaciones.idProsOper = ? ", idProsOper);
			SeguimientosVehiculo seguimientosVehiculo = (SeguimientosVehiculo) findUniqueByProperties(SeguimientosVehiculo.class, "idOper = ? ", idOper);
			if(seguimientosVehiculo==null){
				SeguimientosVehiculo seguimientosVehiculoNuevo = new SeguimientosVehiculo();
				seguimientosVehiculoNuevo.setFechaSeguimiento(new Date());
				seguimientosVehiculoNuevo.setIdOper(idOper);
				guardar(seguimientosVehiculoNuevo);
			}

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al cambiar estatus a VEHICULO RETIRADO");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @param cveEstatusNvo
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	private void guardarAnulado(final Long idProsOper,final Long cveEstatusNvo,  final Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Guardando cambio de estatus manual a ANULADO de solicitud "+idProsOper+"...");
		try {
			
			facultadesManejador.validaFacultades(Facultades.ANULAR_OPERACION, idUsuario);
			Long idOper = (Long) findUniqueByProperties(Operaciones.class,UniqueOperation.max("idOper"), "prospectoOperaciones.idProsOper = ? ", idProsOper);
			
			validarCobros(idOper);
			validarPagoComisiones(idOper);
			
			contabilidadManejador.ejecutarReverso(idUsuario, idOper, ProcesosContables.ALTA_DE_CREDITO, ProcesosContables.PROVISION_DE_COMISION_APERTURA, ProcesosContables.PROVISION_DE_COMISION_CEDIDA, ProcesosContables.PROVISION_DE_INTERESES, ProcesosContables.TRASPASOS_DIA_6, ProcesosContables.AJUSTES_COMISION_CEDIDA);
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al cambiar estatus a ANULADO");
		}
	}

	
	private void guardarLiquidado(final Long idProsOper,final Long cveEstatusNvo,  final Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Guardando cambio de estatus manual a ANULADO de solicitud "+idProsOper+"...");
		try {
			
			Double comisionPagadaAnterior  = 0.0;
			Double comisionIvaPagadaAnterior = 0.0;
			Double comisionBase = 0.0;
			Double ivaBase = 0.0;
			Double comisionBaseNueva = 0.0;
			Double ivaBaseNueva= 0.0;
			
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());

			
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle = 
				(FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ? ", operaciones.getIdOper(), idContingencia.shortValue());
			if(fmatfTContingenciaDetalle!=null){
				comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", operaciones.getIdOper());
				comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", operaciones.getIdOper());

				comisionBase = cotizaciones.getComisionInteresTotal();
				ivaBase = cotizaciones.getComisionIvaTotal();
				comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
				ivaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
				
				if(comisionBaseNueva > 1.0){
					throw new ValidationException("error.validacion", "No se ha pagado deuda COVID" + " " + idProsOper);

				}
				
				if(ivaBaseNueva > 1.0){
					throw new ValidationException("error.validacion", "No se ha pagado deuda COVID" + " " + idProsOper);

				}
				
			}
			
			CatTarifas catTarifas = 
				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			if(fmatfTRelCarenciaTarifa!=null){
				comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", operaciones.getIdOper());
				comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", operaciones.getIdOper());

				comisionBase = cotizaciones.getComisionInteresTotal();
				ivaBase = cotizaciones.getComisionIvaTotal();
				comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
				ivaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
				
				if(comisionBaseNueva > 1.0){
					throw new ValidationException("error.validacion", "No se ha pagado deuda COVID" + " " + idProsOper);

				}
				
				if(ivaBaseNueva > 1.0){
					throw new ValidationException("error.validacion", "No se ha pagado deuda COVID" + " " + idProsOper);

				}
			}
			
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(fmatFtRelReestructurados!=null){
				comisionPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", operaciones.getIdOper());
				comisionIvaPagadaAnterior = (Double) findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", operaciones.getIdOper());

				comisionBase = cotizaciones.getComisionInteresTotal();
				ivaBase = cotizaciones.getComisionIvaTotal();
				comisionBaseNueva = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
				ivaBaseNueva = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
				
				if(comisionBaseNueva > 1.0){
					throw new ValidationException("error.validacion", "No se ha pagado deuda COVID" + " " + idProsOper);

				}
				
				if(ivaBaseNueva > 1.0){
					throw new ValidationException("error.validacion", "No se ha pagado deuda COVID" + " " + idProsOper);

				}
			}
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al cambiar estatus a ANULADO");
		}
	}
	
	/**
	 * Valida que no existan cobros aplicados
	 * 
	 * @param idOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private void validarCobros(Long idOper) throws FinanMadridException, ValidationException {
		try {
			Long idDetCobro = (Long) findUniqueByProperties(CobrosAmortizacion.class,UniqueOperation.max("id.detCobros.idDetCobro"), "id.amortizaciones.id.operaciones.idOper = ? ", idOper);
			
			if (idDetCobro != null){
				throw new ValidationException("error.validacion","No se puede ejecutar la operacion debido a que existen cobros aplicados.");
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al cambiar estatus a ANULADO");
		}
	}
	
	
	private void validarPagoComisiones(Long idOper) throws FinanMadridException, ValidationException {
		try {
			Long idPagoComision = (Long) findUniqueByProperties(PagoComisiones.class,UniqueOperation.max("idPagoComision"), "relComisionistaOperaciones.id.operaciones.idOper = ? and aux = ?", idOper,(byte)1);
			if (idPagoComision != null){
				throw new ValidationException("error.validacion","No se puede ejecutar la operacion debido a que existen pagos de comisión aplicados.");
			}
			
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al cambiar estatus a ANULADO");
		}
	}
	
	/**
	 * Guarda la informacion de la bitacora de cambio de Estatus y Actualiza el Estatus en la entidaad del prospecto de la operación
	 * 
	 * @param idProsOper
	 * @param estatus
	 * @param idUsuario
	 * @param comportamientoFinal
	 * @throws FinanMadridException
	 */
	private void guardarEstatusConBitacora(Long idProsOper, Long estatus, Long idUsuario, String comportamientoFinal) throws FinanMadridException {
		log.debug("Guardando estatus manual de solicitud "+idProsOper+" de "+estatus+" a "+comportamientoFinal+" usuario "+idUsuario+"...");
		try {
			
			String comportamientoInicial = "";
			String descripcion = "prosOper-" + idProsOper;

			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			comportamientoInicial = prospectoOperaciones.getCatStatusOperacion().getDescripcion();
			prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion());
			prospectoOperaciones.getCatStatusOperacion().setCveStatus(estatus);
			guardar(prospectoOperaciones);

			FmatfTBitacoraTxns fmatfTBitacoraTxns = new FmatfTBitacoraTxns();
			fmatfTBitacoraTxns.setFechaTxn(new Date());
			fmatfTBitacoraTxns.setDescripcion(descripcion);
			fmatfTBitacoraTxns.setComportamientoInicial(comportamientoInicial);
			fmatfTBitacoraTxns.setComportamientoFinal(comportamientoFinal);
			fmatfTBitacoraTxns.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTBitacoraTxns.setFmatfTTipoTxn(new FmatfTTipoTxn(1L));
			guardar(fmatfTBitacoraTxns);

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al actualizar la estatus de la operacion");
		}
	}
	
	public void setEmisionWsManejador(EmisionWsService emisionWsManejador) {
		this.emisionWsManejador = emisionWsManejador;
	}
	
	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

}