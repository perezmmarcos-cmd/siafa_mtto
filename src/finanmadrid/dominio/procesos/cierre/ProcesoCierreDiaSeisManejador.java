package finanmadrid.dominio.procesos.cierre;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadLoteService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.procesos.cierre.ProcesoCierreDiaSeisSqlFilter;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * Proceso que realiza el traspaso de los recibos recien vencidos del NO
 * exigible al exigible, para los contratos vigentes. Este proceso es ejecutado en el cierre contable.
 * 
 * @author jobernal
 * @author molivier
 * 
 */
@SuppressWarnings("unchecked")
public class ProcesoCierreDiaSeisManejador extends SiafaManejador implements ProcesoCierreDiaSeisService {

	private static Log log = LogFactory.getLog(TraspasosACarteraVencidaManejador.class);

	private FilterService filterService;
	private ContabilidadLoteService contabilidadLoteManejador;

	/*
	 * (non-Javadoc)
	 * 
	 * @seefinanmadrid.dominio.procesos.cierre.ProcesoCierreDiaSeisService#ejecutarProcesoDiaSeis()
	 */
	@Override
	public void ejecutarProcesoDiaSeis() throws FinanMadridException {
		log.debug("Inicia ejecucion del proceso de cierre del dia 6");
		try {

//			Contabilidad contabilidad = contabilidadLoteManejador.guardarContabilidad();
			// Generar contabilidad para las transacciones 248 cuando el numero
			// de recibos a vencer es igual a 4
			List<GuiableOperacion> lstRecibosActualesImpagadosXOperacionDiaSeis = consultaRecibosActualesImpagadosXOperacionDiaSeis();
			contabilidadLoteManejador.generarContabilidad(lstRecibosActualesImpagadosXOperacionDiaSeis, DireccionContable.ORDINARIO, Transaccion.TRAS_VIGN_VIGE.getId());

		} catch (FinanMadridException fme) {
			fme.printStackTrace();
			throw fme;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg", "Error al ejecutar el proceso de cierre del dia 6");
		}
	}

	/*
	 * Consulta por operacion los recibos actuales impagados o el restante a
	 * cobrar en caso de existir un pago parcial cuando el RIMA (Recibo impagado
	 * mas antiguo) tiene 3 o menos meses de vencimiento
	 */

	private List<GuiableOperacion> consultaRecibosActualesImpagadosXOperacionDiaSeis() throws FinanMadridException {
		log.debug("Consulta los recibos impagados para el Proceso del dia Seis");
		try {
//			ProcesoCierreDiaSeisSqlFilter procesoCierreDiaSeisSqlFilter = new ProcesoCierreDiaSeisSqlFilter(SiafaConstantes.NuevoIdEstatusOperacion.FRAUDE_NO_ATRIB_CLIENTE.getId(), SiafaConstantes.NuevoIdEstatusOperacion.JURIDICO.getId(), SiafaConstantes.NuevoIdEstatusOperacion.SINIESTRO.getId(),
//					SiafaConstantes.NuevoIdEstatusOperacion.VEHICULO_RETIRADO.getId(), SiafaConstantes.NuevoIdEstatusOperacion.VENCIDO.getId(), SiafaConstantes.NuevoIdEstatusOperacion.VIGENTE.getId());

			ProcesoCierreDiaSeisSqlFilter procesoCierreDiaSeisSqlFilter = new ProcesoCierreDiaSeisSqlFilter();
			List<GuiableOperacion> amortizacionesCierre = (List<GuiableOperacion>) filterService.findBySqlFilter(procesoCierreDiaSeisSqlFilter);
			return amortizacionesCierre;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al ejecutar la consultaRecibosActualesImpagadosXOperacionDiaSeis()");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setContabilidadLoteManejador(ContabilidadLoteService contabilidadLoteManejador) {
		this.contabilidadLoteManejador = contabilidadLoteManejador;
	}
}
