package finanmadrid.dominio.procesos.cierre;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.cobros.ConsultaDeudaComisionInteresSqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.ContratosVencidosUltimoReciboExigibleSqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.OperVencidasEstatusVigenteSqlFilter;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;


@SuppressWarnings("unchecked")
public class TraspasosACarteraVencidaManejador extends TraspasosACarteraManejador implements TraspasosACarteraVencidaService {

private static Log log = LogFactory.getLog(TraspasosACarteraVencidaManejador.class);
	
	
	/**
	 *  Ejecuta el proceso para el cierre del dia uno (Traspaso Vigente-> Vencido)
	 * 
	 */
	@Override
	public void ejecutarProcesoCierreDiaUno() throws FinanMadridException  {
		log.debug("Iniciando ejecucion del proceso de cierre del dia 1");
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
			ejecutarTraspasoReciboVencidoNOExigibleAExigible(contabilidad);
			
			List<ProspectoOperaciones> lstOperacionesVigentes4MesesAtraso = lstOperacionesVigentes4MesesAtraso();
			for (ProspectoOperaciones solicitud : lstOperacionesVigentes4MesesAtraso) {
				Operaciones operacion = ejecutarCambioEstatus(solicitud);
				ejecutarTraspasoRecibosExigiblesAntiguos(operacion.getIdOper(),contabilidad,Transaccion.TRAS_VIGEX_VENEX);//(248), 3 recibos
				ejecutarTraspasoUltimoReciboExigible(operacion.getIdOper(),contabilidad,Transaccion.TRAS_VIGNOEX_VENEX);//(254),1 recibo
				ejecutarTraspasoReciboNoExigible(operacion.getIdOper(), contabilidad,Transaccion.TRAS_VIGNOEX_VENNOEX);//(245),1 recibo
			}
			
		} catch (FinanMadridException fme) {
			fme.printStackTrace();
			throw fme;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","Error al ejecutar el proceso de cierre del dia 1");
		}
	}
	
	/**
	 * Hace cambio de estatus de vigente a vencido de la operacion
	 * 
	 * @param solicitud
	 * @return
	 * @throws FinanMadridException
	 */
	private Operaciones ejecutarCambioEstatus(ProspectoOperaciones solicitud) throws FinanMadridException {
		log.debug(solicitud.getIdProsOper()+": Cambiando estatus...");			
		try {
			
			Operaciones operacion = (Operaciones)findUniqueByProperty("prospectoOperaciones", solicitud, Operaciones.class);
			operacion.setFmatfTCatEstatusCartera(new FmatfTCatEstatusCartera(EstatusCartera.VENCIDO.getId()));
			guardar(operacion);
			log.info(operacion.getIdOper()+": estatus cartera vencido.");
			
			if (EstatusOperacion.VIGENTE.getClave().equals(solicitud.getCatStatusOperacion().getCveStatus())){
				solicitud.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.VENCIDO.getClave()));
				log.info(operacion.getIdOper()+": estatus operacion vencido.");
				guardar(solicitud);
			}
			
			return operacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al ejecutar cambio estatus - "+solicitud.getIdProsOper());
		}
	}

	/**
	 * Regresa las solicitudes con estatus Vigente y 4 o mas meses de atraso.
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	private List<ProspectoOperaciones> lstOperacionesVigentes4MesesAtraso() throws FinanMadridException {
		log.debug("Consultando las solicitudes con estatus Vigente cuando su RIA tiene 4 meses de vencimiento correspondientes al cierre del dia 1");
		try {
			OperVencidasEstatusVigenteSqlFilter operVencidasEstatusVigenteSqlFilter = new OperVencidasEstatusVigenteSqlFilter();
			List<ProspectoOperaciones> solicitudes = (List<ProspectoOperaciones>) filterService.findBySqlFilter(operVencidasEstatusVigenteSqlFilter);
			return solicitudes;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al consultar  las solicitudes con estatus Vigente cuando su RIA tiene 4 meses de vencimiento correspondientes al cierre del dia 1");
		}
	}
	
	/**
	 * Traspasa todos los recibos no exigibles recien devengados al exigible de contratos vencidos 
	 * 
	 * @param contabilidad
	 * @throws FinanMadridException
	 */
	private void ejecutarTraspasoReciboVencidoNOExigibleAExigible(Contabilidad contabilidad) throws FinanMadridException {
		log.debug("Consultando el ultimo recibo impagado por operacion apartir de la RIA (Recibo impagado mas antiguo)cuando este tiene 4 meses de vencimiento ");
		try {
			ContratosVencidosUltimoReciboExigibleSqlFilter filter = new ContratosVencidosUltimoReciboExigibleSqlFilter();
			List<GuiableOperacion> amortizacionesCierre = (List<GuiableOperacion>) filterService.findBySqlFilter(filter);
			if (!amortizacionesCierre.isEmpty()) {
				contabilidadLoteManejador.generarContabilidad(contabilidad,amortizacionesCierre, DireccionContable.ORDINARIO, Transaccion.TRAS_VENNOEX_VENEX.getId());
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al ejecutar consultaUltimoReciboImpagadoXOperacion()");
		}
	}
	
	
	
	

}
