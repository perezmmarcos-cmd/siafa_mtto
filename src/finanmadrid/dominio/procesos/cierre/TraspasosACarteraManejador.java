/**
 * 
 */
package finanmadrid.dominio.procesos.cierre;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadLoteService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.contabilidad.SaldoReciboSqlFilter;
import finanmadrid.persistencia.filters.procesos.cierre.RecibosExigiblesAntiguosSqlFilter;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author amarroqu
 * 
 */
@SuppressWarnings("unchecked")
public class TraspasosACarteraManejador extends SiafaManejador implements TraspasosACarteraService {
	private static Log log = LogFactory.getLog(TraspasosACarteraManejador.class);

	protected FilterService filterService;
	protected ContabilidadLoteService contabilidadLoteManejador;
	protected ContabilidadService contabilidadManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.TraspasosACarteraService#ejecutarTraspasoRecibosExigiblesAntiguos(java.lang.Long, finanmadrid.persistencia.pojo.Contabilidad, finanmadrid.constantes.ConstantesContable.Transaccion)
	 */
	@Override
	public void ejecutarTraspasoRecibosExigiblesAntiguos(final Long idOper, final Contabilidad contabilidad, final Transaccion transaccion) throws FinanMadridException {
		log.debug(idOper + ": Traspasando recibos exigibles antiguos...");
		try {
			RecibosExigiblesAntiguosSqlFilter procesoCierreSqlFilter = new RecibosExigiblesAntiguosSqlFilter(idOper);
			List<GuiableOperacion> amortizacionesCierre = (List<GuiableOperacion>) filterService.findBySqlFilter(procesoCierreSqlFilter);
			contabilidadLoteManejador.generarContabilidad(contabilidad, amortizacionesCierre, DireccionContable.ORDINARIO, transaccion.getId());
			log.info(idOper + ": recibos exigibles antiguos");
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al ejecutar traspasar recibos exigibles antiguos - " + idOper);
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.TraspasosACarteraService#ejecutarTraspasoUltimoReciboExigible(java.lang.Long, finanmadrid.persistencia.pojo.Contabilidad, finanmadrid.constantes.ConstantesContable.Transaccion)
	 */
	@Override
	public void ejecutarTraspasoUltimoReciboExigible(final Long idOper, final Contabilidad contabilidad, final Transaccion transaccion) throws FinanMadridException {
		log.debug(idOper + ": Traspasando ultimo recibo exigible...");
		try {
			SaldoReciboSqlFilter filter = new SaldoReciboSqlFilter(idOper, 0);
			List<GuiableOperacion> amortizacionesCierre = (List<GuiableOperacion>) filterService.findBySqlFilter(filter);
			contabilidadLoteManejador.generarContabilidad(contabilidad, amortizacionesCierre, DireccionContable.ORDINARIO, transaccion.getId());
			log.info(idOper + ": ultimo recibo exigible");
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al ejecutar traspaso del ultimo recibo exigible - " + idOper);
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.TraspasosACarteraService#ejecutarTraspasoReciboNoExigible(java.lang.Long, finanmadrid.persistencia.pojo.Contabilidad, finanmadrid.constantes.ConstantesContable.Transaccion)
	 */
	@Override
	public void ejecutarTraspasoReciboNoExigible(final Long idOper, final Contabilidad contabilidad, final Transaccion transaccion) throws FinanMadridException {
		log.debug(idOper + ": Ejecutando traspaso de recibo no exigible");
		try {
			SaldoReciboSqlFilter filter = new SaldoReciboSqlFilter(idOper,1);
			List<GuiableOperacion> recibosxVencer = (List<GuiableOperacion>) filterService.findBySqlFilter(filter);
			contabilidadLoteManejador.generarContabilidad(contabilidad, recibosxVencer, DireccionContable.ORDINARIO, transaccion.getId());
			log.info(idOper + ": recibo no exigible");
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "Error al ejecutar traspaso de recibo no exigible - " + idOper);
		}
	}

	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setContabilidadLoteManejador(ContabilidadLoteService contabilidadLoteManejador) {
		this.contabilidadLoteManejador = contabilidadLoteManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	
}
