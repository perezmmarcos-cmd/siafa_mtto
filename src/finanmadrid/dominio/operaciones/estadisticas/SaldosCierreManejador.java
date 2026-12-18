/**
 * 
 */
package finanmadrid.dominio.operaciones.estadisticas;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.dml.Inserter;
import finanmadrid.persistencia.dml.bitacoras.BitEstatusCarteraInserter;
import finanmadrid.persistencia.dml.saldos.SaldoCarteraCierreInserter;
import finanmadrid.persistencia.dml.saldos.SaldosOperacionesCierreInserter;
import finanmadrid.persistencia.pojo.FmatfTBitEstatusCartera;
import finanmadrid.persistencia.pojo.reportes.FmatfTCarteraSldsOpCierre;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 *
 */
public class SaldosCierreManejador extends SiafaManejador implements SaldosCierreService {
	private static Log log = LogFactory.getLog(SaldosCierreManejador.class);

	private FilterService filterService;
	
	
	@Override
	public void guardarSaldosCarteras(Long idPeriodo) throws FinanMadridException {
		log.debug("Acatualizando saldos totales de cierre...");
		try {
			Inserter inserter = new SaldoCarteraCierreInserter(idPeriodo);
			filterService.executeBySqlFilter(inserter);
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al actualizar saldos totales");
		}
		
	}

	@Override
	public void guardarSaldosOperaciones(Long idPeriodo) throws FinanMadridException {
		log.debug("Acatualizando saldos de operaciones de cierre...");
		try {
			
			eliminar(FmatfTCarteraSldsOpCierre.class, "catPeriodosContables.idPeriodo = ? ", idPeriodo);
			Inserter inserter = new SaldosOperacionesCierreInserter(idPeriodo);
			filterService.executeBySqlFilter(inserter);
			
			
			//FIXME: PRovisional en lo que se atualiza en procesos de cierre
			eliminar(FmatfTBitEstatusCartera.class, " 1 = 1 ");
			Inserter bitInserter = new BitEstatusCarteraInserter();
			filterService.executeBySqlFilter(bitInserter);
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al actualizar saldos de operaciones");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.cierre.SaldosCierreService#actualizarSaldosCierre(java.lang.Long)
	 */
	@Override
	public void actualizarSaldosCierre(Long idPeriodo) throws FinanMadridException {
		log.debug("Acatualizando saldos de cierre...");
		try {
			guardarSaldosCarteras(idPeriodo);
			guardarSaldosOperaciones(idPeriodo);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al actualizar saldos de cierre");
		}
		
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
