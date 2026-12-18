package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.dominio.operaciones.OperacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.VwTablaAmortiza;
import finanmadrid.persistencia.pojo.cobros.SqlDatosOperacionCobro;

/**
 * Objeto para la aplicacion de cobros recibidos
 * 
 * @author amarroquin
 * @version 20141024 - Reingeniería
 * 
 */
public class AplicacionCobrosDetalleManejador extends AplicacionCobrosManejador implements AplicacionCobrosDetalleService {
	private static Log log = LogFactory.getLog(AplicacionCobrosDetalleManejador.class);

	private static final Integer ADELANTADOS_DEFAULT = 1;
	
	private OperacionService operacionManejador;
	private PlanConFianzaService planConFianzaManejador;	
	private Liquidacion2Service liquidacionManejador;
	private ReduccionCapitalService reduccionCapitalManejador;
	private CobrosOrdinariosService cobrosOrdinariosManejador;
	private ConsultaCobrosService consultaCobrosManejador;
	
	/**
	 * Dispersar el importe de cobro en los diferentes pagos, procesos
	 * especiales cambio de iva registro del estado de cuenta ajutar redondeo de
	 * la operacion saldo de la operacion
	 * 
	 * @param conta
	 */
	@Override
	public void ejecutarAplicacionDeCobro(DetCobros detCobros, Long idContabilidad, Long idUsuario) throws FinanMadridException, ValidationException {
		RegistroTiempos tiempo = new RegistroTiempos("APLICACION_DE_COBROS", "APLICAR_COBRO");
		try {
			
			
			
			log.debug("Aplicando cobro " + detCobros.getIdDetCobro() + " referencia " + detCobros.getReferencia() + " monto " + detCobros.getImpCobro());

			Contabilidad contabilidad = new Contabilidad(idContabilidad);
			Long idOper = operacionManejador.obtenerOperacion(detCobros.getReferencia());
 			SqlDatosOperacionCobro datosOperacion = consultaCobrosManejador.consultarDatosOperacion(idOper);
 			
			validarOperacion(datosOperacion.getCveStatus());
			validarTablaDetalle(idOper);
			validarCobro(datosOperacion.getFechaFirma(), detCobros);
			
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
				validarCarencia(idOper,detCobros.getCobros().getFechaCobro());
			}
			CatParametros catParametros8 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PLAN_REESTRUCTURAS_STOPER);
			if("ACTIVO".equals(catParametros8.getValor().trim())){
				validarReestructurados(idOper);
			}
			CatParametros catParametros9 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.RESTRICCION_COBROS_OTIS_5MESES);
			if("ACTIVO".equals(catParametros9.getValor().trim())){
				validarOperacionesOtis(idOper);
			}
			
			
			if (CobrosUtil.operaForPay(datosOperacion.getCveStatus(), IndiceParametros.ST_PAY_CONFIA)) {

				planConFianzaManejador.generaPagoPlanConfianza(detCobros, idOper, datosOperacion.getCveStatus(), detCobros.getImpCobro());

			} else if (CobrosUtil.operaForPay(datosOperacion.getCveStatus(), IndiceParametros.ST_PAY_ALIVE)) {

				guardarCobro(idOper, datosOperacion.getIdProsOper(), datosOperacion.getCveStatus(), datosOperacion.getIdEstatusCartera(), detCobros, TiposAplicacion.getTipo(detCobros.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()), contabilidad, idUsuario);
			}
			guardarFechaAplicacion(detCobros.getIdDetCobro(), new Date());

		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al aplicar cobro " + detCobros.getIdDetCobro());
		}
		tiempo.imprimir();
	}

	

	/**
	 * 
	 */
	@SuppressWarnings("unchecked")
	private void guardarCobro(Long idOper, Long idProsOper, Long cveEstatusOperativo, Long idEstatusCartera, DetCobros detCobro, TiposAplicacion tipoAplicacion, Contabilidad contabilidad, Long idUsuario) throws FinanMadridException, ValidationException {
		try {

			BigDecimal importeCobro = new BigDecimal(detCobro.getImpCobro());
			
			liquidacionManejador.validarLiquidacionAnticipada(idOper, tipoAplicacion, detCobro.getCobros().getFechaCobro(), detCobro.getImpCobro());
			Long primerReciboApagar = 0L;
			List<VwTablaAmortiza> consultalistA = (List<VwTablaAmortiza>) findByProperties(VwTablaAmortiza.class, "id.idOper = ?  order by id.numeroRecibo asc ",idOper);
			for (VwTablaAmortiza element : consultalistA) {
				if("-".equals(element.getDescStatusRecibo()) /*|| "Impagado".equals(element.getDescStatusRecibo())*/ ){
					primerReciboApagar = element.getId().getNumeroRecibo();
					break;
				}
			}

			importeCobro = cobrosOrdinariosManejador.guardarCobrosDeImpagadosYMoratorios(idOper, cveEstatusOperativo, idEstatusCartera, detCobro, importeCobro, contabilidad);

			if (tipoAplicacion.isAdelantados()) {
				importeCobro = cobrosOrdinariosManejador.guardarCobrosAdelantados(idOper, cveEstatusOperativo, idEstatusCartera, detCobro, importeCobro, ADELANTADOS_DEFAULT, contabilidad);
			}
			
			if (importeCobro.setScale(PRESICION_MONEDA, RoundingMode.HALF_UP).compareTo(BigDecimal.ZERO) > 0) {
				validarPagoAdelantadoParcial(idOper, detCobro.getCobros().getFechaCobro(), ADELANTADOS_DEFAULT, tipoAplicacion);
				if (tipoAplicacion.isLiquidacionAnticipada()) {
					importeCobro = liquidacionManejador.guardarCobroLiquidacionAnticipada(idOper,null,primerReciboApagar,cveEstatusOperativo, detCobro, tipoAplicacion, importeCobro, ADELANTADOS_DEFAULT, contabilidad, new CatUsuarios(idUsuario));
				} else {
					importeCobro = reduccionCapitalManejador.guardarCobroReduccionCapital(idOper,null,primerReciboApagar, cveEstatusOperativo, idEstatusCartera, detCobro, tipoAplicacion, importeCobro, ADELANTADOS_DEFAULT, contabilidad, new CatUsuarios(idUsuario));
				}
			}

			liquidacionManejador.liquidarOperacion(idOper, idProsOper, detCobro, 
					tipoAplicacion, importeCobro, idUsuario,primerReciboApagar,contabilidad);
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al construir cobros");
		}
	}


	public void setOperacionManejador(OperacionService operacionManejador) {
		this.operacionManejador = operacionManejador;
	}

	public void setPlanConFianzaManejador(PlanConFianzaService planConFianzaManejador) {
		this.planConFianzaManejador = planConFianzaManejador;
	}

	public void setLiquidacionManejador(Liquidacion2Service liquidacionManejador) {
		this.liquidacionManejador = liquidacionManejador;
	}

	public void setReduccionCapitalManejador(ReduccionCapitalService reduccionCapitalManejador) {
		this.reduccionCapitalManejador = reduccionCapitalManejador;
	}

	public void setCobrosOrdinariosManejador(CobrosOrdinariosService cobrosOrdinariosManejador) {
		this.cobrosOrdinariosManejador = cobrosOrdinariosManejador;
	}

	public void setConsultaCobrosManejador(ConsultaCobrosService consultaCobrosManejador) {
		this.consultaCobrosManejador = consultaCobrosManejador;
	}

}